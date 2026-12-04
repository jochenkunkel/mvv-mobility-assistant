package de.mvv.mobility.data

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import kotlin.math.ceil

/**
 * Replace one transit leg by an OSM walking route. This never invents a route:
 * [route] must come from the routing service for the exact leg endpoints.
 * A replacement that would arrive after the original leg is rejected, so a
 * follow-on connection cannot silently become impossible.
 */
object JourneyLegReplacement {
    fun replace(
        journey: JourneyOption,
        legIndex: Int,
        route: WalkingRoute,
        walkingSpeedKmh: Float,
        referenceMillis: Long = System.currentTimeMillis()
    ): JourneyOption? {
        if (legIndex !in journey.steps.indices) return null
        val leg = journey.steps[legIndex]
        if (leg.walking || leg.fromStop == null || leg.toStop == null) return null
        if (route.estimatedDestination || route.totalMeters <= 0) return null

        val speed = walkingSpeedKmh.coerceIn(2f, 5f)
        val minutes = maxOf(1, ceil(route.totalMeters / (speed * 1000.0 / 60.0)).toInt())
        val start = leg.departureInstantMillis
            ?: EfaTime.onReferenceDate(leg.departure, referenceMillis)
            ?: return null
        val originalEnd = leg.arrivalInstantMillis
            ?: EfaTime.onReferenceDate(leg.arrival, referenceMillis)
            ?: return null
        val newEnd = start + minutes * 60_000L
        // Keep the original timetable for all later legs. If walking cannot
        // reach the alighting point in time, refuse the substitution.
        if (newEnd > originalEnd) return null

        val walkingStep = JourneyStep(
            line = "", product = "Fuß", from = leg.from, to = leg.to,
            departure = leg.departure, arrival = clock(newEnd),
            walking = true, minutes = minutes,
            fromStop = leg.fromStop, toStop = leg.toStop,
            departureInstantMillis = start, arrivalInstantMillis = newEnd
        )
        val steps = journey.steps.mapIndexed { index, step ->
            if (index == legIndex) walkingStep else step
        }
        val transitSteps = steps.filter { !it.walking }
        return journey.copy(
            summary = transitSteps.joinToString(" → ") { it.line.ifBlank { it.product } },
            changes = maxOf(0, transitSteps.size - 1),
            walkingMinutes = (journey.walkingMinutes + minutes - leg.minutes.coerceAtLeast(0))
                .coerceAtLeast(0),
            lines = transitSteps.map { it.line },
            products = transitSteps.map { it.product },
            steps = steps
        )
    }

    private fun clock(millis: Long): String =
        SimpleDateFormat("HH:mm", Locale.GERMANY).apply {
            timeZone = TimeZone.getTimeZone("Europe/Berlin")
        }.format(Date(millis))
}

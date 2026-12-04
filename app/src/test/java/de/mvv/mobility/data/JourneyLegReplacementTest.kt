package de.mvv.mobility.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate

/** #25-B: per-leg walking replacement must be factual and must not break the chain. */
class JourneyLegReplacementTest {
    private val reference = EfaTime.resolve(LocalDate.of(2026, 12, 4), 10, 0)

    private fun at(hour: Int, minute: Int) = EfaTime.resolve(LocalDate.of(2026, 12, 4), hour, minute)

    private fun journey() = JourneyOption(
        departure = "11:00", arrival = "11:30", summary = "134 → 56",
        changes = 1, walkingMinutes = 5, lines = listOf("134", "56"),
        products = listOf("Bus", "Bus"),
        steps = listOf(
            JourneyStep("134", "Bus", "A0", "A1", "11:05", "11:15", false, 10,
                fromStop = StopPosition(48.1, 11.5, "a0", null),
                toStop = StopPosition(48.2, 11.6, "a1", null),
                departureInstantMillis = at(11, 5), arrivalInstantMillis = at(11, 15)),
            JourneyStep("56", "Bus", "A1", "Ziel", "11:20", "11:30", false, 10,
                departureInstantMillis = at(11, 20), arrivalInstantMillis = at(11, 30))
        ),
        departureInstantMillis = at(11, 0), arrivalInstantMillis = at(11, 30)
    )

    @Test fun shortWalkReplacesOnlyTheSelectedLeg() {
        val route = WalkingRoute(emptyList(), 300)
        val result = JourneyLegReplacement.replace(journey(), 0, route, 3f, reference)
        assertTrue(result != null)
        assertTrue(result!!.steps[0].walking)
        assertEquals("11:11", result.steps[0].arrival)
        assertEquals(6, result.steps[0].minutes)
        assertFalse(result.steps[1].walking)
        assertEquals("11:30", result.arrival)
        assertEquals(1, result.walkingMinutes)
        assertEquals(listOf("56"), result.lines)
        assertEquals(0, result.changes)
        assertEquals("56", result.summary)
    }

    @Test fun tooSlowWalkIsRejectedInsteadOfBreakingTheConnection() {
        // 600 m at 3 km/h needs 12 minutes; the bus leg only had 10.
        assertNull(JourneyLegReplacement.replace(journey(), 0, WalkingRoute(emptyList(), 600), 3f, reference))
    }

    @Test fun estimatedOrEmptyRouteIsNotAccepted() {
        val estimated = WalkingRoute(emptyList(), 300, estimatedDestination = true)
        assertNull(JourneyLegReplacement.replace(journey(), 0, estimated, 3f, reference))
        assertNull(JourneyLegReplacement.replace(journey(), 0, WalkingRoute(emptyList(), 0), 3f, reference))
    }

    @Test fun walkingLegOrMissingCoordinatesCannotBeReplaced() {
        val withWalk = journey().copy(steps = journey().steps + JourneyStep(
            "", "Fuß", "Ziel", "Ziel2", "11:30", "11:35", true, 5))
        assertNull(JourneyLegReplacement.replace(withWalk, 2, WalkingRoute(emptyList(), 100), 3f, reference))
        val noCoordinates = journey().copy(steps = journey().steps.mapIndexed { index, step ->
            if (index == 0) step.copy(fromStop = null) else step
        })
        assertNull(JourneyLegReplacement.replace(noCoordinates, 0, WalkingRoute(emptyList(), 100), 3f, reference))
        assertNull(JourneyLegReplacement.replace(journey(), 9, WalkingRoute(emptyList(), 100), 3f, reference))
    }
}

package de.mvv.mobility.data

/**
 * Pure presentation state for a manually confirmed transit leg.
 * Only an explicitly supplied ETA is displayed; GPS position and schedule
 * estimates must never be silently promoted to live arrival information.
 */
object InVehicleCountdown {
    enum class Source { LIVE, TIMETABLE, UNKNOWN }
    data class State(
        val inVehicle: Boolean,
        val remainingMinutes: Long?,
        val source: Source
    )

    /** Only the explicitly confirmed leg may supply an exit ETA. */
    fun forConfirmedLeg(steps: List<JourneyStep>, confirmedIndex: Int?, nowMillis: Long): State {
        val step = confirmedIndex?.let { steps.getOrNull(it) }
        if (step == null || step.walking) return State(false, null, Source.UNKNOWN)
        return project(true, nowMillis, step.arrivalInstantMillis, Source.TIMETABLE)
    }

    fun project(
        boardingConfirmed: Boolean,
        nowMillis: Long,
        exitEtaMillis: Long?,
        source: Source = Source.UNKNOWN
    ): State {
        if (!boardingConfirmed) return State(false, null, Source.UNKNOWN)
        if (exitEtaMillis == null || source == Source.UNKNOWN) {
            return State(true, null, Source.UNKNOWN)
        }
        val remaining = if (exitEtaMillis <= nowMillis) 0L
            else (exitEtaMillis - nowMillis) / 60_000L +
                if ((exitEtaMillis - nowMillis) % 60_000L == 0L) 0L else 1L
        return State(true, remaining, source)
    }
}

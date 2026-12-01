package de.mvv.mobility.data

/**
 * Pure quality ordering for already fresh location candidates. This does not
 * request providers, authorize boarding or bypass navigation acceptance gates.
 */
internal object LocationFixSelection {
    const val QUALITY_WINDOW_MILLIS = 5_000L

    data class Candidate(
        val ageMillis: Long,
        val accuracyMeters: Float?,
        val provider: String
    )

    /**
     * Select from a complete batch, never by reducing [prefers] pairwise:
     * its sliding quality window is not transitive for three or more fixes.
     *
     * First anchor the window to the globally freshest fix. Older fixes cannot
     * enter the quality contest via a chain of intermediate timestamps.
     * Within that fixed window, prefer reported finite accuracy, then lower
     * accuracy, younger age, and finally provider name. Identical candidates
     * are equivalent. All candidates must use the same monotonic time base.
     */
    fun selectBest(candidates: Collection<Candidate>): Candidate? {
        if (candidates.isEmpty()) return null
        require(candidates.all { it.ageMillis >= 0 })
        val freshestAge = candidates.minOf { it.ageMillis }
        return candidates.asSequence()
            .filter { it.ageMillis - freshestAge <= QUALITY_WINDOW_MILLIS }
            .minWithOrNull(
                compareBy<Candidate>(
                    { if (it.accuracyMeters?.let { a -> a.isFinite() && a >= 0f } == true) 0 else 1 },
                    { it.accuracyMeters?.takeIf { a -> a.isFinite() && a >= 0f } ?: Float.POSITIVE_INFINITY },
                    { it.ageMillis },
                    { it.provider }
                )
            )
    }

    /** Returns true when [candidate] is preferred over [current]. */
    fun prefers(candidate: Candidate, current: Candidate): Boolean {
        require(candidate.ageMillis >= 0 && current.ageMillis >= 0)
        // Subtract only in the nonnegative direction: signed Long subtraction
        // across the full timestamp range can overflow and reverse freshness.
        if (candidate.ageMillis > current.ageMillis &&
            candidate.ageMillis - current.ageMillis > QUALITY_WINDOW_MILLIS) return false
        if (current.ageMillis > candidate.ageMillis &&
            current.ageMillis - candidate.ageMillis > QUALITY_WINDOW_MILLIS) return true
        val candidateAccuracy = candidate.accuracyMeters?.takeIf { it.isFinite() && it >= 0f }
        val currentAccuracy = current.accuracyMeters?.takeIf { it.isFinite() && it >= 0f }
        if (candidateAccuracy != null && currentAccuracy == null) return true
        if (candidateAccuracy == null && currentAccuracy != null) return false
        if (candidateAccuracy != null && currentAccuracy != null &&
            candidateAccuracy != currentAccuracy) return candidateAccuracy < currentAccuracy
        if (candidate.ageMillis != current.ageMillis) return candidate.ageMillis < current.ageMillis
        return candidate.provider < current.provider
    }
}

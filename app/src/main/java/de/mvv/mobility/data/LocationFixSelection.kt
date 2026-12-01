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

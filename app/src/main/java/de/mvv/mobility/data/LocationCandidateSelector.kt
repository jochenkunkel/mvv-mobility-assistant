package de.mvv.mobility.data

/**
 * Pure policy for comparing already validated, fresh location candidates.
 * Provider coordination, permissions and lifecycle cancellation are separate.
 * Age values must come from the same monotonic time basis.
 */
internal object LocationCandidateSelector {
    data class Candidate(
        val ageMillis: Long,
        val accuracyMeters: Float?,
        val provider: String
    )

    /** Do not sacrifice more than two seconds of freshness for precision. */
    const val AGE_TOLERANCE_MILLIS = 2_000L

    fun choose(a: Candidate, b: Candidate): Candidate {
        require(a.ageMillis >= 0 && b.ageMillis >= 0)
        // Compare non-negative ages by subtraction: adding tolerance could overflow Long.MAX_VALUE.
        if (a.ageMillis < b.ageMillis && b.ageMillis - a.ageMillis > AGE_TOLERANCE_MILLIS) return a
        if (b.ageMillis < a.ageMillis && a.ageMillis - b.ageMillis > AGE_TOLERANCE_MILLIS) return b

        fun accuracy(c: Candidate): Float =
            c.accuracyMeters?.takeIf { it.isFinite() && it >= 0f } ?: Float.POSITIVE_INFINITY

        val aa = accuracy(a)
        val ba = accuracy(b)
        if (aa < ba) return a
        if (ba < aa) return b
        if (a.ageMillis < b.ageMillis) return a
        if (b.ageMillis < a.ageMillis) return b
        return if (a.provider <= b.provider) a else b
    }
    /**
     * Order-independent selection for three or more validated fixes.
     * Anchor the age window to the freshest fix, not to an intermediate winner.
     * The pairwise choose() API is retained for existing callers.
     */
    fun chooseAll(candidates: Collection<Candidate>): Candidate? {
        if (candidates.isEmpty()) return null
        require(candidates.all { it.ageMillis >= 0 })
        val freshestAge = candidates.minOf { it.ageMillis }
        return candidates.asSequence()
            .filter { it.ageMillis - freshestAge <= AGE_TOLERANCE_MILLIS }
            .sortedWith(
                compareBy<Candidate> {
                    it.accuracyMeters?.takeIf { value -> value.isFinite() && value >= 0f }
                        ?: Float.POSITIVE_INFINITY
                }.thenBy { it.ageMillis }
                    .thenBy { it.provider }
                    // Distinguish invalid/missing raw accuracy values when all policy keys tie.
                    // Otherwise stable sorting makes the chosen raw candidate depend on arrival order.
                    .thenBy { it.accuracyMeters?.toRawBits() ?: Int.MIN_VALUE }
            )
            .first()
    }

}

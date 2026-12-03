package de.mvv.mobility.data

/**
 * Tracks one response per registered provider in a single one-shot request.
 * Access is confined to the main looper by CurrentLocationRepository.
 */
internal class ProviderResponseTracker(providerCount: Int) {
    private val seen = BooleanArray(providerCount)
    var remaining: Int = providerCount
        private set

    /** Returns false for a duplicate provider response. */
    fun accept(index: Int): Boolean {
        if (seen[index]) return false
        seen[index] = true
        remaining--
        return true
    }
}

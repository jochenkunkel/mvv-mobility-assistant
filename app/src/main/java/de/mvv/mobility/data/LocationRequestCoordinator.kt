package de.mvv.mobility.data

/**
 * JVM-testable terminal state for one location request. Android provider
 * adapters own their CancellationSignals and schedule [timeout].
 *
 * This class does not start providers or grant permission to navigate.
 */
internal class LocationRequestCoordinator<T>(
    private val onResult: (T?) -> Unit
) {
    private enum class State { PENDING, COMPLETED, CANCELLED }
    private var state = State.PENDING
    private val candidates = mutableListOf<Pair<LocationFixSelection.Candidate, T>>()

    /** Returns false for a late provider response. */
    @Synchronized
    fun offer(quality: LocationFixSelection.Candidate, value: T): Boolean {
        if (state != State.PENDING) return false
        require(quality.ageMillis >= 0L) { "Invalid location age" }
        candidates.add(quality to value)
        return true
    }

    /** Completes once; invoke when all providers responded or deadline elapsed. */
    fun timeout() = complete()

    fun complete() {
        val selected: T?
        synchronized(this) {
            if (state != State.PENDING) return
            state = State.COMPLETED
            val best = LocationFixSelection.selectBest(candidates.map { it.first })
            selected = candidates.firstOrNull { it.first == best }?.second
            candidates.clear()
        }
        // Never hold the monitor while invoking application callbacks.
        onResult(selected)
    }

    /** Idempotent cancellation; no callback, including on subsequent timeout. */
    @Synchronized
    fun cancel() {
        if (state != State.PENDING) return
        state = State.CANCELLED
        candidates.clear()
    }
}

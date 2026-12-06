package de.mvv.mobility.data

import java.util.concurrent.atomic.AtomicBoolean

/**
 * One foreground observation's delivery gate. A stopped observation cannot
 * accept newly arriving provider callbacks, independently of newer observers.
 *
 * A callback already executing when stop() begins may still finish; callers
 * must not interpret this gate as an in-flight callback cancellation barrier.
 */
internal class ForegroundFixGate<T>(private val onResult: (T) -> Unit) {
    private val active = AtomicBoolean(true)

    fun offer(value: T) {
        if (active.get()) onResult(value)
    }

    fun stop(): Boolean = active.getAndSet(false)
}

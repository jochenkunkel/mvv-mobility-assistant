package de.mvv.mobility.data

import android.annotation.SuppressLint
import android.annotation.TargetApi
import android.content.Context
import android.location.Location
import android.location.LocationManager
import android.os.Build
import android.os.CancellationSignal
import android.os.Handler
import android.os.Looper
import java.util.concurrent.atomic.AtomicBoolean

/**
 * Android-free seam for the one-shot location request. Provider callbacks and
 * main-looper work are deliberately separate queues: the real adapter receives
 * provider results on [Context.getMainExecutor] and re-posts them to a
 * [Handler] on the main looper. Tests can therefore interleave cancellation,
 * deadlines and late provider responses deterministically.
 *
 * This is only the one-shot contract. Foreground updates use a different code
 * path and are not affected by this interface.
 */
internal interface OneShotLocationTransport<T> {
    fun postMain(action: Runnable)

    fun postDelayed(delayMillis: Long, action: Runnable): () -> Unit

    fun removeScheduled(action: Runnable)

    /** Registers a provider. Registration failures are thrown to the caller. */
    fun request(provider: String, onFix: (T?) -> Unit): () -> Unit
}

/** Production transport: LocationManager registration plus main-looper scheduling. */
internal class AndroidOneShotLocationTransport(
    private val context: Context
) : OneShotLocationTransport<Location> {
    private val handler = Handler(Looper.getMainLooper())
    private val manager: LocationManager by lazy {
        context.getSystemService(Context.LOCATION_SERVICE) as LocationManager
    }

    override fun postMain(action: Runnable) {
        handler.post(action)
    }

    override fun postDelayed(delayMillis: Long, action: Runnable): () -> Unit {
        handler.postDelayed(action, delayMillis)
        return { handler.removeCallbacks(action) }
    }

    override fun removeScheduled(action: Runnable) {
        handler.removeCallbacks(action)
    }

    // Only reached from CurrentLocationRepository.request() after its API 30 guard.
    @TargetApi(Build.VERSION_CODES.R)
    @SuppressLint("MissingPermission")
    override fun request(provider: String, onFix: (Location?) -> Unit): () -> Unit {
        val signal = CancellationSignal()
        manager.getCurrentLocation(provider, signal, context.mainExecutor) { fix -> onFix(fix) }
        return { signal.cancel() }
    }
}

/**
 * Android-free coordination of one-shot providers, shared deadline and
 * cancellation. Exactly one result is delivered, and never after cancellation.
 */
internal class OneShotRequestFlow<T>(
    private val transport: OneShotLocationTransport<T>,
    private val providers: List<String>,
    private val deadlineMillis: Long = DEFAULT_DEADLINE_MILLIS,
    private val toCandidate: (provider: String, fix: T) -> LocationFixSelection.Candidate?,
    private val onResult: (T?) -> Unit
) {
    private val finished = AtomicBoolean(false)
    private val responses = ProviderResponseTracker(providers.size)
    private val cancellations = mutableListOf<() -> Unit>()
    private lateinit var deadline: Runnable

    private val coordinator = LocationRequestCoordinator<T> { selected ->
        if (finished.compareAndSet(false, true)) {
            transport.removeScheduled(deadline)
            cancellations.forEach { it() }
            onResult(selected)
        }
    }

    /** Returns an idempotent cancellation handle. */
    fun start(): () -> Unit {
        require(providers.isNotEmpty()) { "One-shot request needs at least one provider" }
        deadline = Runnable { coordinator.timeout() }
        transport.postDelayed(deadlineMillis, deadline)
        providers.forEachIndexed { index, provider ->
            val onFix: (T?) -> Unit = { fix -> transport.postMain { handle(index, fix) } }
            try {
                cancellations.add(transport.request(provider, onFix))
            } catch (_: SecurityException) {
                // A revoked permission must not break the remaining providers.
                transport.postMain { handle(index, null) }
            } catch (_: IllegalArgumentException) {
                // Provider may have disappeared between availability check and registration.
                transport.postMain { handle(index, null) }
            }
        }
        return {
            if (finished.compareAndSet(false, true)) {
                // Keep the coordinator terminal too: queued responses and the
                // deadline must not retain candidates after caller cancellation.
                transport.postMain {
                    coordinator.cancel()
                    transport.removeScheduled(deadline)
                    cancellations.forEach { it() }
                }
            }
        }
    }

    private fun handle(index: Int, fix: T?) {
        if (finished.get()) return
        if (!responses.accept(index)) return
        fix?.let { nonNullFix ->
            toCandidate(providers[index], nonNullFix)?.let { coordinator.offer(it, nonNullFix) }
        }
        if (responses.remaining == 0) coordinator.complete()
    }

    companion object {
        const val DEFAULT_DEADLINE_MILLIS = 8_000L
    }
}

/** Early one-shot result (no permission/providers) on the main looper. */
internal fun <T> dispatchEarlyOneShot(
    transport: OneShotLocationTransport<T>,
    onResult: (T?) -> Unit,
    fix: T?
): () -> Unit {
    val active = AtomicBoolean(true)
    val delivery = Runnable {
        if (active.compareAndSet(true, false)) onResult(fix)
    }
    transport.postMain(delivery)
    return {
        active.set(false)
        transport.removeScheduled(delivery)
    }
}

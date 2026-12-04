package de.mvv.mobility.data

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationManager
import android.location.LocationListener
import android.os.Looper
import android.os.Build
import android.os.SystemClock
import android.os.CancellationSignal
import java.util.concurrent.atomic.AtomicBoolean

/** Foreground-only location helpers. No background tracking or persistence. */
object CurrentLocationRepository {
    /** Permission can disappear while a foreground request is being prepared. */
    private fun isGranted(context: Context, permission: String): Boolean =
        try {
            context.checkSelfPermission(permission) == PackageManager.PERMISSION_GRANTED
        } catch (_: SecurityException) {
            false
        }

    fun hasPermission(context: Context): Boolean =
        isGranted(context, Manifest.permission.ACCESS_FINE_LOCATION) ||
            isGranted(context, Manifest.permission.ACCESS_COARSE_LOCATION)

    fun ageMillis(fix: Location, nowElapsedNanos: Long = SystemClock.elapsedRealtimeNanos(),
        nowWallMillis: Long = System.currentTimeMillis()): Long? =
        if (fix.elapsedRealtimeNanos > 0L) {
            LocationFreshness.elapsedAgeMillis(fix.elapsedRealtimeNanos, nowElapsedNanos)
        } else {
            LocationFreshness.wallAgeMillis(fix.time, nowWallMillis)
        }

    fun isFreshFix(fix: Location, maxAgeMillis: Long = LocationFreshness.MAX_AGE_MILLIS): Boolean =
        ageMillis(fix)?.let { it <= maxAgeMillis } ?: false

    /**
     * Prefer monotonic timestamps when both fixes have them. Mixed clock bases
     * cannot be compared safely after a wall-clock change, so reject the
     * candidate rather than replacing a good fix with an older one.
     */
    fun isNewer(fix: Location, previous: Location): Boolean {
        val currentElapsed = fix.elapsedRealtimeNanos > 0L
        val previousElapsed = previous.elapsedRealtimeNanos > 0L
        if (currentElapsed != previousElapsed) return false
        return if (currentElapsed)
            fix.elapsedRealtimeNanos > previous.elapsedRealtimeNanos
        else fix.time > previous.time
    }

    /** Provider availability can race with permission revocation or provider removal. */
    private fun isProviderAvailable(manager: LocationManager, provider: String): Boolean =
        try {
            manager.isProviderEnabled(provider)
        } catch (_: SecurityException) {
            false
        } catch (_: IllegalArgumentException) {
            false
        }

    /** Deliver early one-shot results on the main looper, allowing disposal to suppress them. */
    private fun dispatchOneShotResult(onResult: (Location?) -> Unit, fix: Location?): () -> Unit {
        val handler = android.os.Handler(Looper.getMainLooper())
        val active = AtomicBoolean(true)
        val delivery = Runnable {
            if (active.compareAndSet(true, false)) onResult(fix)
        }
        handler.post(delivery)
        return {
            active.set(false)
            handler.removeCallbacks(delivery)
        }
    }

    /** One-shot foreground fix: race providers with a shared deadline.
     * Returns an idempotent cancel handle; cancellation never invokes onResult.
     */
    @SuppressLint("MissingPermission")
    fun request(context: Context, onResult: (Location?) -> Unit): () -> Unit {
        if (!hasPermission(context)) {
            return dispatchOneShotResult(onResult, null)
        }
        val manager = context.getSystemService(Context.LOCATION_SERVICE) as LocationManager
        val providers = listOfNotNull(
            LocationManager.GPS_PROVIDER.takeIf {
                isGranted(context, Manifest.permission.ACCESS_FINE_LOCATION) &&
                    isProviderAvailable(manager, it)
            },
            LocationManager.NETWORK_PROVIDER.takeIf { isProviderAvailable(manager, it) }
        )
        if (providers.isEmpty()) {
            return dispatchOneShotResult(onResult, null)
        }
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.R) {
            val fixes = providers.mapNotNull { provider ->
                try {
                    @Suppress("DEPRECATION")
                    manager.getLastKnownLocation(provider)
                } catch (_: SecurityException) {
                    null
                } catch (_: IllegalArgumentException) {
                    null
                }
            }.filter { isFreshFix(it, 30_000L) }
            return dispatchOneShotResult(onResult, fixes.minByOrNull { ageMillis(it) ?: Long.MAX_VALUE })
        }

        val handler = android.os.Handler(Looper.getMainLooper())
        val signals = providers.map { CancellationSignal() }
        val finished = AtomicBoolean(false)
        lateinit var deadline: Runnable
        val coordinator = LocationRequestCoordinator<Location> { selected ->
            if (finished.compareAndSet(false, true)) {
                handler.removeCallbacks(deadline)
                signals.forEach { it.cancel() }
                onResult(selected)
            }
        }
        // Main-looper confined: duplicate callbacks must not decrement pending twice.
        val responses = ProviderResponseTracker(providers.size)
        deadline = Runnable { coordinator.timeout() }
        handler.postDelayed(deadline, 8_000L)
        // Cancellation is idempotent and suppresses future delivery. Cleanup runs
        // on the same looper as deadline and provider responses.
        val cancel: () -> Unit = {
            if (finished.compareAndSet(false, true)) {
                handler.post {
                    // Keep the coordinator terminal too: late provider responses and
                    // deadlines must not retain candidates after caller cancellation.
                    coordinator.cancel()
                    handler.removeCallbacks(deadline)
                    signals.forEach { it.cancel() }
                }
            }
        }
        providers.forEachIndexed { index, provider ->
            // Serialize provider callbacks, registration failures and the deadline
            // on the main looper. A synchronous registration failure must not
            // race a provider callback while updating pending/coordinator.
            fun response(fix: Location?) {
                handler.post {
                // Ignore callbacks queued after timeout/completion, including
                // providers that race with CancellationSignal cancellation.
                if (finished.get() || !responses.accept(index)) return@post
                if (fix != null && isFreshFix(fix, 30_000L)) {
                    val age = ageMillis(fix)
                    if (age != null) {
                        coordinator.offer(
                            LocationFixSelection.Candidate(
                                ageMillis = age,
                                accuracyMeters = fix.accuracy.takeIf { fix.hasAccuracy() },
                                provider = provider
                            ), fix
                        )
                    }
                }
                if (responses.remaining == 0) {
                    coordinator.complete()
                }
                }
            }
            try {
                manager.getCurrentLocation(provider, signals[index], context.mainExecutor) { fix ->
                    response(fix)
                }
            } catch (_: SecurityException) {
                response(null)
            } catch (_: IllegalArgumentException) {
                response(null)
            }
        }
        return cancel
    }
    /**
     * Receives fresh positions while the caller is foreground-active.
     * Call the returned function on STOP/disposal to prevent background updates.
     */
    // Permission is checked before registration; every LocationManager call is guarded
    // against revocation races with SecurityException handling or runCatching.
    @SuppressLint("MissingPermission")
    fun observeForeground(context: Context, onResult: (Location?) -> Unit): () -> Unit {
        if (!hasPermission(context)) {
            onResult(null)
            return {}
        }
        val manager = context.getSystemService(Context.LOCATION_SERVICE) as LocationManager
        // Listen to GPS and network concurrently. GPS-only updates can pause for
        // tens of seconds outdoors/near buildings even when network fixes exist.
        val fine = isGranted(context, Manifest.permission.ACCESS_FINE_LOCATION)
        val providers = listOfNotNull(
            LocationManager.GPS_PROVIDER.takeIf { fine && isProviderAvailable(manager, it) },
            LocationManager.NETWORK_PROVIDER.takeIf { isProviderAvailable(manager, it) }
        )
        if (providers.isEmpty()) {
            onResult(null)
            return {}
        }
        val active = AtomicBoolean(true)
        val listener = LocationListener { fix ->
            // A provider can deliver an old cached position after registration.
            // Never forward it as a live foreground fix for route progress.
            if (active.get() && isFreshFix(fix)) onResult(fix)
        }
        val registered = mutableListOf<String>()
        for (provider in providers) {
            try {
                manager.requestLocationUpdates(provider, 5000L, 3f, listener, Looper.getMainLooper())
                registered.add(provider)
            } catch (_: SecurityException) {
                // A coarse-only permission must not break the other provider.
            } catch (_: IllegalArgumentException) {
                // Provider may have become unavailable between checks.
            }
        }
        if (registered.isEmpty()) {
            onResult(null)
            return {}
        }
        // Prefer the newest sufficiently accurate cached fix across providers.
        val cached = registered.mapNotNull { provider ->
            runCatching {
                @Suppress("DEPRECATION")
                manager.getLastKnownLocation(provider)
            }.getOrNull()
        }.filter { isFreshFix(it, 30_000L)
        }.let { fixes ->
            // Compare a single monotonic snapshot: prefer an accurate fix within
            // five seconds of the freshest one, never an arbitrarily old fix.
            // Legacy fixes without elapsed timestamps retain newest-first
            // behavior because mixed wall/elapsed time bases are not comparable.
            val nowElapsed = SystemClock.elapsedRealtimeNanos()
            if (fixes.all { it.elapsedRealtimeNanos > 0L }) {
                val candidates = fixes.mapNotNull { fix ->
                    ageMillis(fix, nowElapsed)?.let { age ->
                        LocationFixSelection.Candidate(
                            ageMillis = age,
                            accuracyMeters = fix.accuracy.takeIf { fix.hasAccuracy() },
                            provider = fix.provider ?: ""
                        ) to fix
                    }
                }
                val best = LocationFixSelection.selectBest(candidates.map { it.first })
                candidates.firstOrNull { it.first == best }?.second
            } else {
                fixes.minByOrNull { ageMillis(it) ?: Long.MAX_VALUE }
            }
        }
        if (cached != null && active.get()) onResult(cached)
        val stop: () -> Unit = {
            if (active.getAndSet(false)) {
                try {
                    manager.removeUpdates(listener)
                } catch (_: SecurityException) {
                    // Permission may have been revoked while the UI was stopping.
                } catch (_: IllegalArgumentException) {
                    // Provider/listener state may already have been removed.
                }
            }
        }
        return stop
    }

}

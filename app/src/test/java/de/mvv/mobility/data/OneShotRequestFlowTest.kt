package de.mvv.mobility.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.ArrayDeque

/**
 * Deterministic JVM regression for the Android-free one-shot transport seam.
 * Provider callbacks and main-looper work live in separate queues so cancel,
 * deadline and late callbacks can be interleaved without a device.
 */
class OneShotRequestFlowTest {
    private data class Fix(val ageMillis: Long, val accuracyMeters: Float?, val label: String)

    private class FakeTransport : OneShotLocationTransport<Fix> {
        class Registration(val provider: String, val onFix: (Fix?) -> Unit) {
            var cancelCount = 0
        }

        val registrations = mutableListOf<Registration>()
        val mainQueue = ArrayDeque<Runnable>()
        val scheduled = LinkedHashMap<Runnable, Long>()
        val failures = mutableMapOf<String, RuntimeException>()
        var nowMillis = 0L

        override fun postMain(action: Runnable) {
            mainQueue.addLast(action)
        }

        override fun postDelayed(delayMillis: Long, action: Runnable): () -> Unit {
            scheduled[action] = nowMillis + delayMillis
            return { scheduled.remove(action) }
        }

        override fun removeScheduled(action: Runnable) {
            scheduled.remove(action)
        }

        override fun request(provider: String, onFix: (Fix?) -> Unit): () -> Unit {
            failures[provider]?.let { throw it }
            val registration = Registration(provider, onFix)
            registrations.add(registration)
            return { registration.cancelCount++ }
        }

        fun deliver(provider: String, fix: Fix?) {
            registrations.first { it.provider == provider }.onFix(fix)
        }

        fun runMain() {
            while (mainQueue.isNotEmpty()) mainQueue.removeFirst().run()
        }

        fun advanceTo(millis: Long) {
            nowMillis = millis
            scheduled.entries.filter { it.value <= millis }.map { it.key }.forEach { task ->
                scheduled.remove(task)
                mainQueue.addLast(task)
            }
        }
    }

    private fun flow(
        transport: FakeTransport,
        delivered: MutableList<Fix?>,
        providers: List<String> = listOf("gps", "network")
    ) = OneShotRequestFlow(
        transport = transport,
        providers = providers,
        toCandidate = { provider, fix ->
            LocationFixSelection.Candidate(fix.ageMillis, fix.accuracyMeters, provider)
        },
        onResult = { delivered.add(it) }
    )

    @Test fun cancelBeforeProviderDispatchSuppressesEveryLaterResult() {
        val transport = FakeTransport()
        val delivered = mutableListOf<Fix?>()

        val cancel = flow(transport, delivered).start()
        cancel()
        transport.deliver("gps", Fix(100L, 5f, "gps"))
        transport.deliver("network", Fix(200L, 10f, "network"))
        transport.runMain()
        transport.advanceTo(OneShotRequestFlow.DEFAULT_DEADLINE_MILLIS)
        transport.runMain()

        assertTrue(delivered.isEmpty())
        assertEquals(1, transport.registrations.first { it.provider == "gps" }.cancelCount)
        assertEquals(1, transport.registrations.first { it.provider == "network" }.cancelCount)
        assertTrue(transport.scheduled.isEmpty())
    }

    @Test fun queuedProviderResponseAfterCancelIsIgnored() {
        val transport = FakeTransport()
        val delivered = mutableListOf<Fix?>()

        val cancel = flow(transport, delivered).start()
        transport.deliver("gps", Fix(100L, 5f, "gps"))
        // The provider callback is already queued; cancellation is queued behind it.
        cancel()
        transport.runMain()

        assertTrue(delivered.isEmpty())
        assertEquals(1, transport.registrations.first { it.provider == "gps" }.cancelCount)
    }

    @Test fun deadlineDeliversOnceAndIgnoresLateProviderResponse() {
        val transport = FakeTransport()
        val delivered = mutableListOf<Fix?>()

        flow(transport, delivered).start()
        transport.deliver("gps", Fix(500L, 8f, "gps"))
        transport.runMain()
        assertTrue(delivered.isEmpty())

        transport.advanceTo(7_000L)
        transport.runMain()
        assertTrue(delivered.isEmpty())

        transport.advanceTo(8_000L)
        transport.runMain()
        assertEquals(1, delivered.size)
        assertEquals("gps", delivered.single()?.label)

        transport.deliver("network", Fix(100L, 1f, "network"))
        transport.runMain()
        assertEquals(1, delivered.size)
        assertTrue(transport.scheduled.isEmpty())
        assertTrue(transport.registrations.all { it.cancelCount == 1 })
    }

    @Test fun duplicateProviderCallbackCountsOnlyOnce() {
        val transport = FakeTransport()
        val delivered = mutableListOf<Fix?>()

        flow(transport, delivered).start()
        transport.deliver("gps", Fix(500L, 8f, "gps"))
        transport.deliver("gps", Fix(100L, 1f, "gps"))
        transport.deliver("network", Fix(600L, 40f, "network"))
        transport.runMain()

        assertEquals(1, delivered.size)
        assertEquals("gps", delivered.single()?.label)
        assertTrue(transport.scheduled.isEmpty())
    }

    @Test fun securityExceptionDuringRegistrationDoesNotSuppressOtherProvider() {
        val transport = FakeTransport().apply {
            failures["gps"] = SecurityException("permission revoked mid-registration")
        }
        val delivered = mutableListOf<Fix?>()

        flow(transport, delivered).start()
        transport.deliver("network", Fix(300L, 12f, "network"))
        transport.runMain()

        assertEquals(1, delivered.size)
        assertEquals("network", delivered.single()?.label)
        assertEquals(1, transport.registrations.single().cancelCount)
    }

    @Test fun cancelIsIdempotentAcrossDeadlineAndLateCallbacks() {
        val transport = FakeTransport()
        val delivered = mutableListOf<Fix?>()

        val cancel = flow(transport, delivered).start()
        transport.advanceTo(8_000L)
        cancel()
        cancel()
        transport.deliver("gps", Fix(100L, 5f, "gps"))
        transport.runMain()

        assertTrue(delivered.isEmpty())
        assertTrue(transport.registrations.all { it.cancelCount == 1 })
    }

    @Test fun allProvidersFailDeliversNullExactlyOnce() {
        val transport = FakeTransport().apply {
            failures["gps"] = SecurityException("revoked")
            failures["network"] = IllegalArgumentException("provider gone")
        }
        val delivered = mutableListOf<Fix?>()

        flow(transport, delivered).start()
        transport.runMain()

        assertEquals(1, delivered.size)
        assertEquals(null, delivered.single())
        assertTrue(transport.scheduled.isEmpty())
    }

    @Test fun earlyDispatchCanBeCancelledBeforeMainQueueRuns() {
        val transport = FakeTransport()
        val delivered = mutableListOf<Fix?>()

        val cancel = dispatchEarlyOneShot(transport, { delivered.add(it) }, Fix(0L, 1f, "cached"))
        cancel()
        transport.runMain()

        assertTrue(delivered.isEmpty())
    }

    @Test fun earlyDispatchDeliversExactlyOnceWhenNotCancelled() {
        val transport = FakeTransport()
        val delivered = mutableListOf<Fix?>()

        dispatchEarlyOneShot(transport, { delivered.add(it) }, Fix(0L, 1f, "cached"))
        transport.runMain()
        transport.runMain()

        assertEquals(1, delivered.size)
        assertEquals("cached", delivered.single()?.label)
    }
}

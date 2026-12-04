package de.mvv.mobility

import android.os.Handler
import android.os.Looper
import androidx.test.ext.junit.runners.AndroidJUnit4
import de.mvv.mobility.data.LocationFixSelection
import de.mvv.mobility.data.OneShotLocationTransport
import de.mvv.mobility.data.OneShotRequestFlow
import de.mvv.mobility.data.dispatchEarlyOneShot
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicInteger

/**
 * #28: exercise the production one-shot coordination on the real Android main
 * looper. Provider callbacks are injected at the transport boundary; Handler,
 * deadline and cancel cleanup are the real MainLooper machinery.
 */
@RunWith(AndroidJUnit4::class)
class MainLooperOneShotInstrumentedTest {
    private data class Fix(val ageMillis: Long, val accuracyMeters: Float?, val label: String)

    private class MainLooperTransport(
        private val handler: Handler,
        private val failing: Set<String> = emptySet()
    ) : OneShotLocationTransport<Fix> {
        val callbacks = mutableMapOf<String, (Fix?) -> Unit>()
        val cancels = mutableMapOf<String, Int>()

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

        override fun request(provider: String, onFix: (Fix?) -> Unit): () -> Unit {
            if (provider in failing) throw SecurityException("permission revoked")
            callbacks[provider] = onFix
            cancels[provider] = 0
            return { cancels[provider] = (cancels[provider] ?: 0) + 1 }
        }

        fun deliver(provider: String, fix: Fix?) {
            handler.post { callbacks[provider]?.invoke(fix) }
        }
    }

    private fun candidate(provider: String, fix: Fix) =
        LocationFixSelection.Candidate(fix.ageMillis, fix.accuracyMeters, provider)

    private fun flush(handler: Handler) {
        val flushed = CountDownLatch(1)
        handler.post { flushed.countDown() }
        assertTrue(flushed.await(3, TimeUnit.SECONDS))
    }

    @Test fun earlyDispatchRunsOnMainLooperExactlyOnce() {
        val handler = Handler(Looper.getMainLooper())
        val latch = CountDownLatch(1)
        val count = AtomicInteger(0)
        val onMain = AtomicBoolean(false)
        val transport = MainLooperTransport(handler)

        dispatchEarlyOneShot(transport, {
            count.incrementAndGet()
            onMain.set(Looper.myLooper() == Looper.getMainLooper())
            latch.countDown()
        }, Fix(0L, 5f, "cached"))
        flush(handler)

        assertEquals(1, count.get())
        assertTrue(onMain.get())
    }

    @Test fun cancelBeforeEarlyDispatchSuppressesDeliveryOnMainLooper() {
        val handler = Handler(Looper.getMainLooper())
        val latch = CountDownLatch(1)
        val count = AtomicInteger(0)
        val transport = MainLooperTransport(handler)

        val cancel = dispatchEarlyOneShot(transport, { count.incrementAndGet() }, Fix(0L, 5f, "cached"))
        cancel()
        flush(handler)

        assertEquals(0, count.get())
    }

    @Test fun duplicateProviderResponsesDeliverOneResultOnMainLooper() {
        val handler = Handler(Looper.getMainLooper())
        val transport = MainLooperTransport(handler)
        val latch = CountDownLatch(1)
        val results = mutableListOf<Fix?>()
        val onMain = AtomicBoolean(false)
        val flow = OneShotRequestFlow(
            transport = transport,
            providers = listOf("gps", "network"),
            deadlineMillis = 2_000L,
            toCandidate = ::candidate,
            onResult = {
                results.add(it)
                onMain.set(Looper.myLooper() == Looper.getMainLooper())
                latch.countDown()
            }
        )
        flow.start()
        transport.deliver("gps", Fix(500L, 8f, "gps"))
        transport.deliver("gps", Fix(100L, 1f, "gps"))
        transport.deliver("network", Fix(600L, 40f, "network"))
        // Provider callbacks re-post their handling onto the same looper; a
        // second barrier ensures those chained tasks have completed too.
        flush(handler)
        flush(handler)

        assertEquals(1, results.size)
        assertEquals("gps", results.single()?.label)
        assertTrue(onMain.get())
        assertEquals(1, transport.cancels["gps"])
        assertEquals(1, transport.cancels["network"])
    }

    @Test fun deadlineRunsOnMainLooperAndIgnoresLateProvider() {
        val handler = Handler(Looper.getMainLooper())
        val transport = MainLooperTransport(handler)
        val latch = CountDownLatch(1)
        val results = mutableListOf<Fix?>()
        val onMain = AtomicBoolean(false)
        OneShotRequestFlow(
            transport = transport,
            providers = listOf("gps", "network"),
            deadlineMillis = 200L,
            toCandidate = ::candidate,
            onResult = {
                results.add(it)
                onMain.set(Looper.myLooper() == Looper.getMainLooper())
                latch.countDown()
            }
        ).start()
        assertTrue(latch.await(3, TimeUnit.SECONDS))

        assertEquals(1, results.size)
        assertEquals(null, results.single())
        assertTrue(onMain.get())
        transport.deliver("gps", Fix(100L, 1f, "gps"))
        flush(handler)
        assertEquals(1, results.size)
    }

    @Test fun cancelFromBackgroundThreadSuppressesQueuedMainCallbacks() {
        val handler = Handler(Looper.getMainLooper())
        val transport = MainLooperTransport(handler)
        val latch = CountDownLatch(1)
        val results = mutableListOf<Fix?>()
        val flow = OneShotRequestFlow(
            transport = transport,
            providers = listOf("gps", "network"),
            deadlineMillis = 200L,
            toCandidate = ::candidate,
            onResult = { results.add(it) }
        )
        val cancel = flow.start()
        cancel()
        cancel()
        transport.deliver("gps", Fix(100L, 1f, "gps"))
        flush(handler)

        assertTrue(results.isEmpty())
        assertEquals(1, transport.cancels["gps"])
        assertEquals(1, transport.cancels["network"])
    }

    @Test fun registrationSecurityExceptionStillYieldsOneResult() {
        val handler = Handler(Looper.getMainLooper())
        val transport = MainLooperTransport(handler, failing = setOf("gps"))
        val latch = CountDownLatch(1)
        val results = mutableListOf<Fix?>()
        OneShotRequestFlow(
            transport = transport,
            providers = listOf("gps", "network"),
            deadlineMillis = 2_000L,
            toCandidate = ::candidate,
            onResult = { results.add(it); latch.countDown() }
        ).start()
        transport.deliver("network", Fix(300L, 12f, "network"))
        flush(handler)
        flush(handler)

        assertEquals(1, results.size)
        assertEquals("network", results.single()?.label)
    }
}

package de.mvv.mobility.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LocationRequestCoordinatorTest {
    private fun quality(age: Long, accuracy: Float, provider: String) =
        LocationFixSelection.Candidate(age, accuracy, provider)

    @Test fun networkBeforeGpsSelectsBetterAccuracyOnDeadline() {
        val results = mutableListOf<String?>()
        val request = LocationRequestCoordinator<String> { results.add(it) }
        assertTrue(request.offer(quality(200, 80f, "network"), "network"))
        assertTrue(request.offer(quality(500, 5f, "gps"), "gps"))
        request.timeout()
        assertEquals(listOf("gps"), results)
    }

    @Test fun lateAndRepeatedCompletionNeverDuplicateCallback() {
        val results = mutableListOf<String?>()
        val request = LocationRequestCoordinator<String> { results.add(it) }
        request.timeout()
        request.timeout()
        request.complete()
        assertFalse(request.offer(quality(0, 5f, "gps"), "late"))
        assertEquals(listOf<String?>(null), results)
    }

    @Test fun cancelledRequestNeverCallsBack() {
        val results = mutableListOf<String?>()
        val request = LocationRequestCoordinator<String> { results.add(it) }
        assertTrue(request.offer(quality(0, 5f, "gps"), "gps"))
        request.cancel()
        request.cancel()
        request.timeout()
        assertFalse(request.offer(quality(0, 2f, "network"), "network"))
        assertTrue(results.isEmpty())
    }

    @Test fun invalidAgeIsRejectedWithoutFinishingRequest() {
        val results = mutableListOf<String?>()
        val request = LocationRequestCoordinator<String> { results.add(it) }
        try {
            request.offer(quality(-1, 5f, "gps"), "invalid")
            org.junit.Assert.fail("Negative age must be rejected")
        } catch (_: IllegalArgumentException) {
            // Expected: do not compare invalid time bases.
        }
        request.timeout()
        assertEquals(listOf<String?>(null), results)
    }
    @Test fun completedRequestRejectsLateProvidersAndKeepsSingleResult() {
        val results = mutableListOf<String?>()
        val request = LocationRequestCoordinator<String> { results.add(it) }
        assertTrue(request.offer(quality(100, 25f, "network"), "network"))
        request.complete()
        assertFalse(request.offer(quality(0, 1f, "gps"), "late-gps"))
        request.cancel()
        request.timeout()
        assertEquals(listOf("network"), results)
    }

    @Test fun callbackMayReenterCoordinatorWithoutSecondDelivery() {
        val results = mutableListOf<String?>()
        lateinit var request: LocationRequestCoordinator<String>
        request = LocationRequestCoordinator { value ->
            results.add(value)
            request.complete()
            request.cancel()
            assertFalse(request.offer(quality(0, 1f, "gps"), "late"))
        }
        assertTrue(request.offer(quality(100, 10f, "network"), "network"))
        request.complete()
        assertEquals(listOf("network"), results)
    }

    @Test fun callbackRunsOutsideCoordinatorMonitor() {
        var monitorHeld = true
        lateinit var request: LocationRequestCoordinator<String>
        request = LocationRequestCoordinator { monitorHeld = Thread.holdsLock(request) }
        request.offer(quality(100, 10f, "network"), "network")
        request.complete()
        assertFalse("Application callbacks must not run under the coordinator lock", monitorHeld)
    }

    @Test fun throwingCallbackDoesNotReopenCompletedRequest() {
        var callbacks = 0
        val request = LocationRequestCoordinator<String> {
            callbacks++
            throw IllegalStateException("consumer failed")
        }
        request.offer(quality(100, 10f, "network"), "network")
        try {
            request.complete()
            org.junit.Assert.fail("Callback failure should propagate")
        } catch (_: IllegalStateException) {
            // Terminal state must already be committed before invoking the callback.
        }
        request.timeout()
        request.cancel()
        assertFalse(request.offer(quality(0, 1f, "gps"), "late"))
        assertEquals(1, callbacks)
    }


    @Test fun staleAccurateFixDoesNotBeatFreshNetworkOutsideWindow() {
        val results = mutableListOf<String?>()
        val request = LocationRequestCoordinator<String> { results.add(it) }
        assertTrue(request.offer(quality(6_001, 1f, "gps"), "old-gps"))
        assertTrue(request.offer(quality(0, 60f, "network"), "fresh-network"))
        request.timeout()
        assertEquals(listOf("fresh-network"), results)
    }

    @Test fun cancelAfterCompletionDoesNotRevokeDeliveredResult() {
        val results = mutableListOf<String?>()
        val request = LocationRequestCoordinator<String> { results.add(it) }
        assertTrue(request.offer(quality(100, 10f, "network"), "network"))
        request.complete()
        request.cancel()
        request.complete()
        assertEquals(listOf("network"), results)
    }
    @Test fun providerArrivalOrderDoesNotChangeSelection() {
        val samples = listOf(
            quality(300, 75f, "network") to "network",
            quality(600, 8f, "gps") to "gps",
            quality(6_500, 1f, "stale") to "stale"
        )
        for (order in listOf(samples, samples.reversed(), listOf(samples[1], samples[2], samples[0]))) {
            val results = mutableListOf<String?>()
            val request = LocationRequestCoordinator<String> { results.add(it) }
            order.forEach { (candidate, value) -> assertTrue(request.offer(candidate, value)) }
            request.timeout()
            assertEquals(listOf("gps"), results)
        }
    }

    @Test fun missingAccuracyDoesNotOutrankReportedAccuracyWithinWindow() {
        val results = mutableListOf<String?>()
        val request = LocationRequestCoordinator<String> { results.add(it) }
        assertTrue(request.offer(LocationFixSelection.Candidate(0, null, "network"), "unknown"))
        assertTrue(request.offer(quality(1_000, 30f, "gps"), "measured"))
        request.complete()
        assertEquals(listOf("measured"), results)
    }

    @Test fun concurrentCompletionAndCancellationNeverDeliverTwice() {
        // Repeatedly race terminal operations without assuming which thread wins.
        repeat(100) {
            val results = java.util.concurrent.atomic.AtomicInteger(0)
            val request = LocationRequestCoordinator<String> { results.incrementAndGet() }
            request.offer(quality(100, 10f, "network"), "network")
            val start = java.util.concurrent.CountDownLatch(1)
            val workers = listOf(
                Thread { start.await(); request.complete() },
                Thread { start.await(); request.timeout() },
                Thread { start.await(); request.cancel() }
            )
            workers.forEach { it.start() }
            start.countDown()
            workers.forEach {
                it.join(2_000)
                assertFalse("Terminal race must not deadlock", it.isAlive)
            }
            assertTrue("At most one callback after terminal race", results.get() <= 1)
            assertFalse(request.offer(quality(0, 1f, "gps"), "late"))
            request.complete()
            assertTrue(results.get() <= 1)
        }
    }

    @Test fun providerOfferRacingWithDeadlineNeverMutatesCompletedSelection() {
        repeat(100) {
            val delivered = java.util.concurrent.atomic.AtomicInteger(0)
            val values = java.util.concurrent.CopyOnWriteArrayList<String?>()
            val request = LocationRequestCoordinator<String> {
                delivered.incrementAndGet()
                values.add(it)
            }
            val start = java.util.concurrent.CountDownLatch(1)
            val provider = Thread {
                start.await()
                request.offer(quality(100, 10f, "network"), "network")
            }
            val deadline = Thread { start.await(); request.timeout() }
            provider.start()
            deadline.start()
            start.countDown()
            provider.join(2_000)
            deadline.join(2_000)
            assertFalse("Provider worker must finish", provider.isAlive)
            assertFalse("Deadline worker must finish", deadline.isAlive)
            assertEquals("Exactly one terminal callback", 1, delivered.get())
            assertTrue(values.single() == null || values.single() == "network")
            assertFalse(request.offer(quality(0, 1f, "gps"), "late-gps"))
            request.complete()
            assertEquals(1, delivered.get())
        }
    }

    @Test fun extremeAgeGapCannotOverflowQualityWindow() {
        val results = mutableListOf<String?>()
        val request = LocationRequestCoordinator<String> { results.add(it) }
        assertTrue(request.offer(quality(Long.MAX_VALUE, 1f, "gps"), "ancient"))
        assertTrue(request.offer(quality(0, 60f, "network"), "fresh"))
        request.complete()
        assertEquals(listOf("fresh"), results)
    }

    @Test fun invalidAccuracyCannotOutrankMeasuredNetworkFix() {
        val results = mutableListOf<String?>()
        val request = LocationRequestCoordinator<String> { results.add(it) }
        assertTrue(request.offer(quality(100, Float.NaN, "gps"), "nan"))
        assertTrue(request.offer(quality(200, 30f, "network"), "measured"))
        request.complete()
        assertEquals(listOf("measured"), results)
    }

}

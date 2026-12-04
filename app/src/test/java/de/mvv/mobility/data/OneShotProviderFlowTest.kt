package de.mvv.mobility.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * JVM contract test for the tracker/coordinator combination used by the
 * Android one-shot adapter. Android Handler and CancellationSignal are not
 * exercised here; those require a separate instrumented test.
 */
class OneShotProviderFlowTest {
    private fun quality(age: Long, accuracy: Float, provider: String) =
        LocationFixSelection.Candidate(age, accuracy, provider)

    @Test fun duplicateProviderThenDeadlineDeliversOnceAndIgnoresLateProvider() {
        val delivered = mutableListOf<String?>()
        val coordinator = LocationRequestCoordinator<String> { delivered.add(it) }
        val tracker = ProviderResponseTracker(2)

        fun response(index: Int, provider: String, age: Long, accuracy: Float) {
            if (!tracker.accept(index)) return
            assertTrue(coordinator.offer(quality(age, accuracy, provider), provider))
            if (tracker.remaining == 0) coordinator.complete()
        }

        response(0, "gps", 500, 8f)
        response(0, "gps", 100, 1f)
        assertEquals(1, tracker.remaining)
        assertTrue(delivered.isEmpty())

        coordinator.timeout()
        assertEquals(listOf("gps"), delivered)

        // The Android adapter must drop late callbacks after its finished flag
        // is set. Even if a late provider reaches the coordinator, it is inert.
        assertFalse(coordinator.offer(quality(0, 1f, "network"), "network"))
        coordinator.timeout()
        assertEquals(listOf("gps"), delivered)
    }

    @Test fun registrationFailureAndValidProviderCompleteOnlyOnce() {
        val delivered = mutableListOf<String?>()
        val coordinator = LocationRequestCoordinator<String> { delivered.add(it) }
        val tracker = ProviderResponseTracker(2)

        assertTrue(tracker.accept(0)) // Registration failed: null fix
        assertFalse(tracker.accept(0)) // Repeated failure is not another slot
        assertEquals(1, tracker.remaining)
        assertTrue(delivered.isEmpty())

        assertTrue(tracker.accept(1))
        assertTrue(coordinator.offer(quality(200, 30f, "network"), "network"))
        if (tracker.remaining == 0) coordinator.complete()
        coordinator.timeout()
        assertEquals(listOf("network"), delivered)
    }
    @Test fun cancelBetweenProviderResponsesSuppressesDeadlineAndLateCompletion() {
        val delivered = mutableListOf<String?>()
        val coordinator = LocationRequestCoordinator<String> { delivered.add(it) }
        val tracker = ProviderResponseTracker(2)

        assertTrue(tracker.accept(0))
        assertTrue(coordinator.offer(quality(100, 8f, "gps"), "gps"))
        coordinator.cancel()

        // Cancellation must remain terminal even if a queued second provider
        // response and the scheduled deadline both run afterward.
        assertTrue(tracker.accept(1))
        assertFalse(coordinator.offer(quality(50, 15f, "network"), "network"))
        if (tracker.remaining == 0) coordinator.complete()
        coordinator.timeout()
        coordinator.cancel()
        assertTrue(delivered.isEmpty())
    }

    @Test fun allProvidersFailWithoutFixDeliversNullExactlyOnce() {
        val delivered = mutableListOf<String?>()
        val coordinator = LocationRequestCoordinator<String> { delivered.add(it) }
        val tracker = ProviderResponseTracker(2)

        // Both synchronous registration failures are converted to null responses.
        assertTrue(tracker.accept(0))
        assertTrue(tracker.accept(1))
        assertEquals(0, tracker.remaining)
        coordinator.complete()
        coordinator.timeout()
        assertFalse(tracker.accept(0))
        assertEquals(listOf<String?>(null), delivered)
    }

    @Test fun cancellationBeforeAnyProviderResponseRemainsTerminal() {
        val delivered = mutableListOf<String?>()
        val coordinator = LocationRequestCoordinator<String> { delivered.add(it) }
        val tracker = ProviderResponseTracker(2)

        coordinator.cancel()
        coordinator.cancel()
        assertTrue(tracker.accept(0))
        assertFalse(coordinator.offer(quality(100, 5f, "gps"), "gps"))
        assertTrue(tracker.accept(1))
        assertFalse(coordinator.offer(quality(50, 10f, "network"), "network"))
        coordinator.complete()
        coordinator.timeout()
        assertTrue(delivered.isEmpty())
    }

    @Test fun bothProvidersRespondAndBestQualityWinsRegardlessOfCallbackOrder() {
        for (gpsFirst in listOf(true, false)) {
            val delivered = mutableListOf<String?>()
            val coordinator = LocationRequestCoordinator<String> { delivered.add(it) }
            val tracker = ProviderResponseTracker(2)

            fun respond(index: Int, provider: String, age: Long, accuracy: Float) {
                if (!tracker.accept(index)) return
                assertTrue(coordinator.offer(quality(age, accuracy, provider), provider))
                if (tracker.remaining == 0) coordinator.complete()
            }

            // Both fixes are within the 5-second quality window; the more
            // accurate NETWORK fix wins despite the GPS fix being newer.
            if (gpsFirst) {
                respond(0, "gps", 100, 45f)
                assertTrue(delivered.isEmpty())
                respond(1, "network", 1200, 8f)
            } else {
                respond(1, "network", 1200, 8f)
                assertTrue(delivered.isEmpty())
                respond(0, "gps", 100, 45f)
            }
            assertEquals(listOf("network"), delivered)
            assertFalse(tracker.accept(0))
            assertFalse(tracker.accept(1))
            coordinator.timeout()
            assertEquals(listOf("network"), delivered)
        }
    }

    @Test fun deadlineWithoutAnyFixDeliversNullAndRejectsLateResponses() {
        val delivered = mutableListOf<String?>()
        val coordinator = LocationRequestCoordinator<String> { delivered.add(it) }
        val tracker = ProviderResponseTracker(2)

        // Neither Android provider responded before the shared deadline.
        coordinator.timeout()
        assertEquals(listOf<String?>(null), delivered)

        // Responses queued on the main looper after the deadline cannot
        // resurrect the completed request or deliver a second result.
        assertTrue(tracker.accept(0))
        assertFalse(coordinator.offer(quality(100, 4f, "gps"), "gps"))
        assertTrue(tracker.accept(1))
        assertFalse(coordinator.offer(quality(200, 8f, "network"), "network"))
        coordinator.complete()
        coordinator.timeout()
        assertEquals(listOf<String?>(null), delivered)
    }

}

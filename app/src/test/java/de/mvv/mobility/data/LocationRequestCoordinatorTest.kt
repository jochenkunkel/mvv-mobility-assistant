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

}

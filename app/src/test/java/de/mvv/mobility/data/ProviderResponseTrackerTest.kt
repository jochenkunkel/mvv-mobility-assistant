package de.mvv.mobility.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ProviderResponseTrackerTest {
    @Test fun duplicateGpsResponseDoesNotCompleteWhileNetworkPending() {
        val tracker = ProviderResponseTracker(2)
        assertTrue(tracker.accept(0))
        assertEquals(1, tracker.remaining)
        assertFalse(tracker.accept(0))
        assertEquals(1, tracker.remaining)
        assertTrue(tracker.accept(1))
        assertEquals(0, tracker.remaining)
        assertFalse(tracker.accept(1))
        assertEquals(0, tracker.remaining)
    }

    @Test fun registrationFailureCountsAsOneProviderResponse() {
        val tracker = ProviderResponseTracker(2)
        // The adapter routes registration exceptions through the same response path.
        assertTrue(tracker.accept(1))
        assertFalse(tracker.accept(1))
        assertEquals(1, tracker.remaining)
        assertTrue(tracker.accept(0))
        assertEquals(0, tracker.remaining)
    }

    @Test fun singleProviderFinishesExactlyOnce() {
        val tracker = ProviderResponseTracker(1)
        assertTrue(tracker.accept(0))
        assertFalse(tracker.accept(0))
        assertEquals(0, tracker.remaining)
    }
    @Test fun networkResponseBeforeGpsStillWaitsForGps() {
        val tracker = ProviderResponseTracker(2)
        assertTrue(tracker.accept(1))
        assertEquals(1, tracker.remaining)
        assertFalse(tracker.accept(1))
        assertEquals(1, tracker.remaining)
        assertTrue(tracker.accept(0))
        assertEquals(0, tracker.remaining)
    }

    @Test fun repeatedResponsesCannotConsumeOtherProvidersSlots() {
        val tracker = ProviderResponseTracker(3)
        repeat(5) { attempt ->
            assertEquals(attempt == 0, tracker.accept(0))
        }
        assertEquals(2, tracker.remaining)
        assertTrue(tracker.accept(2))
        assertEquals(1, tracker.remaining)
        assertFalse(tracker.accept(2))
        assertEquals(1, tracker.remaining)
        assertTrue(tracker.accept(1))
        assertEquals(0, tracker.remaining)
    }

}

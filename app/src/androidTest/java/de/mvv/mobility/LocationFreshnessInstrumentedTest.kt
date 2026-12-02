package de.mvv.mobility

import android.location.Location
import android.os.SystemClock
import androidx.test.ext.junit.runners.AndroidJUnit4
import de.mvv.mobility.data.CurrentLocationRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

/** Real Android Location timestamps; JVM unit tests cannot set elapsedRealtimeNanos. */
@RunWith(AndroidJUnit4::class)
class LocationFreshnessInstrumentedTest {
    private fun fix(elapsedNanos: Long, wallMillis: Long) = Location("test").apply {
        latitude = 48.1
        longitude = 11.5
        time = wallMillis
        elapsedRealtimeNanos = elapsedNanos
    }

    @Test fun ageUsesMonotonicClockWhenAvailable() {
        val nowNanos = SystemClock.elapsedRealtimeNanos()
        val fix = fix(nowNanos - 5_000_000_000L, System.currentTimeMillis() - 86_400_000L)
        val age = requireNotNull(CurrentLocationRepository.ageMillis(
            fix, nowNanos, System.currentTimeMillis()))
        assertTrue(age in 4_900L..5_200L)
        assertFalse(CurrentLocationRepository.isFreshFix(fix, 1_000L))
    }

    @Test fun mixedClockBasesAreNotCompared() {
        val monotonic = fix(SystemClock.elapsedRealtimeNanos(), 1_000L)
        val wallOnly = Location("test").apply { time = 99_000L }
        assertFalse(CurrentLocationRepository.isNewer(wallOnly, monotonic))
        assertFalse(CurrentLocationRepository.isNewer(monotonic, wallOnly))
    }

    @Test fun monotonicNewerWinsOverWallClock() {
        val nowNanos = SystemClock.elapsedRealtimeNanos()
        val older = fix(nowNanos - 10_000_000_000L, System.currentTimeMillis())
        val newer = fix(nowNanos, 1L)
        assertTrue(CurrentLocationRepository.isNewer(newer, older))
        assertFalse(CurrentLocationRepository.isNewer(older, newer))
        assertEquals(10_000L, CurrentLocationRepository.ageMillis(
            older, nowNanos, System.currentTimeMillis()))
    }
    @Test fun delayedAndDuplicateFixesCannotReplaceAcceptedFix() {
        val now = SystemClock.elapsedRealtimeNanos()
        val accepted = fix(now - 3_000_000_000L, System.currentTimeMillis())
        val delayed = fix(now - 4_000_000_000L, System.currentTimeMillis() + 60_000L)
        val duplicate = fix(accepted.elapsedRealtimeNanos, System.currentTimeMillis() + 120_000L)
        val later = fix(now - 1_000_000_000L, System.currentTimeMillis() - 120_000L)

        // Mirrors the production callback's ordering condition; accuracy and
        // freshness are separate acceptance gates in MainActivity.
        assertFalse(CurrentLocationRepository.isNewer(delayed, accepted))
        assertFalse(CurrentLocationRepository.isNewer(duplicate, accepted))
        assertTrue(CurrentLocationRepository.isNewer(later, accepted))
    }

    @Test fun wallClockFallbackRequiresStrictIncreaseAndRejectsMixedClocks() {
        val first = Location("test").apply { time = 10_000L }
        val duplicate = Location("test").apply { time = 10_000L }
        val later = Location("test").apply { time = 10_001L }
        val monotonic = fix(SystemClock.elapsedRealtimeNanos(), 1L)

        assertFalse(CurrentLocationRepository.isNewer(duplicate, first))
        assertTrue(CurrentLocationRepository.isNewer(later, first))
        assertFalse(CurrentLocationRepository.isNewer(monotonic, first))
        assertFalse(CurrentLocationRepository.isNewer(first, monotonic))
    }


    @Test fun cachedProviderSelectionPrefersAccuracyWithinFiveSeconds() {
        val network = de.mvv.mobility.data.LocationFixSelection.Candidate(1_000L, 80f, "network")
        val gps = de.mvv.mobility.data.LocationFixSelection.Candidate(4_000L, 8f, "gps")
        assertEquals(gps, de.mvv.mobility.data.LocationFixSelection.selectBest(listOf(network, gps)))
        assertEquals(gps, de.mvv.mobility.data.LocationFixSelection.selectBest(listOf(gps, network)))
    }

    @Test fun cachedProviderSelectionExcludesAccurateButTooOldFix() {
        val network = de.mvv.mobility.data.LocationFixSelection.Candidate(500L, 90f, "network")
        val staleGps = de.mvv.mobility.data.LocationFixSelection.Candidate(5_501L, 2f, "gps")
        assertEquals(network, de.mvv.mobility.data.LocationFixSelection.selectBest(listOf(network, staleGps)))
    }

    @Test fun cachedProviderSelectionDoesNotChainQualityWindows() {
        val fresh = de.mvv.mobility.data.LocationFixSelection.Candidate(0L, 100f, "network")
        val middle = de.mvv.mobility.data.LocationFixSelection.Candidate(4_000L, 50f, "fused")
        val tooOld = de.mvv.mobility.data.LocationFixSelection.Candidate(8_000L, 1f, "gps")
        assertEquals(middle, de.mvv.mobility.data.LocationFixSelection.selectBest(listOf(tooOld, middle, fresh)))
    }

    @Test fun requestCacheFreshnessUsesThirtySecondBoundary() {
        val now = SystemClock.elapsedRealtimeNanos()
        val wall = System.currentTimeMillis()
        val inside = fix(now - 29_000_000_000L, wall)
        val outside = fix(now - 31_000_000_000L, wall)
        val future = fix(now + 2_000_000_000L, wall)

        // request() uses 30 seconds; foreground observation allows 120 seconds.
        assertTrue(CurrentLocationRepository.isFreshFix(inside, 30_000L))
        assertFalse(CurrentLocationRepository.isFreshFix(outside, 30_000L))
        assertFalse(CurrentLocationRepository.isFreshFix(future, 30_000L))
        assertTrue(CurrentLocationRepository.isFreshFix(outside))
    }

    @Test fun foregroundFreshnessRejectsStaleAndFutureProviderFixes() {
        val now = SystemClock.elapsedRealtimeNanos()
        val wall = System.currentTimeMillis()
        val stale = fix(now - 150_000_000_000L, wall)
        val recent = fix(now - 2_000_000_000L, wall)
        val future = fix(now + 60_000_000_000L, wall)
        assertFalse(CurrentLocationRepository.isFreshFix(stale))
        assertTrue(CurrentLocationRepository.isFreshFix(recent))
        assertFalse(CurrentLocationRepository.isFreshFix(future))
    }
}

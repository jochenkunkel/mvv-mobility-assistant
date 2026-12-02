package de.mvv.mobility.data

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LocationFixSelectionTest {
    private fun fix(age: Long, accuracy: Float?, provider: String = "gps") =
        LocationFixSelection.Candidate(age, accuracy, provider)

    @Test fun betterAccuracyWinsWithinFiveSecondWindow() {
        assertTrue(LocationFixSelection.prefers(fix(4_000, 8f), fix(1_000, 60f)))
        assertFalse(LocationFixSelection.prefers(fix(1_000, 60f), fix(4_000, 8f)))
    }

    @Test fun freshnessWinsOutsideWindow() {
        assertTrue(LocationFixSelection.prefers(fix(1_000, 100f), fix(7_000, 2f)))
        assertFalse(LocationFixSelection.prefers(fix(7_000, 2f), fix(1_000, 100f)))
    }

    @Test fun missingOrInvalidAccuracyIsNotInvented() {
        assertTrue(LocationFixSelection.prefers(fix(2_000, 20f), fix(2_000, null)))
        assertFalse(LocationFixSelection.prefers(fix(2_000, Float.NaN), fix(2_000, 20f)))
        assertTrue(LocationFixSelection.prefers(fix(2_000, 20f), fix(2_000, -1f)))
    }

    @Test fun equalQualityHasStableProviderTieBreak() {
        assertTrue(LocationFixSelection.prefers(fix(2_000, 10f, "gps"), fix(2_000, 10f, "network")))
        assertFalse(LocationFixSelection.prefers(fix(2_000, 10f, "network"), fix(2_000, 10f, "gps")))
    }
    @Test fun exactlyFiveSecondsStillComparesReportedAccuracy() {
        assertTrue(LocationFixSelection.prefers(fix(6_000, 3f), fix(1_000, 40f)))
        assertFalse(LocationFixSelection.prefers(fix(1_000, 40f), fix(6_000, 3f)))
    }

    @Test fun oneMillisecondBeyondWindowPrefersFreshness() {
        assertTrue(LocationFixSelection.prefers(fix(1_000, 40f), fix(6_001, 3f)))
        assertFalse(LocationFixSelection.prefers(fix(6_001, 3f), fix(1_000, 40f)))
    }

    @Test fun infiniteAccuracyIsTreatedAsUnknown() {
        assertTrue(LocationFixSelection.prefers(fix(2_000, 12f), fix(2_000, Float.POSITIVE_INFINITY)))
        assertFalse(LocationFixSelection.prefers(fix(2_000, Float.NEGATIVE_INFINITY), fix(2_000, 12f)))
    }

    @Test fun identicalCandidatesDoNotReplaceEachOther() {
        val candidate = fix(2_000, 12f)
        assertFalse(LocationFixSelection.prefers(candidate, candidate))
    }

    @Test fun extremeAgesNeverOverflowFreshnessOrdering() {
        // The older candidate must never win merely because Long subtraction wraps.
        assertFalse(LocationFixSelection.prefers(fix(Long.MAX_VALUE, 1f), fix(0, 100f)))
        assertTrue(LocationFixSelection.prefers(fix(0, 100f), fix(Long.MAX_VALUE, 1f)))
        assertFalse(LocationFixSelection.prefers(fix(Long.MAX_VALUE, null), fix(1, null)))
        assertTrue(LocationFixSelection.prefers(fix(1, null), fix(Long.MAX_VALUE, null)))
    }

    @Test fun nearMaximumAgeStillUsesFiveSecondQualityWindow() {
        assertTrue(LocationFixSelection.prefers(
            fix(Long.MAX_VALUE, 1f), fix(Long.MAX_VALUE - 5_000L, 50f)))
        assertFalse(LocationFixSelection.prefers(
            fix(Long.MAX_VALUE, 1f), fix(Long.MAX_VALUE - 5_001L, 50f)))
    }
    @Test fun zeroAccuracyIsAcceptedAsReportedRatherThanDiscarded() {
        // The helper must preserve Android's reported value, not invent a minimum.
        assertTrue(LocationFixSelection.prefers(fix(1_000, 0f), fix(1_000, 1f)))
        assertFalse(LocationFixSelection.prefers(fix(1_000, -0.1f), fix(1_000, 1f)))
    }

    @Test fun negativeAgeIsRejectedBeforeQualityComparison() {
        // A negative age indicates a broken time-base conversion.
        try {
            LocationFixSelection.prefers(fix(-1, 1f), fix(0, 10f))
            org.junit.Assert.fail("Negative candidate age must be rejected")
        } catch (_: IllegalArgumentException) {
            // Expected: do not compare incompatible/invalid time bases.
        }
        try {
            LocationFixSelection.prefers(fix(0, 1f), fix(-1, 10f))
            org.junit.Assert.fail("Negative current age must be rejected")
        } catch (_: IllegalArgumentException) {
            // Expected.
        }
    }

    @Test fun batchSelectionIsIndependentOfArrivalOrderForCyclicTriple() {
        val a = fix(0, 100f, "a")
        val b = fix(4_000, 50f, "b")
        val c = fix(8_000, 1f, "c")
        val permutations = listOf(
            listOf(a, b, c), listOf(a, c, b), listOf(b, a, c),
            listOf(b, c, a), listOf(c, a, b), listOf(c, b, a)
        )
        // C is excluded by the globally anchored freshness window.
        permutations.forEach { assertTrue(LocationFixSelection.selectBest(it) == b) }
    }

    @Test fun batchSelectionUsesReportedAccuracyAndStableTies() {
        val unknown = fix(0, Float.NaN, "network")
        val negative = fix(0, -1f, "other")
        val gps = fix(3_000, 12f, "gps")
        val network = fix(3_000, 12f, "network")
        val candidates = listOf(unknown, negative, gps, network)
        assertTrue(LocationFixSelection.selectBest(candidates) == gps)
        assertTrue(LocationFixSelection.selectBest(candidates.reversed()) == gps)
        assertTrue(LocationFixSelection.selectBest(emptyList()) == null)
    }

    @Test fun batchSelectionRejectsNegativeAgeAndHandlesLongMaximum() {
        val freshest = fix(0, 100f)
        val ancient = fix(Long.MAX_VALUE, 1f)
        assertTrue(LocationFixSelection.selectBest(listOf(ancient, freshest)) == freshest)
        try {
            LocationFixSelection.selectBest(listOf(freshest, fix(-1, 1f)))
            org.junit.Assert.fail("Negative age must be rejected")
        } catch (_: IllegalArgumentException) {
            // Expected.
        }
    }

    @Test fun batchSelectionFallsBackToFreshnessWhenEveryAccuracyIsInvalid() {
        val older = fix(4_000, Float.NaN, "gps")
        val fresher = fix(1_000, null, "network")
        val negative = fix(2_000, -3f, "other")
        val candidates = listOf(older, fresher, negative)
        // No valid accuracy: the freshest fix must win, regardless of arrival order.
        assertTrue(LocationFixSelection.selectBest(candidates) == fresher)
        assertTrue(LocationFixSelection.selectBest(candidates.reversed()) == fresher)
    }

    @Test fun batchSelectionUsesProviderTieBreakIndependentOfInputOrder() {
        val gps = fix(1_000, 10f, "gps")
        val network = fix(1_000, 10f, "network")
        assertTrue(LocationFixSelection.selectBest(listOf(network, gps)) == gps)
        assertTrue(LocationFixSelection.selectBest(listOf(gps, network)) == gps)
    }

}

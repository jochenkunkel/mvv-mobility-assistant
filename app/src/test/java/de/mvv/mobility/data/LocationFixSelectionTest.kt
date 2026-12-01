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
}

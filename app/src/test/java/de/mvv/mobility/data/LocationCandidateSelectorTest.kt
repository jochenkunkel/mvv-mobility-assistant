package de.mvv.mobility.data

import org.junit.Assert.assertEquals
import org.junit.Test

class LocationCandidateSelectorTest {
    private fun fix(age: Long, accuracy: Float?, provider: String) =
        LocationCandidateSelector.Candidate(age, accuracy, provider)

    @Test fun moreAccurateWinsWithinAgeTolerance() {
        val gps = fix(1500, 5f, "gps")
        val network = fix(100, 40f, "network")
        assertEquals(gps, LocationCandidateSelector.choose(gps, network))
    }

    @Test fun substantiallyFresherFixWins() {
        val oldGps = fix(5000, 3f, "gps")
        val newNetwork = fix(100, 80f, "network")
        assertEquals(newNetwork, LocationCandidateSelector.choose(oldGps, newNetwork))
    }

    @Test fun missingOrInvalidAccuracyIsNotInvented() {
        val unknown = fix(100, null, "network")
        val invalid = fix(100, Float.NaN, "network")
        val measured = fix(500, 60f, "gps")
        assertEquals(measured, LocationCandidateSelector.choose(unknown, measured))
        assertEquals(measured, LocationCandidateSelector.choose(invalid, measured))
    }

    @Test fun equalCandidatesUseStableProviderTieBreak() {
        val gps = fix(100, 10f, "gps")
        val network = fix(100, 10f, "network")
        assertEquals(gps, LocationCandidateSelector.choose(gps, network))
        assertEquals(gps, LocationCandidateSelector.choose(network, gps))
    }

    @Test fun ageComparisonDoesNotOverflowAtLongMaximum() {
        val ancient = fix(Long.MAX_VALUE, 1f, "gps")
        val fresh = fix(0, 100f, "network")
        assertEquals(fresh, LocationCandidateSelector.choose(ancient, fresh))
        assertEquals(fresh, LocationCandidateSelector.choose(fresh, ancient))
    }

    @Test fun exactToleranceBoundaryStillPrefersMeasuredAccuracy() {
        val olderAccurate = fix(2_000, 1f, "gps")
        val fresherImprecise = fix(0, 100f, "network")
        assertEquals(olderAccurate, LocationCandidateSelector.choose(olderAccurate, fresherImprecise))
        assertEquals(olderAccurate, LocationCandidateSelector.choose(fresherImprecise, olderAccurate))
    }


    @Test fun nonFiniteAndNegativeAccuracyNeverBeatValidMeasurement() {
        val valid = fix(500, 35f, "network")
        for (invalidAccuracy in listOf(Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, -1f)) {
            val invalid = fix(100, invalidAccuracy, "gps")
            assertEquals(valid, LocationCandidateSelector.choose(invalid, valid))
            assertEquals(valid, LocationCandidateSelector.choose(valid, invalid))
        }
    }

    @Test fun freshnessOutsideToleranceBeatsAccuracyEvenAtBoundaryPlusOne() {
        val olderAccurate = fix(2_001, 1f, "gps")
        val freshUnknown = fix(0, null, "network")
        assertEquals(freshUnknown, LocationCandidateSelector.choose(olderAccurate, freshUnknown))
        assertEquals(freshUnknown, LocationCandidateSelector.choose(freshUnknown, olderAccurate))
    }

    @Test(expected = IllegalArgumentException::class)
    fun negativeAgeRejected() {
        LocationCandidateSelector.choose(fix(-1, 5f, "gps"), fix(0, 5f, "network"))
    }
    @Test fun multiCandidateSelectionIsIndependentOfArrivalOrder() {
        val a = fix(0, 100f, "a")
        val b = fix(1_500, 10f, "b")
        val c = fix(3_000, 1f, "c")
        val permutations = listOf(
            listOf(a, b, c), listOf(a, c, b), listOf(b, a, c),
            listOf(b, c, a), listOf(c, a, b), listOf(c, b, a)
        )
        for (order in permutations) {
            assertEquals(b, LocationCandidateSelector.chooseAll(order))
        }
    }

    @Test fun multiCandidateAgeWindowHonorsBoundaryAndLongMaximum() {
        val fresh = fix(0, 90f, "fresh")
        val boundary = fix(2_000, 5f, "boundary")
        val outside = fix(2_001, 1f, "outside")
        val ancient = fix(Long.MAX_VALUE, 0f, "ancient")
        assertEquals(boundary, LocationCandidateSelector.chooseAll(listOf(outside, ancient, boundary, fresh)))
        assertEquals(fresh, LocationCandidateSelector.chooseAll(listOf(ancient, outside, fresh)))
    }

    @Test fun multiCandidateHandlesEmptyAndInvalidAccuracyDeterministically() {
        assertEquals(null, LocationCandidateSelector.chooseAll(emptyList()))
        val unknown = fix(0, null, "unknown")
        val invalid = fix(0, Float.NaN, "invalid")
        val valid = fix(1_000, 30f, "valid")
        assertEquals(valid, LocationCandidateSelector.chooseAll(listOf(unknown, invalid, valid)))
        assertEquals(valid, LocationCandidateSelector.chooseAll(listOf(valid, invalid, unknown)))
    }

    @Test(expected = IllegalArgumentException::class)
    fun multiCandidateRejectsNegativeAge() {
        LocationCandidateSelector.chooseAll(listOf(fix(0, 5f, "gps"), fix(-1, 1f, "bad")))
    }

    @Test fun multiCandidateAllInvalidAccuracyFallsBackToFreshestThenProvider() {
        val older = fix(1_000, Float.NaN, "a")
        val freshNetwork = fix(0, null, "network")
        val freshGps = fix(0, Float.NEGATIVE_INFINITY, "gps")
        assertEquals(freshGps, LocationCandidateSelector.chooseAll(listOf(older, freshNetwork, freshGps)))
        assertEquals(freshGps, LocationCandidateSelector.chooseAll(listOf(freshGps, older, freshNetwork)))
    }

    @Test fun multiCandidateZeroAccuracyIsValidAndInputIsNotMutated() {
        val best = fix(1_500, 0f, "gps")
        val freshest = fix(0, 40f, "network")
        val candidates = mutableListOf(freshest, best)
        assertEquals(best, LocationCandidateSelector.chooseAll(candidates))
        assertEquals(listOf(freshest, best), candidates)
    }

    @Test fun invalidAccuracyTiesWithSameProviderAreOrderIndependent() {
        val missing = fix(100, null, "network")
        val nan = fix(100, Float.NaN, "network")
        val negative = fix(100, -1f, "network")
        val forward = LocationCandidateSelector.chooseAll(listOf(missing, nan, negative))
        val backward = LocationCandidateSelector.chooseAll(listOf(negative, nan, missing))
        assertEquals(forward, backward)
        assertEquals(forward, LocationCandidateSelector.chooseAll(listOf(nan, missing, negative)))
    }


    @Test fun multiCandidateSignedZeroTieIsIndependentOfArrivalOrder() {
        // Both zero accuracies are valid. Raw bits provide a deterministic final tie-break.
        val positiveZero = fix(100, 0.0f, "gps")
        val negativeZero = fix(100, -0.0f, "gps")
        val forward = LocationCandidateSelector.chooseAll(listOf(positiveZero, negativeZero))
        val backward = LocationCandidateSelector.chooseAll(listOf(negativeZero, positiveZero))
        assertEquals(forward?.accuracyMeters?.toRawBits(), backward?.accuracyMeters?.toRawBits())
    }

    @Test fun multiCandidateDifferentNanPayloadsRemainOrderIndependent() {
        val nanA = fix(100, Float.fromBits(0x7fc00001), "network")
        val nanB = fix(100, Float.fromBits(0x7fc00002), "network")
        val forward = LocationCandidateSelector.chooseAll(listOf(nanA, nanB))
        val backward = LocationCandidateSelector.chooseAll(listOf(nanB, nanA))
        assertEquals(forward?.accuracyMeters?.toRawBits(), backward?.accuracyMeters?.toRawBits())
    }

}

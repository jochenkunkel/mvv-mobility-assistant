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

    @Test(expected = IllegalArgumentException::class)
    fun negativeAgeRejected() {
        LocationCandidateSelector.choose(fix(-1, 5f, "gps"), fix(0, 5f, "network"))
    }
}

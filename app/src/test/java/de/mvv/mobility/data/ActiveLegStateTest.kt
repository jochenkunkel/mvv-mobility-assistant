package de.mvv.mobility.data

import org.junit.Assert.*
import org.junit.Test

class ActiveLegStateTest {
    @Test fun unknownAndWalkingLegNeverEnableGuard() {
        val initial = ActiveLegState().selectJourney("journey-a")
        assertFalse(initial.guardEnabled(true, initial.generation))
        val walking = initial.activateLeg(1, 3)
        assertFalse(walking.guardEnabled(false, walking.generation))
        assertEquals(walking, walking.confirmBoarding(1, false))
    }

    @Test fun boardingDoesNotLeakAcrossTransfers() {
        val a = ActiveLegState().selectJourney("journey-a").activateLeg(0, 3)
            .confirmBoarding(0, true)
        assertTrue(a.guardEnabled(true, a.generation))
        val walk = a.activateLeg(1, 3)
        assertFalse(walk.guardEnabled(false, walk.generation))
        val b = walk.activateLeg(2, 3)
        assertFalse(b.guardEnabled(true, b.generation))
        assertFalse(b.guardEnabled(true, a.generation))
        val confirmedB = b.confirmBoarding(2, true)
        assertTrue(confirmedB.guardEnabled(true, confirmedB.generation))
    }

    @Test fun invalidIndexAndDifferentJourneyInvalidateConfirmation() {
        val a = ActiveLegState().selectJourney("a").activateLeg(0, 2)
            .confirmBoarding(0, true)
        val invalid = a.activateLeg(9, 2)
        assertNull(invalid.activeLegIndex)
        assertFalse(invalid.guardEnabled(true, invalid.generation))
        val changed = a.selectJourney("b").activateLeg(0, 2)
        assertFalse(changed.guardEnabled(true, changed.generation))
        assertFalse(changed.guardEnabled(true, a.generation))
    }

    @Test fun staleCallbackAndResetAreRejected() {
        val a = ActiveLegState().selectJourney("a").activateLeg(0, 2)
            .confirmBoarding(0, true)
        val next = a.activateLeg(1, 2).confirmBoarding(1, true)
        assertFalse(next.guardEnabled(true, a.generation))
        assertTrue(next.guardEnabled(true, next.generation))
        val reset = next.reset()
        assertFalse(reset.guardEnabled(true, next.generation))
        assertNull(reset.journeyKey)
    }
    @Test fun repeatedSelectionDoesNotInvalidateCurrentLegOrCallback() {
        val active = ActiveLegState().selectJourney("journey-a").activateLeg(0, 3)
            .confirmBoarding(0, true)
        val repeated = active.selectJourney("journey-a").activateLeg(0, 3)
        assertEquals(active, repeated)
        assertTrue(repeated.guardEnabled(true, active.generation))
        assertEquals(active, active.confirmBoarding(1, true))
    }

    @Test fun unknownLegAndJourneyCannotReuseEarlierBoarding() {
        val confirmed = ActiveLegState().selectJourney("journey-a").activateLeg(0, 2)
            .confirmBoarding(0, true)
        val unknown = confirmed.activateLeg(null, 2)
        assertNull(unknown.confirmedLegIndex)
        assertFalse(unknown.guardEnabled(true, unknown.generation))
        val noJourney = confirmed.selectJourney(null).activateLeg(0, 2)
        assertNull(noJourney.activeLegIndex)
        assertFalse(noJourney.guardEnabled(true, confirmed.generation))
    }

    @Test fun outOfRangeAndNegativeLegCountsCannotEnableGuard() {
        val journey = ActiveLegState().selectJourney("journey-a")
        for (index in listOf(-1, 0, 1, Int.MAX_VALUE)) {
            for (count in listOf(-1, 0)) {
                val state = journey.activateLeg(index, count).confirmBoarding(index, true)
                assertNull(state.activeLegIndex)
                assertFalse(state.guardEnabled(true, state.generation))
            }
        }
        val lastValid = journey.activateLeg(2, 3).confirmBoarding(2, true)
        assertTrue(lastValid.guardEnabled(true, lastValid.generation))
        val pastEnd = lastValid.activateLeg(3, 3)
        assertNull(pastEnd.confirmedLegIndex)
        assertFalse(pastEnd.guardEnabled(true, pastEnd.generation))
    }

    @Test fun rejectedBoardingAndWrongTransitTypeDoNotAdvanceGeneration() {
        val walking = ActiveLegState().selectJourney("journey-a").activateLeg(0, 2)
        assertEquals(walking, walking.confirmBoarding(0, false))
        assertEquals(walking, walking.confirmBoarding(1, true))
        assertFalse(walking.guardEnabled(true, walking.generation))
        val transit = walking.confirmBoarding(0, true)
        assertFalse(transit.guardEnabled(false, transit.generation))
        assertFalse(transit.guardEnabled(true, transit.generation - 1))
        assertEquals(walking.generation, transit.generation)
    }

    @Test fun previousJourneyCallbackCannotReenableGuardAfterResetAndSameLegReselection() {
        val first = ActiveLegState().selectJourney("journey-a").activateLeg(0, 2)
            .confirmBoarding(0, true)
        val reset = first.reset()
        val restarted = reset.selectJourney("journey-a").activateLeg(0, 2)
        assertFalse(restarted.guardEnabled(true, first.generation))
        assertFalse(restarted.guardEnabled(true, restarted.generation))
        val boardedAgain = restarted.confirmBoarding(0, true)
        assertFalse(boardedAgain.guardEnabled(true, first.generation))
        assertTrue(boardedAgain.guardEnabled(true, boardedAgain.generation))
    }

    @Test fun revisitingEarlierBusAfterTransferRequiresFreshBoarding() {
        val firstBus = ActiveLegState().selectJourney("a").activateLeg(0, 3)
            .confirmBoarding(0, true)
        val walking = firstBus.activateLeg(1, 3)
        val secondBus = walking.activateLeg(2, 3).confirmBoarding(2, true)
        val backToFirstBus = secondBus.activateLeg(0, 3)
        assertNull(backToFirstBus.confirmedLegIndex)
        assertFalse(backToFirstBus.guardEnabled(true, backToFirstBus.generation))
        assertFalse(backToFirstBus.guardEnabled(true, firstBus.generation))
        assertFalse(backToFirstBus.guardEnabled(true, secondBus.generation))
        val reboarded = backToFirstBus.confirmBoarding(0, true)
        assertTrue(reboarded.guardEnabled(true, reboarded.generation))
        assertFalse(reboarded.guardEnabled(true, firstBus.generation))
    }

    @Test fun invalidatingActiveLegRevokesConfirmationEvenWhenSameIndexIsRestored() {
        val confirmed = ActiveLegState().selectJourney("a").activateLeg(1, 2)
            .confirmBoarding(1, true)
        val invalidated = confirmed.activateLeg(1, 1)
        assertNull(invalidated.activeLegIndex)
        assertNull(invalidated.confirmedLegIndex)
        val restored = invalidated.activateLeg(1, 2)
        assertFalse(restored.guardEnabled(true, restored.generation))
        assertFalse(restored.guardEnabled(true, confirmed.generation))
        assertTrue(restored.confirmBoarding(1, true).guardEnabled(true, restored.generation))
    }

    @Test fun cancellingBoardingRejectsStaleCallbacksAndRequiresFreshConfirmation() {
        val boarded = ActiveLegState().selectJourney("a").activateLeg(1, 3)
            .confirmBoarding(1, true)
        val cancelled = boarded.clearBoardingConfirmation()
        assertNull(cancelled.confirmedLegIndex)
        assertFalse(cancelled.guardEnabled(true, boarded.generation))
        assertFalse(cancelled.guardEnabled(true, cancelled.generation))
        assertEquals(cancelled, cancelled.clearBoardingConfirmation())
        val reboarded = cancelled.confirmBoarding(1, true)
        assertTrue(reboarded.guardEnabled(true, reboarded.generation))
        assertFalse(reboarded.guardEnabled(true, boarded.generation))
    }

    @Test fun cancellingUnconfirmedLegDoesNotInvalidateCurrentGpsGeneration() {
        val selected = ActiveLegState().selectJourney("a").activateLeg(1, 3)
        val cancelled = selected.clearBoardingConfirmation()
        assertEquals(selected, cancelled)
        assertEquals(selected.generation, cancelled.generation)
        assertFalse(cancelled.guardEnabled(true, cancelled.generation))
        val boarded = cancelled.confirmBoarding(1, true)
        assertTrue(boarded.guardEnabled(true, selected.generation))
    }

    @Test fun switchingJourneyWithSameLegIndexRejectsOldCallback() {
        val first = ActiveLegState().selectJourney("a").activateLeg(1, 3)
            .confirmBoarding(1, true)
        val second = first.selectJourney("b").activateLeg(1, 3)
            .confirmBoarding(1, true)
        assertFalse(second.guardEnabled(true, first.generation))
        assertTrue(second.guardEnabled(true, second.generation))
        assertEquals(1, second.confirmedLegIndex)
    }

    @Test fun blankJourneyKeysCannotActivateTransitGuard() {
        for (key in listOf("", "   ", "\t")) {
            val state = ActiveLegState().selectJourney(key).activateLeg(0, 1)
                .confirmBoarding(0, true)
            assertNull(state.journeyKey)
            assertNull(state.activeLegIndex)
            assertFalse(state.guardEnabled(true, state.generation))
        }
    }
    @Test fun temporarilyUnknownJourneyCannotRestorePreviousBoardingOrCallback() {
        val boarded = ActiveLegState().selectJourney("bus-a").activateLeg(0, 2)
            .confirmBoarding(0, true)
        val unknown = boarded.selectJourney(null)
        assertNull(unknown.journeyKey)
        assertNull(unknown.confirmedLegIndex)
        assertFalse(unknown.guardEnabled(true, boarded.generation))
        val restored = unknown.selectJourney("bus-a").activateLeg(0, 2)
        assertNull(restored.confirmedLegIndex)
        assertFalse(restored.guardEnabled(true, boarded.generation))
        assertFalse(restored.guardEnabled(true, restored.generation))
        val confirmedAgain = restored.confirmBoarding(0, true)
        assertTrue(confirmedAgain.guardEnabled(true, confirmedAgain.generation))
        assertFalse(confirmedAgain.guardEnabled(true, boarded.generation))
    }

    @Test fun equalDisplayKeysRequireExplicitResetForDistinctJourneySelections() {
        val first = ActiveLegState().selectJourney("same-display-key").activateLeg(0, 2)
            .confirmBoarding(0, true)
        // ViewModel must reset when the selected JourneyOption instance changes,
        // even when both options serialize to the same display key and leg index.
        val second = first.reset().selectJourney("same-display-key").activateLeg(0, 2)
        assertNull(second.confirmedLegIndex)
        assertFalse(second.guardEnabled(true, first.generation))
        assertFalse(second.guardEnabled(true, second.generation))
        val reboarded = second.confirmBoarding(0, true)
        assertTrue(reboarded.guardEnabled(true, reboarded.generation))
        assertFalse(reboarded.guardEnabled(true, first.generation))
    }


}

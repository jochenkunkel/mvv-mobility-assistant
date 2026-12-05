package de.mvv.mobility.data

import org.junit.Assert.assertEquals
import org.junit.Test

class InVehicleCountdownTest {
    @Test fun noBoardingNeverShowsExitCountdown() {
        assertEquals(InVehicleCountdown.State(false, null, InVehicleCountdown.Source.UNKNOWN),
            InVehicleCountdown.project(false, 0L, 600_000L, InVehicleCountdown.Source.LIVE))
    }

    @Test fun unknownEtaNeverInventsRemainingTime() {
        assertEquals(InVehicleCountdown.State(true, null, InVehicleCountdown.Source.UNKNOWN),
            InVehicleCountdown.project(true, 0L, null, InVehicleCountdown.Source.TIMETABLE))
    }

    @Test fun unverifiedEtaNeverClaimsLiveOrSchedule() {
        assertEquals(InVehicleCountdown.State(true, null, InVehicleCountdown.Source.UNKNOWN),
            InVehicleCountdown.project(true, 0L, 600_000L))
    }

    @Test fun countdownRoundsUpAndUpdatesWithClock() {
        val eta = 601_000L
        assertEquals(11L, InVehicleCountdown.project(true, 0L, eta,
            InVehicleCountdown.Source.TIMETABLE).remainingMinutes)
        assertEquals(1L, InVehicleCountdown.project(true, 600_000L, eta,
            InVehicleCountdown.Source.TIMETABLE).remainingMinutes)
    }

    @Test fun expiredEtaClampsAtZeroAndPreservesSource() {
        assertEquals(InVehicleCountdown.State(true, 0L, InVehicleCountdown.Source.LIVE),
            InVehicleCountdown.project(true, 900_000L, 600_000L, InVehicleCountdown.Source.LIVE))
    }

    @Test fun cancellationImmediatelyClearsCountdown() {
        val active = InVehicleCountdown.project(true, 0L, 600_000L, InVehicleCountdown.Source.TIMETABLE)
        assertEquals(10L, active.remainingMinutes)
        assertEquals(null, InVehicleCountdown.project(false, 0L, 600_000L,
            InVehicleCountdown.Source.TIMETABLE).remainingMinutes)
    }
    @Test fun exactMinuteBoundaryDoesNotAddExtraMinute() {
        assertEquals(10L, InVehicleCountdown.project(true, 0L, 600_000L,
            InVehicleCountdown.Source.TIMETABLE).remainingMinutes)
        assertEquals(9L, InVehicleCountdown.project(true, 60_000L, 600_000L,
            InVehicleCountdown.Source.TIMETABLE).remainingMinutes)
    }

    @Test fun lastMillisecondBeforeExitStillShowsOneMinute() {
        assertEquals(1L, InVehicleCountdown.project(true, 599_999L, 600_000L,
            InVehicleCountdown.Source.LIVE).remainingMinutes)
        assertEquals(0L, InVehicleCountdown.project(true, 600_000L, 600_000L,
            InVehicleCountdown.Source.LIVE).remainingMinutes)
    }

    @Test fun sourceChangesOnlyWhenExplicitlySupplied() {
        val timetable = InVehicleCountdown.project(true, 0L, 600_000L,
            InVehicleCountdown.Source.TIMETABLE)
        val live = InVehicleCountdown.project(true, 0L, 600_000L,
            InVehicleCountdown.Source.LIVE)
        assertEquals(InVehicleCountdown.Source.TIMETABLE, timetable.source)
        assertEquals(InVehicleCountdown.Source.LIVE, live.source)
        assertEquals(timetable.remainingMinutes, live.remainingMinutes)
    }

    @Test fun onlyConfirmedTransitLegDeterminesExit() {
        val busA = JourneyStep("134", "BUS", "A", "B", "10:00", "10:10",
            false, 10, arrivalInstantMillis = 600_000L)
        val walk = JourneyStep("", "WALK", "B", "C", "10:10", "10:15",
            true, 5, arrivalInstantMillis = 900_000L)
        val busB = JourneyStep("135", "BUS", "C", "D", "10:15", "10:30",
            false, 15, arrivalInstantMillis = 1_800_000L)
        val steps = listOf(busA, walk, busB)
        assertEquals(10L, InVehicleCountdown.forConfirmedLeg(steps, 0, 0L).remainingMinutes)
        assertEquals(30L, InVehicleCountdown.forConfirmedLeg(steps, 2, 0L).remainingMinutes)
        assertEquals(InVehicleCountdown.State(false, null, InVehicleCountdown.Source.UNKNOWN),
            InVehicleCountdown.forConfirmedLeg(steps, 1, 0L))
        assertEquals(InVehicleCountdown.State(false, null, InVehicleCountdown.Source.UNKNOWN),
            InVehicleCountdown.forConfirmedLeg(steps, null, 0L))
        assertEquals(InVehicleCountdown.State(false, null, InVehicleCountdown.Source.UNKNOWN),
            InVehicleCountdown.forConfirmedLeg(steps, 99, 0L))
    }

    @Test fun missingConfirmedLegArrivalNeverFallsBackToJourneyArrival() {
        val bus = JourneyStep("134", "BUS", "A", "B", "10:00", "10:10", false, 10)
        assertEquals(InVehicleCountdown.State(true, null, InVehicleCountdown.Source.UNKNOWN),
            InVehicleCountdown.forConfirmedLeg(listOf(bus), 0, 0L))
    }

    @Test fun negativeLegIndexFailsClosed() {
        val bus = JourneyStep("134", "BUS", "A", "B", "10:00", "10:10",
            false, 10, arrivalInstantMillis = 600_000L)
        assertEquals(InVehicleCountdown.State(false, null, InVehicleCountdown.Source.UNKNOWN),
            InVehicleCountdown.forConfirmedLeg(listOf(bus), -1, 0L))
    }

    @Test fun confirmedLegUsesOnlyItsOwnTimetableArrival() {
        val busA = JourneyStep("134", "BUS", "A", "B", "10:00", "10:10",
            false, 10, arrivalInstantMillis = 600_000L)
        val busB = JourneyStep("135", "BUS", "C", "D", "10:15", "10:30",
            false, 15, arrivalInstantMillis = 1_800_000L)
        val state = InVehicleCountdown.forConfirmedLeg(listOf(busA, busB), 0, 60_000L)
        assertEquals(InVehicleCountdown.State(true, 9L, InVehicleCountdown.Source.TIMETABLE), state)
    }

}

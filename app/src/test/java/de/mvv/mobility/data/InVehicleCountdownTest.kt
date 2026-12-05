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
}

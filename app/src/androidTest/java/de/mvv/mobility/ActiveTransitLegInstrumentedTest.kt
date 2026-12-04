package de.mvv.mobility

import android.content.Intent
import androidx.lifecycle.ViewModelProvider
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import de.mvv.mobility.data.JourneyOption
import de.mvv.mobility.data.JourneyStep
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

/** #22: one active leg drives boarding, GPS status and dashboard; no legacy first-vehicle carry-over. */
@RunWith(AndroidJUnit4::class)
class ActiveTransitLegInstrumentedTest {
    private fun trip() = JourneyOption(
        departure = "11:00", arrival = "11:30", summary = "Bus A → Fuß → Bus B",
        changes = 2, walkingMinutes = 2, lines = listOf("134", "56"),
        products = listOf("Bus", "Bus"),
        steps = listOf(
            JourneyStep("134", "Bus", "A0", "A1", "11:05", "11:10", false, 5),
            JourneyStep("", "Fuß", "A1", "B0", "11:10", "11:12", true, 2),
            JourneyStep("56", "Bus", "B0", "B1", "11:12", "11:20", false, 8)
        ),
        departureInstantMillis = 1L, arrivalInstantMillis = 2L
    )

    @Test fun busWalkBusTransitionsKeepSingleActiveLegAndRejectStaleGeneration() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val intent = Intent(context, MainActivity::class.java)
            .putExtra("mein_weg_test_fixture", true)
        ActivityScenario.launch<MainActivity>(intent).use { scenario ->
            lateinit var session: NavigationSessionViewModel
            scenario.onActivity { activity ->
                session = ViewModelProvider(activity)[NavigationSessionViewModel::class.java]
                val trip = trip()
                session.journeys = listOf(trip)

                session.activateNavigationLeg(trip, 0)
                assertTrue(session.confirmActiveBoarding(trip, 0))
                val generationA = session.activeLegState.generation
                assertEquals(0, session.activeTransitLeg(trip))
                assertEquals(0, session.confirmedActiveTransitLeg(trip))
                assertTrue(session.activeLegState.guardEnabled(true, generationA))

                session.activateNavigationLeg(trip, 1)
                assertNull(session.confirmedActiveTransitLeg(trip))
                assertFalse(session.activeLegState.guardEnabled(true, generationA))
                assertFalse(session.confirmActiveBoarding(trip, 2))

                session.activateNavigationLeg(trip, 2)
                assertEquals(2, session.activeTransitLeg(trip))
                assertNull(session.confirmedActiveTransitLeg(trip))
                assertFalse(session.confirmActiveBoarding(trip, 0))
                assertFalse(session.activeLegState.guardEnabled(true, generationA))

                val generationB = session.activeLegState.generation
                assertTrue(session.confirmActiveBoarding(trip, 2))
                assertEquals(2, session.confirmedActiveTransitLeg(trip))
                assertTrue(session.activeLegState.guardEnabled(true, generationB))
                assertFalse(session.activeLegState.guardEnabled(true, generationA))
            }
            scenario.recreate()
            scenario.onActivity { activity ->
                val after = ViewModelProvider(activity)[NavigationSessionViewModel::class.java]
                assertTrue(after === session)
                val trip = trip()
                assertEquals(2, after.confirmedActiveTransitLeg(trip))
                assertFalse(after.activeLegState.guardEnabled(true, 0L))
            }
        }
    }
}

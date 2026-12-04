package de.mvv.mobility

import android.content.Intent
import androidx.lifecycle.ViewModelProvider
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import de.mvv.mobility.data.JourneyOption
import de.mvv.mobility.data.JourneyStep
import de.mvv.mobility.data.WalkingRoute
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

/** #25-B: the manual replacement is session state and can be undone after recreation. */
@RunWith(AndroidJUnit4::class)
class JourneyLegReplacementInstrumentedTest {
    private fun trip() = JourneyOption(
        "11:00", "11:30", "134 → 56", 1, 5, listOf("134", "56"), listOf("Bus", "Bus"),
        listOf(
            JourneyStep("134", "Bus", "A0", "A1", "11:05", "11:15", false, 10,
                fromStop = de.mvv.mobility.data.StopPosition(48.1, 11.5, "a0", null),
                toStop = de.mvv.mobility.data.StopPosition(48.2, 11.6, "a1", null)),
            JourneyStep("56", "Bus", "A1", "Ziel", "11:20", "11:30", false, 10)
        ),
        departureInstantMillis = 1_000L, arrivalInstantMillis = 9_000L
    )

    @Test fun replacementAndUndoSurviveActivityRecreation() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val intent = Intent(context, MainActivity::class.java)
            .putExtra("mein_weg_test_fixture", true)
        ActivityScenario.launch<MainActivity>(intent).use { scenario ->
            lateinit var session: NavigationSessionViewModel
            scenario.onActivity { activity ->
                session = ViewModelProvider(activity)[NavigationSessionViewModel::class.java]
                session.journeys = listOf(trip())
                assertTrue(session.replaceLegWithWalk(0, 0, WalkingRoute(emptyList(), 300), 3f))
                assertTrue(session.hasWalkOverride(0))
                assertTrue(session.journeys.single().steps[0].walking)
            }
            scenario.recreate()
            scenario.onActivity { activity ->
                val after = ViewModelProvider(activity)[NavigationSessionViewModel::class.java]
                assertTrue(after === session)
                assertTrue(after.hasWalkOverride(0))
                assertTrue(after.journeys.single().steps[0].walking)
                assertTrue(after.undoLegWalk(0))
                assertFalse(after.hasWalkOverride(0))
                assertFalse(after.journeys.single().steps[0].walking)
                assertEquals("134", after.journeys.single().lines.first())
            }
        }
    }
}

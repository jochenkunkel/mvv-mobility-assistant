package de.mvv.mobility

import android.content.Intent
import androidx.lifecycle.ViewModelProvider
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

/**
 * #29: a legacy key-only activation must never retain authorization from a
 * previously object-bound transit leg, even when key and index are unchanged.
 * Instrumentation is used because NavigationSessionViewModel depends on Android
 * SharedPreferences and must survive an actual Activity recreation.
 */
@RunWith(AndroidJUnit4::class)
class BoardingLegacyTransitionTest {
    @Test fun legacyActivationRevokesBoardingAndSurvivesRecreation() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val intent = Intent(context, MainActivity::class.java)
            .putExtra("mein_weg_test_fixture", true)
        ActivityScenario.launch<MainActivity>(intent).use { scenario ->
            lateinit var before: NavigationSessionViewModel
            var staleGeneration = -1L
            scenario.onActivity { activity ->
                val session = ViewModelProvider(activity)[NavigationSessionViewModel::class.java]
                before = session
                val journey = session.journeys.single()
                val transitIndex = journey.steps.indexOfFirst { !it.walking }
                assertTrue(transitIndex >= 0)
                session.activateNavigationLeg(journey, transitIndex)
                assertTrue(session.confirmActiveBoarding(journey, journey.toString(), transitIndex))
                assertTrue(session.activeLegState.guardEnabled(isTransit = true, callbackGeneration = session.activeLegState.generation))
                staleGeneration = session.activeLegState.generation.toLong()

                session.activateNavigationLeg(journey.toString(), transitIndex, journey.steps.size)
                assertFalse(session.activeLegState.guardEnabled(isTransit = true, callbackGeneration = session.activeLegState.generation))
                assertNull(session.confirmedBoarding)
                assertTrue(session.activeLegState.generation.toLong() != staleGeneration)
                // A late location callback captured before the transition must never re-enable the guard.
                assertFalse(session.activeLegState.guardEnabled(isTransit = true, callbackGeneration = staleGeneration.toInt()))
                assertFalse(session.confirmActiveBoarding(journey, journey.toString(), transitIndex))
            }
            scenario.recreate()
            scenario.onActivity { activity ->
                val after = ViewModelProvider(activity)[NavigationSessionViewModel::class.java]
                assertTrue(before === after)
                assertFalse(after.activeLegState.guardEnabled(isTransit = true, callbackGeneration = after.activeLegState.generation))
                assertNull(after.confirmedBoarding)
                assertTrue(after.activeLegState.generation.toLong() != staleGeneration)
                assertFalse(after.activeLegState.guardEnabled(isTransit = true, callbackGeneration = staleGeneration.toInt()))
            }
        }
    }
}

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
    @Test fun equivalentNewJourneyObjectRevokesOldBoardingAndGpsGeneration() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val intent = Intent(context, MainActivity::class.java)
            .putExtra("mein_weg_test_fixture", true)
        ActivityScenario.launch<MainActivity>(intent).use { scenario ->
            scenario.onActivity { activity ->
                val session = ViewModelProvider(activity)[NavigationSessionViewModel::class.java]
                val original = session.journeys.single()
                // data-class copy preserves toString() and value equality but not identity.
                val reloaded = original.copy()
                assertTrue(original !== reloaded)
                assertTrue(original.toString() == reloaded.toString())
                val leg = original.steps.indexOfFirst { !it.walking }
                assertTrue(leg >= 0)
                session.activateNavigationLeg(original, leg)
                assertTrue(session.confirmActiveBoarding(original, original.toString(), leg))
                val oldGeneration = session.activeLegState.generation

                session.activateNavigationLeg(reloaded, leg)
                assertNull(session.confirmedBoarding)
                assertFalse(session.activeLegState.guardEnabled(true, oldGeneration))
                assertFalse(session.activeLegState.guardEnabled(true, session.activeLegState.generation))
                assertTrue(session.activeLegState.generation != oldGeneration)
                // A stale selection must not authorize boarding of the new journey.
                assertFalse(session.confirmActiveBoarding(original, original.toString(), leg))
                assertTrue(session.confirmActiveBoarding(reloaded, reloaded.toString(), leg))
                assertFalse(session.activeLegState.guardEnabled(true, oldGeneration))
                assertTrue(session.activeLegState.guardEnabled(true, session.activeLegState.generation))
            }
        }
    }

    @Test fun repeatedActivationOfSameJourneyAndLegPreservesConfirmedBoarding() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val intent = Intent(context, MainActivity::class.java)
            .putExtra("mein_weg_test_fixture", true)
        ActivityScenario.launch<MainActivity>(intent).use { scenario ->
            scenario.onActivity { activity ->
                val session = ViewModelProvider(activity)[NavigationSessionViewModel::class.java]
                val journey = session.journeys.single()
                val leg = journey.steps.indexOfFirst { !it.walking }
                assertTrue(leg >= 0)
                session.activateNavigationLeg(journey, leg)
                assertTrue(session.confirmActiveBoarding(journey, journey.toString(), leg))
                val generation = session.activeLegState.generation

                // Compose recomposition can select the same object and leg again.
                // This must not revoke a real, explicitly confirmed boarding.
                session.activateNavigationLeg(journey, leg)
                assertTrue(session.activeLegState.generation == generation)
                assertTrue(session.isBoardingConfirmed(journey, leg))
                assertTrue(session.activeLegState.guardEnabled(true, generation))
            }
        }
    }



    @Test fun walkingAndOutOfRangeLegsCannotAuthorizeBoarding() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val intent = Intent(context, MainActivity::class.java)
            .putExtra("mein_weg_test_fixture", true)
        ActivityScenario.launch<MainActivity>(intent).use { scenario ->
            scenario.onActivity { activity ->
                val session = ViewModelProvider(activity)[NavigationSessionViewModel::class.java]
                val journey = session.journeys.single()
                val walk = journey.steps.indexOfFirst { it.walking }
                val transit = journey.steps.indexOfFirst { !it.walking }
                assertTrue(walk >= 0)
                assertTrue(transit >= 0)

                session.activateNavigationLeg(journey, walk)
                val walkGeneration = session.activeLegState.generation
                assertFalse(session.confirmActiveBoarding(journey, journey.toString(), walk))
                assertNull(session.confirmedBoarding)
                assertFalse(session.activeLegState.guardEnabled(true, walkGeneration))

                // Even a valid transit index must not confirm a different active leg.
                assertFalse(session.confirmActiveBoarding(journey, journey.toString(), transit))
                assertFalse(session.confirmActiveBoarding(journey, journey.toString(), -1))
                assertFalse(session.confirmActiveBoarding(journey, journey.toString(), journey.steps.size))
                assertTrue(session.activeLegState.generation == walkGeneration)
                assertNull(session.confirmedBoarding)

                // A deliberate transition to the transit leg permits explicit boarding.
                session.activateNavigationLeg(journey, transit)
                assertFalse(session.activeLegState.guardEnabled(true, session.activeLegState.generation))
                assertTrue(session.confirmActiveBoarding(journey, journey.toString(), transit))
                assertTrue(session.activeLegState.guardEnabled(true, session.activeLegState.generation))
            }
        }
    }

    @Test fun rejectedForeignJourneyAndKeyNeverMutateActiveBoarding() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val intent = Intent(context, MainActivity::class.java)
            .putExtra("mein_weg_test_fixture", true)
        ActivityScenario.launch<MainActivity>(intent).use { scenario ->
            scenario.onActivity { activity ->
                val session = ViewModelProvider(activity)[NavigationSessionViewModel::class.java]
                val selected = session.journeys.single()
                val foreign = selected.copy()
                val leg = selected.steps.indexOfFirst { !it.walking }
                assertTrue(leg >= 0)
                session.activateNavigationLeg(selected, leg)
                val generation = session.activeLegState.generation

                // Neither a forged key nor an equal-valued but unselected object
                // may grant boarding or alter the active callback generation.
                assertFalse(session.confirmActiveBoarding(selected, "forged-key", leg))
                assertFalse(session.confirmActiveBoarding(foreign, selected.toString(), leg))
                assertNull(session.confirmedBoarding)
                assertTrue(session.activeLegState.generation == generation)
                assertFalse(session.activeLegState.guardEnabled(true, generation))

                // Rejections must not prevent a subsequent valid confirmation.
                assertTrue(session.confirmActiveBoarding(selected, selected.toString(), leg))
                assertTrue(session.activeLegState.generation == generation)
                assertTrue(session.activeLegState.guardEnabled(true, generation))
            }
        }
    }
}

package de.mvv.mobility

import android.content.Intent
import androidx.lifecycle.ViewModelProvider
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import de.mvv.mobility.data.canonicalKey
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

/**
 * #29: boarding is bound to the canonical identity of the selected journey and
 * its active leg. Instrumentation is used because NavigationSessionViewModel
 * depends on Android SharedPreferences and must survive Activity recreation.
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
                assertTrue(session.confirmActiveBoarding(journey, transitIndex))
                assertTrue(session.activeLegState.guardEnabled(
                    isTransit = true, callbackGeneration = session.activeLegState.generation))
                staleGeneration = session.activeLegState.generation

                // A legacy caller supplies a key only: fail closed.
                session.activateNavigationLeg(journey.toString(), transitIndex, journey.steps.size)
                assertFalse(session.activeLegState.guardEnabled(
                    isTransit = true, callbackGeneration = session.activeLegState.generation))
                assertNull(session.confirmedBoarding)
                assertTrue(session.activeLegState.generation != staleGeneration)
                assertFalse(session.activeLegState.guardEnabled(
                    isTransit = true, callbackGeneration = staleGeneration))
                assertFalse(session.confirmActiveBoarding(journey, transitIndex))
            }
            scenario.recreate()
            scenario.onActivity { activity ->
                val after = ViewModelProvider(activity)[NavigationSessionViewModel::class.java]
                assertTrue(before === after)
                assertFalse(after.activeLegState.guardEnabled(
                    isTransit = true, callbackGeneration = after.activeLegState.generation))
                assertNull(after.confirmedBoarding)
                assertTrue(after.activeLegState.generation != staleGeneration)
                assertFalse(after.activeLegState.guardEnabled(
                    isTransit = true, callbackGeneration = staleGeneration))
            }
        }
    }

    @Test fun reloadedEqualJourneyKeepsBoardingButChangedTripRevokesIt() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val intent = Intent(context, MainActivity::class.java)
            .putExtra("mein_weg_test_fixture", true)
        ActivityScenario.launch<MainActivity>(intent).use { scenario ->
            scenario.onActivity { activity ->
                val session = ViewModelProvider(activity)[NavigationSessionViewModel::class.java]
                val original = session.journeys.single()
                val reloaded = original.copy()
                assertTrue(original !== reloaded)
                assertTrue(original.canonicalKey() == reloaded.canonicalKey())
                val leg = original.steps.indexOfFirst { !it.walking }
                assertTrue(leg >= 0)

                session.activateNavigationLeg(original, leg)
                assertTrue(session.confirmActiveBoarding(original, leg))
                val confirmedGeneration = session.activeLegState.generation

                // A reload with identical factual data is the same trip.
                session.activateNavigationLeg(reloaded, leg)
                assertTrue(session.activeLegState.generation == confirmedGeneration)
                assertTrue(session.activeLegState.guardEnabled(true, confirmedGeneration))
                assertTrue(session.isBoardingConfirmed(reloaded, leg))

                // A different departure instant is a different trip even at the same leg.
                val changed = original.copy(departureInstantMillis = 1L)
                assertTrue(changed.canonicalKey() != original.canonicalKey())
                session.activateNavigationLeg(changed, leg)
                assertNull(session.confirmedBoarding)
                assertFalse(session.activeLegState.guardEnabled(true, confirmedGeneration))
                assertFalse(session.activeLegState.guardEnabled(
                    true, session.activeLegState.generation))
                assertFalse(session.confirmActiveBoarding(original, leg))
                assertTrue(session.confirmActiveBoarding(changed, leg))
                assertTrue(session.activeLegState.guardEnabled(
                    true, session.activeLegState.generation))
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
                assertTrue(session.confirmActiveBoarding(journey, leg))
                val generation = session.activeLegState.generation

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
                assertFalse(session.confirmActiveBoarding(journey, walk))
                assertNull(session.confirmedBoarding)
                assertFalse(session.activeLegState.guardEnabled(true, walkGeneration))

                assertFalse(session.confirmActiveBoarding(journey, transit))
                assertFalse(session.confirmActiveBoarding(journey, -1))
                assertFalse(session.confirmActiveBoarding(journey, journey.steps.size))
                assertTrue(session.activeLegState.generation == walkGeneration)
                assertNull(session.confirmedBoarding)

                session.activateNavigationLeg(journey, transit)
                assertFalse(session.activeLegState.guardEnabled(
                    true, session.activeLegState.generation))
                assertTrue(session.confirmActiveBoarding(journey, transit))
                assertTrue(session.activeLegState.guardEnabled(
                    true, session.activeLegState.generation))
            }
        }
    }

    @Test fun foreignJourneyCannotAuthorizeActiveBoarding() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val intent = Intent(context, MainActivity::class.java)
            .putExtra("mein_weg_test_fixture", true)
        ActivityScenario.launch<MainActivity>(intent).use { scenario ->
            scenario.onActivity { activity ->
                val session = ViewModelProvider(activity)[NavigationSessionViewModel::class.java]
                val selected = session.journeys.single()
                val foreign = selected.copy(departureInstantMillis = 1L)
                assertTrue(foreign.canonicalKey() != selected.canonicalKey())
                val leg = selected.steps.indexOfFirst { !it.walking }
                assertTrue(leg >= 0)

                session.activateNavigationLeg(selected, leg)
                val generation = session.activeLegState.generation

                // Only the selected canonical identity may confirm boarding.
                assertFalse(session.confirmActiveBoarding(foreign, leg))
                assertNull(session.confirmedBoarding)
                assertTrue(session.activeLegState.generation == generation)
                assertFalse(session.activeLegState.guardEnabled(true, generation))

                assertTrue(session.confirmActiveBoarding(selected, leg))
                assertTrue(session.activeLegState.generation == generation)
                assertTrue(session.activeLegState.guardEnabled(true, generation))
            }
        }
    }

    @Test fun switchingFromConfirmedBusToWalkRevokesStaleGpsCallbackAcrossRotation() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val intent = Intent(context, MainActivity::class.java)
            .putExtra("mein_weg_test_fixture", true)
        ActivityScenario.launch<MainActivity>(intent).use { scenario ->
            var staleGeneration = -1L
            scenario.onActivity { activity ->
                val session = ViewModelProvider(activity)[NavigationSessionViewModel::class.java]
                val journey = session.journeys.single()
                val bus = journey.steps.indexOfFirst { !it.walking }
                val walk = journey.steps.indexOfFirst { it.walking }
                assertTrue(bus >= 0)
                assertTrue(walk >= 0)
                session.activateNavigationLeg(journey, bus)
                assertTrue(session.confirmActiveBoarding(journey, bus))
                staleGeneration = session.activeLegState.generation
                assertTrue(session.activeLegState.guardEnabled(true, staleGeneration))

                // An explicit switch to walking must revoke the previous bus authorization.
                session.activateNavigationLeg(journey, walk)
                assertNull(session.confirmedBoarding)
                assertFalse(session.isBoardingConfirmed(journey, bus))
                assertFalse(session.activeLegState.guardEnabled(true, staleGeneration))
                assertFalse(session.activeLegState.guardEnabled(
                    true, session.activeLegState.generation))
                assertFalse(session.confirmActiveBoarding(journey, bus))
                assertFalse(session.confirmActiveBoarding(journey, walk))
            }
            scenario.recreate()
            scenario.onActivity { activity ->
                val session = ViewModelProvider(activity)[NavigationSessionViewModel::class.java]
                val journey = session.journeys.single()
                assertNull(session.confirmedBoarding)
                assertFalse(session.activeLegState.guardEnabled(true, staleGeneration))
                assertFalse(session.activeLegState.guardEnabled(
                    true, session.activeLegState.generation))
                assertNull(session.confirmedActiveTransitLeg(journey))
            }
        }
    }

    @Test fun returningToBusAfterWalkingRequiresFreshBoardingAndGeneration() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val intent = Intent(context, MainActivity::class.java)
            .putExtra("mein_weg_test_fixture", true)
        ActivityScenario.launch<MainActivity>(intent).use { scenario ->
            scenario.onActivity { activity ->
                val session = ViewModelProvider(activity)[NavigationSessionViewModel::class.java]
                val journey = session.journeys.single()
                val bus = journey.steps.indexOfFirst { !it.walking }
                val walk = journey.steps.indexOfFirst { it.walking }
                assertTrue(bus >= 0)
                assertTrue(walk >= 0)

                session.activateNavigationLeg(journey, bus)
                assertTrue(session.confirmActiveBoarding(journey, bus))
                val oldGeneration = session.activeLegState.generation

                session.activateNavigationLeg(journey, walk)
                assertFalse(session.activeLegState.guardEnabled(true, oldGeneration))
                session.activateNavigationLeg(journey, bus)
                val newGeneration = session.activeLegState.generation

                // Returning to the same leg must not silently restore its old boarding.
                assertTrue(newGeneration != oldGeneration)
                assertNull(session.confirmedBoarding)
                assertFalse(session.isBoardingConfirmed(journey, bus))
                assertFalse(session.activeLegState.guardEnabled(true, oldGeneration))
                assertFalse(session.activeLegState.guardEnabled(true, newGeneration))
                assertTrue(session.confirmActiveBoarding(journey, bus))
                assertTrue(session.activeLegState.guardEnabled(true, newGeneration))
                assertFalse(session.activeLegState.guardEnabled(true, oldGeneration))
            }
        }
    }

    @Test fun secondBusRequiresFreshBoardingAfterWalking() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val intent = Intent(context, MainActivity::class.java)
            .putExtra("mein_weg_test_fixture", true)
        ActivityScenario.launch<MainActivity>(intent).use { scenario ->
            scenario.onActivity { activity ->
                val session = ViewModelProvider(activity)[NavigationSessionViewModel::class.java]
                val original = session.journeys.single()
                val bus = original.steps.first { !it.walking }
                val walk = original.steps.first { it.walking }
                val journey = original.copy(steps = listOf(bus, walk, bus.copy(line = "134")))
                session.activateNavigationLeg(journey, 0)
                assertTrue(session.confirmActiveBoarding(journey, 0))
                val firstGeneration = session.activeLegState.generation
                session.activateNavigationLeg(journey, 1)
                assertNull(session.confirmedBoarding)
                session.activateNavigationLeg(journey, 2)
                val secondGeneration = session.activeLegState.generation
                assertTrue(firstGeneration != secondGeneration)
                assertFalse(session.confirmActiveBoarding(journey, 0))
                assertNull(session.confirmedActiveTransitLeg(journey))
                assertFalse(session.activeLegState.guardEnabled(true, secondGeneration))
                assertTrue(session.confirmActiveBoarding(journey, 2))
                assertTrue(session.confirmedActiveTransitLeg(journey) == 2)
                assertFalse(session.activeLegState.guardEnabled(true, firstGeneration))
                assertTrue(session.activeLegState.guardEnabled(true, secondGeneration))
            }
        }
    }
}

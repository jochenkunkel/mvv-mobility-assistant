package de.mvv.mobility

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertDoesNotExist
import androidx.compose.ui.test.assertExists
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import de.mvv.mobility.ui.components.FullscreenJourneyDashboard
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * #30: deterministic component-level boarding regressions.
 * These do not assert ViewModel wiring, real-time MVV data or Design-5 pixel parity.
 */
@RunWith(AndroidJUnit4::class)
class FullscreenBoardingUiInstrumentedTest {
    @get:Rule val compose = createComposeRule()

    @Test fun beforeBoardingShowsNavigationButNotExitCountdown() {
        renderDashboard(initiallyBoarded = false)
        compose.onNodeWithTag("fullscreen_navigate").assertExists()
        compose.onNodeWithTag("fullscreen_countdown").assertTextContains("Abfahrt")
        compose.onNodeWithTag("boarding_confirmation").assertExists()
    }

    @Test fun boardingSwitchesToExitCountdownAndWithdrawalRestoresNavigation() {
        renderDashboard(initiallyBoarded = false)
        compose.onNodeWithTag("boarding_confirmation").performClick()
        compose.onNodeWithTag("fullscreen_countdown").assertTextContains("Noch 8 Min.")
        compose.onNodeWithTag("fullscreen_navigate").assertDoesNotExist()
        compose.onNodeWithTag("boarding_confirmation").performClick()
        compose.onNodeWithTag("fullscreen_countdown").assertTextContains("Abfahrt")
        compose.onNodeWithTag("fullscreen_navigate").assertExists()
    }

    @Test fun missingExitTimeIsNotPresentedAsLivePrediction() {
        renderDashboard(initiallyBoarded = true, exitTimeKnown = false)
        compose.onNodeWithTag("fullscreen_countdown").assertTextContains("Ausstiegszeit unbekannt")
        compose.onNodeWithTag("fullscreen_navigate").assertDoesNotExist()
    }

    @Test fun boardingWithUnknownExitTimeAndWithdrawalNeverInventsEta() {
        renderDashboard(initiallyBoarded = false, exitTimeKnown = false)
        compose.onNodeWithTag("fullscreen_countdown").assertTextContains("Abfahrt")
        compose.onNodeWithTag("boarding_confirmation").performClick()
        compose.onNodeWithTag("fullscreen_countdown").assertTextContains("Ausstiegszeit unbekannt")
        compose.onNodeWithTag("fullscreen_navigate").assertDoesNotExist()
        compose.onNodeWithTag("boarding_confirmation").performClick()
        compose.onNodeWithTag("fullscreen_countdown").assertTextContains("Abfahrt")
        compose.onNodeWithTag("fullscreen_navigate").assertExists()
    }

    @Test fun exitCountdownUpdatesWhenMinuteChangesWithoutReboarding() {
        val countdown = mutableStateOf("Noch 8 Min. bis zum Ausstieg")
        renderDashboard(initiallyBoarded = true, countdownOverride = countdown)
        compose.onNodeWithTag("fullscreen_countdown").assertTextContains("Noch 8 Min.")
        compose.onNodeWithTag("fullscreen_navigate").assertDoesNotExist()

        compose.runOnIdle { countdown.value = "Noch 7 Min. bis zum Ausstieg" }
        compose.onNodeWithTag("fullscreen_countdown").assertTextContains("Noch 7 Min.")
        compose.onNodeWithTag("fullscreen_navigate").assertDoesNotExist()
    }

    private fun renderDashboard(initiallyBoarded: Boolean, exitTimeKnown: Boolean = true, countdownOverride: State<String>? = null) {
        compose.setContent {
            var boarded by androidx.compose.runtime.remember {
                mutableStateOf(initiallyBoarded)
            }
            MaterialTheme {
                FullscreenJourneyDashboard(
                    countdown = if (!boarded) "Abfahrt in 3 Min." else if (!exitTimeKnown) "Ausstiegszeit unbekannt" else countdownOverride?.value ?: "Noch 8 Min. bis zum Ausstieg",
                    countdownContext = if (!boarded) "Linie 134" else if (exitTimeKnown) "Fahrplan · Zielhaltestelle" else "Keine Ausstiegsprognose",
                    gpsStatus = "GPS unbekannt",
                    leaveAt = "12:00",
                    line = "134",
                    departure = "12:03",
                    boarding = "Einstieg",
                    platform = "",
                    walking = "5 Min.",
                    distance = "350 m",
                    buffer = "10 Min.",
                    arrival = "12:20",
                    warnings = emptyList(),
                    upcoming = null,
                    checkState = null,
                    boardingAvailable = true,
                    boardingConfirmed = boarded,
                    rideEstimateText = null,
                    onBack = {},
                    onBoardingToggle = { boarded = !boarded },
                    onCheckIn = {},
                    onMissed = {},
                    onNewSearch = {},
                    onNavigate = {},
                    onEndSession = {}
                )
            }
        }
    }
}

package de.mvv.mobility

import android.content.Intent
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/** #25-C: the avoidance preference and its threshold survive configuration change. */
@RunWith(AndroidJUnit4::class)
class ShortTransitSettingsInstrumentedTest {
    @get:Rule val compose = createEmptyComposeRule()

    @Test fun shortTransitPreferenceSurvivesRecreation() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val intent = Intent(context, MainActivity::class.java)
            .putExtra("mein_weg_test_fixture", true)
        ActivityScenario.launch<MainActivity>(intent).use { scenario ->
            compose.onNodeWithTag("settings_toggle").performScrollTo().performClick()
            compose.onNodeWithTag("avoid_short_transit_toggle").performScrollTo().performClick()
            compose.onNodeWithTag("short_transit_threshold_label").assertExists()
            compose.onNodeWithTag("short_transit_threshold_slider").assertExists()

            scenario.recreate()
            compose.waitForIdle()
            compose.onNodeWithTag("settings_toggle").performScrollTo().performClick()
            compose.onNodeWithTag("short_transit_threshold_label").assertExists()
        }
    }
}

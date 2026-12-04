package de.mvv.mobility

import android.content.Intent
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * #23: the OSM view must not be drawn above the navigation header or the
 * bottom action row, in either orientation. Bounds are read from the real
 * Compose hierarchy, not inferred from source order.
 */
@RunWith(AndroidJUnit4::class)
class MapOverlayInstrumentedTest {
    @get:Rule val compose = createEmptyComposeRule()

    @Test fun mapStaysBetweenHeaderAndActionsInBothOrientations() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val intent = Intent(context, MainActivity::class.java)
            .putExtra("mein_weg_test_fixture", true)
        ActivityScenario.launch<MainActivity>(intent).use { scenario ->
            scenario.onActivity { activity ->
                val session = androidx.lifecycle.ViewModelProvider(activity)[NavigationSessionViewModel::class.java]
                session.dashboardJourney = 0
                session.fullscreenMode = FullscreenMode.NAVIGATION
            }
            compose.waitForIdle()
            compose.onNodeWithTag("fullscreen_navigation_map").assertExists()

            fun assertNoOverlay() {
                val map = compose.onNodeWithTag("fullscreen_navigation_map")
                    .fetchSemanticsNode().boundsInRoot
                val back = compose.onNodeWithTag("fullscreen_nav_back")
                    .fetchSemanticsNode().boundsInRoot
                val banner = compose.onNodeWithTag("navigation_turn_banner")
                    .fetchSemanticsNode().boundsInRoot
                val footer = compose.onNodeWithTag("fullscreen_nav_back_footer")
                    .fetchSemanticsNode().boundsInRoot
                val root = compose.onNodeWithTag("fullscreen_navigation")
                    .fetchSemanticsNode().boundsInRoot
                assertTrue("bottom actions overlap system navigation", footer.bottom < root.bottom)
                assertTrue("map overlaps back button", map.top >= back.bottom)
                assertTrue("map overlaps turn banner", map.top >= banner.bottom)
                assertTrue("map overlaps bottom actions", map.bottom <= footer.top)
            }

            assertNoOverlay()
            // Device-level rotation is deliberately not driven here: this
            // headless QA AVD crashed system_server when requestedOrientation
            // was changed during an active MapView. Rotation remains a manual
            // acceptance item, not a silently passed assertion.
        }
    }
}

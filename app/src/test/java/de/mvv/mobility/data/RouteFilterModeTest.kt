package de.mvv.mobility.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** #25-A: "Start mit Linie" constrains the first transit leg only. */
class RouteFilterModeTest {
    private fun trip(vararg transitLines: Pair<String, String>) = JourneyOption(
        departure = "11:00", arrival = "11:30", summary = "trip",
        changes = transitLines.size - 1, walkingMinutes = 3,
        lines = transitLines.map { it.first },
        products = transitLines.map { it.second },
        steps = listOf(
            JourneyStep("", "Fuß", "Start", "Stop A", "11:00", "11:04", true, 4)
        ) + transitLines.mapIndexed { index, (line, product) ->
            JourneyStep(
                line, product, "Stop ${index + 1}", "Stop ${index + 2}",
                "11:04", "11:20", false, 10
            )
        }
    )

    @Test fun firstTransitLegMustMatch() {
        val options = listOf(trip("134" to "Bus", "56" to "Bus"))
        assertEquals(
            options,
            filterJourneys(options, RoutePreference(RouteFilterMode.START_WITH_LINE, "134"))
        )
        assertTrue(filterJourneys(
            options, RoutePreference(RouteFilterMode.START_WITH_LINE, "56")
        ).isEmpty())
        assertTrue(filterJourneys(
            options, RoutePreference(RouteFilterMode.START_WITH_LINE, "U6")
        ).isEmpty())
    }

    @Test fun laterTransferDoesNotSatisfyStartWithLine() {
        val options = listOf(trip("U6" to "U-Bahn", "134" to "Bus"))
        assertTrue(filterJourneys(
            options, RoutePreference(RouteFilterMode.START_WITH_LINE, "134")
        ).isEmpty())
        // The same query still matches the existing "contains" semantics.
        assertEquals(
            options,
            filterJourneys(options, RoutePreference(RouteFilterMode.CONTAINS, "134"))
        )
    }

    @Test fun productAndWhitespaceAreAccepted() {
        val options = listOf(trip("134" to "Bus"))
        assertEquals(
            options,
            filterJourneys(options, RoutePreference(RouteFilterMode.START_WITH_LINE, "  bus  "))
        )
        // A blank query keeps all journeys, consistent with other modes.
        assertEquals(
            options,
            filterJourneys(options, RoutePreference(RouteFilterMode.START_WITH_LINE, ""))
        )
    }

    @Test fun walkingOnlyTripHasNoFirstTransitLeg() {
        val walkingOnly = JourneyOption(
            "11:00", "11:30", "walk", 0, 30,
            steps = listOf(
                JourneyStep("", "Fuß", "Start", "Ziel", "11:00", "11:30", true, 30)
            )
        )
        assertTrue(filterJourneys(
            listOf(walkingOnly), RoutePreference(RouteFilterMode.START_WITH_LINE, "134")
        ).isEmpty())
        // Empty query keeps every journey, as with the other modes.
        assertEquals(
            listOf(walkingOnly),
            filterJourneys(listOf(walkingOnly), RoutePreference(RouteFilterMode.START_WITH_LINE, ""))
        )
    }
}

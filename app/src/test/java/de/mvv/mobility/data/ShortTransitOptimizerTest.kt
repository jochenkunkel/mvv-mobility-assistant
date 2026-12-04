package de.mvv.mobility.data

import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate

/** #25-C: short-leg optimisation uses the routed distance and keeps the chain valid. */
class ShortTransitOptimizerTest {
    private val reference = EfaTime.resolve(LocalDate.of(2026, 12, 4), 10, 0)
    private fun at(hour: Int, minute: Int) = EfaTime.resolve(LocalDate.of(2026, 12, 4), hour, minute)

    private fun journey() = JourneyOption(
        "11:00", "11:30", "134", 0, 0, listOf("134"), listOf("Bus"),
        listOf(
            JourneyStep("134", "Bus", "A0", "A1", "11:05", "11:15", false, 10,
                fromStop = StopPosition(48.1, 11.5, "a0", null),
                toStop = StopPosition(48.2, 11.6, "a1", null),
                departureInstantMillis = at(11, 5), arrivalInstantMillis = at(11, 15))
        ),
        departureInstantMillis = at(11, 0), arrivalInstantMillis = at(11, 30)
    )

    @Test fun shortRouteWithinThresholdIsReplaced() {
        val result = ShortTransitOptimizer.replaceIfWorthwhile(
            journey(), 0, WalkingRoute(emptyList(), 300), 500, 3f, reference
        )
        assertTrue(result != null)
        assertTrue(result!!.steps.single().walking)
    }

    @Test fun routeAboveThresholdIsIgnored() {
        assertNull(ShortTransitOptimizer.replaceIfWorthwhile(
            journey(), 0, WalkingRoute(emptyList(), 600), 500, 3f, reference
        ))
    }

    @Test fun unreliableRouteAndBrokenChainAreRejected() {
        assertNull(ShortTransitOptimizer.replaceIfWorthwhile(
            journey(), 0, WalkingRoute(emptyList(), 300, estimatedDestination = true), 500, 3f, reference
        ))
        // 600 m at 3 km/h needs 12 min but the bus leg only has 10.
        assertNull(ShortTransitOptimizer.replaceIfWorthwhile(
            journey(), 0, WalkingRoute(emptyList(), 600), 1000, 3f, reference
        ))
    }

    @Test fun thresholdMustStayInConfiguredRange() {
        assertNull(ShortTransitOptimizer.replaceIfWorthwhile(
            journey(), 0, WalkingRoute(emptyList(), 300), 100, 3f, reference
        ))
    }
}

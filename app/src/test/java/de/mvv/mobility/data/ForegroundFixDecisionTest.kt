package de.mvv.mobility.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Test

class ForegroundFixDecisionTest {
    private fun decide(
        hasFix: Boolean = true,
        fresh: Boolean = true,
        newer: Boolean = true,
        accuracy: Float? = 10f,
        previousAccuracy: Float? = null,
        previousFresh: Boolean = false,
        transitJump: Boolean = false
    ) = ForegroundFixDecision.decide(
        hasFix, fresh, newer, accuracy, previousAccuracy, previousFresh, transitJump
    )

    @Test fun noFix() = assertEquals("provider_no_fix", decide(hasFix = false).reason)
    @Test fun staleFix() = assertEquals("stale_or_future", decide(fresh = false).reason)
    @Test fun outOfOrder() = assertEquals("out_of_order", decide(newer = false).reason)
    @Test fun coarseFix() = assertEquals("accuracy_over_100m", decide(accuracy = 101f).reason)
    @Test fun confirmedTransitJump() = assertEquals("transit_jump_rejected", decide(transitJump = true).reason)
    @Test fun missingAccuracyWithoutPrecisePreviousIsAccepted() =
        assertSame(ForegroundFixDecision.Result.Accepted, decide(accuracy = null))
    @Test fun missingAccuracyAfterRecentPrecisePreviousIsRejected() =
        assertEquals("worse_than_recent_gps", decide(accuracy = null, previousAccuracy = 20f, previousFresh = true).reason)
    @Test fun substantialQualityRegressionIsRejected() =
        assertEquals("worse_than_recent_gps", decide(accuracy = 60f, previousAccuracy = 20f, previousFresh = true).reason)
    @Test fun qualityRegressionBoundaryIsAccepted() =
        assertSame(ForegroundFixDecision.Result.Accepted, decide(accuracy = 55f, previousAccuracy = 20f, previousFresh = true))
    @Test fun qualityRegressionJustAboveBoundaryIsRejected() =
        assertEquals("worse_than_recent_gps", decide(accuracy = 56f, previousAccuracy = 20f, previousFresh = true).reason)
    @Test fun previousAccuracyAtPrecisionBoundaryStillProtectsRecentFix() =
        assertEquals("worse_than_recent_gps", decide(accuracy = 61f, previousAccuracy = 25f, previousFresh = true).reason)

    @Test fun previousAccuracyAbovePrecisionBoundaryDoesNotBlock() =
        assertSame(ForegroundFixDecision.Result.Accepted, decide(accuracy = 61f, previousAccuracy = 26f, previousFresh = true))

    @Test fun olderPrecisePreviousDoesNotBlock() =
        assertSame(ForegroundFixDecision.Result.Accepted, decide(accuracy = 60f, previousAccuracy = 20f))
    @Test fun thresholdAccuracyIsAccepted() =
        assertSame(ForegroundFixDecision.Result.Accepted, decide(accuracy = 100f))
    // A delayed cached fix must be reported as out-of-order even when its
    // accuracy is poor or a transit jump would also reject it. Diagnostics
    // must not obscure the ordering reason used by the location consumer.
    @Test fun outOfOrderPrecedesAccuracyAndTransitJump() =
        assertEquals(
            "out_of_order",
            decide(newer = false, accuracy = 150f, transitJump = true).reason
        )

    // The ordering gate also applies to fixes with no accuracy metadata.
    @Test fun outOfOrderWithoutAccuracyIsRejected() =
        assertEquals("out_of_order", decide(newer = false, accuracy = null).reason)

    @Test fun rejectionPrecedenceIsStable() =
        assertEquals("stale_or_future", decide(fresh = false, newer = false, transitJump = true).reason)

    @Test fun delayedCachedFixCannotReachAcceptedConsumerAfterLiveFix() {
        var position: Long? = null
        var clock = 0
        val trace = mutableListOf<Long>()
        var rejected = 0
        var missing = 0
        fun deliver(fix: Long?) {
            val decision = decide(
                hasFix = fix != null,
                newer = fix == null || position == null || fix > position!!
            )
            applyForegroundFix(fix, decision,
                onAccepted = { accepted ->
                    position = accepted
                    clock++
                    trace.add(accepted)
                },
                onRejected = { rejected++ },
                onMissing = { missing++ }
            )
        }
        deliver(200L)
        deliver(100L)
        deliver(null)
        assertEquals(200L, position)
        assertEquals(1, clock)
        assertEquals(listOf(200L), trace)
        assertEquals(1, rejected)
        assertEquals(1, missing)
        deliver(300L)
        assertEquals(300L, position)
        assertEquals(2, clock)
        assertEquals(listOf(200L, 300L), trace)
    }
}

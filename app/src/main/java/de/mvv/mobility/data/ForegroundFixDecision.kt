package de.mvv.mobility.data

/**
 * Single, side-effect-free acceptance contract for a foreground location callback.
 *
 * Inputs are computed from one callback-time snapshot. The Android adapter must
 * use the same result for diagnostics and navigation; it must not recompute the
 * conditions after recording an event. Thresholds mirror the existing callback.
 */
internal object ForegroundFixDecision {
    sealed class Result(val reason: String) {
        data object Accepted : Result("accepted")
        data class Rejected(val rejectionReason: String) : Result(rejectionReason)
    }

    fun decide(
        hasFix: Boolean,
        fresh: Boolean,
        newerThanPrevious: Boolean,
        accuracyMeters: Float?,
        previousAccuracyMeters: Float?,
        previousFreshWithin15Seconds: Boolean,
        transitJumpRejected: Boolean
    ): Result {
        if (!hasFix) return Result.Rejected("provider_no_fix")
        if (!fresh) return Result.Rejected("stale_or_future")
        if (!newerThanPrevious) return Result.Rejected("out_of_order")
        if (accuracyMeters != null && accuracyMeters > 100f) {
            return Result.Rejected("accuracy_over_100m")
        }
        if (transitJumpRejected) return Result.Rejected("transit_jump_rejected")
        if (previousAccuracyMeters != null && previousAccuracyMeters <= 25f &&
            previousFreshWithin15Seconds &&
            (accuracyMeters == null || accuracyMeters > previousAccuracyMeters + 35f)
        ) {
            return Result.Rejected("worse_than_recent_gps")
        }
        return Result.Accepted
    }
}

/** Apply the already computed decision to the real consumer's side effects.
 * Rejected or missing fixes must never reach position, trace or clock writers.
 */
internal fun <T : Any> applyForegroundFix(
    fix: T?,
    decision: ForegroundFixDecision.Result,
    onAccepted: (T) -> Unit,
    onRejected: () -> Unit,
    onMissing: () -> Unit
) {
    when {
        fix == null -> onMissing()
        decision is ForegroundFixDecision.Result.Accepted -> onAccepted(fix)
        else -> onRejected()
    }
}

package de.mvv.mobility.data

/**
 * #25-C: decide whether a short transit leg should become an OSM walking leg.
 * The decision uses the real routed distance, never a straight-line estimate,
 * and reuses the leg replacement guard so later connections cannot break.
 */
object ShortTransitOptimizer {
    fun replaceIfWorthwhile(
        journey: JourneyOption,
        legIndex: Int,
        route: WalkingRoute,
        thresholdMeters: Int,
        walkingSpeedKmh: Float,
        referenceMillis: Long = System.currentTimeMillis()
    ): JourneyOption? {
        if (route.estimatedDestination || route.totalMeters <= 0) return null
        if (route.totalMeters > thresholdMeters.coerceIn(200, 1000)) return null
        return JourneyLegReplacement.replace(
            journey, legIndex, route, walkingSpeedKmh, referenceMillis
        )
    }
}

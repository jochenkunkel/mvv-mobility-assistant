package de.mvv.mobility

import android.content.SharedPreferences
import android.location.Location
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import de.mvv.mobility.data.ActiveLegState
import de.mvv.mobility.data.ConnectionCheckState
import de.mvv.mobility.data.JourneyOption
import de.mvv.mobility.data.JourneyStep
import de.mvv.mobility.data.canonicalKey
import de.mvv.mobility.data.MvvJourneyRepository
import de.mvv.mobility.data.StopPosition
import de.mvv.mobility.data.WalkingRoute
import de.mvv.mobility.data.WalkingTurn
import de.mvv.mobility.data.RouteFilterMode
import de.mvv.mobility.data.RouteProgress
import de.mvv.mobility.data.RouteProgressTracker
import de.mvv.mobility.data.RideGpsMode
import de.mvv.mobility.data.RideGpsStatus
import de.mvv.mobility.data.RideGpsStatusResolver
import de.mvv.mobility.data.TransitProgressEstimate
import de.mvv.mobility.ui.components.CockpitTab

/** Active fullscreen journey view; the app tab bar is hidden in both modes. */
enum class FullscreenMode { NONE, DASHBOARD, NAVIGATION }

/**
 * Activity-scoped owner of the navigation session.
 *
 * ViewModels outlive Activity recreation, so configuration, selected journey,
 * planned route, active navigation flags and request generations survive a
 * rotation. Like [NavigationTraceViewModel] this state is deliberately not
 * persisted across process death and is never written to a saved-state Bundle:
 * it can contain location-derived data.
 */
class NavigationSessionViewModel(
    preferences: SharedPreferences,
    fixture: Boolean
) : ViewModel() {

    var journeyTimingMode by mutableStateOf<String?>(null)
    var plannedArrival by mutableStateOf(false)
    var plannedAtMillis by mutableStateOf(System.currentTimeMillis() + 60 * 60_000L)
    var selectedAppointmentStart by mutableStateOf<Long?>(null)

    var confirmedDestination by mutableStateOf("")
    var addressSuggestions by mutableStateOf<List<String>>(emptyList())
    var lookupStatus by mutableStateOf("")
    var lookupRequest by mutableIntStateOf(0)
    var mvvCandidates by mutableStateOf<List<MvvJourneyRepository.StopCandidate>>(emptyList())

    var arrivalBufferMinutes by mutableIntStateOf(
        preferences.getInt("arrival_buffer_minutes", 10).coerceIn(5, 60)
    )
    var walkingSpeed by mutableFloatStateOf(preferences.getFloat("walking_speed_kmh", 3.0f))
    var avoidShortTransit by mutableStateOf(preferences.getBoolean("avoid_short_transit", false))
    var shortTransitThresholdMeters by mutableIntStateOf(
        preferences.getInt("short_transit_threshold_meters", 500).coerceIn(200, 1000)
    )
    var routeFilterMode by mutableStateOf(
        runCatching {
            RouteFilterMode.valueOf(
                preferences.getString("route_filter_mode", RouteFilterMode.ANY.name)
                    ?: RouteFilterMode.ANY.name
            )
        }.getOrDefault(RouteFilterMode.ANY)
    )
    var routeFilterQuery by mutableStateOf(preferences.getString("route_filter_query", "") ?: "")
    var voiceMuted by mutableStateOf(preferences.getBoolean("walking_voice_muted", false))

    var routeStatus by mutableStateOf("")
    var journeys by mutableStateOf<List<JourneyOption>>(emptyList())

    /** #25-B: keep the original trip so a manual leg replacement can be undone. */
    private data class WalkOverride(val original: JourneyOption, val replacedKey: String)
    private var walkOverrides by mutableStateOf<Map<Int, WalkOverride>>(emptyMap())

    fun hasWalkOverride(index: Int): Boolean = walkOverrides.containsKey(index)

    fun replaceLegWithWalk(index: Int, legIndex: Int, route: WalkingRoute, speedKmh: Float): Boolean {
        val original = walkOverrides[index]?.original ?: journeys.getOrNull(index) ?: return false
        val replaced = de.mvv.mobility.data.JourneyLegReplacement.replace(
            original, legIndex, route, speedKmh
        ) ?: return false
        val updated = journeys.toMutableList()
        if (index !in updated.indices) return false
        updated[index] = replaced
        journeys = updated
        walkOverrides = walkOverrides + (index to WalkOverride(original, replaced.canonicalKey()))
        return true
    }

    fun undoLegWalk(index: Int): Boolean {
        val override = walkOverrides[index] ?: return false
        val current = journeys.getOrNull(index) ?: return false
        // A new search or another edit invalidates the stored undo.
        if (current.canonicalKey() != override.replacedKey) return false
        val updated = journeys.toMutableList()
        updated[index] = override.original
        journeys = updated
        walkOverrides = walkOverrides - index
        return true
    }

    /** #25-C: automatic replacement never overrides a manual leg decision. */
    fun applyShortTransitReplacement(
        index: Int, legIndex: Int, journey: JourneyOption,
        route: WalkingRoute, threshold: Int, speed: Float
    ): Boolean {
        if (walkOverrides.containsKey(index)) return false
        val current = journeys.getOrNull(index) ?: return false
        if (current.canonicalKey() != journey.canonicalKey()) return false
        val replaced = de.mvv.mobility.data.ShortTransitOptimizer.replaceIfWorthwhile(
            journey, legIndex, route, threshold, speed
        ) ?: return false
        val updated = journeys.toMutableList()
        updated[index] = replaced
        journeys = updated
        walkOverrides = walkOverrides + (index to WalkOverride(journey, replaced.canonicalKey()))
        return true
    }

    var expandedJourney by mutableStateOf<Int?>(null)
    var dashboardJourney by mutableStateOf<Int?>(null)
    var walkingRoute by mutableStateOf<WalkingRoute?>(null)
    private val routeProgressTracker = RouteProgressTracker()
    var resolvedWalkingTarget by mutableStateOf<Pair<String, StopPosition>?>(null)
    var walkingRouteStatus by mutableStateOf("")
    var walkingOnlyFallback by mutableStateOf(false)
    var walkingOnlyDashboard by mutableStateOf(false)
    var walkingNavigationOpen by mutableStateOf(false)
    var journeyLoading by mutableStateOf(false)

    // Generations must survive recreation; otherwise an old callback can match
    // a freshly reset counter and overwrite a newer route or journey list.
    var walkingRequestId by mutableIntStateOf(0)
    var searchGeneration by mutableIntStateOf(0)
    var offRouteFixes by mutableIntStateOf(0)
    var lastOffRouteFixTime by mutableLongStateOf(0L)
    var lastRerouteAt by mutableLongStateOf(0L)
    var rerouting by mutableStateOf(false)

    var selectedTab by mutableStateOf(CockpitTab.START)
    var activeSetupStep by mutableIntStateOf(0)
    var lastSpokenTurnKey by mutableStateOf<String?>(null)
    var speechReady by mutableStateOf(false)

    var location by mutableStateOf<Location?>(
        if (fixture) Location("test").apply {
            latitude = 48.137154
            longitude = 11.576124
        } else null
    )
    var locationStatus by mutableStateOf("Noch kein Standort abgerufen")
    var locationPromptFinished by mutableStateOf(fixture)

    // #15/#16/#17/#18: explicit, manually triggered journey state.
    var fullscreenMode by mutableStateOf(FullscreenMode.NONE)
    var connectionChecks by mutableStateOf<Map<Int, ConnectionCheckState>>(emptyMap())
    var confirmedBoarding by mutableStateOf<Pair<JourneyOption, Int>?>(null)
    // Explicit selected leg: boarding/UI use this owner; GPS-status hysteresis below
    // is still journey-scoped, not guarded against an in-flight stale callback.
    var activeLegState by mutableStateOf(ActiveLegState())
        private set

    // Canonical identity of the explicitly selected journey; no UI-supplied key
    // and no object identity can substitute for it.
    private var activatedJourneyKey: String? = null

    private fun revokeTransitAuthorization() {
        activeLegState = activeLegState.reset()
        confirmedBoarding = null
        previousRideGpsMode = null
        gpsStatusJourney = null
    }

    /** Bind the actual selected journey before accepting an active-leg boarding. */
    fun activateNavigationLeg(journey: JourneyOption, index: Int?) {
        activateNavigationLeg(journey, index, journey.steps.size)
    }

    /** A deliberate leg transition invalidates prior boarding and GPS hysteresis. */
    private fun activateNavigationLeg(journey: JourneyOption, index: Int?, legCount: Int) {
        val key = journey.canonicalKey()
        // Identical factual data denotes the same trip even after a reload.
        // Any change to the canonical identity revokes boarding and hysteresis.
        if (activatedJourneyKey != null && activatedJourneyKey != key) {
            revokeTransitAuthorization()
        }
        activatedJourneyKey = null
        activateNavigationLeg(key, index, legCount)
        activatedJourneyKey = key
    }

    /** Legacy key-only activation cannot authorize boarding without a canonical selection. */
    fun activateNavigationLeg(journeyKey: String?, index: Int?, legCount: Int) {
        // Dropping a canonical selection must revoke its boarding authorization
        // even when a legacy caller supplies the identical key and leg index.
        if (activatedJourneyKey != null) revokeTransitAuthorization()
        activatedJourneyKey = null
        val next = activeLegState.selectJourney(journeyKey).activateLeg(index, legCount)
        if (next.generation != activeLegState.generation) revokeTransitAuthorization()
        activeLegState = next
    }

    private var gpsStatusJourney: JourneyOption? = null
    private var previousRideGpsMode: RideGpsMode? = null
    var newSearchOffered by mutableStateOf(false)
    var pendingNewSearch by mutableStateOf(false)
    var earlierSearchOffsetMinutes by mutableIntStateOf(0)

    fun checkIn(stepIndex: Int) {
        connectionChecks = connectionChecks + (stepIndex to ConnectionCheckState.CHECKED_IN)
        newSearchOffered = false
    }

    /**
     * Validated active-leg boarding entry point for the staged #22 migration.
     * The caller must activate the selected journey/leg first. Never infer a
     * boarding event from the next displayed step or from a GPS location.
     * Returns false without changing either state for walking/unknown legs.
     */
    fun confirmActiveBoarding(journey: JourneyOption, stepIndex: Int): Boolean {
        // The key is always derived from the journey itself. Callers cannot
        // supply a key, an old instance or an arbitrary display string.
        val key = journey.canonicalKey()
        if (key.isBlank() ||
            activatedJourneyKey != key ||
            activeLegState.journeyKey != key ||
            activeLegState.activeLegIndex != stepIndex ||
            stepIndex !in journey.steps.indices ||
            journey.steps[stepIndex].walking
        ) return false
        activeLegState = activeLegState.confirmBoarding(stepIndex, isTransit = true)
        confirmedBoarding = journey to stepIndex
        return true
    }

    // Legacy entry point: migrate its callers only after journey identity and
    // active-leg transitions are wired in MainActivity.
    fun confirmBoarding(journey: JourneyOption, stepIndex: Int) {
        // Legacy UI entry point: never accept walking or invalid step indices.
        // Full active-leg identity validation remains in confirmActiveBoarding().
        if (stepIndex !in journey.steps.indices || journey.steps[stepIndex].walking) return
        confirmedBoarding = journey to stepIndex
    }

    fun clearBoardingConfirmation() {
        confirmedBoarding = null
        val next = activeLegState.clearBoardingConfirmation()
        if (next.generation != activeLegState.generation) {
            previousRideGpsMode = null
            gpsStatusJourney = null
        }
        activeLegState = next
    }

    fun isBoardingConfirmed(journey: JourneyOption, stepIndex: Int): Boolean =
        stepIndex in journey.steps.indices && !journey.steps[stepIndex].walking &&
            confirmedBoarding?.let {
                it.first.canonicalKey() == journey.canonicalKey() && it.second == stepIndex
            } == true

    /** Active vehicle leg bound to the selected journey; never inferred from display order. */
    fun activeTransitLeg(journey: JourneyOption): Int? {
        val index = activeLegState.activeLegIndex ?: return null
        if (activeLegState.journeyKey != journey.canonicalKey()) return null
        if (index !in journey.steps.indices || journey.steps[index].walking) return null
        return index
    }

    fun confirmedActiveTransitLeg(journey: JourneyOption): Int? =
        activeTransitLeg(journey)?.takeIf { isBoardingConfirmed(journey, it) }

    fun resolveRideGpsStatus(
        journey: JourneyOption?,
        hasFix: Boolean,
        fixAgeMillis: Long?,
        accuracyMeters: Float?,
        boardingConfirmed: Boolean,
        progressEstimate: TransitProgressEstimate?
    ): RideGpsStatus {
        if (gpsStatusJourney != journey) {
            gpsStatusJourney = journey
            previousRideGpsMode = null
        }
        return RideGpsStatusResolver.resolve(
            hasFix = hasFix,
            fixAgeMillis = fixAgeMillis,
            accuracyMeters = accuracyMeters,
            boardingConfirmed = boardingConfirmed,
            progressEstimate = progressEstimate,
            previousMode = previousRideGpsMode
        ).also { previousRideGpsMode = it.mode }
    }

    fun markConnectionMissed(stepIndex: Int) {
        connectionChecks = connectionChecks + (stepIndex to ConnectionCheckState.MISSED)
        newSearchOffered = true
    }

    fun resetConnectionChecksForNewJourney() {
        walkOverrides = emptyMap()
        connectionChecks = emptyMap()
        confirmedBoarding = null
        activeLegState = activeLegState.reset()
        activatedJourneyKey = null
        gpsStatusJourney = null
        previousRideGpsMode = null
        newSearchOffered = false
        earlierSearchOffsetMinutes = 0
    }

    init {
        if (fixture) {
            // Deterministic navigation fixture: Compose instrumentation tests
            // must see a selected connection, a planned route and a destination
            // without any network or runtime permission prompts.
            journeyTimingMode = "calendar"
            arrivalBufferMinutes = 10
            confirmedDestination = "Olympiapark München"
            val boarding = StopPosition(48.1775, 11.5536, "de:09162:600", "2")
            val walking = JourneyStep("", "", "Start", "Olympiapark West",
                "09:00", "09:10", true, 10, null, boarding)
            val transit = JourneyStep("U3", "U-Bahn", "Olympiapark West", "Marienplatz",
                "09:10", "09:30", false, 20, boarding, null)
            journeys = listOf(
                JourneyOption("09:10", "09:30", "U3 → Marienplatz", 0, 10,
                    listOf("U3"), listOf("U-Bahn"), listOf(walking, transit))
            )
            expandedJourney = 0
            dashboardJourney = 0
            walkingRouteStatus = "Testfußweg geladen"
            walkingOnlyFallback = true
            walkingRoute = WalkingRoute(
                turns = listOf(WalkingTurn("Geradeaus", "↑", 48.137154, 11.576124, 120)),
                totalMeters = 120,
                path = listOf(48.137154 to 11.576124, 48.138154 to 11.576124),
                destination = boarding
            )
            walkingNavigationOpen = true
        }
    }

    private var routeForEvidenceReset: WalkingRoute? = null
    private var voiceResetKey: Triple<WalkingRoute?, Boolean, Boolean>? = null

    /**
     * Clear off-route evidence only for a genuinely new route. A recomposition
     * after rotation must not reset evidence that was collected before it.
     */
    fun noteRouteForEvidenceReset(route: WalkingRoute?) {
        if (route !== routeForEvidenceReset) {
            routeForEvidenceReset = route
            offRouteFixes = 0
            lastOffRouteFixTime = 0L
        }
    }

    /** Re-announce only when the active navigation session actually changed. */
    fun noteVoiceSession(route: WalkingRoute?, walkingOnly: Boolean, transitWalking: Boolean) {
        val key = Triple(route, walkingOnly, transitWalking)
        if (key != voiceResetKey) {
            voiceResetKey = key
            lastSpokenTurnKey = null
        }
    }

    /** Shared route projection for the map, maneuver display and off-route detection. */
    internal fun routeProgress(route: WalkingRoute, fix: Location): RouteProgress.Projection? =
        routeProgressTracker.project(
            route = route,
            path = route.path,
            latitude = fix.latitude,
            longitude = fix.longitude,
            timestampMillis = fix.time,
            elapsedRealtimeNanos = fix.elapsedRealtimeNanos,
            accuracyMeters = fix.accuracy.takeIf { fix.hasAccuracy() }
        )
}

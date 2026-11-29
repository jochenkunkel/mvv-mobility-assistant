# GPS boarding integration – executable checklist (2026-11-29 11:24 CET)

Baseline: main `9318d82`; issue #22 remains open. This is a scoped implementation handoff, not a verified fix.

## Observed source facts
- `NavigationSessionViewModel.confirmActiveBoarding(journey, journeyKey, stepIndex)` checks active journey key, active index, bounds and `!step.walking`; it updates `ActiveLegState` and the legacy `confirmedBoarding` pair together.
- `confirmBoarding(journey, stepIndex)` still updates only the legacy pair.
- `isBoardingConfirmed` still reads only the legacy pair; `resolveRideGpsStatus` accepts a caller-supplied Boolean.
- `ActiveLegState.guardEnabled(isTransit, callbackGeneration)` is generation-sensitive, so callbacks must capture generation at request time, not read the latest generation on delivery.

## Next small production patch (do not skip ordering)
1. Identify selected `JourneyOption` and its actual `steps` in `MainActivity`. Derive a stable identity from the selected journey, not the next displayed step or merely its list index; explicitly activate the actual step with `activateNavigationLeg(key, stepIndex, steps.size)`.
2. Route manual boarding action through `confirmActiveBoarding` and handle `false` without presenting a successful check-in.
3. Derive ride GPS guard and status from the same validated active leg, never a hard-coded first transit step; ensure walking legs cannot inherit confirmation.
4. Remove legacy confirmation path only after call-site and regression coverage. Keep the existing callback-generation invalidation when changing journey/leg or cancelling.

## Required regression matrix
- Walk -> bus A -> walk -> bus B; bus B must require its own confirmation.
- Same index in a different journey must reject the old confirmation.
- Stale GPS callback after cancellation, leg change or journey change cannot re-enable guard.
- Out-of-range leg, blank key and walking leg reject boarding without changing state.
- Rotation retains current session state, but no stale GPS callback may override a newer session.
- Verify API-35 instrumentation, unit tests, lint, build and actual Actions run conclusion on exact commit; real S25 bus trial remains separate.

## Evidence boundary
This checkpoint does not claim any new test execution or green CI. Complete Main/Schedule chats were not directly available; issue descriptions and repository files are the auditable requirements. No signing/secrets changes or APK approval.

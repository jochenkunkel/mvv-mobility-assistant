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

## 2026-11-29 12:23 CET – bounded legacy-path safety fix

- Commit `24e231c` rejects out-of-range and walking legs in the still-used `confirmBoarding(journey, stepIndex)` path. This prevents accidental confirmation of a walking step, but **does not** make legacy confirmation journey-key/active-leg safe; the staged integration steps above remain open.
- Direct source review: `MainActivity.kt` still calls `session.confirmBoarding(chosen, firstVehicleIndex)` and reads `session.isBoardingConfirmed(chosen, firstVehicleIndex)`; it does not yet invoke `activateNavigationLeg` or `confirmActiveBoarding`. Do not claim #22 resolved.
- Required next regression: legacy invalid index and walking leg must leave confirmation unchanged; valid transit leg should still work. Then migrate Activity call sites to validated active leg, test Bus A -> walk -> Bus B and stale callbacks.
- No local JVM/Android tests or API-35 instrumentation executed in this run. Push-CI must be independently verified for exact HEAD; no APK approval.

## 2026-11-29 13:24 CET – legacy status-reader validation

- Commit `2b239e9` adds bounds and walking-leg checks to `NavigationSessionViewModel.isBoardingConfirmed`, mirroring the legacy writer's `24e231c` rejection. This is a defensive, small production change, **not** active-leg integration.
- Still open: `MainActivity` uses the first transit leg and legacy boarding API; neither explicit `activateNavigationLeg` nor `confirmActiveBoarding` is wired. Next code slice must migrate these call sites and add A → walking → B regression tests.
- Verification: no JVM, API-35, lint or device tests executed in this automation environment. The commit-to-workflow lookup only returns PR-triggered runs, so an empty result cannot establish Push-CI status. Do not approve APK installation or close #22.

## 2026-11-29 14:20 CET – blank journey-key hardening

- `ActiveLegState.selectJourney` now treats blank/whitespace-only keys as no journey (`bf9eb07`), so no active transit leg or boarding guard can be established with an empty identity. This matches the already existing `confirmActiveBoarding` blank-key rejection. Regression test added (`08739c4`) for empty, spaces and tab keys.
- Remaining P0 #22: `MainActivity` still uses first-transit-leg legacy confirmation; explicit stable selected-journey identity, active-leg transitions and synchronized GPS status remain to implement. Do not mark the issue fixed.
- Test code committed but not executed here. Combined commit status is not equivalent to full GitHub Actions run conclusion; API-35, lint and S25 checks outstanding. No APK approval.

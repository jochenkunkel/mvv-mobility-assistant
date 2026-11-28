# P0: Active transit leg contract and regression matrix (2026-11-28)

## Verified integration checkpoint — 2026-11-28 22:20 CET

- Main HEAD observed: `e9681f623e269592f3f73c3c07bffb6772f99457` (after `da45cc4`). The implementation roadmap records that `NavigationSessionViewModel` now owns `activeLegState`, exposes `activateNavigationLeg(journeyKey, index, legCount)`, and resets ride GPS hysteresis on deliberate leg/journey changes. The older 20:17 snapshot below predates that commit; its statement that the ViewModel is not wired is historical, not current.
- **Still open:** no verified `MainActivity` call site for explicit leg activation; GPS guard, ride status and dashboard are not yet proven to use the same validated active leg. Never replace the first transit leg with a display-only upcoming step. Verify transit type against the selected journey before passing it to `confirmBoarding`.
- **Next small code slice:** inspect `NavigationSessionViewModel` and `MainActivity` together; establish stable journey identity and an explicit, user-verifiable leg transition, then test A-confirmed → walking → B-unconfirmed → B-confirmed and delayed callbacks. Avoid inferring boarding from GPS alone.
- **Evidence:** combined commit statuses for `e9681f6` returned an empty array; this does not establish whether push Actions ran. No JVM, emulator, S25, or release-gate result was obtained in this checkpoint. APK approval remains withheld. Full Main/Schedule chat histories are not directly accessible; GitHub issues are the traceable requirements.

---


Status (2026-11-28 20:17 CET): **pure state model implemented, integration and validation outstanding**. `app/src/main/java/de/mvv/mobility/data/ActiveLegState.kt` implements journey identity, active index, generation, per-leg confirmation and guard predicate; `ActiveLegStateTest.kt` contains four JVM tests, but their execution is not yet verified. Neither `NavigationSessionViewModel` nor `MainActivity` has been established as wired to this model. Tracks issue #22 and PR #27. No merge or APK approval.

## Ownership and meaning

The navigation session, not a display-only "next step" selector, owns an explicit `activeLegIndex: Int?` for the selected journey. Null means **unknown**; it must never be treated as leg zero. The index is meaningful only together with the identity of the selected journey; replacing the journey invalidates it. An upcoming step shown in the UI is not automatically the active step.

The current leg changes only on a deliberate, verified transition (for example a user check-in or a reliable transition signal). GPS proximity alone must not silently confirm boarding. At every leg change, invalidate the previous leg's GPS mode/hysteresis and ignore stale asynchronous location results from an older session/leg generation. Boarding confirmations are keyed by both journey identity and leg index, never just by "some transit ride confirmed".

The transit GPS jump guard is eligible **only** if all conditions hold: (1) selected journey identity matches the session; (2) active leg index is valid; (3) active leg is transit, not walking; (4) boarding for this exact leg is confirmed. Otherwise the guard must not infer that the user is riding, suppress valid walking GPS fixes, or show an unearned green ride state.

## Deterministic regression matrix

| Sequence / state | Expected guard | Expected UI/status |
| --- | --- | --- |
| Journey selected, active leg unknown | off | unknown, not confirmed riding |
| Bus A active, boarding A confirmed | on | A-specific status only |
| Switch A → walking leg | off immediately | A's GPS hysteresis cleared |
| Walking → bus B, B not confirmed (A confirmed) | off | B not riding/confirmed |
| Confirm boarding B | on | B-specific status |
| Change journey, same numeric leg index | off until new confirmation | no leaked boarding/hysteresis |
| Invalid/out-of-bounds active index | off | safe unknown state |
| Delayed GPS callback from A arrives while B active | cannot mutate B state | B state remains unchanged |
| Rotation with active B | preserve same selected journey and active leg | no automatic re-confirmation |
| Reset/end navigation | off | clear leg, confirmation, hysteresis |

## Small implementation sequence

1. **Implemented, unverified:** Pure `ActiveLegState` with journey identity, active index, generation, confirmation and four JVM tests. Execute tests before claiming success. `confirmBoarding(index, isTransit)` currently trusts the caller-supplied transit flag; integration must derive this flag from the validated journey step rather than display state or user-controlled assumptions.
2. **Open:** Make `NavigationSessionViewModel` own this state and reset `previousRideGpsMode` when the active leg changes, not only when the journey changes. Keep callback generation checks at the asynchronous boundary.
3. **Open:** Replace first-transit-leg selection in the GPS guard, ride status and fullscreen dashboard with the same validated active-leg state. Do not substitute `displayConnection.stepIndex` without proving its semantics.
4. Run JVM tests, Android lint/build, API-35 instrumentation and relevant screenshot checks. Record exact run URLs, job conclusions and skipped gates in `docs/PROJECT_STATUS.md`. A fast green CI run does not satisfy release gates.

## Evidence boundary

The 2026-11-28 review of README, roadmap, ADR, status and workflow confirms `workflow_dispatch(test_level=release)` is configured, while routine push/PR CI does not run the release-only emulator and live probes. No such release run was executed as part of this document. The other project chats (Main/Schedule) are not directly readable in full; requirements above are grounded in the repository and already known issue context. Signing and secrets are out of scope.

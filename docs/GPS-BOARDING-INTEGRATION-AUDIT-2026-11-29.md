# GPS boarding state: integration audit (2026-11-29 06:25 CET)

Scope: current `main` at `e6318ec87592fb804d1f0e81e580a2e8003823c7`. This is a source review, **not** a tested fix.

## Verified code-level mismatch

- `app/src/main/java/de/mvv/mobility/NavigationSessionViewModel.kt`: `activateNavigationLeg(journeyKey,index,legCount)` updates `activeLegState`, invalidates legacy `confirmedBoarding` on a generation change, and clears ride-GPS hysteresis.
- The same ViewModel's `confirmBoarding(journey,stepIndex)` only sets `confirmedBoarding = journey to stepIndex`. It does **not** update `activeLegState.confirmedLegIndex`.
- `isBoardingConfirmed(journey,stepIndex)` reads only that legacy pair. `clearBoardingConfirmation()` now clears both states and invalidates callbacks (commits `70e77f5`, `4e34c1e`).
- `ActiveLegState.confirmBoarding(index,isTransit)` checks active index and non-null journey key, but relies on its caller to supply trustworthy `isTransit`. `guardEnabled` must not be used without the real selected step type and matching callback generation.
- Existing `MeinWegComposeUiTest` calls `session.confirmBoarding(journey,0)` directly. A migration must preserve or explicitly update this fixture/test rather than silently making it ineffective.

## Small, ordered implementation gate for issue #22

1. Inspect all `MainActivity.kt` boarding/leg-selection/GPS/dashboard call sites, and document a **stable journey identity** derived from the selected `JourneyOption` (not a pending/upcoming display step).
2. Make deliberate leg activation the only transition; validate `stepIndex in journey.steps.indices`, derive `isTransit = !journey.steps[stepIndex].walking`, and refuse confirmation of walking/unknown legs. Avoid accepting an arbitrary journey with the same step number.
3. Make the ViewModel's confirmation and query paths share one authoritative active-leg owner; migrate or remove the legacy pair only after callers/tests are updated. On journey/leg change or cancellation, reset GPS hysteresis and reject stale callback generations.
4. Switch GPS guard, status and dashboard together. Test A boarded → walking → B not boarded → B boarded, journey change, delayed location callback, and Activity recreation.
5. Run JVM tests, lint, API-35 instrumentation and release-level Actions jobs. Inspect the exact HEAD/run results. No install or release approval before evidence.

## CI / access limitations

The latest independently documented fast Push CI is [run 715](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/46210874389) for `4fb07a4`, **not** this HEAD. The available commit-workflow lookup only enumerates PR-triggered runs, so an empty result cannot establish Push-CI status. No Gradle/emulator tests were executed in this audit. No signing/secrets changes. Full Main/Schedule chat transcripts were not available; issues #21–#25 remain the checked requirement record.

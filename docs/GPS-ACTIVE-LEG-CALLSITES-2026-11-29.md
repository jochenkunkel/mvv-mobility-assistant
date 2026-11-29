# Active-leg wiring: verified call-site map (2026-11-29 07:23 CET)

Scope: current default-branch source inspected, not a tested implementation. Follow-up to [issue #22](https://github.com/jochenkunkel/mvv-mobility-assistant/issues/22) and [boarding audit](GPS-BOARDING-INTEGRATION-AUDIT-2026-11-29.md).

## Concrete call sites

- `MainActivity.kt:339–359`: `journeyGpsStatus()` picks `journey.steps.indexOfFirst { !it.walking }`; therefore it estimates the **first** transit leg, not necessarily the active one.
- `MainActivity.kt:2183–2194`: dashboard repeats that first-vehicle choice for boarding status and transit progress.
- `MainActivity.kt:2260–2265`: boarding toggle confirms that first vehicle through `session.confirmBoarding(chosen, firstVehicleIndex)`. It does not activate a leg.
- `NavigationSessionViewModel.kt`: `activateNavigationLeg()` exists but no `MainActivity` call was found in the fetched source; `confirmBoarding()` writes only the legacy pair; `isBoardingConfirmed()` reads only that pair.
- `data/ActiveLegState.kt`: `confirmBoarding(index,isTransit)` checks active index and key but cannot verify that the supplied key matches the selected `JourneyOption`. `guardEnabled` requires the caller's callback generation to match.

## Safe next implementation slice

1. Introduce a deterministic journey identity helper for the selected `JourneyOption`, with collision/selection-change tests. Do **not** use a displayed upcoming step as the active leg.
2. Wire an **explicit** leg selection transition in the Activity; for unknown leg, keep the GPS guard disabled. Derive transit from `steps[index].walking` rather than accepting caller booleans.
3. In the ViewModel, validate journey identity, active index and transit before updating **both** boarding representations; then migrate all callers and tests to one authoritative state and remove the legacy pair.
4. Replace the three first-transit-leg call sites together. Capture callback generation when scheduling asynchronous location processing and check on delivery.
5. Regression: A boarded → walk → B not boarded → B boarded; switch journey; cancel boarding; delayed callback; Activity recreation. Then JVM, lint, API-35 emulator and release-level Actions gates.

## Verification / release

No code change, local Gradle execution, emulator execution or CI success is asserted by this note. Commit status checks for the previous audit commit were empty; the available commit-workflow lookup does not cover all push runs. No APK installation/release authorization. Signing/secrets unchanged. Main/Schedule full transcripts were not directly available; issue texts and source are the evidence.

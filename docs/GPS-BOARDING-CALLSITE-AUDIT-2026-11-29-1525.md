# #22 – MainActivity boarding call-site audit (2026-11-29 15:25 CET)

## Verified against current default-branch source

Read `app/src/main/java/de/mvv/mobility/MainActivity.kt` (blob `6a8767e559445f1248e35d0ac52032c0f5705599`), README, project status, roadmap, ADR and boarding checklist; searched current open issues and PRs.

* Dashboard selects `chosen = journeys.getOrNull(dashboardJourney ?: 0)`, but then derives `firstVehicleIndex = chosen?.steps?.indexOfFirst { !it.walking } ?: -1`. This is the **first** transit leg, not necessarily the active transit leg.
* `boardingConfirmed` calls `session.isBoardingConfirmed(chosen, firstVehicleIndex)`; `onBoardingToggle` still calls `session.confirmBoarding(chosen, firstVehicleIndex)`. Neither is the new validated `confirmActiveBoarding` entry point.
* `journeyGpsStatus(journey)` independently calls `indexOfFirst { !it.walking }`, so GPS status and estimate can remain pinned to bus A after a transfer to bus B.
* No `activateNavigationLeg(` call was found in the inspected MainActivity file.

## Smallest safe implementation sequence

1. Trace the existing selected journey, `displayConnection.stepIndex` and session lifecycle. Establish an explicit stable journey key and actual active step index; **do not** blindly use the next/upcoming step as the current step.
2. Activate the selected journey/leg at deliberate navigation and leg transitions; make walking legs clear transit confirmation.
3. Replace dashboard boarding writer with `confirmActiveBoarding` and display success only if it returns true. Derive status/estimate from that same validated active leg, not `indexOfFirst`.
4. Regression-test walk → bus A → walk → bus B, B before/after confirmation, journey replacement at equal index, stale GPS callback generation, rotation and invalid/walking indices.
5. Execute JVM tests, lint, build and API-35 instrumentation; verify the **exact HEAD** Actions push run and S25 bus behavior separately before approving APK.

## Verification and boundaries

This is a source audit and implementation gate, **not** a production fix. No tests were run. The combined commit-status lookup for prior HEAD `287dd99fdf2c1fec68ff40892b40b7c2312e695b` returned an empty statuses array; that does not prove a successful or failed Actions push build. Open PRs #26/#27 remain unmerged in search results. Complete Main/Schedule chat transcripts are not accessible in this run; only available repository issues and prior documented project context were used. No signing/secrets changes, no APK authorization.

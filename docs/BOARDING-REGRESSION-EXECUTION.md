## Aktuelles Abnahmeinventar – 18.12.2026, 04:22 MEZ

Auf `main=e7f668729604e70c89026ec2cb24c0e0bc956b82` wurden beide Testklassen erneut aus dem Quellcode gezählt: acht `BoardingLegacyTransitionTest`- und fünf `FullscreenBoardingUiInstrumentedTest`-Methoden, insgesamt **13**. Neu gegenüber dem älteren Zwölf-Test-Inventar ist `secondBusRequiresFreshBoardingAfterWalking`. Ältere Zählungen unten sind historische Snapshots. Die 13 Methoden sind ein Inventar, kein Ausführungsnachweis.

[Android CI #1090](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/50200541457) für diesen SHA: Preflight, JVM-Tests, Debug-APK, Signatur-/Paketprüfung und Lint erfolgreich; Emulator, beide Live-Probes und Release-Abnahme übersprungen. Signiertes In-place-Update ebenfalls übersprungen. API-35-XML für alle 13 Methoden bleibt erforderlich. Separat den echten GPS-Consumer mit Live B vor Cached A prüfen (Position, Standortzeit, Gehspur und Boarding-Generation). Keine APK-/S25-Freigabe; keine Signing-/Secrets-Änderung.

---

## CI-Nachweis 14.12.2026, 07:19 MEZ (Dokumentationsstand)

- GitHub Actions **Android CI #1078**, [Run 49219256075](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/49219256075), für den vorherigen Commit `5007ec1c01df96886d377e138e7bf3398769def6`: `completed/success`. Jobs einzeln geprüft: `preflight=success`, `build-and-test=success`, `emulator-smoke-test=skipped`, `mvv-live-probe=skipped`, `door-to-door-live-probe=skipped`, `release-acceptance=skipped`.
- Dieser Lauf bestätigt **keine** API-35-Ausführung der zwölf Boarding-Instrumentierungstests, keinen tatsächlichen GPS-Consumer-E2E-Test und keine S25-/APK-Freigabe. Kein neuer lokaler Test ausgeführt. Vollständige Main-/Schedule-Chattranskripte nicht direkt zugänglich; keine unbekannten Anforderungen übernommen.
- **Nächstes nicht redundantes Codepaket:** tatsächliche `MainActivity`-Standortübernahme mit kontrollierbaren Callback-Reihenfolgen (Live-Fix B, danach älterer Cached-Fix A; Bus A → Fußweg → Bus B) regressionsprüfen. Position, Generation/Boarding und anschließend `RideGpsStatus` getrennt assertieren. Erst bei reproduziertem Fehler minimal korrigieren. Für API-35-Nachweis weiterhin berechtigter `workflow_dispatch(test_level=release)` oder lokaler Emulator nötig. Signing/Secrets unverändert; **keine Installationsfreigabe**.
- Der vorliegende Dokumentationscommit hat bis zur separaten CI-Abfrage keinen eigenen CI-Nachweis.

---

## CI-Nachtrag – 14.12.2026, 06:25 MEZ

- **Verifiziert:** `main=220611b61c7cd84b0f23dc47d6e1bba1082a7641`. [Android CI #1077 / Run 49212207778](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/49212207778) für exakt diesen SHA: `completed/success`. Alle sechs Jobs abgefragt: `preflight=success`, `build-and-test=success`, `emulator-smoke-test=skipped`, `mvv-live-probe=skipped`, `door-to-door-live-probe=skipped`, `release-acceptance=skipped`.
- **Abnahme unverändert offen:** Die zwölf benannten Boarding-Instrumentierungstests sind durch diesen Push-Lauf **nicht** auf API 35 ausgeführt; der echte `MainActivity`-GPS-Consumer-Pfad (Live B → Cached A; Bus A → Fußweg → Bus B) ist weiterhin nicht durch einen End-to-End-Test belegt. Keine S25-/APK-Freigabe. Für API 35 wird ein berechtigter `workflow_dispatch(test_level=release)` oder ein lokaler Emulator mit XML-/Log-Nachweisen benötigt; hier steht beides nicht zur Verfügung. Signing/Secrets unverändert.
- **Änderung:** Ausschließlich exakten CI-Nachweis für den vorherigen Dokumentationscommit ergänzt; keine Code- oder Testausführung. Dieser Nachtragscommit benötigt selbst wieder einen eigenen CI-Nachweis.

---

## Aktuelles Testinventar und Abnahmegrenze – 14.12.2026, 05:25 MEZ

**Quellcodeinventar auf `main=15d5ff52274ac30542fcb0526981b81135f817bd`:** Die ältere Fünf-Fälle-Aufzählung und alle Aussagen von „zehn Tests“ weiter unten sind historische Snapshots. Aktuell gibt es **sieben** mit `@Test` versehene Szenarien in `BoardingLegacyTransitionTest` und **fünf** in `FullscreenBoardingUiInstrumentedTest`, insgesamt **zwölf**; `renderDashboard` ist ein Hilfsaufruf und zählt nicht als Test.

- Legacy: `legacyActivationRevokesBoardingAndSurvivesRecreation`, `reloadedEqualJourneyKeepsBoardingButChangedTripRevokesIt`, `repeatedActivationOfSameJourneyAndLegPreservesConfirmedBoarding`, `walkingAndOutOfRangeLegsCannotAuthorizeBoarding`, `foreignJourneyCannotAuthorizeActiveBoarding`, `switchingFromConfirmedBusToWalkRevokesStaleGpsCallbackAcrossRotation`, `returningToBusAfterWalkingRequiresFreshBoardingAndGeneration`.
- Compose: `beforeBoardingShowsNavigationButNotExitCountdown`, `boardingSwitchesToExitCountdownAndWithdrawalRestoresNavigation`, `missingExitTimeIsNotPresentedAsLivePrediction`, `boardingWithUnknownExitTimeAndWithdrawalNeverInventsEta`, `exitCountdownUpdatesWhenMinuteChangesWithoutReboarding`.

**Exakter CI-Stand:** [Android CI #1076](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/49139888455) zu diesem SHA ist `completed/success`; dies bestätigt **nicht** die API-35-Ausführung, da der Emulator-Job im Push-Lauf übersprungen wurde. Vor Freigabe `workflow_dispatch(test_level=release)` auf dem aktuellen SHA oder `:app:connectedDebugAndroidTest` auf API 35 ausführen und die zwölf Einzelmethoden im XML nachweisen. Der echte asynchrone `MainActivity`-Standortconsumer (Live B → Cached A; Bus A → Fußweg → Bus B) bleibt ein zusätzlicher, nicht durch diese zwölf Fälle abgedeckter Integrationstest. Kein Emulator/Workflow-Dispatch in dieser Ausführungsumgebung; keine APK-/S25-Freigabe. **Diese Änderung selbst erfordert einen neuen CI-Lauf.**

---

## Quellcode- und CI-Abgleich – 06.12.2026, 03:22 MEZ

- **Quellcodebeleg:** GitHub-Code-Suche auf `207259a3b34880542013b45e6c619f2fb5bf2b3f` bestätigt die beiden Aufrufe `activateNavigationLeg(chosen, candidateBoardingIndex)` und `confirmActiveBoarding(chosen, candidateBoardingIndex)` in `app/src/main/java/de/mvv/mobility/MainActivity.kt`. Die frühere pauschale Legacy-Aussage im Abschnitt „Offene Codeintegration“ ist daher als historisch markiert. Nicht nachgewiesen sind die vollständige GPS-Callback-Generation und der Bus-A→Fußweg→Bus-B-End-to-End-Pfad.
- **CI-Beleg:** [Android CI #999 / Run 47592405758](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47592405758) für exakt `207259a` ist `completed/success`; `preflight` und `build-and-test` erfolgreich, `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe`, `release-acceptance` übersprungen. Keine Ausführung der zehn instrumentierten Tests nachgewiesen.
- **Nächster Schritt:** Fünf `FullscreenBoardingUiInstrumentedTest`- und fünf `BoardingLegacyTransitionTest`-Szenarien auf API 35 mit XML/Logs auf identischem SHA ausführen; danach GPS-Callback-Generation und echte Activity-/ViewModel-Transitions separat testen. Kein APK-/S25-Gate erfüllt, keine Signing-/Secrets-Änderung. Dieser Dokumentationscommit hat noch keinen eigenen CI-Beleg.

---

# Boarding-/GPS-Regression: ausführbarer Abnahmeplan (#22, #29)

Stand: 2026-12-01 09:23 MEZ. **Kein Testlauf ist durch dieses Dokument belegt.**

## Warum das nächste Gate wichtig ist

`BoardingLegacyTransitionTest.kt` enthält inzwischen fünf instrumentierte Szenarien (fünftes Szenario ergänzt in Commit `e19f830`): (1) Objekt-Journey → Legacy-Key bei gleichem Key/Index, inklusive Activity-Recreation und alter GPS-Generation; (2) neues, wertgleiches Journey-Objekt → erneute Boarding-Bestätigung; (3) wiederholte Aktivierung derselben JourneyOption-Instanz und Transit-Etappe erhält eine gültige Bestätigung samt Generation und Guard; (4) gefälschter Journey-Key oder nicht ausgewähltes, wertgleiches Journey-Objekt darf keine Bestätigung auslösen oder den Guard/Generationszähler verändern; danach muss gültiges Boarding möglich bleiben; (5) Fußetappe, falscher aktiver Index und ungültige Indizes dürfen kein Boarding autorisieren, eine ausdrücklich aktivierte Busetappe hingegen schon. Diese Tests wurden im Repository gelesen, aber nicht auf einem Gerät ausgeführt. Der normale Push-Workflow führt nur JVM-Tests, Build und Lint aus; `connectedDebugAndroidTest` läuft im API-35-Emulator nur bei `workflow_dispatch` mit `test_level=release` oder Versionstags. Ein leerer PR-bezogener Workflow-Lookup beweist nichts über Push-CI.

## Exakter Prüfablauf (ohne Signing-/Secret-Änderung)

1. Aktuellen `main`-SHA vor der Ausführung festhalten und sicherstellen, dass der Test auf genau diesem SHA liegt. Keine Installationsfreigabe aus einem anderen Commit ableiten.
2. Für den SHA den **Android CI** Workflow manuell mit `test_level=release` starten (nur wenn der Ausführende dazu berechtigt ist). Alternativ auf einem lokal gestarteten API-35-Emulator `gradle --no-daemon :app:connectedDebugAndroidTest` ausführen.
3. Im Actions-Run **preflight**, **build-and-test**, **emulator-smoke-test**, MVV-Live-Probes sowie deren einzelne Job-Ergebnisse prüfen. Einen übersprungenen Job nicht als bestanden zählen. Instrumentierungs-XML und Emulator-Logs sichern; insbesondere alle fünf Szenarien aus `BoardingLegacyTransitionTest` namentlich nachweisen. Die Dokumentation ist kein Nachweis einer tatsächlichen Testausführung.
4. Bei Fehlschlag zuerst die konkrete Assertion, Stacktrace und die verwendete Test-Fixture dokumentieren. Keine reine Test-Abschwächung zur Erzeugung eines grünen Ergebnisses.
5. Zusätzlich im echten S25-Praxistest Bus A → Fußweg → Bus B, Verbindungswechsel bei gleichem Anzeigetext, GPS-Sprung, verspätete Callback-Generation, Rotation und manuelles Boarding prüfen. Emulator-Viewport-Simulation ist kein S25-Test.
6. Erst nach dokumentiertem SHA, Run-ID, Job-Ergebnissen und bestandenem Geräte-/UI-Gate eine APK-Freigabe erwägen.

## Offene Codeintegration

Historischer Befund (inzwischen überholt): `MainActivity` verwendete zuvor den Legacy-Boarding-Pfad. Der Quellcode auf `207259a` zeigt im Dashboard-Callback bereits `session.activateNavigationLeg(chosen, candidateBoardingIndex)` und `session.confirmActiveBoarding(chosen, candidateBoardingIndex)`. Dies belegt die konkrete Callback-Migration, **nicht** die vollständige GPS-/Etappenintegration. Vor weiteren Änderungen alle Aufrufer von `confirmBoarding`, `isBoardingConfirmed`, `resolveRideGpsStatus` und `activateNavigationLeg` gemeinsam prüfen. Die kanonische Journey-ID darf nicht allein aus `toString()` oder der Objektidentität abgeleitet werden. Aktive Etappe, Boarding, Callback-Generation, GPS-Hysterese und Dashboard müssen denselben validierten Zustand verwenden. Regressionen für A → Fußweg → B und Rückwechsel gehören zur Abnahme.

## Konkret zu prüfende Testmethoden

- `legacyActivationRevokesBoardingAndSurvivesRecreation`
- `equivalentNewJourneyObjectRevokesOldBoardingAndGpsGeneration`
- `repeatedActivationOfSameJourneyAndLegPreservesConfirmedBoarding`
- `rejectedForeignJourneyAndKeyNeverMutateActiveBoarding`
- `walkingAndOutOfRangeLegsCannotAuthorizeBoarding`

**Abdeckungsgrenze:** Diese Tests prüfen die ViewModel-Zustände in einer instrumentierten Activity, nicht den echten asynchronen Standort-Callback in `MainActivity`. Der Generation-Check an der Callback-Grenze und der E2E-Test Bus A → Fußweg → Bus B bleiben separate P0-Arbeitspakete. Auch fünf vorhandene Tests sind kein Erfolgsnachweis ohne Ausführung.

## Nachweisschema

- SHA:
- Actions-Run-ID/URL (oder lokaler Emulator + API-Level):
- Ausgeführte Befehle:
- Job-Ergebnisse inkl. skipped:
- `BoardingLegacyTransitionTest`: Anzahl/Ergebnis:
- Instrumentierungs-XML/Logs:
- S25-Praxistest:
- Freigabe: **NEIN**, solange Angaben fehlen.

## Aktualisierung 05.12.2026, 22:25 MEZ – aktuelle CI und Boarding-UI-Gates

- **Aktueller Ausgangs-HEAD:** `821d1d94739eed5763d4dae40cb27abb7d44619c`. [Android CI Run 47565044061](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47565044061) für **genau diesen SHA** ist `completed/success`. Einzeljobs: `preflight` und `build-and-test` **success**; `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe` und `release-acceptance` **skipped**. Dieser Run führt die Android-Instrumentierung **nicht** aus.
- **Zusätzliche offene Abnahme #30:** Die inzwischen fünf implementierten instrumentierten Compose-Regressionen für Einstieg, Countdown, unbekannte Ausstiegszeit und Rücknahme müssen auf API 35 **tatsächlich ausgeführt** und im Testreport einzeln identifiziert werden. Nicht aus dem erfolgreichen JVM-/Build-Gate auf die Ausführung dieser Tests schließen. Die fünf oben genannten `BoardingLegacyTransitionTest`-Szenarien ebenfalls ausführen.
- **Korrektur zum historischen Abschnitt „Offene Codeintegration“:** Der zuvor dort beschriebene pauschale Legacy-`MainActivity`-Pfad ist überholt. Der in `docs/PROJECT_STATUS.md` dokumentierte Dashboard-Callback aktiviert bereits `session.activateNavigationLeg(chosen, candidateBoardingIndex)` und ruft anschließend `session.confirmActiveBoarding(chosen, candidateBoardingIndex)` auf. Vor Änderungen die **aktuellen** Aufrufstellen neu lesen; kein blindes erneutes Migrieren. Der durchgängige E2E-Nachweis (Bus A → Fußweg → Bus B, Journey-Wechsel, Rotation, GPS-Callback-Generation) fehlt trotzdem.
- **Ausführung:** Mit berechtigtem `workflow_dispatch(test_level=release)` auf exakt dem zu prüfenden SHA oder lokalem API-35-Emulator `gradle --no-daemon :app:connectedDebugAndroidTest`; Test-XML, SHA, Run-ID, einzelne Jobresultate und Screenshots festhalten. Die verfügbare GitHub-Verbindung konnte den manuellen Workflow bisher nicht starten. Das ist eine Ausführungs-/Berechtigungsgrenze, **kein** Beleg für defekte Tests.
- **Freigabe:** Bis Emulator- und S25-Abnahme ausdrücklich **NEIN**. Signing/Secrets nicht ändern; PRs #26/#27 nicht ungeprüft mergen.


## Verifizierter Testinventar-Abgleich – 13.12.2026, 15:17 MEZ

- **Aktueller Quellcode auf `main=f9edce446726ca461187ca4f663599c4c7637939`:** `app/src/androidTest/java/de/mvv/mobility/BoardingLegacyTransitionTest.kt` enthält **sieben** `@Test`-Methoden, nicht die oben historisch genannten fünf. Der frühere Fünfer-Katalog ist ein datierter Snapshot und darf nicht als vollständige aktuelle Testliste verwendet werden.
- **Aktuelle sieben Methoden:** `legacyActivationRevokesBoardingAndSurvivesRecreation`, `reloadedEqualJourneyKeepsBoardingButChangedTripRevokesIt`, `repeatedActivationOfSameJourneyAndLegPreservesConfirmedBoarding`, `walkingAndOutOfRangeLegsCannotAuthorizeBoarding`, `foreignJourneyCannotAuthorizeActiveBoarding`, `switchingFromConfirmedBusToWalkRevokesStaleGpsCallbackAcrossRotation`, `returningToBusAfterWalkingRequiresFreshBoardingAndGeneration`.
- **Konkrete Abnahme:** Bei API-35-Ausführung alle sieben Methoden einzeln im Instrumentierungsreport nachweisen. Die beiden letzten decken den modellierten Bus→Fußweg→Bus-Rückwechsel inklusive Generation/Rotation ab; sie ersetzen **nicht** den End-to-End-Test am tatsächlichen `MainActivity`-Standortconsumer mit verspätetem Cached-Fix und echtem `LocationManager`.
- **CI-Baseline:** [Android CI #1074](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/49108579764) für `f9edce44`: `preflight` und `build-and-test` erfolgreich; `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe`, `release-acceptance` übersprungen. Dieser CI-Lauf belegt **keine** Ausführung der sieben Instrumentierungstests. Kein API-35-/S25-/APK-Freigabenachweis.
- **Änderung dieser Runde:** Dokumentationskorrektur anhand der aktuellen sieben Testmethoden; kein Produktionscode und keine Tests ausgeführt. Der neue Dokumentations-SHA benötigt eigenen Push-CI-Nachweis. Signing/Secrets unverändert.

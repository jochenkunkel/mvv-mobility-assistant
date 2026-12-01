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

`MainActivity` verwendet nach bisherigem Review weiterhin den Legacy-Boarding-Pfad. Vor einem Austausch alle Aufrufer von `confirmBoarding`, `isBoardingConfirmed`, `resolveRideGpsStatus` und `activateNavigationLeg` gemeinsam prüfen. Die kanonische Journey-ID darf nicht allein aus `toString()` oder der Objektidentität abgeleitet werden. Aktive Etappe, Boarding, Callback-Generation, GPS-Hysterese und Dashboard müssen denselben validierten Zustand verwenden. Regressionen für A → Fußweg → B und Rückwechsel gehören zur Abnahme.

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

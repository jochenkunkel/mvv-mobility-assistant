## Aktuelles Abnahme-Gate – 18.12.2026, 06:21 MEZ

- Ausgangs-HEAD `783eb717a24a0ffb077d0f76a624736c6e356af1`: [Android CI #1091](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/50216713458) completed/success; Einzeljobs noch nicht ausgewertet.
- Aktuelles Inventar laut BOARDING-REGRESSION-EXECUTION: acht Legacy- und fünf Fullscreen-UI-Tests (13 insgesamt). Ältere Zwölf-Test-Angaben unten sind historische Snapshots. Kein API-35-Ausführungsnachweis.
- P0 #22/#29: tatsächlichen Standortconsumer mit Live B vor Cached A prüfen; Position, Standortzeit, Gehspur und Boarding-Generation getrennt assertieren. API-35-XML aller 13 Methoden bleibt erforderlich. Keine APK-Freigabe; Signing/Secrets unverändert. Main-/Schedule-Chats nicht direkt zugänglich, Dateisuche ohne Treffer.

---

## Abnahme-Gate aktualisiert – 13.12.2026, 18:21 MEZ

- **Verifizierter Ausgangsstand:** `main=18047581174f234a8edfe2142a7a16c324bc6898`. [Android CI #1075](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/49120505924) für exakt diesen SHA: `preflight` und `build-and-test` erfolgreich; `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe` und `release-acceptance` übersprungen. Acht offene Issues (#21–#25, #28–#30), PRs #26/#27 offen. Vollständige Main-/Schedule-Chattranskripte nicht direkt zugänglich.
- **Korrigiertes Testinventar:** Der ältere Zehn-Test-Plan (fünf `FullscreenBoardingUiInstrumentedTest` + fünf `BoardingLegacyTransitionTest`) ist historisch. Die Boarding-Legacy-Klasse enthält laut aktuellem Quellcode **sieben** Methoden, also **zwölf** benannte Tests in diesen beiden Klassen zusammen, sofern die fünf UI-Methoden unverändert geblieben sind. Vor dem Lauf das Inventar erneut aus dem Quellcode ermitteln; keine Zählung als bestandene Tests ausgeben.
- **Nächstes ausführbares Gate:** Auf genau dem zu prüfenden SHA `Android CI → Run workflow → test_level=release` oder lokal mit API-35-Emulator `gradle --no-daemon :app:connectedDebugAndroidTest`. XML/Logs pro Methode, Run-ID, SHA und alle Job-Ergebnisse dokumentieren. Danach den echten Standortconsumer gezielt mit neuerem Live-Fix B → älterem Cached-Fix A und Bus A → Fußweg → Bus B einschließlich Generation, Boarding und Lifecycle instrumentieren. Die bestehenden JVM-Ordering-Tests ersetzen diesen End-to-End-Nachweis nicht.
- **Blockade:** Diese GitHub-Verbindung hat keine Workflow-Dispatch-Aktion; in dieser Umgebung steht kein API-35-Emulator bereit. Keine Testausführung behauptet. Keine Änderung an Signing/Secrets und **keine APK-/S25-Installationsfreigabe**. Dieser Dokumentationscommit erfordert einen eigenen CI-Nachweis.

---

## Entwicklungs-Gate – 10.12.2026, 08:15 MEZ (aktualisierte Ausführungsanweisung)

- **Quellen/HEAD:** `main=dc8450431b78b0db0002357fed2d930a0ec2d05b` (GitHub-Compare gegen den vorherigen SHA: `identical`, 0 Commits). README, AGENTS, diese Roadmap, PROJECT_STATUS, BOARDING-REGRESSION-EXECUTION, offene Issues und PRs abgeglichen. Acht Issues und zwei PRs (#26/#27) offen. Vollständige Main-/Schedule-Chats sind nicht direkt lesbar; nur dokumentierte Anforderungen übernommen.
- **CI-Nachweis:** [Android CI #1053 / Run 48299873846](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/48299873846), Push auf genau `dc84504`, `completed/success`. Jobs einzeln geprüft: `preflight=success`, `build-and-test=success`; `emulator-smoke-test=skipped`, `mvv-live-probe=skipped`, `door-to-door-live-probe=skipped`, `release-acceptance=skipped`. APK-Signaturprüfung im Build-Job erfolgreich; **keine** Geräte-, API-35- oder Installationsfreigabe.
- **Präzise Abnahmelücke:** Der normale Push-Lauf führt `connectedDebugAndroidTest` nicht aus. Die zehn bereits vorhandenen Boarding-/Compose-Instrumentierungsszenarien sind deshalb für diesen SHA nicht durch CI belegt. Ein berechtigter Operator muss auf dem aktuellen SHA `Android CI → Run workflow → test_level=release` ausführen oder auf einem API-35-Emulator `gradle --no-daemon :app:connectedDebugAndroidTest` starten. Diese GitHub-Verbindung besitzt keine Dispatch-Aktion und diese Laufumgebung keinen API-35-Emulator. **Nicht** den erfolgreichen Push-Job als Ersatz verwenden.
- **Nachweisreihenfolge:** (1) SHA und Actions-Run-ID fixieren; (2) XML/Logs für alle fünf `FullscreenBoardingUiInstrumentedTest`- und fünf `BoardingLegacyTransitionTest`-Szenarien sichern; (3) Foreground-GPS-Callback-/Generation-Races (#28/#29) sowie Bus A → Fußweg → Bus B getrennt testen; (4) Design-5-SVG und S25-Abnahme (#21/#30) weiterhin als offene Gates führen. Fehler mit Assertion, Fixture und Log dokumentieren, keine Tests abschwächen.
- **Änderung dieser Runde:** Roadmap-Gate auf aktuellen CI-Stand gebracht und exakten Abnahmeweg dokumentiert; kein Produktivcode, keine lokalen Tests, keine Signing-/Secrets-Änderung. Der neue Dokumentationscommit hat bis zum Abschluss seines eigenen Push-CI-Laufs keinen CI-Nachweis.

---

## Entwicklungs-Gate – 06.12.2026, 04:24 MEZ

- **Abgleich:** README, AGENTS, DECISIONS, diese Roadmap, PROJECT_STATUS, BOARDING-REGRESSION-EXECUTION, offene Issues und PRs sowie letzte Commit-Suche geprüft. Letzter sichtbarer Commit vor diesem Eintrag: `d2f4bdd1cceffd971de647a37d06a7c1d0416ef6`. Vollständige Main-/Schedule-Chatverläufe sind hier nicht direkt lesbar; keine neuen Anforderungen daraus behauptet.
- **Verifizierte CI:** [Android CI #1000, Run 47597946762](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47597946762) für exakt `d2f4bdd`: `completed/success`; `preflight` und `build-and-test` erfolgreich, `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe` und `release-acceptance` **skipped**. Damit **kein** Nachweis für die zehn API-35-Instrumentierungstests oder einen S25-/APK-Release.
- **Konkreter nächster Testschritt (#30/#29):** Auf demselben SHA API-35-`connectedDebugAndroidTest` starten (berechtigter Actions-`workflow_dispatch` mit `test_level=release` oder lokaler API-35-Emulator). Fünf `FullscreenBoardingUiInstrumentedTest`- und fünf `BoardingLegacyTransitionTest`-Fälle anhand XML/Logs einzeln nachweisen; bei Fehlschlag Assertion, Fixture und Log dokumentieren, keine Tests abschwächen. Danach echte Activity-/ViewModel-Transitions Bus A → Fußweg → Bus B und verspätete GPS-Callbacks absichern.
- **Ausführungsgrenze:** Die verfügbare GitHub-Verbindung bietet keinen manuellen Workflow-Dispatch; in diesem Durchgang keine lokale Emulator-Ausführung. Keine Produktivcodeänderung. PRs #26/#27 bleiben offen, Design-5-SVG und S25-Abnahme ausstehend; keine Signing-/Secrets-Änderung und **keine APK-/Installationsfreigabe**. CI für diesen Dokumentationscommit separat nachweisen.

---

## Entwicklungs-Gate – 05.12.2026, 13:17 MEZ

- **Live-Abgleich:** README, AGENTS, PROJECT_STATUS, UI_TESTPLAN, diese Roadmap, acht offene Issues (#21–#25, #28–#30), zwei offene PRs (#26/#27) und sechs jüngste Commits geprüft. Jüngster über Commit-Suche sichtbarer Commit: `bdedd9080e9994f94ce885342192d730348cd0f9` (nicht als atomare HEAD-Abfrage zu verstehen). Die vollständigen Main-/Schedule-Chats sind nicht direkt abrufbar; nur bereits belegte Anforderungen berücksichtigt.
- **CI-Nachweisgrenze:** Für `bdedd90` liefert der GitHub-Combined-Status-Endpunkt `statuses=[]`. Das ist **kein** Nachweis für erfolgreiches oder fehlgeschlagenes GitHub Actions CI. Der letzte in PROJECT_STATUS belegte erfolgreiche Run [47498521917](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47498521917) gilt ausschließlich für `c05e42e`; API-35, MVV-Live, S25 und Installation sind weiterhin nicht freigegeben. Ein separater Actions-Run-/Job-Abruf ist in diesem Lauf nicht gelungen.
- **Priorität #30, ausführbarer nächster Schritt:** Vor Änderung vorhandene `app/src/androidTest/`-Harness, Compose-Semantics und die Parameter des `FullscreenJourneyDashboard` inspizieren; dann zwei deterministische Instrumentierungstests mit fester Journey/Uhr implementieren: (1) vor bestätigtem Einstieg kein Ausstiegs-Countdown, Einstiegspunkt-Navigation vorhanden; (2) nach bestätigtem Einstieg Countdown sichtbar, Einstiegspunkt-Navigation verborgen. Danach Rücknahme, unbekannte Ausstiegszeit, Bus A → Fußweg → Bus B und Minutentick abdecken. Testausführung auf API 35 und Actions-Run für **exakt denselben SHA** dokumentieren.
- **P0 parallel offen:** #29 Journey-Key-Identität, #22 asynchrone GPS-/Etappenübergänge und #28 Provider-/Timeout-Races. Keine blinde Übernahme von PR #26/#27, keine UI-Pixelabnahme ohne verbindliche Design-5-SVG. Keine Signing-/Secret-Änderungen.
- **Arbeitsgrenze:** Diese Runde ist ein belegter Roadmap-/CI-Abgleich, **keine Codeänderung und keine ausgeführten Tests**. Der Dokumentationscommit selbst braucht erneut CI-Prüfung. Keine APK-/S25-Installationsfreigabe.

---

## Entwicklungs-Gate – 04.12.2026, 15:17 MEZ

- **Verifizierter Stand:** `main` HEAD `e18bc26fe14cd5033d7f55db4d26d19a98e8ab19`. [Android CI #920](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47343117160), Run-ID `47343117160`, ist `completed/success` für genau diesen SHA. Einzeljobs: `preflight` und `build-and-test` erfolgreich; `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe` und `release-acceptance` übersprungen. Der Fast-CI-Nachweis ist **kein** Android-Looper-/API-35-/S25-Test und keine APK-Installationsfreigabe.
- **Abgleich:** README, AGENTS, DECISIONS, Roadmap, GPS-One-Shot-Android-Testplan, Status, Issues (#29/#30/#28) und offene PRs #26/#27 abgeglichen. Die vollständigen Main-/Schedule-Chats sind nicht direkt zugänglich; #30 ist die belegte Design-5-Anforderung. Keine neue Chat-Anforderung erfunden.
- **Nächstes kleines Implementierungspaket (P0 GPS #28):** `CurrentLocationRepository.request()` auf einen **paketintern injizierbaren One-Shot-Transport** für Provider-Registrierung/Abbruch sowie Main-Handler-Deadline umstellen, ohne `observeForeground` oder Berechtigungen zu ändern. Zwei separat steuerbare Fake-Queues (Provider-Executor und Handler) verwenden; zunächst Cancel-vor-Dispatch, anschließend Timeout-vs-Cancel, doppelte Antworten und `SecurityException` testen. Vor Codeänderung alle `request()`-Aufrufer und den Android-Looper-Vertrag lesen. Ohne Ausführung der integrierten Tests nicht als erledigt markieren.
- **Danach:** API-35-Instrumentierung für identischen SHA, #29 stabile Journey-Identität, #22 Bus A → Fußweg → Bus B, #30 dynamischer Fahrmodus. Die offenen PRs #26/#27 nicht blind mergen. Signing/Secrets unverändert.
- **Arbeitsgrenze:** Dieser Lauf aktualisiert ausschließlich die Roadmap mit dem neu belegten CI-Gate und dem konkret abgrenzbaren Adapter-Paket; keine Codeänderung, kein lokal ausgeführter Test. Der Dokumentationscommit selbst benötigt einen eigenen Push-CI-Nachweis.

---

## Entwicklungsabgleich – 01.12.2026, 03:20 MEZ

- **Live-Quellen:** README, AGENTS, DECISIONS, PROJECT_STATUS, BOARDING-REGRESSION-EXECUTION, Android-CI-Workflow, Issues #21–#25/#28/#29, PRs #26/#27 und jüngste Commits erneut abgeglichen. Zu Beginn jüngster Commit in der Suche: `3a470f5` (01:26 UTC). Vollständige Main-/Schedule-Chats sind nicht direkt lesbar; keine unbekannten Inhalte unterstellt.
- **Abnahme-Blockade konkretisiert:** Der Push-Workflow führt `:app:testDebugUnitTest`, `:app:assembleDebug` und `:app:lintDebug` aus, **nicht** `:app:connectedDebugAndroidTest`. Der API-35-Emulator-Job ist auf manuelles `workflow_dispatch(test_level=release)` oder `v*`-Tags begrenzt. `fetch_commit_workflow_runs(3a470f5)` ergab `workflow_runs=[]`, wobei dieser Endpunkt nur PR-Läufe erfasst; damit ist weder Push-CI noch ein Emulator-Erfolg bewiesen. In diesem Lauf keine Tests ausgeführt und kein Release-Workflow ausgelöst.
- **P0-Reihenfolge:** (1) Manuell berechtigten Release-Testlauf auf exakt aktuellem SHA durchführen und Run-ID, Job-Ergebnisse, XML und **alle fünf** `BoardingLegacyTransitionTest`-Szenarien dokumentieren (Stand 01.12.2026 10:20 MEZ; siehe `docs/BOARDING-REGRESSION-EXECUTION.md`). (2) #29 kanonische Journey-ID aus den fachlichen Verbindungsdaten definieren; Objektidentität und `toString()` reichen nicht für Rotation/Rekonstruktion. (3) #22 `MainActivity`, Boarding, GPS-Callback-Generation und Dashboard atomar migrieren; Bus A → Fußweg → Bus B mit Rückwechsel prüfen. (4) S25-Praxistest und visuelle Freigabe separat nachweisen.
- **Freigabe:** Kein API-35-/S25-Nachweis für `3a470f5`; keine APK-Installationsfreigabe. Signing/Secrets unverändert.

---

## Entwicklungsabgleich – 29.11.2026, 04:23 MEZ

- **Quellen:** README, Roadmap, PROJECT_STATUS, GPS-ACTIVE-LEG-CONTRACT, NavigationSessionViewModel, ActiveLegState, Android-CI, letzte Commits, fünf offene Issues und zwei offene PRs geprüft. Vollständige Main-/Schedule-Chats sind hier nicht direkt abrufbar; keine neuen Chat-Anforderungen behauptet.
- **Präziser P0-Befund (#22):** `activateNavigationLeg(journeyKey,index,legCount)` setzt bei Wechsel `confirmedBoarding` und GPS-Hysterese zurück, aber `confirmBoarding(journey,stepIndex)` schreibt ausschließlich `confirmedBoarding`; `activeLegState.confirmBoarding(...)` wird nicht aufgerufen. `isBoardingConfirmed` prüft ebenfalls nur den alten Pair-Zustand. Damit sind expliziter Etappenzustand und tatsächlich verwendete Boarding-Bestätigung noch nicht gekoppelt. Eine bloße Umstellung des GPS-Guards auf `activeLegState.guardEnabled` würde bestätigte Fahrten fälschlich unbestätigt lassen.
- **Konkretes nächstes Codepaket:** Zuerst alle Activity-Aufrufer von `confirmBoarding`, `isBoardingConfirmed`, `resolveRideGpsStatus` und die Journey-Auswahl gemeinsam inspizieren. Eine stabile Journey-Identität definieren; nur eine validierte aktive Transit-Etappe bestätigen, `isTransit` aus `journey.steps[index].walking` ableiten, und alten Pair-Zustand erst nach abgesicherter Migration entfernen. Den GPS-Callback-Generationswert am asynchronen Übergang erfassen und beim Ergebnis vergleichen. A → Fußweg → B sowie Rotation testen.
- **CI-Grenze:** Letzter dokumentierter Push-Fast-CI-Beleg: [Run #715](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/46210874389) für `4fb07a4` (Preflight/Build/Unit/Lint erfolgreich, Emulator/Live-Probes/Release übersprungen). `71ba06c` und dieser Dokumentationsstand sind nicht separat durch CI belegt; keine Tests in diesem Durchgang ausgeführt. Keine APK-Installationsfreigabe, Signing/Secrets unverändert.

---

## Entwicklungsabgleich – 29.11.2026, 02:21 MEZ

- **Repo:** README, Roadmap, GPS-Vertrag, ADR, ActiveLegState, Tests, Android-Workflow, Commits, fünf offene Issues und zwei offene PRs geprüft. Zentraler Statuspfad ist docs/PROJECT_STATUS.md. Main-/Schedule-Chats nicht vollständig direkt lesbar; keine unbekannten Inhalte angenommen.
- **Testpaket:** Zwei JVM-Regressionen in ActiveLegStateTest.kt (Commit 23f2154): erneuter Einstieg in Bus A nach bestätigtem Bus B verlangt neue Bestätigung; ungültig gewordener Leg-Index widerruft Boarding auch bei späterer Wiederherstellung. Veraltete Callback-Generationen bleiben gesperrt. Kein Produktivcode verändert.
- **P0 #22:** ViewModel besitzt ActiveLegState, aber MainActivity/GPS/Dashboard und der ältere confirmedBoarding-Pfad sind nicht vereinheitlicht. Vor Integration Journey-Identität, validierte aktive Etappe und Transit-Typ aus den tatsächlichen Journey-Schritten ableiten.
- **Tests/CI:** Tests via GitHub committed, nicht ausgeführt. Commit-Workflow-Abfrage für 0559678 lieferte keine PR-Runs und kann Push-CI nicht belegen. Kein neuer grüner Build, keine API-35-/S25-Abnahme, keine APK-Freigabe. Signing/Secrets unverändert.
- **Nächstes Paket:** Activity-/ViewModel-Callsites gemeinsam integrieren, A → Fußweg → B und Rückwechsel end-to-end testen; anschließend Gradle/Lint/API-35 und echte Push-/Release-Workflow-Jobs für denselben SHA prüfen.

---

## Entwicklungsabgleich – 29.11.2026, 01:21 MEZ

- **Repo-Abgleich:** README, Implementierungs-Roadmap, Projektstatus, ADR, GPS-Vertrag, Android-Workflow, Issues #21–#25 und PRs #26/#27 gelesen. Andere vollständige Main-/Schedule-Chats sind nicht direkt verfügbar; keine neuen Inhalte daraus angenommen.
- **Kleines Testpaket:** `ActiveLegStateTest.kt` prüft jetzt zusätzlich Reset und erneute Auswahl derselben Journey/Etappe: alte GPS-Callback-Generation bleibt auch nach erneutem Boarding gesperrt; nur die neue Generation darf den Transit-Guard aktivieren. Commit `7da0fab`. Keine Produktivlogik verändert.
- **P0 #22:** ViewModel besitzt `activeLegState`, aber `confirmBoarding(journey, stepIndex)` aktualisiert weiterhin nur die ältere `confirmedBoarding`-Variable. `MainActivity` ist noch nicht nachweislich an `activateNavigationLeg` angebunden. Ein isolierter Austausch der Guard-Logik wäre daher gefährlich: erst den aktiven Leg explizit und validiert auswählen, danach beide Boarding-Pfade vereinheitlichen und Guard/Dashboard/Status gemeinsam anbinden.
- **Test-/Freigabegrenze:** Neue Regression per GitHub-Datei-API committed, nicht lokal ausgeführt. GitHub-Commitstatus/PR-Run-Endpunkte reichen nicht zur Bestätigung eines Push-Workflows. Kein neuer grüner Build, keine API-35-/S25-Abnahme, keine APK-Freigabe. Signing/Secrets unverändert.
- **Nächstes Arbeitspaket:** `MainActivity`-Callsites und explizite Umstiegsaktion mit Journey-Identität implementieren, anschließend Boarding-Validierung und Callback-Generation an die GPS-Grenze binden; End-to-End-Test Bus A → Fußweg → Bus B und vollständige CI.

---

## Entwicklungsabgleich – 29.11.2026, 00:20 MEZ

- **Code/Testpaket:** Zwei zusätzliche JVM-Regressionen in `ActiveLegStateTest.kt` für negative/leere Etappenzahlen, Grenzindex, Verwerfen früherer Bestätigungen sowie falschen Boarding-Index und Walking-Typ. Commit `24825be`. Keine Produktivlogik verändert.
- **Prüfstatus:** Tests wurden über die GitHub-Datei-API eingecheckt, aber nicht lokal ausgeführt. Commit-Status und Actions-Abschluss müssen noch überprüft werden; ein leerer Combined-Status ist kein Nachweis für Push-CI. Keine APK-/S25-Freigabe.
- **Weiter P0 #22:** `MainActivity` muss die tatsächlich aktive Etappe explizit auswählen und `ActiveLegState` mit GPS-Guard, Ride-Status und Dashboard verbinden. Danach End-to-End-Regression Bus A → Fußweg → Bus B, Gradle/Lint/API-35 und Release-Gates. PR #27 nicht blind mergen.
- **Kontext:** README, Roadmap, ADR, Projektstatus, offene Issues #21–#25, PRs #26/#27 und jüngste Commits geprüft. Vollständige Main-/Schedule-Chats nicht direkt abrufbar; keine unbekannten Inhalte angenommen. Signing/Secrets unverändert.

---

## Entwicklungsabgleich – 28.11.2026, 23:18 MEZ

- **Live-Abgleich:** README, Projektstatus, Roadmap, ADR, Chat-Handoff, GPS-Vertrag, offene Issues #21–#25, PRs #26/#27 und aktuelle Commits geprüft. Vollständige Main-/Schedule-Chats nicht direkt zugänglich; GitHub-Issues bleiben die belastbare Quelle.
- **Testpaket:** Zwei zusätzliche JVM-Regressionen in `ActiveLegStateTest.kt`: wiederholte Auswahl derselben Journey/Etappe muss Generation und Boarding erhalten; unbekannte Etappe bzw. entfernte Journey muss alte Boarding-Bestätigung und GPS-Guard verwerfen. Commit `156fc5a`.
- **Grenze:** Dies ist ausschließlich Testcode. `MainActivity` und der GPS-Sprungschutz sind weiterhin nicht an den expliziten aktiven Etappenzustand angebunden. #22 bleibt offen; PR #27 nicht blind mergen.
- **CI:** Der commitbezogene Workflow-Endpunkt erfasst nur PR-Runs. Keine lokale Gradle-/API-35-Ausführung; neue Tests **nicht als bestanden nachgewiesen**. Keine APK-/S25-Freigabe; Signing/Secrets unverändert.
- **Nächstes Paket:** `MainActivity` auf expliziten aktiven Leg und generationgebundene GPS-Callbacks umstellen; Boarding nur für die validierte aktive Transit-Etappe akzeptieren. Danach JVM-/UI-Regression Bus A → Fußweg → Bus B, Gradle und vollständige API-35-Gates.

---

## Entwicklungsabgleich – 28.11.2026, 21:22 MEZ

- **Codepaket:** `NavigationSessionViewModel` besitzt jetzt `activeLegState` und `activateNavigationLeg(journeyKey, index, legCount)`. Ein expliziter Journey-/Leg-Wechsel verwirft die bisherige Boarding-Bestätigung und GPS-Modus-Hysterese; `resetConnectionChecksForNewJourney()` setzt auch das neue Modell zurück. Commit `da45cc4`.
- **Wichtige Grenze:** Der neue Übergang wird noch **nicht** aus `MainActivity` aufgerufen. GPS-Guard, Dashboard und Status sind noch nicht angebunden. Daher ist #22 nicht behoben und es gibt keine APK-Freigabe. Die Journey-Key-Erzeugung muss stabil und eindeutig sein; `confirmBoarding` ist weiterhin separat und muss später sicher mit dem Modell gekoppelt werden.
- **Nächster Schritt:** Eindeutige Journey-Identität und explizite UI-Etappenübergänge einführen, `confirmBoarding` anhand validierter Journey-Schritte anbinden, Callback-Generation prüfen und Bus A → Fußweg → Bus B einschließlich Rotation automatisiert testen.
- **Prüfstatus:** Kein Gradle-/Emulatorlauf in diesem Durchgang; neuer Commit noch ohne bestätigten Actions-Abschluss. README, Roadmap, Status, GPS-Vertrag, offene Issues/PRs und jüngste Commits gelesen. Andere vollständige Projekt-Chats Main/Schedule nicht direkt verfügbar. Signing/Secrets unverändert.

---

## Entwicklungsabgleich – 28.11.2026, 19:24 MEZ

- **Code:** `ActiveLegState.kt` als reines, unveränderliches JVM-testbares Zustandsmodell hinzugefügt (Commit `c792463`). Identität der Journey, aktiver Leg, Generationszähler und leggebundene Einstiegsbestätigung sind getrennt. Bei Wechsel von Journey/Leg wird die Bestätigung verworfen; verspätete Callbacks können anhand der Generation erkannt werden. Kein GPS-Fix bestätigt automatisch einen Einstieg.
- **Regressionen:** `ActiveLegStateTest.kt` (Commit `e102343`) prüft unbekannte/Fußweg-Etappen, Bus A → Fußweg → Bus B, ungültige Indizes, Journey-Wechsel, verspätete Callback-Generation und Reset. **Noch nicht ausgeführt.**
- **Integrationsgrenze:** Dieses Modell ist bewusst **noch nicht** an `NavigationSessionViewModel` oder `MainActivity` angeschlossen. `resolveRideGpsStatus()` verwendet weiterhin eine journeyweite Hysterese; PR #27 bleibt `mergeable=false` und darf nicht blind integriert werden. Nächstes kleines Paket: Modell als Session-Eigentümer einhängen, explizite UI-Etappenübergänge definieren, bei Wechsel Hysterese zurücksetzen, dann GPS-Guard/Status/Dashboard auf denselben aktiven Leg umstellen. Die Generation ist an der asynchronen Callback-Grenze zu prüfen.
- **CI:** Die verfügbare Commit-Workflow-Abfrage sieht nur PR-getriggerte Läufe; für `e202154` gab sie keine zurück. Keine Aussage über Push-CI oder Erfolg der neuen Commits ohne Jobs/Logs. Letzter separat dokumentierter Fast-CI-Beleg: #699 auf `bc3a408`, Release-Gates übersprungen. Keine APK-/S25-Freigabe; Signing/Secrets unverändert.
- **Kontext:** README, Roadmap, ADR, Status, CI-Workflow, Issues #21–#25, PR #26/#27 und letzte Commits geprüft. Vollständige Chats Main/Schedule nicht direkt lesbar; keine neuen Inhalte daraus angenommen.

---

## CI-Nachweis und P0-Folgearbeit – 28.11.2026, 18:18 MEZ

- **Verifiziert:** `main=bc3a408f6920476f43d260f6e07c51fa586d31d2`; README, ADR, Roadmap, GPS-Etappenvertrag, Issues #21–#25, PR #26/#27 und letzte Commits abgeglichen. Die vollständigen fremden Projekt-Chats Main/Schedule sind nicht direkt zugänglich; Issue-Texte sind die belastbare Anforderungsquelle.
- **Neu belegte CI:** [Android CI #699](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/46164927418) für `bc3a408`, Push am 28.11.2026 17:23 MEZ, Abschluss 17:26 MEZ: `preflight=success`, `build-and-test=success`; darin Unit-Tests, Debug-APK, Signatur-/Paketprüfung und Android-Lint als Schritte erfolgreich. `emulator-smoke-test=skipped`, `release-acceptance=skipped`, `mvv-live-probe=skipped`, `door-to-door-live-probe=skipped`. **Fast-CI grün, keine vollständige Release-/S25-Abnahme, keine APK-Installationsfreigabe.**
- **P0 #22:** [GPS-Etappenvertrag](GPS-ACTIVE-LEG-CONTRACT.md) ist weiterhin *nur Spezifikation*. Priorität bleibt ein isolierter, JVM-testbarer Session-Etappenzustand mit Journey-Identität, aktivem Leg, Generation und leggebundener Boarding-Bestätigung; danach Hysterese-Reset, Guard/Status/Dashboard vereinheitlichen und Bus A → Fußweg → Bus B testen. PR #27 vor Integration neu auf Mergefähigkeit und Konflikte prüfen; kein Blind-Merge.
- **Nächster Test-Gate:** JVM/Gradle + API-35-Instrumentierung und `workflow_dispatch(test_level=release)` mit expliziter Prüfung aller Jobs. Signing/Secrets nicht ändern.

---

## Entwicklungsabgleich – 28.11.2026, 16:24 MEZ

- **Codebasis:** main `55272358ec748ecec3e58d75cdcbdd90758b2209`; offene Issues #21–#25, PR #26/#27. README, ADR, Roadmap, Status, Android-CI-Workflow und die letzten Commits erneut geprüft. Vollständige fremde Projekt-Chats Main/Schedule sind nicht direkt lesbar; keine unbekannten Chat-Inhalte angenommen.
- **Neu seit der bisherigen Roadmap:** `RouteProgressTest.kt` enthält jetzt vier zusätzliche Regressionen aus `4f834c4` und `5527235`: gemischte GPS-Zeitbasen, Off-Route-Rückkehr, doppelte Zeitstempel und Tracker-Reset. **Nur eingecheckt, nicht als bestanden nachgewiesen.** Die PR-Run-Abfrage für `5527235` ergab keine PR-Läufe und erfasst Push-CI nicht.
- **Weiterer Integrationsaspekt für P0 #22:** `NavigationSessionViewModel.resolveRideGpsStatus()` setzt `previousRideGpsMode` beim Wechsel von `gpsStatusJourney` zurück; beim Wechsel **innerhalb derselben Journey** ist ein Reset im eingesehenen Code nicht erkennbar. Für Bus A → Fußweg → Bus B muss die Hysterese daher an einen expliziten aktiven Etappenschlüssel gebunden und beim Etappenwechsel zurückgesetzt werden. Boarding-Bestätigung und GPS-Teleportfilter müssen denselben aktuellen Leg verwenden; `displayConnection.stepIndex` ist ohne Aktivitätsvertrag nicht ausreichend.
- **Konkretes nächstes kleines Codepaket:** Aktiven Leg-Index als expliziten Session-Zustand mit definierten Übergängen modellieren; bei ungültigem Index/Fußweg keine Fahrzeug-GPS-Bestätigung; bei jedem Leg-Wechsel Hysterese und alte Boarding-Wirkung zurücksetzen. JVM-Tests für A bestätigt → Fußweg → B unbestätigt → B bestätigt sowie verspäteten Location-Callback. Erst danach die drei Aufrufer (Sprungschutz, Status, Dashboard) auf den gemeinsamen Zustand umstellen.
- **Freigabe:** Keine Tests in diesem Abgleich ausgeführt, keine grüne Push-CI belegt, keine APK-/S25-Freigabe; Signing/Secrets unverändert.

---

## Aktuelle Arbeitsreihenfolge – 28.11.2026, 04:23 MEZ

**Verifizierter Stand:** main `b90ffc1d9171c193307fa87f8fc09190a4a0a4a5`; offene Issues #21–#25, offene PRs #26 und #27. Diese Priorisierung ersetzt für neue Arbeit die ältere Tabelle vom 26.11., ohne deren historische Testaussagen zu verändern. Die commitbezogene Actions-Abfrage lieferte für diesen main-Commit keine PR-getriggerten Läufe; daraus lässt sich kein Push-CI-Erfolg oder -Fehler ableiten.

1. **P0 – #22 / PR #27: Etappenbindung korrigieren.** In `MainActivity.kt` jede Verwendung von `indexOfFirst { !it.walking }` für den Transit-GPS-Sprungschutz auf den **aktuell aktiven** Session-Leg-Index umstellen. Der Filter darf nur greifen, wenn dieser Index gültig ist, die aktive Etappe eine Fahrzeug-Etappe ist **und genau diese Etappe** eine Einstiegsbestätigung besitzt. Auf Fußwegen, vor dem Einstieg und bei unbekannter Etappe Filter aus. Alte Bestätigungen dürfen nicht auf spätere Busetappen übergehen. Keine pauschale GPS-LIVE- oder Grün-Kennzeichnung aus diesem Filter ableiten.
2. **P0 – ausführbare Regression vor Merge:** deterministische Fälle `Bus A bestätigt → Fußweg → Bus B unbestätigt`, `Bus B bestätigt`, `nur Fußweg`, `ungültiger Leg-Index`, `verspäteter GPS-Callback nach Etappenwechsel`. Erwartung: Nur während bestätigter aktiver Fahrzeug-Etappe Sprungschutz; kein Fortschritts-Teleport; kein übernommener Boarding-Status. Tests für die tatsächliche Etappenauswahl, nicht nur den booleschen Filterparameter.
3. **P0 – CI-Gate:** Für den korrigierten PR Unit-/Lint-/Build-Ergebnisse und tatsächlich ausgeführte API-35-Instrumentierung nachweisen. `workflow_dispatch(test_level=release)` existiert, wurde hier aber nicht gestartet. Erst nach überprüfbaren Ergebnissen kontrolliert mergen; #26-Dokumentationskonflikt separat behandeln. Keine APK-/S25-Freigabe ohne weitere reale Geräteprüfung.
4. **P1 – #23/#24/#21:** Karten-Clipping und System-Inset, Immersive-Mode-Regression samt Rotation, visuelle Dashboard-Abnahme anhand der tatsächlich freigegebenen Vorlage.
5. **P2 – #25:** Linienstartfilter und einzelne Etappen durch OSM-Fußwege ersetzen; erst nach verlässlicher Neuberechnung von Anschlüssen und Zeitpuffer freigeben.

**Chat-Grenze:** Vollständige Projekt-Chats Main/Schedule nicht direkt lesbar; nur hier bekannte Anforderungen und GitHub-Issues verwendet. Keine neuen Tests ausgeführt; keine APK-Installationsfreigabe.

---

## Aktueller Status – 26.11.2026 (nach Abschluss der Ticketrunde)

**Dieser Abschnitt ist vor allen datierten historischen Abgleichen unten maßgeblich.** Der continuously aktuelle Stand steht in [PROJECT_STATUS.md](PROJECT_STATUS.md); die historischen Abschnitte bleiben als Momentaufnahmen erhalten und dürfen nicht als heutiger Implementierungsstand gelesen werden.

| Ticket | Implementierung | Getestet | Visuell / Gerät |
| --- | --- | --- | --- |
| #8 CI-01 | Signiertes Release an `release-acceptance` gekoppelt, Branch-Schutz für `main` | Statischer Guard + Release-Lauf | Offen: Abschlusslauf nach letztem Commit |
| #13 Rotation / #14 GPS-Spur | Activity-scoped `NavigationSessionViewModel` + `WalkedTrace`, monotone Zeitbasis | Unit- und Instrumentierungstests | Instrumentierung auf API 35; physisches Gerät offen |
| #3 NAV-02 / #4 NAV-03 / #5 TIME-01 / #6 LOC-01 | Karten-Validierung, Einstiegskoordinaten, DST-Zeitmodell, monotone Freshness | JVM- + Instrumentierungstests | Geräte-/Fußwegabnahme offen |
| #7 ARCH-01 / #9 TEST-01 / #10 DOC-01 / #11 PRIV-01 | State-Extraktion, Golden-Screenshots, Roadmap-Abgleich, OSM-Attribution | Guards + Compose-Tests | Golden-Vergleich im Release-Lauf |

**Freigabegrenze:** Ein grüner Push- oder Release-Lauf ist kein Geräte-/Store-Freigabeschein. Details und Commit-IDs: `docs/PROJECT_STATUS.md`.

---

## Historische Priorisierung – 26.11.2026, 06:17 MEZ

**Gilt vor den historischen Entwicklungsabgleichen weiter unten.** Repo-HEAD vor diesem Abgleich: `b0f177e`; elf offene Issues, keine offenen PRs. Die Abschnitte vom 25.11. (mit `remember`-GPS-Spur) und 24.11. (mit noch fehlenden Recreation-Tests) sind historische Momentaufnahmen und dürfen nicht als heutiger Implementierungsstand gelesen werden.

1. **P0 CI-Runner/Preflight (#8):** Android-CI-Lauf [#548](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45632319389) erneut über Jobs geprüft: `preflight=failure`, `steps=null`; fünf andere Jobs `skipped`. Die API liefert damit keinen Beleg für einen Skriptfehler. Die verfügbare Commit-Workflow-Abfrage sieht nur PR-Runs und bestätigt keine Push-Runs. Admin soll **neuesten** Push-Lauf, Setup-Job/Annotations, Runner-Policy und Kontingente prüfen; erst dann Fehlerursache beheben. Diagnose: [CI-PREFLIGHT-EVIDENCE-2026-11-26.md](CI-PREFLIGHT-EVIDENCE-2026-11-26.md).
2. **P0 GPS-Lifecycle (#13/#14):** Seit `5f5ee53` ist `NavigationTraceViewModel` produktiv angebunden. JVM-Regressionen für GPS-Lücken/Reset und Android-`ActivityScenario.recreate()`-Tests für Spur-Erhalt, Fortsetzung und expliziten Reset wurden in `bbbb7bb`, `800c584`, `98031a4`, `3ef5648` eingecheckt. **Nicht ausgeführt**: API-35-Instrumentierung, echte Orientierungswechsel und Tests mit aktiver Route/Verbindung/Ziel/Puffer. Nächste Codearbeit: kleinen Lifecycle-Test mit aktivem Navigationszustand vorbereiten; kein Ticket schließen.
3. **P1 nach grünen Gates:** Routengebundener Fortschritt/OSM (#3), Zielhaltestelle (#4), MVV-Zeitzonen (#5), GPS-Freshness (#6), modulare Architektur (#7), visuelle Gerätematrix (#9), Roadmap-Konsistenz (#10) und OSM-Datenschutz (#11) anhand bestehender Akzeptanzkriterien bearbeiten.

**Qualitätsgrenze:** Keine Tests in diesem Dokumentationslauf ausgeführt, kein neuer grüner Build nachgewiesen, keine APK-Installationsfreigabe. Andere Projekt-Chats (Main/Schedule) sind nicht vollständig live lesbar; keine daraus erfundenen Anforderungen.

---

## Entwicklungsabgleich – 25.11.2026, 16:20 MEZ (nach GPS-Integration)

- **Verifiziert:** `main=2a04798fa78bc500667530740477bf916a03e6e9`; elf offene Issues, keine offenen PRs. README, Roadmap, GPS-Integrationsübergabe, Lifecycle-State-Vertrag, MainActivity und Actions geprüft. Vollständige andere Projekt-Chats nicht live zugänglich.
- **Funktionaler Zwischenstand:** In `MainActivity.kt` ist `walkedTrace` inzwischen ein `remember { mutableStateOf(WalkedTrace()) }` (ca. Zeile 259); GPS-Callbacks nutzen `accept(...).retainLast(1500)` (ca. Zeile 398), die Karte erhält segmentierte Spuren. **Nicht gelöst:** `remember` überlebt keine Activity-Neuerstellung. Auch `journeys`, `dashboardJourney`, `walkingRoute`, `selectedTab` sind weiterhin kompositionsgebunden. Daher #13/#14 offen; ein isolierter Wechsel zu `rememberSaveable` für nur eine Variable wäre inkonsistent.
- **Nächstes konkretes Codepaket (P0):** Eine Activity-scoped `ViewModel`-NavigationSession mit unveränderlichem `WalkedTrace` und zusammengehörigen Route-/Journey-IDs einführen; dabei die Location-Subscription weiterhin lifecycle-gebunden lassen. Zuerst deterministische JVM-Tests für `A,B,C → GPS-Lücke → D → Reroute` und Session-Retention erstellen. Dann `ActivityScenario.recreate()` mit nichtleerem Track, Ziel/Route und Ankunftspuffer prüfen; anschließend Portrait→Landscape→Portrait. Keine Route aus GPS-Historie rekonstruieren und keine großen Polylines in Bundles serialisieren.
- **CI:** [Android CI #548](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45632319389) für `2a04798` = `failure`; `preflight`-Job `139268505628` meldet null Schritte, fünf Folgejobs `skipped`. Daraus ist weder ein Kotlin-Testfehler noch die Runner-Ursache ableitbar. Actions-UI-Setup/Annotations, Runner-Policy und Billing/Kontingente administrativ prüfen; keine blinden CI-/Signing-/Secrets-Änderungen. Keine Tests in diesem Abgleich ausgeführt, kein APK-Go.

## CI-Blocker – 24.11.2026, 18:20 MEZ (Lauf #519)

- [Android-CI #519](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45436118213) auf `605f62c9845f1794ab17c4285a331d48851e012c` ist `failure`. [Jobs](https://api.github.com/repos/jochenkunkel/mvv-mobility-assistant/actions/runs/45436118213/jobs): `preflight` Job `138594255867` = `failure`, API meldet **0 Schritte**; alle fünf Folgejobs `skipped`. [Artefakte](https://api.github.com/repos/jochenkunkel/mvv-mobility-assistant/actions/runs/45436118213/artifacts): **0**. Das Diagnose-Upload-Step wurde somit nicht nachweislich ausgeführt. Der tatsächliche Auslöser bleibt unbekannt.
- **Entscheidungsgrenze:** Ein Testskriptfehler ist nicht belegt. Kein weiteres blindes Umstellen von Workflow, Signing oder Secrets. **Konkrete externe Prüfung:** Im Actions-UI für Job `138594255867` die Setup-/Runner-Zuweisungsmeldung ansehen; Repo-Actions-Einstellungen, Runner-Verfügbarkeit, Nutzungs-/Abrechnungsgrenzen und ggf. GitHub-Support anhand der Run-ID prüfen. Bei wieder verfügbaren Schritten erst dann das erste fehlgeschlagene Kommando isolieren.
- **Fachlicher nächster Schritt ohne CI-Abhängigkeit:** #13/#14: API-35-Emulator mit aktiver Route und drei akzeptierten GPS-Punkten; echte Orientation-Transitions und Spurkontinuität bei Fix-Ausfall/Rerouting. Bestehende Regressionstests sind ohne Ausführungsnachweis. **Kein APK-Go.**

# Mein Weg 2.0 – Entwicklungs- und Freigabeplan

## CI-Triage – 24.11.2026, 09:20 MEZ

- **Neu verifiziert:** [Android-CI #507](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45304391960), Job `138144525407`: `preflight=failure`, fünf weitere Jobs `skipped`. Der Job-Schritt-Endpunkt liefert `[]`, der Jobdatensatz `steps=null` und `logs_url=null`. Dies belegt **keinen** Skript-Exitcode und **keinen** bestimmten Runner-Fehler. Keine grüne CI und keine APK-Freigabe.
- **Diagnoseentscheidung:** Nicht weitere Änderungen an `preflight.sh` oder CI-Gates auf Verdacht. Zuerst in Actions-UI den fehlgeschlagenen Job öffnen und nach Setup-Job-/Runner-Zuweisungsfehlern und Annotations suchen. Falls weiterhin keine Schritte vorhanden sind: Actions-/Runner-Einstellungen, Abrechnung/Kontingente und GitHub-Status prüfen. Nur bei vorhandenen Schrittlogs zuerst den konkreten fehlschlagenden Befehl reproduzieren.
- **Unabhängige fachliche Arbeit:** #13 benötigt einen Instrumentierungstest mit *aktiver* Navigation und `ActivityScenario.recreate()` (Route, Ziel, Tab, GPS-Spur vor/nach Rotation); #14 benötigt JVM-Tests für Track-Lücken und ungültige Fixes. Diese Tests dürfen unabhängig von der CI-Triage auf einem eigenen Branch entwickelt werden; ohne ausführbaren Testnachweis nicht mergen oder zur Installation freigeben.
- **Zugriffsgrenze:** Andere Projekt-Chats sind nicht als vollständige Live-Verläufe zugänglich. Keine neuen Anforderungen aus unbestätigten Chat-Aussagen übernommen.

## Aktuelle Prioritäten – 24.11.2026, 02:20 MEZ

Dieser Abschnitt ergänzt die historischen Phasenstände unten; maßgeblich sind `main`, [PROJECT_STATUS.md](PROJECT_STATUS.md), [GPS-/Rotations-Testmatrix](GPS-ROTATION-REGRESSION-MATRIX.md) und die Issues.

1. **P0 – CI-Nachweis wiederherstellen:** Der zuletzt belegte Push-Lauf [#504](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45268631001) scheiterte im Preflight, Folgejobs wurden übersprungen. Jobschritte fehlen in der verfügbaren Antwort; ein Logabruf ergab `404 BlobNotFound`. Die Fehlerursache ist **unbekannt**. Über Actions-Weboberfläche Setup-/Runner-Logs, Actions-Berechtigungen und ggf. Kontingente prüfen; erst dann gezielt reparieren. Lokal die drei Preflight-Kommandos mit Exitcodes ausführen. Kein APK-Go.
2. **P0 – #13 Rotationsverlust:** In [LIFECYCLE-GPS-CODE-AUDIT](LIFECYCLE-GPS-CODE-AUDIT-2026-11-19.md) sind `dashboardJourney`, `walkingRoute`, `walkedTrack` und `selectedTab` als Compose-`remember`-Zustände dokumentiert. **Nächstes ausführbares Paket:** instrumentierten Test mit `ActivityScenario.recreate()` und aktiver Route/Track (ROT-01) erstellen, zunächst erwarteten Fehler belegen; dann einen klaren Navigation-Session-StateHolder mit definiertem Lifecycle implementieren. Keine ungetestete Bundle-Serialisierung komplexer Routen.
3. **P0 – #14 GPS-Spur:** Track und geplante Route getrennt halten. Reine JVM-Tests für GPS-01 bis GPS-05 (Fix-Akzeptanz, Lücken, Sprünge, Rerouting) vor UI-Änderung; anschließend echte Tracksegmente rendern, keine Verbindungslinien über Lücken. In `WalkingMiniMap` ist `walkedTrack` als Eingabe vorhanden, das belegt aber **nicht** deren korrekte Lebensdauer oder Zeichnung.
4. **P1 – Zeitpuffer, MVV und UX:** Erst nach den P0-Regressionsnachweisen dynamischen Puffer, MVV-Zielkoordinaten und Interaktion gegen bestehende Issues prüfen; keine neuen Behauptungen ohne Code-/Testnachweis.

**Stand dieser Prüfung:** `main` zuletzt `0c41be9`, elf offene Issues, keine offenen PRs; keine ausführbaren Tests in diesem Lauf. Andere Projekt-Chats sind nur über den vorhandenen Kontext zugänglich, nicht vollständig live. Diese Roadmap-Aktualisierung ist **kein** bestandener Build und keine Gerätefreigabe.


> **Aktueller Abgleich (16.11.2026):** Die Phasenstände und die Tabelle unten sind
> historische Planungs-Snapshots vom 15.11.2026, **kein aktueller Nachweis**
> des Repository-Zustands. Inzwischen existieren OSRM-Fußwegrouting,
> Abbiegeanweisungen, eine OSM-Minimap sowie erste Routengeometrie-Korrekturen
> in `main` (Commits `f38ef6e` und `5a40a25`). Das ist **implementiert**,
> aber ohne vollständige CI-, Screenshot- und Geräte-Abnahme **nicht freigegeben**.
> Verbindliche offene Fehler und Abnahmekriterien stehen in
> [CODE-REVIEW-2026-11-16.md](CODE-REVIEW-2026-11-16.md) und den
> [GitHub-Issues](https://github.com/jochenkunkel/mvv-mobility-assistant/issues).
> Insbesondere Phase 5 „echte Navigation offen“ bedeutet heute:
> *Prototyp vorhanden, Zuverlässigkeit und Freigabe offen*.

## Aktueller Arbeitsstand und Chat-Übergabe (16.11.2026)

**GitHub `main` ist die einzige verbindliche technische Quelle.** Andere Chats im
Projekt können auf denselben Code und diese Dokumentation Bezug nehmen; es
besteht jedoch **keine garantierte automatische Echtzeit-Synchronisation**
ihrer Nachrichten, internen Pläne oder parallelen Änderungen. Vor Änderungen
immer `main`, Issues und CI neu prüfen. Keine Chat-Aussage ersetzt einen
Commit oder Testnachweis.

**Nach dem ursprünglichen Audit auf `main` umgesetzt:**
- NAV-01: routenrelative Abbiegeauswahl mit Regressionstests
  (`f38ef6e`; Issue #2 geschlossen, Geräteabnahme weiterhin erforderlich).
- NAV-02: Segmentprojektion für die Kartenrichtung samt Unit-Tests
  (`5a40a25`; Issue #3 offen).
- DOC-01: historische Roadmap als Snapshot gekennzeichnet
  (`158a151`; Issue #10 offen).
- CI-01: Android-Lint bei jedem Push/PR statt nur beim Release
  (`fe7ee3b`; Issue #8 offen).
- LOC-01: monotone GPS-Freshness für zwischengespeicherte Positionen und Tests
  (`206e549`; Issue #6 offen).

**Nicht als abgeschlossen bestätigt:** NAV-03 (#4), TIME-01 (#5),
ARCH-01 (#7), TEST-01 (#9), PRIV-01 (#11), sowie die übrigen
Abnahmekriterien der oben genannten Teilfixes. Der Code-Review vom
16.11.2026 ist ein **historischer Audit-Befund**; seine damalige
Prioritätenliste darf nicht ungeprüft als aktueller Ticketstatus gelesen werden.

**Freigabestatus:** Für die oben genannten jüngsten Commits ist hier kein
vollständiger grüner CI-Lauf, Emulator-Screenshotvergleich oder realer
Gerätetest nachgewiesen. Deshalb keine pauschale Produktionsfreigabe.

Stand: 15.11.2026. **Ausführungsplan** zum verbindlichen Anforderungskatalog [COCKPIT-V2-PLAN.md](COCKPIT-V2-PLAN.md). Dieser Plan dokumentiert Vorgehen und Abnahmekriterien, keine Zusage autonomer Hintergrundentwicklung.

## Ziel und Arbeitsregeln
- Produktziel: Ein kompaktes, visuelles, zuverlässiges Drei-Tab-Cockpit (Start, Verbindungen, Meine Fahrt) mit minimaler Klickzahl.
- **Ein Arbeitspaket pro Commit/kleiner Commit-Gruppe**; Änderungen möglichst lokal und rücksetzbar.
- Vor jedem Paket: GitHub-HEAD, laufende Workflows und letzte Fehler prüfen; keine parallelen widersprüchlichen Änderungen.
- Pro Paket: implementieren → gezielte Tests → vollständige CI → Emulator-Screenshots → Sichtprüfung → Status und offene Risiken dokumentieren.
- **Grün bedeutet technisch geprüft, nicht automatisch UX-freigegeben.** APK erst nach CI und Sichtprüfung empfehlen.
- Bei fehlschlagenden Tests zuerst Fehler beheben. Kein „fertig“ ohne belegte Resultate.
- GitHub-Commits erfolgen nur bei aktiver Bearbeitung oder explizit eingerichteter Automation; kein unbelegtes Versprechen kontinuierlicher Hintergrundarbeit.

## Phase 0 – Baseline und Absicherung
**Arbeitspakete:** Bestehenden Build-Status des HEAD prüfen; Screenshot-Suite für Start, geöffnetes Start-&-Ziel-Modul, Verbindungen mit/ohne Treffer und Meine Fahrt vervollständigen; Testdaten von echtem Live-Betrieb unterscheiden. Screenshot-Sollzustände und bekannte Probleme festhalten.
**Abnahme:** Alle Tests grün und nachvollziehbare Screenshot-Artefakte; keine Regression beim bestehenden Routenabruf.
**Stand:** Bestehende CI-/Screenshot-Infrastruktur vorhanden; nach letztem Code-Commit neu zu verifizieren.

## Phase 1 – Automatischer Start (höchste Priorität)
**1A Kalender:** Android-Berechtigung beim ersten Start, Ablehnung/Wiederholung; automatisch gewählten Termin anzeigen; ganze Karte öffnet Auswahl; Wechsel setzt abhängige Route zurück. Test: Erlaubt/abgelehnt/kein Termin/Terminwechsel.
**1B Ziel:** Kalenderadresse als tatsächlicher Feldwert; asynchrones Lookup automatisch und genau einmal pro relevantem Ziel; eindeutigen Treffer übernehmen, Mehrdeutigkeit/Offline/Fehler zeigen; keine doppelte Adresse. Test: eindeutige/mehrdeutige/leere/ungültige Ziele, Race Conditions.
**1C Start:** Standort mit Berechtigung automatisch abrufen; fehlende Berechtigung, Timeout, deaktivierte Dienste und veraltete Position abfangen; „Standort aktualisieren“ nur bei Bedarf; optional manueller Start. Test: Erfolg/Fehler/Ablehnung/stale.
**1D Abschluss:** Wenn Daten vollständig, eine Primäraktion „Verbindung finden“; klarer Lade-/Fehlerzustand, keine doppelten Klickketten. Test: echter Ablauf und Fixture.
**Abnahme:** Mit vorhandenem Kalendertermin und erteilter Berechtigung keine separaten Adressprüfungs-/GPS-Pflichtklicks; Fehler bleiben korrigierbar.
**Stand:** Automatische Kalenderanfrage und antippbare Terminkarte in Commit `6b4471e7` implementiert, CI/UX noch nachzuweisen. Rest offen.

## Phase 2 – Echte Einstellungen
**2A:** Zahnrad öffnet klaren eigenständigen Settings-Bereich statt scheinbar leerem Panel; sinnvolle Navigation zurück.
**2B:** Zuhause, Gehgeschwindigkeit, Ankunftspuffer und unterstützte Linien-/Verkehrsmittelpräferenzen mit wirksamer Persistenz und Validierung.
**2C:** Berechtigungsstatus und Datenschutz transparent; nicht implementierte Sprache/Optionen nicht als wirksam darstellen.
**Abnahme:** Änderung → App-Neustart → Wert bleibt und beeinflusst entsprechende Funktion. Tests für Grenzwerte/Neustart.
**Stand:** Einige Preferences und Panel vorhanden; UX-Überarbeitung offen.

## Phase 3 – Verbindungs-Cockpit
**3A:** Einheitliches Kartenmodell: Abfahrt–Ankunft, Linie(n), Umstiege, Gehzeit, Losgehzeit, Zielzeit.
**3B:** Beste Verbindung hervorheben, Alternativen vergleichen; lange Details aufklappbar.
**3C:** Ergebnis-/Leer-/Fehler-/Ladezustände sauber trennen, Datum und Filter sichtbar; externe Google-Maps-Aktion sekundär.
**Abnahme:** Screenshots mit 0/1/mehreren Treffern und lange Linien-/Haltestellennamen; keine widersprüchlichen Texte.
**Stand:** Suchfunktion vorhanden; Kartendesign offen.

## Phase 4 – Fahrt-Dashboard
**4A:** Kachelraster für Fußweg (Meter/Minuten), Abfahrt, Losgehen, Ankunft; große Werte, kleine Labels, Icons.
**4B:** Statusmaschine „später“ / „bald losgehen“ / „jetzt losgehen“ / „unterwegs“ / „abgeschlossen“, ohne irreführendes „Jetzt“ bei Stunden Vorlauf.
**4C:** Sichtbarer Countdown anhand aktueller Zeit neu berechnen; geplante und geschätzte Angaben markieren.
**Abnahme:** Countdown und Statusübergänge mit kontrollierter Uhrzeit testen; Screenshots für unterschiedliche Zeitabstände.
**Stand:** Basis-Dashboard vorhanden; echtes Kachel- und Statuskonzept offen.

## Phase 5 – Verlässliche Live-Daten und optionale Navigation
**5A:** MVV-Datenquelle und Aktualisierungszeitpunkt explizit; regelmäßige Aktualisierung nur bei aktiver Ansicht, mit Fehler-/Offline-Fallback.
**5B:** Aktive Positionsaktualisierung nur mit Android-Berechtigung und klar erkennbarem Nutzungszustand; Gehstrecken-Geometrie vor meter- oder abbiegegenauer Live-Navigation.
**5C:** Batterie-, Datenschutz-, Hintergrund- und Lebenszyklusverhalten prüfen. Hintergrundtracking separat entscheiden, nicht stillschweigend aktivieren.
**Abnahme:** Nachweis, welche Werte live aktualisiert werden; keine als „live“ bezeichneten statischen Schätzwerte.
**Stand:** Derzeit überwiegend statische/geschätzte Wegdaten; echte Navigation offen.

## Phase 6 – Stabilisierung und Gerätefreigabe
**6A:** Android-Unit-/Instrumentierungs-/Emulator-Tests, MVV-Live-Probes und visuelle Vergleiche.
**6B:** Echter Test mit Kalendertermin, Standort, Verbindung, Fahrt; Ablehnung von Berechtigungen, offline, veraltete Daten, kleine Displays.
**6C:** Dokumentation, nachvollziehbare Versionsnummer/Artefakt, Installations-/Signaturhinweise; erst dann APK empfehlen.
**Abnahme:** Keine Blocker, alle CI-Jobs grün, Screenshots geprüft, konkrete Testanleitung für Nutzer.
**Stand:** Offen für die nächste UX-Version.

## Fortschrittsprotokoll (aktualisiert 15.11.2026)
**Ausführlicher Stand mit drei Wireframes:** [PROJECT-STATUS-2026-11-15.md](PROJECT-STATUS-2026-11-15.md). Die historischen Stand-Sätze oben dokumentieren den Planungszeitpunkt; die Tabelle hier ist der aktuelle Status.

| Phase | Status | Nachweis | Nächster Schritt |
|---|---|---|---|
| 0 Baseline | Technische CI vorhanden | 5/5 grün für `7afdfab3`, Lauf `43739947286` | Echte Screenshots mit Zielbild vergleichen |
| 1 Automatisierung | Weit fortgeschritten, Geräte-Abnahme offen | Kalender `6b4471e7`; Ziel `b0ef8030`; GPS `f78a0266`; Vordergrund-Updates `7afdfab3` | Berechtigungen, Fehlerfälle und Primäraktion prüfen |
| 2 Einstellungen | In Arbeit | Alle-Tabs-Settings `2a27794b`; Lauf `43744222066` bei Erfassung noch laufend | CI, Persistenz und Präferenzen |
| 3 Verbindungen | Offen | Basissuche vorhanden | Kompakte Karten und Leerzustände |
| 4 Fahrt-Cockpit | Offen | Basis-Dashboard vorhanden | Kacheln und Zeitstatus |
| 5 Live/Navigation | Teilgrundlage vorhanden | Foreground-Standortupdates `7afdfab3` | MVV-Refresh, echte Fußweg-Geometrie |
| 6 Freigabe | Offen | CI-Infrastruktur vorhanden | Visuelle Prüfung und echter Gerätetest |

## Kommunikationsstandard
- **WEITERMACHEN:** Paket abgeschlossen, Tests grün und nächstes Paket sinnvoll.
- **WARTEN:** Workflow läuft; Commit und URL nennen.
- **FEHLER BEHEBEN:** Fehler und konkrete Korrektur nennen; keine Freigabe.
- **TESTVERSION BEREIT:** CI grün, Screenshots geprüft, APK-Artefakt verifiziert; gezielte manuelle Testfälle nennen.
- Bei jeder Rückmeldung: Commit, CI-Status, tatsächlich umgesetzter Umfang und verbleibende Arbeit.

## Aktueller Nachtrag – 16.11.2026, 17:22 MEZ

> **Aktueller Stand statt historischer Momentaufnahme:** Die Phasenbeschreibungen und die Tabelle mit Stand 15.11.2026 oben bleiben als ursprüngliche Planung erhalten. Für den aktuellen Implementierungsstand sind [PROJECT_STATUS.md](PROJECT_STATUS.md), die neuesten Commits und die tatsächlichen GitHub-Actions-Läufe maßgeblich. Ein Commit belegt keine bestandene Prüfung.

| Bereich | Im Code / Repository nachgewiesen | Noch nicht nachgewiesen / offen |
|---|---|---|
| Verbindung und Navigation (Phasen 3/5) | Fußweg-Alternativen in Verbindungskarten (`205c5475`); koordinatenorientierte Fußnavigation und Unsicherheitskennzeichnung laut aktuellem Projektstatus | Echte MVV-Einstiegskoordinate/Bussteig, End-to-End-Navigation auf Gerät, eindeutige Zielerkennung (Issue #4) |
| GPS und Routenneuberechnung (Phase 5) | GPS-Filterung, Off-Route-Evidenz und Rerouting (`61b13706`); angenommener Track getrennt von Reroute (`9416b360`); Trackdarstellung (`685f7cee`) | Deterministische Regressionstests für GPS-Lücke, groben Netzwerk-Fix, Reroute und Track-Erhalt; Praxistest |
| CI und Freigabe (Phase 6) | CI-Diagnose-/Preflight-Fixes (`a8c9a656`, `af8de847`); Concurrency-Isolation (`6b2b55f`); statischer Concurrency-Regressionstest (`e514a12`), im Preflight eingebunden (`ebfc442`) | Erfolgreicher Workflow einschließlich Ausführung des neuen Guards auf aktuellem `main` nicht bestätigt; überlappende Actions-Läufe, Lint, Emulator, MVV-Live-Probe und APK-Artefakt separat nachweisen (Issue #8) |
| Dokumentationsqualität | Zentraler Status und Audit vorhanden | Veraltete Momentaufnahmen weiter eindeutig kennzeichnen und Phasen mit überprüfbaren Nachweisen aktualisieren (Issue #10) |

**Nächste priorisierte Schritte (Abgleich 16.11.2026, 23:19 MEZ):** (1) Tatsächlichen Actions-Push-Lauf auf aktuellem `main` einschließlich Preflight-Guard, Commit-SHA und Run-ID prüfen; die commitbezogene Workflow-Abfrage liefert nur PR-bezogene Läufe und kann einen Push-Erfolg nicht bestätigen. (2) Concurrency-Isolation mit überlappenden Release-/Push-Läufen praktisch validieren. (3) Deterministische GPS-Lücken-/Reroute-/Track-Erhalt-Regressionstests ergänzen. (4) Reale MVV-Einstiegskoordinaten und Bussteigzuordnung prüfen, anschließend S25-Geräteabnahme. **Keine APK-Freigabe ohne vollständige Nachweise.**


## 2026-11-29 09:19 CET – GPS boarding integration gate (#22)

**Verified against `main` HEAD `f70201f`:** `NavigationSessionViewModel.confirmBoarding(journey, stepIndex)` still sets only the legacy `confirmedBoarding` pair; `activeLegState` is not confirmed. `isBoardingConfirmed` likewise reads only the legacy pair. `activateNavigationLeg` exists but callers must explicitly select the current leg. The 08:25 commit added two tests for cancellation and journey replacement; those tests do not establish end-to-end integration. Do not migrate the GPS guard to `activeLegState.guardEnabled` before this mismatch is resolved.

**Next bounded implementation sequence:**
1. Define a stable selected-journey identity and validate `stepIndex` against `JourneyOption.steps`; derive transit eligibility from `!step.walking` (never trust a UI-supplied boolean). Preserve the existing Compose fixture that calls `confirmBoarding(journey, 0)` or migrate it deliberately.
2. Add a validated ViewModel boarding transition and test rejection of walking, out-of-range and wrong-journey confirmation. Keep legacy readers synchronized during migration; never allow confirmation for one journey to carry over to another with an equal index.
3. Wire deliberate leg activation in `MainActivity` before changing GPS guard, ride status or dashboard; test Bus A → walk → Bus B before and after B boarding, stale callbacks, journey change and rotation.
4. Execute JVM tests, lint, API-35 instrumentation and inspect the exact HEAD's Push CI and device evidence before any APK approval.

**Verification boundary:** The commit-workflow lookup for `f70201f` returned no PR-triggered runs, which says nothing about Push CI. Independently fetched Actions run [715](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/46210874389) has successful preflight and build-and-test jobs but skipped emulator, live-probe and release-acceptance jobs; it applies to older `4fb07a4`, not current HEAD. No tests were executed in this review. Open issues #21–#25 and PRs #26/#27 remain the relevant GitHub work queue. Main/Schedule full chat transcripts were not available; no undocumented requirements inferred. Signing/secrets unchanged; no APK install authorization.


## Abgleich 30.11.2026, 12:21 MEZ – Verifikations-Gate vor weiterer GPS-Integration

- **Live-Baseline:** `main` = `2883ae56c3a5bc205d44c394930b83e0c0b331c1` vor diesem Nachtrag; sechs offene Issues (#21–#25, #28), offene PRs #26/#27. README, PROJECT_STATUS, DECISIONS, CHAT-START, Standort-Risikoanalyse und Android-Workflow mit GitHub abgeglichen. Die historischen Phasen-Tabellen oben sind keine aktuelle Abnahme.
- **CI-Grenze:** `get_commit_combined_status(2883ae5)` ergab `statuses=[]`, `fetch_commit_workflow_runs(2883ae5)` ergab `workflow_runs=[]`; letzterer Endpunkt erfasst nur PR-Läufe. **Push-Actions-Status unbekannt**, nicht grün und nicht rot belegt. Push-Workflow führt Preflight, Unit-Tests, Debug-Build und Lint aus; API-35-Emulator, MVV-Live-Probes und Release-Gate sind nur bei Release-Dispatch/Tag vorgesehen. Für den aktuellen HEAD wurden keine JVM-/Android-Tests ausgeführt. Keine APK-Installationsfreigabe.
- **P0 #22:** Nicht anhand des angezeigten nächsten Schritts automatisch einen aktiven Busabschnitt bestätigen. Vor Guard-Umschaltung `MainActivity`-Callsites und `NavigationSessionViewModel` auf identische Journey-/Leg-Identität, validiertes Boarding, Callback-Generation und Rückkehr Bus A → Fußweg → Bus B prüfen. PR #27 nicht blind mergen.
- **P1 #28:** `chooseAll()` samt Regressionen ist vorbereitet, `CurrentLocationRepository.request()` noch nicht an die parallele GPS/NETWORK-Auswahl angebunden. Keine weitere reine Randfall-Testserie vor tatsächlicher Ausführung bestehender Tests. Erst nach #22-Integrationsprüfung Provider-Timeout/Exactly-Once/Lifecycle und Genauigkeitsanzeige umsetzen.
- **Nächster ausführbarer Schritt:** Exakten Push-Workflow-Lauf für HEAD über GitHub Actions/Run-API mit Run-ID, Job-Ergebnissen und Logs ermitteln; falls keine erfolgreiche Ausführung existiert, reproduzierbaren Testlauf auf exakt diesem SHA auslösen. Danach kleine #22-Integrationsänderung mit JVM-/API-35-Regression und erneuter CI-Prüfung. Bei unbekannten Gates keine Installation. Signing/Secrets bleiben unangetastet.
- **Projekt-Chats:** Vollständige Main-/Schedule-Verläufe waren nicht direkt zugänglich; ausschließlich verifizierbare Issues und Repository-Entscheidungen übernommen.

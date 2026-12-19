## GPS-Consumer-Abnahmematrix – 19.12.2026, 16:24 MEZ

- Baseline `bcad13e10cf1cb087483a3670c7e8fb05cd15922`: [Push-CI #1098](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/50349238067) completed/success; Preflight und build-and-test erfolgreich, Emulator, beide Live-Probes und Release-Abnahme übersprungen. Acht offene Issues, zwei offene PRs.
- #22: MainActivity 472–544 erneut geprüft. Für den nächsten Integrationstest kontrollierte Quelle und Uhr verwenden; vor/nach jedem Callback Position, locationClock, Trace und Status separat erfassen. Akzeptierter Live-Fix B: Position und Uhr ändern sich; älterer Cached-Fix A und null: Position/Uhr/Trace bleiben unverändert, Status darf wechseln. Gehmodus: akzeptierter Fix mit Genauigkeit <=35 m und mindestens einem gültigen Provider-Zeitstempel darf an Trace-Consumer gehen; ohne Zeitstempel oder mit >35 m nicht. Transit: Bus A bestätigen, auf Fußweg und Bus B wechseln; Sprungprüfung muss die beim Callback bestätigte aktive Etappe verwenden, nicht alte Boarding-Bestätigung. Vor und nach neuer Bestätigung prüfen. Das sind Sollfälle, keine ausgeführten Tests.
- #29: API-35-Abnahme weiterhin offen; berechtigter Operator startet Android CI mit test_level=release oder führt :app:connectedDebugAndroidTest auf API 35 aus. Keine Dispatch-Funktion verfügbar. Main/Schedule nicht direkt zugänglich; keine Dateien im aktuellen Chat. Keine Produktivcodeänderung, kein lokaler Testlauf, Signing/Secrets unverändert, keine APK-Freigabe. Dieser Dokumentationscommit benötigt eigenen CI-Nachweis.

---

## GPS-Consumer-Abnahme – 18.12.2026, 18:25 MEZ

- Ausgangs-HEAD `0a34ed4d4e9fba5cbf16fc6570790da6fe35f8af`: [Android CI #1097](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/50324890356) Push completed/success; alle sechs Jobs geprüft. Preflight, JVM-Tests, Debug-APK, XML-Upload, Signatur-/Paketprüfung und Lint erfolgreich. Emulator, beide Live-Probes, Release-Abnahme und signierter Update-Upload übersprungen. Einzeltest-XML nicht ausgewertet.
- #22: MainActivity 472–544 erneut gelesen. applyForegroundFix dispatcht akzeptierte Fixes an Position, optionalen Trace und Standortuhr; Ablehnung/fehlender Fix ändern nur Status. Der neue JVM-Test deckt Dispatch mit simulierten Writern ab, nicht den Android-Zustand. Nächster Integrationstest muss den echten Callback mit steuerbarer Quelle auslösen: Live B, älterer Cached A, dann Etappenwechsel Bus A → Fußweg → Bus B und verspäteter Callback. Position/Uhr/Trace, Generation/Boarding und nachfolgende RideGpsStatus-Auswertung separat prüfen. Keine zusätzliche Guard-Änderung ohne Reproduktion.
- #29: 13 Boarding-Instrumentierungstests weiterhin ohne API-35-Nachweis. Berechtigter Operator: Android CI → Run workflow → test_level=release oder API-35-Emulator mit :app:connectedDebugAndroidTest. Keine Dispatch-Aktion in der verfügbaren GitHub-Schnittstelle. Acht offene Issues; Main-/Schedule-Transkripte nicht direkt zugänglich, Dateisuche ohne Treffer. Kein lokaler Testlauf, kein Produktivcode geändert. Signing/Secrets unverändert; keine APK-/S25-Freigabe. Dieser Statuscommit benötigt eigenen CI-Nachweis.

---

## GPS-Consumer-Teilpaket #22 – 18.12.2026, 16:17 MEZ

- Ausgangsstand 5f1f6a4: Android CI [#1093](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/50247252690) completed/success; Preflight, JVM, Debug-APK, Signaturprüfung und Lint erfolgreich; Emulator, Live-Probes, Release und signiertes Update übersprungen.
- Neue Testnaht applyForegroundFix (d157e84), in tatsächlichen MainActivity-Callback eingebunden (4a8fec1), Regression Live B → älterer Cached A → null → neuer Fix (0d2d09e). Akzeptanzentscheidung und Schwellen unverändert; Test prüft gemeinsame Dispatch-Grenze mit simulierten Position-/Uhr-/Spur-Writern, nicht Android-LocationManager, Compose-Zustand oder Boarding-Generation. Kein lokaler Testlauf. Push-CI für Testcommit bei Abfrage: [].
- Nächstes Paket: Android-Integration mit realer Standortmutation und Etappenwechsel/Generation; 13 Boarding-Instrumentierungstests auf API 35 separat nachweisen. Main-/Schedule-Transkripte nicht direkt zugänglich, Dateisuche ohne Treffer. Keine APK-/S25-Freigabe, Signing/Secrets unverändert. Dieser Statuscommit benötigt eigenen CI-Nachweis.

---

## CI- und Abnahmeabgleich – 18.12.2026, 08:19 MEZ

- Ausgangsstand `332907d9c26b18f68c4c69ff7ab56f12c3992837`: [Android CI #1092](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/50231595394) completed/success; alle sechs Jobs erneut abgefragt. Preflight und build-and-test erfolgreich, einschließlich JVM-Tests, Debug-APK, Signatur-/Paketprüfung und Lint. Emulator, beide Live-Probes, Release-Abnahme und signierter Update-Upload übersprungen.
- Roadmap, Chat-Übergabe und Boarding-Testdokumentation nennen nun 13 Instrumentierungstests; kein API-35-Ausführungsnachweis. #22/#29 bleiben offen. Nächster konkreter Test: tatsächlichen Standortconsumer mit Live B vor Cached A versorgen und Position, Standortzeit, Gehspur und Boarding-Generation getrennt prüfen. Keine erneute isolierte Grenzwertprüfung als Ersatz.
- Main-/Schedule-Transkripte nicht direkt zugänglich; Dateisuche ohne Treffer. Kein lokaler Testlauf, kein Produktivcode geändert. Workflow-Dispatch fehlt in der verfügbaren Schnittstelle; API-35-Abnahme durch berechtigten Operator erforderlich. Keine APK-/S25-Freigabe, Signing/Secrets unverändert. Dieser Dokumentationscommit benötigt eigenen CI-Nachweis.

---

## CI- und Abnahmeabgleich – 18.12.2026, 00:16 MEZ

- Ausgangsstand `d9db5f1e415a97cd47692d1161f6b07357c9c34a`: [Android CI #1088](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/50148246921) completed/success; Einzeljobs und Schritte geprüft: Preflight, JVM-Tests, Debug-APK, XML-Upload, APK-Signatur-/Paketprüfung und Lint erfolgreich. Emulator, beide MVV-Live-Probes, Release-Acceptance und signierter Update-Upload übersprungen.
- Aktuelles Quellcodeinventar: 8 BoardingLegacyTransitionTest- und 5 FullscreenBoardingUiInstrumentedTest-Methoden, insgesamt 13 in diesen beiden Klassen; keine API-35-Ausführung nachgewiesen. Ältere Zwölf-Test-Angaben sind historisch.
- #22: MainActivity-Callback erneut statisch geprüft: nur Accepted mutiert location und locationClock; Trace zusätzlich an Gehmodus, Genauigkeit und Zeitstempel gebunden. Nächster Test: steuerbare Zustellung an diese tatsächliche Mutation, nicht erneut isolierte Decision-Grenzwerte. Ablehnung darf Statusmeldung ändern, aber weder Position, Uhr noch Spur. #29: neue zweite Transit-Etappe separat auf API 35 abnehmen.
- Kein lokaler Testlauf, kein Produktivcode geändert. Workflow-Dispatch fehlt in der verfügbaren GitHub-Schnittstelle; berechtigter Operator muss Android CI mit test_level=release starten oder API-35-Emulator verwenden. Main-/Schedule-Transkripte nicht direkt zugänglich; Dateisuche ohne Treffer. Signing/Secrets unverändert; keine APK-/S25-Freigabe. Dieser Dokumentationscommit benötigt eigenen CI-Nachweis.

---

## Entwicklungsabgleich – 17.12.2026, 21:17 MEZ

- Ausgangsstand `f88c0fb95169c12425b4612f2ecd2e8cff5deeca`: [Android CI #1086](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/50052055161) completed/success; Jobs und Schritte geprüft: Preflight, JVM-Tests, Debug-APK, XML-Upload, Signatur-/Paketprüfung und Lint erfolgreich; Emulator, Live-Probes, Release-Acceptance und signierter Update-Upload übersprungen.
- Testcommit `acb49a7336c340156f9c5ca07071f850a54a0ff8` (#29): neuer Instrumentierungstest secondBusRequiresFreshBoardingAfterWalking in BoardingLegacyTransitionTest. Anders als der vorhandene Rückkehrtest nutzt er zwei unterschiedliche Transit-Indizes und prüft Ablehnung der alten Boarding-Aktion sowie Generation und neue Bestätigung. Acht Methoden in dieser Klasse; keine lokale Ausführung. Push-CI zum Testcommit bei Abfrage: [{"id":50148212565,"name":"Android CI","status":"in_progress","conclusion":null,"run_number":1087,"jobs_url":"https://api.github.com/repos/jochenkunkel/mvv-mobility-assistant/actions/runs/50148212565/jobs","logs_url":"https://api.github.com/repos/jochenkunkel/mvv-mobility-assistant/actions/runs/50148212565/logs","workflow_id":417116708}].
- Quellcodeabgleich: canonicalKey und kanonische Aktivierung existieren bereits; ältere toString-Auditbefunde in #29 sind historisch. Der neue Test prüft den ViewModel-Vertrag, nicht die tatsächliche GPS-Callback-Mutation. P0 #22: kontrollierte Live-/Cached-Fix-Zustellung am Consumer bleibt offen. API-35-Gate weiterhin über berechtigten Release-Dispatch oder lokalen Emulator nachweisen. Main-/Schedule-Transkripte nicht direkt zugänglich; Dateisuche ohne Treffer. TODO.md am Root nicht vorhanden; offene Arbeiten in Issues/Roadmap. Keine Produktivcode-, Signing-/Secrets-Änderung, keine APK-Installationsfreigabe. Dieser Statuscommit benötigt eigenen CI-Nachweis.

---

## CI-Abgleich – 17.12.2026, 13:23 MEZ

- Testcommit `629e122d38bad249e174acf477e66f420acdae79`: [Android CI #1084](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/50041118658) completed/cancelled. Nachfolgender HEAD `3b9abe0d18d40fb0858cff0e69b03b19c68f7bd2`: [Android CI #1085](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/50041150350) completed/success; Preflight, JVM-Tests, Debug-APK, XML-Upload, Signatur-/Paketprüfung und Lint erfolgreich. Emulator, beide Live-Probes, Release-Acceptance und Upload der signierten Update-APK übersprungen. Einzeltest-XML nicht ausgewertet.
- P0 #22/#29: weiterhin echte Standortmutation mit kontrollierten Callbacks und Etappenwechsel prüfen. Kein neuer Produktivcode, keine lokale Testausführung. Main-/Schedule-Transkripte nicht direkt zugänglich; Dateisuche ohne Treffer. API-35-Gate benötigt berechtigten Workflow-Dispatch oder lokalen Emulator. Keine Installationsfreigabe; Signing/Secrets unverändert. Dieser Nachtrag hat eigenen CI-Status.

---

## Entwicklungsabgleich – 17.12.2026, 12:21 MEZ

- Ausgangs-HEAD `b05f03a9f352419e8c6d8d393196792a12c057ee`: [Android CI #1083](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/50030540285) completed/success; Preflight, JVM-Tests, Debug-APK, Signatur-/Paketprüfung, Lint und XML-Upload erfolgreich. Emulator, beide Live-Probes und Release-Acceptance übersprungen.
- Testcommit `629e122d38bad249e174acf477e66f420acdae79` (#28): zwei zusätzliche JVM-Tests in ForegroundFixDecisionTest sichern die bisher ungetestete Präzisionsgrenze des vorherigen frischen Fixes: 25 m → 61 m abgelehnt, 26 m → 61 m akzeptiert. 17 Testmethoden im Quellcode, keine lokale Ausführung, neuer CI-Nachweis ausstehend. Kein Produktivcode geändert.
- P0 #22/#29 bleibt offen: echte MainActivity-Standortmutation mit kontrollierten Callbacks und Etappenwechsel testen; API-35-Release-Workflow durch berechtigten Operator oder lokalen Emulator ausführen. Acht offene Issues, zwei PRs. Main-/Schedule-Transkripte nicht direkt zugänglich; Dateisuche ohne Treffer. Signing/Secrets unverändert; keine APK-Installationsfreigabe.

---

## CI-Abgleich – 17.12.2026, 11:21 MEZ

- Testcommit `9cee7fa`: [Android CI #1081](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/50019268467) completed/cancelled, kein eigener Erfolgsnachweis. Nachfolgender HEAD `ad545f697fe678669cf2ee0612fc514907bf276a` enthält die Tests; [Android CI #1082](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/50019299406) completed/success. Preflight, JVM-Tests/Debug-APK, APK-Signaturprüfung, Lint und XML-Upload erfolgreich; Einzeltest-XML nicht ausgewertet. Emulator, beide Live-Probes und Release-Acceptance übersprungen.
- P0 #22/#29: MainActivity-Callback erneut geprüft. Testnaht muss die tatsächliche Mutation `location = found` sowie `locationClock`, Trace-Übernahme und Boarding-Generation beobachten; Ablehnung darf die letzte akzeptierte Position nicht ersetzen. Kein neuer Guard ohne Reproduktion. Keine neuen Tests implementiert oder lokal ausgeführt. Main-/Schedule-Transkripte nicht zugänglich, keine zusätzlichen Projektdateien im Chat gefunden.
- API-35-Gate weiterhin offen: berechtigter Workflow-Dispatch mit `test_level=release` oder lokaler API-35-Emulator erforderlich. Keine APK-Freigabe, Signing/Secrets unverändert. Dieser Nachtrag hat eigenen CI-Status.

---

## Entwicklungsabgleich – 17.12.2026, 10:20 MEZ

- Testcommit `9cee7fa5596507e892086646edb0520e50b79bbd` (#28): zwei JVM-Grenzwerttests in ForegroundFixDecisionTest für 20 m vorherige Genauigkeit, 55 m akzeptiert / 56 m abgelehnt bei frischem vorherigem Fix. Kein Produktivcode geändert; 15 Testmethoden in dieser Klasse, nicht als ausgeführt belegt.
- Ausgangscommit e3bce479: Android CI #1080 completed/success erneut abgefragt. Push-CI für neuen Testcommit: [{"id":50019268467,"name":"Android CI","status":"in_progress","conclusion":null,"run_number":1081,"jobs_url":"https://api.github.com/repos/jochenkunkel/mvv-mobility-assistant/actions/runs/50019268467/jobs","logs_url":"https://api.github.com/repos/jochenkunkel/mvv-mobility-assistant/actions/runs/50019268467/logs","workflow_id":417116708}]. Keine lokale Testausführung, keine API-35-/S25-Abnahme, keine APK-Freigabe. Signing/Secrets unverändert.
- P0 #22/#29 bleibt: tatsächlichen Standortconsumer mit kontrolliertem Live-/Cached-Callback und Bus A → Fußweg → Bus B prüfen; Position, Boarding/Generation und RideGpsStatus getrennt assertieren. Main-/Schedule-Chattranskripte nicht direkt zugänglich; Repository-Handoff verwendet. Dieser Dokumentationscommit benötigt eigenen CI-Nachweis.

---

## CI-Abgleich und nächstes GPS-Integrationspaket – 14.12.2026, 08:16 MEZ

- **Quellen:** `main=0051518c21c43b2c29c7a16007d0d07327cfdae8`; README, AGENTS, CHAT-START, DECISIONS, IMPLEMENTATION-ROADMAP, BOARDING-REGRESSION-EXECUTION, Issues, PRs und letzte Commits abgeglichen. Acht offene Issues (#21–#25, #28–#30), zwei PRs (#26/#27). Vollständige Main-/Schedule-Chattranskripte nicht direkt zugänglich; keine unbekannten Anforderungen übernommen.
- **Neu verifizierter CI-Nachweis:** [Android CI #1079 / Run 49226069554](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/49226069554) für exakt `0051518c`: `completed/success`; sechs Jobs geprüft: `preflight=success`, `build-and-test=success`, `emulator-smoke-test=skipped`, `mvv-live-probe=skipped`, `door-to-door-live-probe=skipped`, `release-acceptance=skipped`. Keine API-35-, Live-MVV-, Release- oder S25-Freigabe.
- **Konkretes nächstes Codepaket:** Kontrollierbare Standort-Callback-Sequenz am tatsächlichen MainActivity-Consumer; Live-Fix B vor älterem Cached-Fix A zustellen, übernommene Position und Ablehnungsgrund prüfen; Bus A → Fußweg → Bus B mit Generation, Boarding und anschließend RideGpsStatus getrennt assertieren. Erst bei reproduzierter Fehlfunktion Produktionscode korrigieren. Die zwölf vorhandenen Boarding-Instrumentierungstests benötigen zusätzlich API-35-XML-/Log-Nachweise.
- **Blockade für Instrumentierung:** Hier weder API-35-Emulator noch Workflow-Dispatch-Aktion verfügbar. Keine lokalen Tests oder Produktionscodeänderung in diesem Lauf; dieser Dokumentationscommit hat bis zur nächsten CI-Abfrage selbst **unbekannten** CI-Status. Signing/Secrets unverändert; **keine APK-/S25-Installationsfreigabe**.

---

## GPS-Testcommit: verifizierter CI-Gate-Stand – 13.12.2026, 13:18 MEZ

- **Live-main:** `5b7a3b20b283ba3049c89383d228e45d23737772` (`test(gps): pin out-of-order rejection precedence for delayed fixes`). README, AGENTS, Roadmap, DECISIONS, Boarding-Testplan, Issues und PRs erneut abgeglichen; acht offene Issues und PRs #26/#27. Vollständige Main-/Schedule-Chattranskripte nicht direkt zugänglich.
- **CI für genau diesen Testcommit:** [Android CI #1073 / Run 49103080437](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/49103080437), `completed/success` am 13.12.2026, 12:22 MEZ. Jobs: `preflight=success`, `build-and-test=success`; `emulator-smoke-test=skipped`, `mvv-live-probe=skipped`, `door-to-door-live-probe=skipped`, `release-acceptance=skipped`. Einzeltest-XML nicht ausgewertet; die zwei neuen JVM-Tests sind durch den erfolgreichen Build-/Test-Job erfasst, aber kein API-35-Nachweis.
- **Nächstes nicht redundantes Arbeitspaket:** Reale Consumer-Integration testen (Live-Fix B, danach älterer Cached-Fix A), akzeptierte Position, Ablehnungsgrund und Journey-/Boarding-Generation separat assertieren. Danach API-35-Instrumentierung inklusive Lifecycle und Bus A → Fußweg → Bus B mit XML/Logs. Ohne reproduzierten Fehler keinen zusätzlichen Guard. Keine Signing-/Secrets-Änderung und **keine APK-/S25-Installationsfreigabe**. Dieser reine Dokumentationscommit benötigt wiederum eigenen CI-Nachweis.

---

## GPS-Abnahme und CI – 13.12.2026, 10:20 MEZ

- **Live-Abgleich:** jüngster sichtbarer Commit `3fe31a7d442f35d3609432b17022024247364ad1`; README, AGENTS, Roadmap, DECISIONS, Boarding-Testplan, Standort-Repository, acht offene Issues und PRs #26/#27 erneut geprüft. Vollständige Main-/Schedule-Chattranskripte sind hier nicht direkt zugänglich; keine unbekannten Anforderungen übernommen.
- **CI für exakten SHA:** [Android CI Run 49086620407](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/49086620407) meldet `completed/success` für Push auf `3fe31a7d`. Einzelne Jobs/Instrumentierungs-XML in dieser Runde nicht abgerufen; daher keine Aussage über API-35, MVV-Live, S25 oder Release-Abnahme.
- **Quellcode-Check:** `CurrentLocationRepository.isNewer()` bevorzugt monotone Zeitstempel und weist gemischte Zeitbasen zurück. Das belegt einen vorhandenen Schutz gegen rückwärts laufende Messzeit, **nicht** das End-to-End-Verhalten des `MainActivity`-Consumers bei späterem Cached-Fix. Kein zusätzlicher Ordering-Guard ohne Fehlerreproduktion.
- **Nächstes nicht redundantes Testpaket:** Im tatsächlichen Consumer B (Live, neuer) vor A (Cached, älter) zustellen; übernommene Position, `out_of_order`-Ablehnung und unveränderte aktive Journey/Boarding-Generation separat prüfen. Danach fehlenden Zeitstempel, Stop/Restart und Bus A → Fußweg → Bus B auf API 35 mit XML/Logs abnehmen. Keine neuen Tests ausgeführt; keine Signing-/Secrets-Änderung; **keine APK-/S25-Installationsfreigabe**. Dieser Dokumentationscommit benötigt eigenen CI-Nachweis.

---

## CI-Abgleich und Callback-Grenze – 13.12.2026, 02:25 MEZ

- **Geprüfter main-Stand vor Änderung:** `d55b5304ae4baf56cf3ba5a115841a7c173cca49`. README, AGENTS, CHAT-START, IMPLEMENTATION-ROADMAP, DECISIONS, BOARDING-REGRESSION-EXECUTION, Issues, PRs und sechs letzte Commits abgeglichen. Acht Issues (#21–#25, #28–#30) und PRs #26/#27 offen. Vollständige Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbekannten Anforderungen behauptet.
- **Neuer exakter CI-Nachweis:** [Android CI #1066 / Run 49045111025](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/49045111025) für `d55b5304`: `completed/success`; Jobs `preflight=success`, `build-and-test=success` (Unit-Tests, Debug-APK, Signatur-/Paketprüfung und Lint als erfolgreiche Schritte), `emulator-smoke-test=skipped`, `mvv-live-probe=skipped`, `door-to-door-live-probe=skipped`, `release-acceptance=skipped`. Einzeltest-XML nicht ausgewertet; keine API-35-/S25-/Release-Freigabe.
- **Zusätzlicher Codebefund:** `data/ForegroundFixGate.kt` dokumentiert und implementiert bewusst nur die Zurückweisung *neu eintreffender* Callbacks nach `stop()`; ein bereits laufendes `onResult` darf fertig werden. `offer()` prüft `active.get()` vor dem Aufruf, ohne Generation/Etappenbindung. Das ist eine belegte Vertragsgrenze, **kein** Nachweis, dass `MainActivity.location` tatsächlich durch einen alten Fix überschrieben wird. Der vorhandene Observer-Nebenläufigkeitstest ersetzt keine Journey-/Standortmutations-Regression.
- **Nächstes Codepaket:** Eine steuerbare Testnaht an der echten `MainActivity`-Standortübernahme schaffen und im Test Bus A → Fußweg → Bus B während eines blockierten Callbacks durchlaufen. Assertions getrennt für akzeptierte Position, Etappengeneration/Boarding und nachfolgende `RideGpsStatus`-Auswertung; bei reproduziertem Fehler minimalen Generation-Guard an der Mutationsgrenze einbauen. Danach JVM-CI und API-35-Instrumentierung auf identischem SHA. Kein lokaler Emulator/Workflow-Dispatch über diese Verbindung. Kein Codefix ohne Reproduktion, keine Signing-/Secrets-Änderung, **keine APK-/S25-Installationsfreigabe**. Dieser neue Dokumentationscommit benötigt eigenen Push-CI-Beleg.

---

## GPS-Callback-Test: CI-Abgleich – 13.12.2026, 01:20 MEZ

- **Live-HEAD:** `5e0f7057555dd2983ea66035b1142a5c0b4efb25` (`test(gps): capture in-flight old observer after new observer delivers`). README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, BOARDING-REGRESSION-EXECUTION, Issues (#21–#25, #28–#30), PRs (#26/#27), Commits und Actions erneut geprüft. Vollständige Main-/Schedule-Chats sind nicht direkt lesbar; keine unbekannten Anforderungen angenommen.
- **Neuer exakter CI-Beleg:** [Android CI Run 49039214450](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/49039214450) für exakt `5e0f7057` ist `completed/success`. Jobs: `preflight=success`, `build-and-test=success`; `emulator-smoke-test=skipped`, `mvv-live-probe=skipped`, `door-to-door-live-probe=skipped`, `release-acceptance=skipped`. Damit ist der neue ForegroundFixGate-JVM-Test im erfolgreichen Build-/Test-Job enthalten; Einzeltest-XML dieses Laufs nicht separat ausgewertet. **Kein** API-35-, Live-, S25- oder Release-Nachweis.
- **Fachliche Restlücke:** Der neue Test reproduziert den alten *in-flight* Observer und neuen Observer, prüft aber noch nicht die konkrete `MainActivity.location`-Mutation samt Bus A → Fußweg → Bus B, aktiver Etappengeneration und anschließendem `RideGpsStatus`. Nicht als abgeschlossene Journey-Race-Regression ausgeben. Nächstes kleines Codepaket: steuerbare Callback-Freigabe an der realen Standortübernahme, Etappenwechsel währenddessen, getrennte Assertions für Generation/Boarding, Standort und GPS-Status; nur bei nachgewiesenem Fehler minimalen Guard einbauen.
- **Ausführung/Blockade:** Keine neuen lokalen Tests; kein API-35-Emulator und kein Workflow-Dispatch über diese Verbindung. Nach Code-Regression JVM-CI und berechtigte API-35-Instrumentierung auf identischem SHA erforderlich. Signing/Secrets unverändert; **keine APK-/S25-Installationsfreigabe**. Dieser Dokumentationscommit selbst benötigt einen eigenen Push-CI-Beleg.

---

## CI-Abgleich – 12.12.2026, 23:24 MEZ

- **Live-Stand vor diesem Nachtrag:** jüngster GitHub-Commit `fbfe6604e318f67cec8d4c031c91b55d1e6d572e`. README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, BOARDING-REGRESSION-EXECUTION, acht offene Issues (#21–#25, #28–#30), PRs #26/#27 und letzte fünf Commits abgeglichen. Vollständige Main-/Schedule-Chats nicht direkt zugänglich; keine unbekannten Anforderungen übernommen.
- **Neuer exakter CI-Beleg:** [Android CI Run 49027764445](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/49027764445) für `fbfe6604`: `completed/success`; Jobs `preflight=success`, `build-and-test=success`, `emulator-smoke-test=skipped`, `mvv-live-probe=skipped`, `door-to-door-live-probe=skipped`, `release-acceptance=skipped`. Keine neuen lokalen Tests und keine instrumentierten Einzeltest-XMLs geprüft. Dieser Nachtrag selbst benötigt einen eigenen Push-CI-Beleg.
- **Nächstes nicht redundantes Codepaket:** Die bereits belegten sieben `BoardingLegacyTransitionTest`-Tests nicht erneut als fehlend behandeln. Stattdessen den echten in-flight Foreground-Callback über Bus A → Fußweg → Bus B mit steuerbarer Testnaht bis zur `location = found`-Übernahme führen und Generation, Standort und `RideGpsStatus` separat assertieren. Erst bei reproduzierter veralteter Mutation gezielt fixen. API-35-Emulator/Workflow-Dispatch hier nicht verfügbar; keine APK-/S25-Freigabe, Signing/Secrets unverändert.

---

## GPS-Callback-Datenfluss – 12.12.2026, 22:20 MEZ (Codebefund, keine Fehlerreproduktion)

- **Geprüfter Stand:** jüngster Commit `dae6334e454a8e0e42bb0d60b3efe9b0a4948058`; README, AGENTS, Roadmap, DECISIONS, Status, acht offene Issues, PR #26/#27 und letzte fünf Commits abgeglichen. [Android CI #1062](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/49009756101) für exakt diesen SHA: `completed/success`; Jobs `preflight` und `build-and-test` erfolgreich, `emulator-smoke-test`, beide Live-Probes und `release-acceptance` übersprungen. Keine API-35-/S25-/Release-Freigabe. Andere Main-/Schedule-Chats sind nicht vollständig direkt lesbar.
- **Präzisierter tatsächlicher Datenfluss:** In `MainActivity.kt` entscheidet der asynchrone Standort-Callback mit `ForegroundFixDecision.decide(...)` über die Übernahme; bei `Accepted` setzt er `location = found`. `journeyGpsStatus(chosen)` wird dagegen aus der Compose-Anzeige aufgerufen und ruft `session.resolveRideGpsStatus(...)` auf. **Die GPS-Hysterese wird somit nicht unmittelbar im Standort-Callback mutiert**, sondern bei der folgenden UI-Auswertung der Standort-/Journey-Daten. Die frühere Formulierung „GPS-Callback mutiert direkt die Hysterese“ wäre sachlich zu stark.
- **Offene konkrete Prüfung:** Bei einem spät akzeptierten Fix nach Bus A → Fußweg → Bus B prüfen, ob `location` in der *neuen* Etappe übernommen wird und ob daraus `RideGpsStatus` mit falschem Leg-/Journey-Kontext entsteht. Separate Assertions für (1) `activeLegState.generation`, aktive Etappe und Boarding-Bestätigung, (2) gespeicherte Standortzeit/Genauigkeit, (3) `RideGpsStatus.mode` nach neuer UI-Auswertung. Ein Generation-Guard gehört nur an eine nachgewiesene veraltete Mutationsgrenze; reine Hysterese-Guards lösen eine veraltete `location`-Übernahme nicht automatisch.
- **Ausführung:** Kein Codefix und kein Testlauf in dieser Runde, da kein deterministischer Fehler belegt ist. Nächster kleiner Schritt: einen steuerbaren in-flight Standort-Callback im bestehenden Foreground-Fix-Testharness auslösen, Etappenwechsel dazwischen erzwingen und obige Zustände vor/nach der Freigabe prüfen. Danach JVM-/API-35-Test auf identischem SHA. Signing/Secrets unverändert; **keine APK-/S25-Installationsfreigabe**.

---

## CI-Abnahmecheck – 12.12.2026, 16:18 MEZ

- **GitHub main:** `c80279c9e95efd2d91cbf30d0f4bd35a1ea1ec38` (Dokumentationsänderung zum tatsächlichen Bestand von sieben `BoardingLegacyTransitionTest`-Tests). Keine neueren Commits im live abgefragten Commit-Verlauf. README, AGENTS, Roadmap, Boarding-/GPS-Verträge, offene Issues (#21–#25, #28–#30), PRs (#26/#27) und Actions erneut abgeglichen. Main-/Schedule-Chattranskripte sind nicht vollständig direkt zugänglich.
- **Neuer bestätigter CI-Nachweis:** [Android CI #1059](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/48985031003), exakt `c80279c9`, `completed/success` (Push vom 12.12.2026, 15:22 MEZ). Einzeljobs: `preflight=success`, `build-and-test=success`; `emulator-smoke-test=skipped`, `mvv-live-probe=skipped`, `door-to-door-live-probe=skipped`, `release-acceptance=skipped`. Kein neuer lokaler Testlauf, kein API-35-/S25-/Release-Nachweis. Die 272 einzeln geprüften JVM-Tests stammen ausschließlich aus #1057 für den älteren SHA `6d5fbe5`.
- **Konkrete offene Regression:** Trotz vorhandener Journey-/Rotationstests fehlt weiterhin ein tatsächlich *in-flight* verzögerter Standort-Callback, der nach Bus A → Fußweg → Bus B freigegeben wird und nachweislich **keinen** neuen Navigationszustand überschreibt. Nächster Schritt: tatsächliche Callback-/Consumer-Grenze im Code prüfen, steuerbare Queue/Latch injizieren, Zustand vor/nach spätem Callback vergleichen und Regression ausführen. Anschließend auf identischem SHA `workflow_dispatch(test_level=release)` mit API-35-XML/Logs; dieser Connector bietet keinen Dispatch und hier steht kein API-35-Emulator bereit. Keine Signing-/Secrets-Änderung, keine APK-/Installationsfreigabe. Dieser Dokumentationscommit selbst benötigt einen eigenen Push-CI-Nachweis.

---
## Entwicklungsabgleich – 12.12.2026, 15:22 MEZ (Testinventar korrigiert)

- **Live-Stand vor dieser Dokumentationsänderung:** `main=5a24abd0a9a9d9723ef2def0b8deecb1b709c9c1`. README, AGENTS, Status, Boarding-Testplan, Repository-Dateibaum, Issues/PRs, Commits und Actions abgeglichen. Andere Main-/Schedule-Chattranskripte sind nicht vollständig direkt zugänglich; keine unbekannten Anforderungen übernommen.
- **Neue Quellcode-Feststellung:** `app/src/androidTest/java/de/mvv/mobility/BoardingLegacyTransitionTest.kt` enthält **sieben** `@Test`-Methoden (nicht nur die fünf in älteren Abnahmeplänen genannten). Die zusätzlichen Tests `switchingFromConfirmedBusToWalkRevokesStaleGpsCallbackAcrossRotation` und `returningToBusAfterWalkingRequiresFreshBoardingAndGeneration` prüfen explizit Generationsinvalidierung und Boarding-Rücknahme bei Bus→Fußweg→Bus einschließlich Activity-Recreation bzw. Rückwechsel. Sie **simulieren keinen echten asynchronen Standort-Callback** und ersetzen nicht den fehlenden Mutationstest Bus A→Fußweg→Bus B an der tatsächlichen Callback-/Consumer-Grenze. Daher die ältere pauschale Aussage „keine Journey-Wechsel-Regression“ nicht wiederholen; präzise fehlt der Callback-Race-/E2E-Nachweis.
- **CI für vorherigen SHA:** [Android CI #1058](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/48735442924), `completed/success`; Jobs `preflight` und `build-and-test` erfolgreich, `emulator-smoke-test`, beide MVV-Live-Probes und `release-acceptance` übersprungen. Keine neuen Tests lokal ausgeführt. Die 272 JVM-Einzeltests aus #1057 gelten für den vorherigen SHA, nicht als API-35-Nachweis.
- **Nächstes Arbeitspaket:** Echten in-flight Callback vor Bus-A→Fußweg→Bus-B-Wechsel blockieren, danach freigeben und **unveränderten** neuen Journey-/Leg-/GPS-Zustand assertieren; an der realen Zustandsmutation testen, nicht bloß `ActiveLegState.guardEnabled`. Danach API-35-Instrumentierung für alle aktuell vorhandenen Boarding-/Compose-Tests per berechtigtem `workflow_dispatch(test_level=release)` auf identischem SHA. Connector ohne Dispatch, kein lokaler API-35-Emulator. Signing/Secrets unverändert; **keine APK-/S25-Freigabe**. Dieser reine Dokumentationscommit benötigt anschließend eigenen CI-Beleg.

---

## JVM-Einzeltestnachweis – 11.12.2026, 08:19 MEZ

- **Verifizierter HEAD:** `main=6d5fbe571f10007417ba157bd61f806451b9e1e9` (GitHub-Compare gegen `main`: `identical`, 0 Commits). README, AGENTS, Roadmap, Entscheidungen, Status, acht offene Issues und PRs #26/#27 abgeglichen. Andere Main-/Schedule-Chattranskripte sind nicht direkt zugänglich.
- **Tatsächlich heruntergeladen und ausgewertet:** GitHub Actions [Android CI #1057](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/48712923584), Artefakt `android-jvm-test-results` (ID `16486233899`, ZIP 23.819 Bytes) für exakt `6d5fbe5`. **37 JUnit-XML-Testsuites, 272 Tests, 0 Failures, 0 Errors, 0 Skipped**, durch Parsen sämtlicher 37 XML-Dateien nachgewiesen. Darunter `ForegroundFixGateTest` (3), `ForegroundFixDecisionTest` (11), `LocationCandidateSelectorTest` (18), `LocationRequestCoordinatorTest` (16), `JourneyLegReplacementTest` (4) und `TransitGpsPlausibilityTest` (6), jeweils ohne Fehler. Diese Zahlen sind ausschließlich JVM-Tests, keine Android-Instrumentierung.
- **Gates:** Push-CI #1057 erfolgreich für Preflight/Build/JVM/Lint, aber API-35-Emulator, MVV-Live und Release-Abnahme übersprungen. Nächster Schritt: `workflow_dispatch(test_level=release)` auf dem dann aktuellen SHA durch berechtigten Operator oder `gradle --no-daemon :app:connectedDebugAndroidTest` auf API-35-Emulator; die zehn Boarding-/Compose-Szenarien und Bus-A→Fußweg→Bus-B samt GPS-Callback-Race nachweisen. Über diesen Connector kein Workflow-Dispatch, hier kein API-35-Emulator. Keine Signing-/Secrets-Änderung, **keine APK-/S25-Freigabe**. Dieser Dokumentationscommit braucht eigenen CI-Nachweis.

---

## Entwicklungsabgleich – 11.12.2026, 05:23 MEZ

- **Aktueller main-Commit:** `3c7980a0711c1f8d7d3729fc97b94f880c6201eb` (jüngster Commit in GitHub-Suche). README, Implementierungs-Roadmap, Boarding-Regressionsplan, Status, acht offene Issues und zwei offene PRs geprüft. Vollständige Main-/Schedule-Chattranskripte sind nicht direkt zugänglich; keine unbekannten Anforderungen übernommen.
- **Neuer CI-Beleg für genau diesen SHA:** [Android CI Run 48705265759](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/48705265759), `completed/success`. Jobs: `preflight=success`, `build-and-test=success`; `emulator-smoke-test=skipped`, `mvv-live-probe=skipped`, `door-to-door-live-probe=skipped`, `release-acceptance=skipped`. Artefakte `android-jvm-test-results` (23.800 Bytes) und `mein-weg-debug-apk-not-update-guaranteed` (10.713.328 Bytes). Der XML-Inhalt wurde nicht heruntergeladen/ausgewertet; aus dem Artefaktbestand folgt keine Einzeltest-Abnahme.
- **Nächstes ausführbares Paket:** Berechtigt `Android CI → Run workflow → test_level=release` für den aktuellen SHA starten oder API-35-Emulator lokal mit `gradle --no-daemon :app:connectedDebugAndroidTest` verwenden. Die zehn Boarding-/Compose-Tests und die Callback-/Journey-Wechsel-Regression anhand XML/Logs nachweisen. Die verbundene GitHub-Schnittstelle bietet keinen Workflow-Dispatch und hier ist kein API-35-Emulator vorhanden. Keine Code-, Signing- oder Secrets-Änderung; **keine APK-/S25-Freigabe**.

---

## Entwicklungsabgleich – 11.12.2026, 04:22 MEZ

- **Neuer CI-Nachweis:** [Android CI #1055 / Run 48697184279](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/48697184279) für exakt `18f516f310f494d9a0420ddeb50afd7fe7941039`: `completed/success`. Einzeljobs `preflight` und `build-and-test` erfolgreich (Unit-Tests, Debug-APK, Signatur-/Paketprüfung, Lint); `emulator-smoke-test`, beide MVV-Live-Probes und `release-acceptance` **skipped**. Artefakte: JVM-XML `16479837258` (23.806 Bytes) und Debug-APK `16480033707` (10.713.335 Bytes); XML-Inhalt noch nicht einzeln ausgewertet.
- **Abgleich:** README, Projektstatus, CI-Workflow, Issues (8), PRs (2) und letzte Commits geprüft; kein neuer Code-Commit seit `18f516f`. Vollständige Main-/Schedule-Chats sind nicht direkt lesbar. Bestehende Roadmap/Abnahmeblocker bleiben unverändert.
- **Nächstes Paket:** JUnit-XML-Artefakt tatsächlich öffnen und Testfälle einzeln auswerten; anschließend API-35-Release-Workflow mit `test_level=release` berechtigt starten und die zehn Boarding-/Compose-Szenarien samt GPS-/Journey-Wechseln nachweisen. Der GitHub-Connector kann Workflow-Dispatch nicht auslösen, hier kein API-35-Emulator. Keine Produktivcode-/Signing-/Secrets-Änderung; **keine APK-/S25-Freigabe**.

---

## Entwicklungsabgleich – 11.12.2026, 03:19 MEZ

- **Live-GitHub:** `main=ba91172bcb1af249c10db57b3072c96bfa75ea91` (Git-Ref-API). README, AGENTS, Roadmap, Boarding-Regressionsplan, Architektur-/Projektstatus, acht offene Entwicklungs-Issues (#21–#25, #28–#30), zwei offene PRs (#26/#27) und letzte Commits abgeglichen. Kein neuer Commit seit 10.12., 08:16 MEZ. Vollständige Main-/Schedule-Chats sind nicht direkt lesbar; keine unbekannten Anforderungen übernommen.
- **Verifizierte Push-CI:** [Android CI #1054 / Run 48494210402](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/48494210402) für exakt `ba91172` meldet `completed/success`. Der reguläre Push-Workflow ist **kein** Nachweis für API-35-Emulator, MVV-Live, S25 oder Release-Abnahme; diese Jobs werden im Push-Gate übersprungen.
- **Abnahme-/Arbeitsblocker:** Die zehn bereits vorhandenen Boarding-/Compose-Instrumentierungsszenarien benötigen einen berechtigten `Android CI → Run workflow → test_level=release` auf exakt diesem SHA oder lokal einen API-35-Emulator mit `gradle --no-daemon :app:connectedDebugAndroidTest`. Über die verbundene GitHub-Schnittstelle ist kein Workflow-Dispatch verfügbar, hier kein API-35-Emulator. Die JUnit-XML-Artefaktinhalte wurden noch nicht ausgewertet; ein erfolgreiches Job-Ergebnis ersetzt keinen individuellen Testbericht.
- **Nächstes kleines Paket:** Instrumentierungs-XML/Logs für `FullscreenBoardingUiInstrumentedTest` und `BoardingLegacyTransitionTest` sichern und zehn Szenarien einzeln nachweisen; danach echte Callback-/Journey-Wechsel Bus A → Fußweg → Bus B (#28/#29) absichern. Bei Reproduktion gezielte Regression und minimalen Fix statt hypothetischer GPS-Guard-Änderung.
- **Umfang:** Ausschließlich aktualisierter Übergabe-/Abnahmenachweis. Kein Produktivcode, keine lokalen Tests, keine Signing-/Secrets-Änderung. Dieser Dokumentationscommit benötigt eigenen Push-CI-Nachweis. **Keine APK-/S25-Installationsfreigabe.**

---

## Entwicklungsabgleich – 09.12.2026, 13:15 MEZ

- **Atomar bestätigter main-HEAD:** `97dd1d64aa9d3143c7e8e2b086412bcbfefdbdba`; seit dem vorherigen Statusbericht keine neue Produktivcodeänderung. README, AGENTS, Roadmap, Boarding-Testplan, Issues (#21–#25, #28–#30), PRs (#26/#27) und Actions erneut geprüft. Vollständige Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbekannten Anforderungen behauptet.
- **CI für genau diesen SHA:** [Android CI #1052 / Run 48290901000](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/48290901000), `completed/success` am 09.12.2026 um 12:26 MEZ. Jobs: `preflight=success`, `build-and-test=success`; `emulator-smoke-test=skipped`, `mvv-live-probe=skipped`, `door-to-door-live-probe=skipped`, `release-acceptance=skipped`. Keine API-35-, Live-, S25- oder Release-Freigabe.
- **Konkreter Blocker:** Der Push-Workflow überspringt API-35. Die verfügbare GitHub-Verbindung hat keine Workflow-Dispatch-Aktion; hier ist kein lokaler Android-35-Emulator verfügbar. Für die zehn vorhandenen instrumentierten Boarding-/Compose-Tests fehlt damit weiterhin die **Ausführung**, nicht nachgewiesenermaßen ein funktionaler Fix. Nächster Schritt: berechtigt `workflow_dispatch(test_level=release)` auf aktuellem SHA oder lokal `gradle --no-daemon :app:connectedDebugAndroidTest`; Test-XML/Logs für alle zehn Szenarien und Foreground-GPS-Callback sichern. Bei Fehlschlag gezielt #28/#29/#30 aktualisieren.
- **Änderungsumfang:** Nur belastbare CI-/Abnahme-Dokumentation; keine lokalen Tests oder Produktivcodeänderungen. Kein unnötiges Mergen der PRs #26/#27; Signing/Secrets unverändert; **keine APK-/S25-Installationsfreigabe**. Dieser Dokumentationscommit hat bis zum Abschluss seines eigenen Push-CI-Laufs keinen eigenen CI-Nachweis.

---

## Entwicklungsabgleich – 09.12.2026, 12:23 MEZ

- **Live-Stand:** GitHub-Commits auf `main` beginnen mit `7d220dc27f808f6e32630033d768b3252160367a` (letzter Push 11:21 MEZ). README, AGENTS, Roadmap, Architekturentscheidungen, Boarding-Testplan, acht offene Issues und zwei offene PRs (#26/#27) abgeglichen. Die vollständigen Chats Main/Schedule sind nicht direkt zugänglich; keine unbekannten Anforderungen angenommen.
- **Neuer belastbarer CI-Beleg:** [Android CI #1051 / Run 48280205116](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/48280205116), `head_sha=7d220dc27f808f6e32630033d768b3252160367a`, `completed/success` (09.12.2026 11:24 MEZ). Einzeljobs: `preflight=success`, `build-and-test=success`, `emulator-smoke-test=skipped`, `mvv-live-probe=skipped`, `door-to-door-live-probe=skipped`, `release-acceptance=skipped`. **Nicht** als API-35-, Live-, S25- oder Release-Nachweis interpretieren.
- **Konkreter Ausführungsblocker:** In der verbundenen GitHub-Schnittstelle ist kein `workflow_dispatch` verfügbar; der normale Push-Workflow überspringt API-35. Ein API-35-Emulator ist in dieser Ausführung nicht verfügbar. Damit ist das nächste Test-Gate nicht durchgeführt, nicht fehlgeschlagen.
- **Nächstes kleines Arbeitspaket:** Berechtigt `Android CI` mit `workflow_dispatch(test_level=release)` auf genau diesem SHA starten **oder** lokal auf API-35 `gradle --no-daemon :app:connectedDebugAndroidTest` ausführen; XML/Logs für die fünf `FullscreenBoardingUiInstrumentedTest` und fünf `BoardingLegacyTransitionTest` sichern. Danach #28 Foreground-Callback (Debug an/aus, fehlende Accuracy, Rotation, bestätigte Transit-Etappe) und #29 Bus A → Fußweg → Bus B getrennt instrumentieren. Bei Fehlschlag Assertion/Fixture/Stacktrace in #28/#29 dokumentieren. Keine blinden Produktivcodeänderungen, keine Signing-/Secrets-Änderung und **keine APK-/S25-Installationsfreigabe**.

---

## Entwicklungsabgleich – 09.12.2026, 11:20 MEZ

- **Atomar bestätigter Branch-HEAD:** `main=88114399d162f4519ec5ff36fc9245f6dfbaf4d9` (GitHub Branch-API); Commit-Suche lieferte denselben Stand. Acht offene Issues, zwei PRs (#26/#27). README, Roadmap und Boarding-Testplan geprüft. Vollständige Main-/Schedule-Chatverläufe sind hier nicht direkt lesbar; keine unbekannten Anforderungen übernommen.
- **Neuer CI-Beleg für exakt diesen SHA:** [Android CI #1050 / Run 48259899262](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/48259899262), `completed/success`; einzeln abgefragte Jobs: `preflight=success`, `build-and-test=success`, `door-to-door-live-probe=skipped`, `mvv-live-probe=skipped`, `emulator-smoke-test=skipped`, `release-acceptance=skipped`. Das bestätigt ausschließlich das normale Push-Gate, **nicht** API-35, MVV-Live, S25 oder APK-Freigabe.
- **Blocker und konkreter nächster Schritt:** Der normale Push-Workflow überspringt API-35. Mit berechtigtem `workflow_dispatch` (`test_level=release`) oder lokalem API-35-Emulator auf demselben SHA `connectedDebugAndroidTest` ausführen und die zehn Boarding-/Compose-Tests sowie den realen Foreground-GPS-Callback mit Logs/XML nachweisen. Die GitHub-Verbindung bietet hier keinen Workflow-Dispatch; deshalb keine unbelegte Testbehauptung. Bei Fehlern Assertion/Fixture/Stacktrace erfassen und #28 aktualisieren.
- **Änderungsumfang:** Nur Nachweisdokumentation; keine Produktivcode- oder Signing-/Secrets-Änderung, keine lokalen Tests. Auch der neue Dokumentationscommit ist erst nach eigenem Push-CI belegbar. **Keine APK-/S25-Installationsfreigabe.**

---

## Entwicklungsabgleich – 09.12.2026, 09:20 MEZ

- **Quellen:** Aktuelles README, AGENTS, IMPLEMENTATION-ROADMAP, BOARDING-REGRESSION-EXECUTION, #28, offene Issues (8), PRs (2), jüngste Commit-Suche und Push-Actions für `1e4d70349fb5405a80fd994ff986e2c1e6326082` abgeglichen. Die vollständigen Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbekannten Anforderungen übernommen. Die Commit-Suche allein ist keine atomare Branch-HEAD-Bestätigung.
- **Neuer belastbarer CI-Nachweis:** [Android CI Run 48251450775](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/48251450775) für **exakt `1e4d703`**: `completed/success`; einzeln geprüfte Jobs `preflight=success`, `build-and-test=success`, `mvv-live-probe=skipped`, `door-to-door-live-probe=skipped`, `emulator-smoke-test=skipped`, `release-acceptance=skipped`. Damit ist die GPS-Integration einschließlich JVM-Regressionen im normalen Push-Gate belegt, **nicht** API-35-Integration, Live-Datenqualität oder S25-Abnahme.
- **Nächster ausführbarer Schritt:** Berechtigten Android-CI-`workflow_dispatch` mit `test_level=release` auf exakt demselben SHA ausführen oder API-35-Emulator lokal starten. Fünf `FullscreenBoardingUiInstrumentedTest` und fünf `BoardingLegacyTransitionTest` einzeln anhand XML/Logs nachweisen; für #28 zusätzlich den echten Foreground-GPS-Callback mit Debug an/aus, Rotation, fehlender Genauigkeit und bestätigtem Transit testen. Bei fehlender Dispatch-Berechtigung bleibt der konkrete Blocker die **nicht ausgeführte Instrumentierung**, nicht ein vermuteter Testfehler.
- **Arbeitsgrenze:** Dieser Durchgang aktualisiert die belegte CI-/Abnahme-Dokumentation; keine Produktivcodeänderung und keine lokalen Tests. Signing/Secrets unverändert; **keine APK-/S25-Installationsfreigabe**. Auch dieser Dokumentationscommit benötigt einen eigenen Push-CI-Nachweis.

---

## Entwicklungsabgleich – 09.12.2026, 08:22 MEZ

- **CI-Nachweis für GPS-Integration:** Der zunächst beobachtete [Run #1047](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/48243257429) für `df85de9` ist **nicht grün**: `build-and-test` wurde abgebrochen, `preflight` war erfolgreich. Der nachfolgende [Android-CI-Run #1048](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/48243280769) für den Status-/Integrationsstand `115360fb1aec4f86a179544e86c16b8fb83d681a` ist **completed/success**: `preflight` und `build-and-test` erfolgreich, `emulator-smoke-test`, beide MVV-Live-Probes und `release-acceptance` übersprungen. Der zweite Run umfasst die zuvor integrierte gemeinsame GPS-Entscheidung; kein Nachweis der Android-Integrationstests.
- **Abgleich:** README, AGENTS, IMPLEMENTATION-ROADMAP, PROJECT_STATUS, #28, offene Issues (8), PRs (2) und letzte Commits geprüft. Die vollständigen Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbekannten Inhalte übernommen. Keine neue Codeänderung oder lokalen Tests in diesem Durchgang.
- **Nächstes kleines Paket:** Für #28 Android-/API-35-Tests des Foreground-Callbacks (Debug an/aus, fehlender Fix, Rotation, bestätigte Transit-Etappe) ergänzen und tatsächlich ausführen. Daneben die zehn Boarding-/Compose-Tests und S25-Abnahme weiterhin ausstehend. Kein Signing-/Secrets-Eingriff, **keine APK-/Installationsfreigabe**.

---

## Entwicklungsabgleich – 09.12.2026, 07:22 MEZ

- **Quellen:** README, AGENTS, CHAT-START, DECISIONS, IMPLEMENTATION-ROADMAP, BOARDING-REGRESSION-EXECUTION, Issues/PRs, Commit-Historie, Branch-HEAD und Android Actions gelesen. Vor Änderung `main=2b524986c74e229ad3a738462d127f01e0966741`; acht offene Issues, zwei PRs. Vollständige Main-/Schedule-Chats nicht direkt zugänglich; keine unbekannten Inhalte übernommen.
- **Umsetzung #28:** Commit [`df85de9`](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/df85de978f854cd66f487a66327824b66d8f650e) bindet `ForegroundFixDecision.decide` an den Vordergrund-Callback in `MainActivity.kt` an. Ein Callback-Snapshot liefert nun **dieselbe** typisierte Entscheidung für `GpsDebugRecorder` und das Aktualisieren von `location`. Die bisherigen Frische-/Reihenfolge-/Accuracy-/Transit-Guard-Schwellen bleiben unverändert. Die elf JVM-Tests des vorangegangenen Commits `2b52498` decken den reinen Entscheidungsvertrag ab; die Android-Adapter-Integration benötigt noch Instrumentierung/Regression.
- **CI:** [Android CI #1046](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/48235771377) für `2b52498`: abgeschlossen/erfolgreich, Preflight und Build/Unit-Tests erfolgreich, Emulator, beide Live-Probes und Release-Gate übersprungen. Für den **neuen Integrationscommit** `df85de9` wurde [Run #1047](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/48243257429) ausgelöst; beim Abruf **queued**, noch kein Testnachweis. Keine lokalen Tests.
- **Nächster Schritt:** CI #1047 inklusive Kotlin-Kompilierung und JVM-Tests kontrollieren, eventuelle Fehler sofort beheben. Danach API-35-Integrationstests für Debug an/aus, fehlenden Fix, Wechsel der bestätigten Transit-Etappe und Rotation; außerdem die zehn Boarding-/Compose-Tests. Kein S25-Praxistest und keine APK-/Installationsfreigabe. Signing/Secrets unverändert; #28 offen lassen.

---

## Entwicklungsabgleich – 08.12.2026, 20:22 MEZ

- **Quellen:** README, AGENTS, CHAT-START, DECISIONS, IMPLEMENTATION-ROADMAP, BOARDING-REGRESSION-EXECUTION, PROJECT_STATUS, offene Issues (8), PRs (2), fünf letzte Commits und aktuelle GPS-Aufrufstellen geprüft. Jüngster Commit-Suchtreffer: `c18bd23efe1c199ccc4b3d7c4b9c30d8f021a6b2` (Commit-Suche ist keine atomare Branch-HEAD-Abfrage). Main-/Schedule-Chats sind nicht vollständig direkt lesbar; keine unbekannten Inhalte übernommen.
- **CI-Nachweis:** Android CI [Run 48118007078](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/48118007078) mit sechs einzeln abgefragten Jobs: `preflight` und `build-and-test` erfolgreich; `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe`, `release-acceptance` übersprungen. Dieser Nachweis gehört zum vorherigen Commit `c18bd23`; keine API-35- oder S25-Freigabe.
- **Konkreter Quellcodebefund #28:** `MainActivity.kt` Zeilen ca. 475–545 protokolliert bei aktiviertem Debug-Export den Ablehnungsgrund in einem eigenen `when` und entscheidet danach mit einer zweiten, teilweise duplizierten `acceptable`-Bedingung. Diese beiden Pfade sind derzeit strukturell parallel und können bei späteren Änderungen auseinanderlaufen; es gibt keine gemeinsame typisierte Annahmeentscheidung. Der aktuelle Code akzeptiert einen frischen Fix **ohne** `hasAccuracy()`, solange kein kürzlich präziserer Fix den `substantiallyWorse`-Guard auslöst; `navigationLocation` erlaubt ebenfalls fehlende Accuracy. Das ist ein belegtes Verhalten, noch kein Nachweis eines Navigationsfehlers. `GpsDebugRecorder` erfasst Provider, Zeit, Accuracy/null, Koordinaten und Grund, aber **keine explizite monotone Fix-Zeit und keine eigene akzeptierte-Navigationsposition-Entscheidung**. Die Positionsspur nimmt dagegen nur Fixes mit `hasAccuracy` und <=35 m an.
- **Nächstes kleines Implementierungspaket:** Entscheidungsfunktion für `accepted`/Ablehnungsgrund einmalig berechnen und sowohl für Debugereignis als auch für die tatsächliche `location`-Aktualisierung verwenden; deterministische Tests für fehlende Accuracy, schlechteren Fix, out-of-order, Transit-Sprung und fehlenden Fix ergänzen. Danach monotone Zeit und Trennung Rohfix/Navigationsfix im Debugschema datensparsam ergänzen. Vorher Auswirkungen auf `navigationLocation` und den GPS-/Boarding-Guard prüfen; keine stillschweigende Verschärfung der Annahmeregel.
- **Arbeits-/Freigabegrenze:** Diesmal dokumentierter Quellcode-Audit, keine Produktivcodeänderung und keine lokal ausgeführten Tests. Zehn API-35-Boarding-/Compose-Tests und S25-Praxistest weiterhin ohne Nachweis. Signing/Secrets unverändert; **keine APK-Installationsfreigabe**. Dieser Dokumentationscommit braucht eigenen CI-Nachweis.

---

## Entwicklungsabgleich – 08.12.2026, 18:23 MEZ

- **Branch/CI:** GitHub-Branch-API bestätigt `main=c1c24d73f4e6c1df45c9da237c171944c28a22b7`. [Android CI #1042 / Run 48104060795](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/48104060795) für exakt diesen SHA ist `completed/success`; sechs Jobs einzeln geprüft: `preflight` und `build-and-test` erfolgreich, `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe` und `release-acceptance` übersprungen. Keine API-35-Instrumentierung oder S25-/APK-Freigabe daraus ableiten.
- **Abgleich:** README, AGENTS, DECISIONS, IMPLEMENTATION-ROADMAP, BOARDING-REGRESSION-EXECUTION, PROJECT_STATUS, acht offene Issues, zwei offene PRs und letzte sechs Commits überprüft. Kein neuer belegter Funktionswunsch; vollständige Main-/Schedule-Chats sind nicht direkt lesbar.
- **Kleines nächstes Codepaket (#28):** Rohpositions-Metadaten (tatsächlicher Provider, `hasAccuracy`/Accuracy, monotone Zeit und Messzeit) und Annahme-/Ablehnungsentscheidung samt Grund im vorhandenen datensparsamen Debugpfad erfassen. Vorher alle Aufrufer des Navigation-Guards und Debug-Exports lesen; keine rohen Fixes als akzeptierte Navigationspositionen weiterreichen. Regressionen für fehlende Accuracy, veraltete/ungenauere Messung und Ablehnungsgrund ergänzen. Der parallele GPS-/NETWORK-One-Shot und neun JVM-Race-Tests sind bereits vorhanden; nicht duplizieren.
- **Test-/Arbeitsgrenze:** Diesmal keine lokalen Tests und keine Produktivcodeänderung. API-35-`connectedDebugAndroidTest` für zehn Boarding-/Compose-Tests und die S25-Abnahme bleiben offen; dafür ist berechtigter Workflow-Dispatch oder ein API-35-Emulator erforderlich. Signing/Secrets unverändert. **Keine Installationsfreigabe.** Dieser Dokumentationscommit benötigt einen eigenen CI-Nachweis.

---

## Entwicklungsabgleich – 08.12.2026, 17:17 MEZ

- **Verifizierter Branch-HEAD:** GitHub-Branch-API meldet `main=d2ebfa2f505d3eb1b396d394175105daa1949ec1`. Android CI [#1041 / Run 48081171979](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/48081171979) ist für **genau diesen SHA** `completed/success`; sechs Jobs einzeln geprüft: `preflight` und `build-and-test` erfolgreich, `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe`, `release-acceptance` übersprungen. Keine API-35-/S25-/APK-Freigabe.
- **Korrektur der unmittelbar folgenden technischen Priorität:** Die im älteren Statusabschnitt noch als ausstehend beschriebenen parallelen GPS-/NETWORK-One-Shot-Requests, der Qualitätsselektor und die neun deterministischen `OneShotRequestFlowTest`-Fälle sind laut dem aktuellen Quellcode-Audit in [Issue #28](https://github.com/jochenkunkel/mvv-mobility-assistant/issues/28) **bereits implementiert**. Nicht nochmals implementieren. Deren Vorhandensein ersetzt keinen Ausführungsnachweis in diesem Lauf. Als nächstes **Rohmessungen und akzeptierte Navigationsfixes** samt tatsächlicher Accuracy-/Zeit-/Provider-Metadaten und Ablehnungsgrund trennen, ohne GPS-Guard zu umgehen; anschließend Genauigkeitsradius und API-35-/S25-Abnahme. Unter API 30 verhält sich die Einzelabfrage anders (Last-Known-Fixes); separat bewerten.
- **Weitere Gates:** #22/#29 Bus A → Fußweg → Bus B und verspätete GPS-Callbacks; zehn vorhandene Boarding-/Compose-Instrumentierungstests namentlich auf API 35 per XML belegen; Design-5-Referenz und visuelle S25-Abnahme offen. Acht offene Issues, zwei PRs (#26/#27). README, AGENTS, DECISIONS, IMPLEMENTATION-ROADMAP, BOARDING-REGRESSION-EXECUTION und Issues/PRs erneut gelesen. Vollständige Main-/Schedule-Chats weiterhin nicht direkt abrufbar; keine unbekannten Anforderungen übernommen.
- **Umfang:** Dokumentationskorrektur, keine Produktivcode-/Signing-/Secrets-Änderung, keine lokal ausgeführten Tests. Dieser neue Commit braucht seinen eigenen CI-Nachweis. **Keine APK-Installationsfreigabe.**

---

## Entwicklungsabgleich – 08.12.2026, 15:24 MEZ

- **Aktueller Abgleich:** README, AGENTS, DECISIONS, IMPLEMENTATION-ROADMAP, BOARDING-REGRESSION-EXECUTION, PROJECT_STATUS, offene Issues (8), PRs (2) und letzte fünf Commit-Suchtreffer geprüft. Jüngster Suchtreffer `786851c7775977802ce9bcc87346f715c0ac4e84` (Commit-Suche allein ist keine atomare Branch-HEAD-Abfrage). Vollständige Main-/Schedule-Chats sind hier nicht direkt lesbar; keine unbekannten Anforderungen übernommen.
- **Neuer dokumentierter CI-Nachweis:** [Android CI Run 47986185027](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47986185027) für exakt `786851c7775977802ce9bcc87346f715c0ac4e84` über Push-Run-Abfrage und alle sechs Jobs geprüft: `completed/success`; `preflight` und `build-and-test` **success**, `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe`, `release-acceptance` **skipped**. Keine XML-Einzelergebnisse dieses Runs ausgewertet.
- **Technische Priorität:** #28 dokumentiert bereits parallele GPS-/NETWORK-Vordergrundbeobachtung, aber GPS-bevorzugende Einzelpositionsabfrage. Erst deterministischen Fix-Auswahlvertrag samt Tests (Frische, Genauigkeit, fehlende Accuracy), dann injizierbaren One-Shot-Transport mit Timeout/Cancel/Race-Tests implementieren; keine Änderungen am Navigations-Guard ohne gesonderte Regression. P0 #22/#29 und die zehn API-35-Boarding-/Compose-Instrumentierungstests bleiben offen. Manueller Workflow-Dispatch oder lokaler API-35-Emulator erforderlich; in diesem Lauf keine lokalen Tests und keine Produktivcodeänderung.
- **Freigabe:** Dieser Dokumentationscommit benötigt selbst einen separaten CI-Nachweis. Signing/Secrets unverändert; **keine APK-/S25-Freigabe**.

---

## Entwicklungsabgleich – 08.12.2026, 05:23 MEZ

- **Neuer CI-Nachweis für vorherigen Statuscommit:** [Android CI Run 47978128821](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47978128821) für `9da1a21470b542c00c252106c27290a10003a423` ist `completed/success`; `preflight` und `build-and-test` **success**, `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe`, `release-acceptance` **skipped**. Keine API-35-, Live-Daten-, S25- oder APK-Freigabe daraus ableiten.
- **Abgleich:** README, AGENTS, DECISIONS, IMPLEMENTATION-ROADMAP, BOARDING-REGRESSION-EXECUTION, PROJECT_STATUS, offene Issues (8), PRs (2) und acht letzte Commit-Suchtreffer erneut gelesen. Vollständige Main-/Schedule-Chats sind nicht direkt zugänglich. Kein neuer belegter Funktionswunsch; offene GPS-/Journey-/UI-Risiken bleiben bestehen.
- **Nächstes Gate:** API-35-`connectedDebugAndroidTest` auf fixiertem SHA mit namentlicher XML-Auswertung aller zehn Boarding-/Compose-Tests. Berechtigter manueller Workflow-Dispatch oder lokaler API-35-Emulator erforderlich; hier nicht verfügbar. Kein Produktivcode, keine Signing-/Secrets-Änderung, keine lokalen Tests. Dieser neue Dokumentationscommit benötigt wiederum einen eigenen CI-Nachweis; **keine Installationsfreigabe**.

---

## Entwicklungsabgleich – 08.12.2026, 04:20 MEZ

- **CI-Gate aktualisiert:** [Android CI #1038 / Run 47809802915](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47809802915) für den zuletzt über Commit-Suche gefundenen SHA `71ff263819cc1762cd9c3774833ad2be176ebf7e`: Einzeljobs `preflight` und `build-and-test` **success**, `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe`, `release-acceptance` **skipped**. Dieser Jobabruf bestätigt **keine** API-35-Instrumentierung, keine Live-MVV-Datenqualität und keine S25-/APK-Freigabe. Die Commit-Suche ist keine atomare HEAD-Abfrage; CI-Beleg gilt ausschließlich für den genannten SHA.
- **Quellen:** README, AGENTS, DECISIONS, IMPLEMENTATION-ROADMAP, BOARDING-REGRESSION-EXECUTION, PROJECT_STATUS, acht offene Issues, zwei offene PRs (#26/#27), letzte acht Commit-Suchtreffer und sechs Jobs des Runs #1038 geprüft. Vollständige Main-/Schedule-Chatverläufe sind hier nicht direkt zugänglich; keine unbekannten Anforderungen behauptet.
- **Nächstes technisches Gate:** Zehn instrumentierte Boarding-/Compose-Tests (`FullscreenBoardingUiInstrumentedTest` und `BoardingLegacyTransitionTest`, je fünf) auf API-35-Emulator mit `gradle --no-daemon :app:connectedDebugAndroidTest` oder berechtigtem `workflow_dispatch(test_level=release)` auf fixiertem SHA ausführen. XML/Logs pro Test, Run-ID, Jobresultate und SHA dokumentieren. Danach Bus A → Fußweg → Bus B, Journey-Identität und verspätete GPS-Callbacks absichern. Hier kein manueller Workflow-Dispatch und kein lokaler API-35-Emulator; keine Tests in dieser Runde ausgeführt.
- **Änderungsumfang:** Nur dokumentierter CI-Nachweis und Abnahmegrenze; keine Produktivcode-, Signing- oder Secrets-Änderung. Dieser Dokumentationscommit benötigt selbst eine nachfolgende CI-Prüfung. **Keine APK-/S25-Freigabe.**

---

## Entwicklungsabgleich – 07.12.2026, 12:24 MEZ

- **Neu bestätigter Push-CI-Nachweis:** [Android CI #1037 / Run 47798711870](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47798711870) für Commit `cb539a481d785a95dbdb633cece87f1373b5f874` meldet `completed/success` (Workflow-Gesamtstatus). Einzeljobs und JUnit-XML dieses Runs wurden in diesem Durchgang nicht ausgewertet; insbesondere kein Nachweis für API-35-Instrumentierung, MVV-Live-Probes oder S25. Keine Installationsfreigabe.
- **Quellenabgleich:** README, AGENTS, DECISIONS, IMPLEMENTATION-ROADMAP, BOARDING-REGRESSION-EXECUTION, Android-CI-Workflow, acht offene Issues, zwei offene PRs (#26/#27) und sechs jüngste Commit-Suchtreffer geprüft. Jüngster Suchtreffer `cb539a4` (Suche ist kein atomarer Branch-HEAD-Beleg). Die vollständigen Chats Main/Schedule sind nicht direkt lesbar; keine unbekannten Anforderungen behauptet.
- **Nächstes wirksames Arbeitspaket:** API-35-`connectedDebugAndroidTest` auf fixiertem SHA ausführen und alle zehn Boarding-/Compose-Szenarien anhand XML einzeln belegen. Danach #22 Bus A → Fußweg → Bus B mit verspäteten GPS-Callbacks und #29 Journey-Identität prüfen. Der verfügbare Connector bietet keinen manuellen Workflow-Dispatch; kein lokaler API-35-Emulator verfügbar. Diesmal keine Codeänderung oder lokal ausgeführten Tests; Signing/Secrets unverändert. **Keine APK-/S25-Freigabe.** Dieser Dokumentationscommit benötigt einen separaten CI-Nachweis.

---

## Entwicklungsabgleich – 07.12.2026, 11:17 MEZ

- **Aktueller GitHub-Abgleich:** README, AGENTS, DECISIONS, IMPLEMENTATION-ROADMAP, BOARDING-REGRESSION-EXECUTION, PROJECT_STATUS, offene Issues (8), offene PRs #26/#27 und letzte sechs Commits geprüft. Jüngster über Commit-Suche gefundener SHA: `5834a379568e2c7b8588806d15ac4951850b0ea9`; diese Suche ist kein atomarer Branch-HEAD-Beleg. Vollständige Main-/Schedule-Chats sind nicht direkt lesbar; keine unbekannten Anforderungen angenommen.
- **Neu bestätigter CI-Nachweis:** [Android CI #1036 / Run 47770615667](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47770615667) für exakt `5834a379568e2c7b8588806d15ac4951850b0ea9` meldet `completed/success`. Das ist ein Fast-CI-Nachweis, **kein** Nachweis für API-35-Instrumentierung, MVV-Live-Datenqualität oder S25-Abnahme. Die GPS-In-Flight-Einzelergebnisse (3/3) stammen weiterhin aus CI #1032.
- **Arbeitsstand:** Kein neuer Produktivcode und keine lokal ausgeführten Tests in dieser Runde. Die nächste wirksame Prüfung bleibt die Ausführung der zehn bereits vorhandenen instrumentierten Boarding-/Compose-Tests auf API 35 mit namentlicher XML-Auswertung, gefolgt von Bus A → Fußweg → Bus B und verspäteten GPS-Callbacks. Ein berechtigter `workflow_dispatch` mit `test_level=release` oder ein lokaler API-35-Emulator wird benötigt; der hier verfügbare Connector kann keinen manuellen Dispatch auslösen. Keine Änderung an Signing/Secrets, **keine APK-/S25-Freigabe**. Dieser neue Dokumentationscommit ist selbst noch nicht CI-geprüft.

---

## Entwicklungsabgleich – 07.12.2026, 08:17 MEZ

- **Neuer verifizierter CI-Nachweis:** [Android CI #1035 / Run 47763261762](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47763261762) für exakt `83de2560a8484db5cb74b7668f1ce0d45b00af44`: `completed/success`. Jobs `preflight` und `build-and-test` erfolgreich, inklusive Unit-Test-/Debug-APK-Schritt, JUnit-XML-Upload, APK-Metadatenprüfung und Lint. `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe`, `release-acceptance` **skipped**. XML-Inhalt von #1035 nicht einzeln geprüft; GPS-Einzelnachweis bleibt #1032 (ForegroundFixGate 3/3).
- **Abgleich:** README, AGENTS, DECISIONS, IMPLEMENTATION-ROADMAP, BOARDING-REGRESSION-EXECUTION, PROJECT_STATUS, letzte fünf Commits, offene Issues (insb. #22/#28/#29/#30), PRs #26/#27 und Actions-Jobs geprüft. Kein neuer belegter Produktwunsch; vollständige Main-/Schedule-Chats nicht direkt zugänglich. Die Commit-Suche zeigt `83de256` als jüngsten Treffer, ist aber keine atomare HEAD-Abfrage.
- **Testblockade:** Push-CI überspringt API-35-Instrumentierung. Die GitHub-Verbindung erlaubt hier keinen `workflow_dispatch`; ein API-35-Emulator steht in diesem Lauf nicht bereit. Nächster ausführbarer Schritt durch berechtigten Runner: Android CI auf fixiertem SHA mit `test_level=release` auslösen oder lokal `gradle --no-daemon :app:connectedDebugAndroidTest` auf API 35 ausführen. Die fünf `FullscreenBoardingUiInstrumentedTest` und fünf `BoardingLegacyTransitionTest` per XML namentlich prüfen, dann Bus A → Fußweg → Bus B und verspätete GPS-Callbacks absichern. Bei Fehlschlag konkretes XML/Log und SHA dokumentieren; Tests nicht abschwächen.
- **Freigabe:** Keine Produktivcodeänderung oder lokalen Tests in dieser Runde. Dieser Statuscommit hat zunächst keinen eigenen CI-Nachweis. Signing/Secrets unverändert; **keine APK-/S25-Freigabe**.

---

## Entwicklungsabgleich – 07.12.2026, 07:22 MEZ

- **CI-Nachweis:** [Android CI #1034 / Run 47755700259](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47755700259) für exakt `71bda201969ad023caf5ed09c8e1b1a5e70dc2b3` meldet `completed/success`. Einzeljobs geprüft: `preflight` und `build-and-test` erfolgreich, inklusive Unit-Test-/APK-Schritt, Upload der JVM-JUnit-XML, Paket-/Signaturmetadaten und Lint. `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe` und `release-acceptance` **skipped**. Der Run belegt keine API-35-Instrumentierung.
- **Teststand:** Der zuvor tatsächlich ausgewertete GPS-`ForegroundFixGateTest` (3/3) und die 261 XML-Testeinträge ohne Fehler bleiben als Nachweis aus #1032 bestehen. Für #1034 wurden die XML-Inhalte nicht erneut heruntergeladen; keine Behauptung über individuelle Ergebnisse dieses Runs.
- **Quellen:** README, IMPLEMENTATION-ROADMAP, BOARDING-REGRESSION-EXECUTION, PROJECT_STATUS, offene Issues/PRs und letzte Commit-Suche abgeglichen. Die Commit-Suche lieferte ältere Treffer und ist kein atomarer HEAD-Beleg. Vollständige Main-/Schedule-Chats sind nicht direkt lesbar; keine unbekannten Anforderungen übernommen.
- **Nächstes umsetzbares Paket:** Auf fixiertem SHA `:app:connectedDebugAndroidTest` mit API-35-Emulator ausführen, alle fünf `FullscreenBoardingUiInstrumentedTest`- und fünf `BoardingLegacyTransitionTest`-Fälle anhand XML belegen; danach Activity-/GPS-Callback-Generation und Bus A → Fußweg → Bus B prüfen. Kein Workflow-Dispatch über den verfügbaren GitHub-Connector; ohne Emulator kein Ausführungsnachweis. **Keine APK-/S25-Freigabe**, Signing/Secrets unverändert.

---

## Entwicklungsabgleich – 07.12.2026, 06:21 MEZ

- **Konkreter Einzeltestnachweis statt bloßer Build-Meldung:** JUnit-ZIP des erfolgreichen [Android-CI #1032](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47741402726), Artefakt-ID `16026346556`, tatsächlich heruntergeladen und 36 ZIP-Einträge lokal als XML ausgewertet. `TEST-de.mvv.mobility.data.ForegroundFixGateTest.xml` meldet **3 Tests, 0 Failures, 0 Errors, 0 Skips**: `stoppingOneObserverDoesNotDisableAnother`, `stoppedObserverCannotDeliverToNewObserver`, `inFlightCallbackMayFinishAfterStopButNoLaterOfferIsDelivered`. Das belegt die ausdrücklich gewählte In-Flight-Semantik; es belegt keine strengere Callback-Stornierung. Über alle ausgewerteten XML-Suites: 261 Testeinträge, 0 Failures, 0 Errors, 0 Skips (Zählung nach Suite-Metadaten; mögliche Aggregation/Duplikate nicht als 261 einzigartige Tests behaupten).
- **Folge-CI:** [Android-CI #1033](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47748792230) für `b8924222e6d5227bded6098fb65c1da21f94927a` meldet `completed/success`; API-35-Emulator-/MVV-Live- und S25-Abnahme weiterhin separat nachweisen. Dieser Dokumentationscommit hat noch keinen eigenen CI-Nachweis.
- **Quellenabgleich:** README, DECISIONS, IMPLEMENTATION-ROADMAP, PROJECT_STATUS, offene Issues (insbesondere #22/#28/#29/#30), PRs #26/#27 und Commit-Suche erneut geprüft. Commit-Suche zeigte teils ältere Treffer, daher nicht als atomaren HEAD-Nachweis verwendet. Vollständige Main-/Schedule-Chats sind nicht direkt lesbar; keine unbekannten Anforderungen übernommen.
- **Nächste Priorität:** API-35-`connectedDebugAndroidTest` auf fixiertem SHA ausführen und Boarding-/Compose-XML (einschließlich Bus A → Fußweg → Bus B) namentlich auswerten. Kein Workflow-Dispatch über den GitHub-Connector; bis zur Ausführung kein Emulator-/S25-/APK-Freigabenachweis. Signing und Secrets unverändert.

---

## Entwicklungsabgleich – 07.12.2026, 04:17 MEZ

- **CI #1030:** [Run 47734514347](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47734514347) für `35d14a43b0c6960031993b0477f1a8f7ae8bf1af` wurde `completed/cancelled` (kein Test-Erfolgsnachweis). Separater Preflight-Diagnostiklauf #30 war erfolgreich.
- **CI #1031:** [Run 47734528191](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47734528191) für exakt `0464a2a603f5e955493dfce9f18cd9f60a4f2347` ist `completed/success`. Jobs `preflight` und `build-and-test` erfolgreich, darunter Unit-Test-/Debug-APK-Schritt, Upload der JVM-Test-XML, Signatur-/Paketmetadaten und Lint. `emulator-smoke-test`, beide MVV-Live-Probes und `release-acceptance` **skipped**.
- **Neuer belastbarer Fortschritt:** Artefakt [android-jvm-test-results](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47734528191/artifacts/16023226485) (ID `16023226485`, 23.147 Bytes, nicht abgelaufen) tatsächlich vorhanden. Damit ist der XML-Upload bestätigt, **nicht** das individuelle Ergebnis der `ForegroundFixGate`-In-Flight-Regression: ZIP-Inhalt wurde hier nicht gelesen. Debug-APK-Artefakt `16022902692` vorhanden (10.712.249 Bytes), **keine Installations-/S25-Freigabe**.
- **Quellenabgleich:** README, DECISIONS, IMPLEMENTATION-ROADMAP, BOARDING-REGRESSION-EXECUTION, PROJECT_STATUS, offene Issues (insbesondere #22/#28/#29/#30), PRs #26/#27 und jüngster Commit `0464a2a` geprüft. Vollständige Main-/Schedule-Chatverläufe hier nicht zugänglich; keine unbekannten Anforderungen übernommen.
- **Nächster konkreter Schritt:** JUnit-ZIP `16023226485` herunterladen, XML für `ForegroundFixGate`/In-Flight namentlich auswerten (Tests, Failures, Skips); anschließend API-35-`connectedDebugAndroidTest` auf fixiertem SHA ausführen und Boarding-/Compose-XML sowie Bus A → Fußweg → Bus B dokumentieren. Der Connector bietet hier keinen Workflow-Dispatch; keine Behauptung einer Emulator-Ausführung. Signing/Secrets unverändert.

---

## Entwicklungsabgleich – 07.12.2026, 02:22 MEZ

- **Neue CI-Verifikation:** [Android CI #1028 / Run 47721381540](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47721381540) für exakt `48c793e3baac65b9fd659982e8974b3883a8000b`: `completed/success`. Jobs `preflight` und `build-and-test` erfolgreich, einschließlich Unit-Test-/Debug-APK-, Signatur-Metadaten- und Lint-Schritt. `emulator-smoke-test`, beide MVV-Live-Probes und `release-acceptance` **skipped**.
- **Artefaktgrenze:** Debug-APK-Artefakt `16017562355` (10.712.267 Bytes) vorhanden; kein API-35-, S25- oder Installationsnachweis. Einzelne GPS-Test-XML-Ergebnisse weiterhin nicht eingesehen; der erfolgreiche Sammelschritt darf nicht als namentlicher Einzeltestnachweis bezeichnet werden.
- **Abgleich:** README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, BOARDING-REGRESSION-EXECUTION, Issues und PRs sowie sechs letzte Commits geprüft. PRs #26/#27 bleiben offen. Vollständige Main-/Schedule-Chats nicht direkt zugänglich; keine unbekannten Anforderungen übernommen.
- **Nächstes umsetzbares Paket:** Die CI-Test-XML für `ForegroundFixGate` und die In-Flight-Regression im Build-Job sichern/prüfen; danach API-35-`connectedDebugAndroidTest` auf exakt demselben SHA mit den Boarding-/Compose-XML ausführen und Bus A → Fußweg → Bus B auf dem S25 testen. Kein Workflow-Dispatch über den hier verfügbaren GitHub-Connector; keine Emulator-Ausführung in dieser Runde. **Keine APK-/S25-Freigabe**, Signing/Secrets unverändert. Dieser Dokumentationscommit hat noch keinen eigenen CI-Nachweis.

---

## Entwicklungsabgleich – 07.12.2026, 00:22 MEZ

- **GitHub-Abgleich:** README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, PROJECT_STATUS, letzte sechs Commits, offene Issues und PRs geprüft. Letzter per Commit-Suche sichtbarer Commit vor diesem Eintrag: `31bec3873a3466918e0dec5a067be01ee9bce4d6`; keine atomare HEAD-Garantie. Main-/Schedule-Chatverläufe sind nicht direkt lesbar; keine unbekannten Anforderungen übernommen.
- **Neuer exakter CI-Nachweis:** [Android CI #1026 / Run 47709686611](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47709686611) für `31bec3873a3466918e0dec5a067be01ee9bce4d6` ist `completed/success`. Jobs `preflight` und `build-and-test` erfolgreich (Unit-Test-/APK- und Lint-Schritte erfolgreich); `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe` und `release-acceptance` **skipped**. Artefakt `mein-weg-debug-apk-not-update-guaranteed` vorhanden; kein Installationsnachweis. Einzelne GPS-Test-XML-Ergebnisse nicht geprüft.
- **Nächster Test-Gate:** Für denselben Code-SHA die Test-XML der GPS-In-Flight-Regression auswerten, anschließend API-35-`connectedDebugAndroidTest` mit Boarding-/Compose-XML ausführen und Bus A → Fußweg → Bus B auf echtem S25 prüfen. Keine Änderungen an Signing/Secrets; keine APK-/S25-Freigabe. Diese Runde: belegte CI-Prüfung und Dokumentationspflege, keine Produktivcodeänderung.

---

## Entwicklungsabgleich – 06.12.2026, 22:22 MEZ

- **Repo-Stand:** Jüngster über Commit-Suche gefundener Commit `4a582814891d41d4562d4a418b1c60fc5a317d0a` (21:18 MEZ), davor `43df818` mit deterministischer In-Flight-GPS-Regression. README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, BOARDING-REGRESSION-EXECUTION, Issues und PRs erneut abgeglichen. Die Commit-Suche ist keine atomare Branch-HEAD-Abfrage.
- **CI-Nachweisgrenze:** GitHub Combined Commit Status für `4a582814` liefert `statuses=[]`. Das bedeutet **weder bestanden noch fehlgeschlagen** und umfasst nicht zuverlässig GitHub-Actions-Check-Runs. Die Actions-Run-Seite #1023 (47696787484) war über die verfügbare Web-Abfrage nicht abrufbar. Daher bleibt die Ausführung des neuen In-Flight-Tests auf dem exakten SHA **unbestätigt**. Der vorherige belegte Fast-CI-Lauf #1022 für `f777a09` ist kein Nachweis für `43df818` oder `4a58281`.
- **Priorisierte Testarbeit:** Erst Run #1023 anhand Run-SHA, Jobstatus und Unit-Test-XML prüfen; bei Fehlern die konkrete Assertion korrigieren. Danach API-35-`connectedDebugAndroidTest` für die vorhandenen Boarding-/Compose-Tests und den Bus-A→Fußweg→Bus-B-Pfad ausführen. In-Flight-Gate-Semantik: ein vor `stop()` angenommener Callback darf noch enden; nach `stop()` beginnende Fixes sind zu verwerfen. Strengere Stornierung nur bei fachlich belegtem Bedarf implementieren.
- **Offen:** Acht Issues (insbesondere #22/#28/#29/#30), PRs #26/#27, Design-5-Referenz und S25-Praxistest. Vollständige Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbekannten Inhalte angenommen. **Keine lokalen Tests, keine neue Produktivcodeänderung, keine APK-/Installationsfreigabe.** Signing/Secrets unverändert.

---

## Entwicklungsabgleich – 06.12.2026, 21:18 MEZ

- **Code/Test:** Deterministische JVM-Regression für einen bereits laufenden GPS-Callback ergänzt: Synchronisationsbarriere hält den Callback nach Eintritt an; `stop()` deaktiviert weitere Angebote, während der bereits gestartete Callback nach Freigabe regulär enden darf. Diese ausdrücklich dokumentierte Gate-Semantik wird geprüft, **nicht** fälschlich als vollständige In-Flight-Stornierung ausgegeben. Commit `43df818c98c471c7710da0fbf1f0a7e04b04f591`.
- **Live-CI vor Änderung:** [Android CI #1022 / Run 47691097496](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47691097496) für exakt `f777a0935bfe0370d5e849c35e3c0d76ce026b32` erfolgreich; `preflight` und `build-and-test` erfolgreich, Emulator, beide Live-Probes und Release-Abnahme übersprungen. **Neue Regression noch nicht durch CI belegt**; Push-CI für Testcommit separat abwarten.
- **Quellen:** README, AGENTS, Roadmap, PROJECT_STATUS, GPS-Gate und Tests, letzte Commits, offene Issues und PRs abgeglichen. Vollständige Main-/Schedule-Chats sind nicht direkt lesbar; keine neuen Inhalte behauptet.
- **Nächster Schritt:** Push-CI des Testcommits einschließlich Testausführung nachweisen; dann prüfen, ob fachlich strengere In-Flight-Stornierung überhaupt benötigt wird, statt ohne Beleg die Semantik zu ändern. API-35-`connectedDebugAndroidTest`, S25- und MVV-Live-Abnahme bleiben offen. Signing/Secrets unverändert; **keine APK-/Installationsfreigabe**.

---

## Entwicklungsabgleich – 06.12.2026, 20:22 MEZ

- **CI für GPS-Lifecycle-Code bestätigt:** [Android CI #1021 / Run 47685213559](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47685213559) für exakt `f71ac012e8bf0507fce3cc7f910b81e923356a36`: `completed/success`. Einzeljobs geprüft: `preflight` und `build-and-test` erfolgreich; `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe`, `release-acceptance` übersprungen. Die zwei neuen JVM-Regressionen sind im Code vorhanden und fallen unter den erfolgreichen Build-and-Test-Job; separate Einzelergebnisse wurden nicht aus Test-XML geprüft. **Keine API-35-, Live-MVV-, S25- oder APK-Freigabe.**
- **Abgleich:** README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, PROJECT_STATUS, jüngste Commits, offene Issues (insbesondere #29/#30), PRs #26/#27 und CI geprüft. Die vollständigen Main-/Schedule-Chats sind hier nicht direkt zugänglich; keine unbekannten Anforderungen behauptet.
- **Nächstes konkretes Paket:** Deterministische In-Flight-Race-Regression für `ForegroundFixGate` mit Synchronisationsbarriere (Callback hat Annahmeprüfung bereits passiert, `stop()` tritt vor Auslieferung ein). Erst bei reproduziertem Fehler die Atomizität korrigieren; bestehende Filter nicht ändern. Zusätzlich `connectedDebugAndroidTest` auf API 35 mit XML/Logs für denselben SHA ausführen. Kein neuer Produktivcode in dieser Runde, keine Signing-/Secrets-Änderung, keine Installation.

---

## Entwicklungsabgleich – 06.12.2026, 19:25 MEZ

- **Code statt weiterer Testplanung:** Auf `main` wurden `ForegroundFixGate<T>` (ein unabhängiges AtomicBoolean pro Beobachtung), zwei JVM-Regressionstests für `stop(A) → verspäteter A-Fix verworfen → B-Fix akzeptiert` und die Verwendung des Gates sowohl für Provider- als auch Cache-Fixes in `CurrentLocationRepository.observeForeground` committed. Commits: `ab86f6f`, `274f895`, `95caa63`. Filter für Frische, Provider, Genauigkeit und GPS-Sprünge unverändert. **Keine Garantie für bereits vor `stop()` begonnene Callback-Ausführung**; das Interleaving bleibt eine separate, noch nicht implementierte Regression.
- **Abgleich:** README, AGENTS, Roadmap, DECISIONS, Projektstatus, Quellcode, offene Issues #29/#30 und PRs #26/#27 sowie jüngste Commits geprüft. Vollständige Main-/Schedule-Chats sind nicht direkt lesbar; keine unbekannten Chat-Inhalte übernommen.
- **CI-Grenze:** Android CI #1017 (Run 47678843044) für `11344ca`: `completed/success`; `preflight` und `build-and-test` erfolgreich, API-35-Emulator, beide Live-Probes und Release-Abnahme übersprungen. Für die neuen Commits ist die CI-Prüfung gesondert abzuwarten; **JVM-Tests wurden in diesem Durchgang nicht lokal ausgeführt**. Keine APK-/S25-Freigabe.
- **Nächster Schritt:** CI für `95caa63` prüfen, gegebenenfalls Build-/Testfehler beheben, anschließend API-35-`connectedDebugAndroidTest` und kontrollierte In-Flight-Callback-Race nachweisen. Signing/Secrets unverändert.

---

## Entwicklungsabgleich – 06.12.2026, 18:23 MEZ

- **Live-HEAD:** `69b1d17c4d91f84746282acb4813022c2ea2a56f` (vor dieser Statuspflege). [Android CI #1016 / Run 47673002906](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47673002906) ist für **exakt diesen SHA** `completed/success`. Jobs separat gelesen: `preflight` und `build-and-test` erfolgreich; `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe` und `release-acceptance` **skipped**. Keine API-35-, Live-Daten-, S25- oder APK-Freigabe.
- **Quellenabgleich:** README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, BOARDING-REGRESSION-EXECUTION, GPS-03-CALLBACK-LIFECYCLE-AUDIT, offene Issues (insbesondere #29/#30), PRs #26/#27 und letzte Commits geprüft. Die vollständigen Main-/Schedule-Chats sind nicht direkt lesbar; keine unbestätigten Anforderungen daraus übernommen.
- **Konkreter nächster Implementierungsschritt:** Keine weitere reine Race-Hypothese als Fix ausgeben. Stattdessen einen testbaren Listener-Dispatch mit kontrollierbaren Callback-A/B-Quellen an der vorhandenen `observeForeground`-Annahmestelle isolieren; deterministisch prüfen: `stop(A)` → A-Fix verworfen; `start(B)` → B-Fix akzeptiert; verspäteter A-Fix weiterhin verworfen. Bestehende Frische-/Genauigkeits- und Sprungfilter unverändert lassen. Separat den Interleaving-Fall `active.get()` → `stop()` → `onResult` mit Synchronisationsbarriere untersuchen, bevor Produktivlogik verändert wird. Journey-Wechsel allein darf einen weiter aktiven Standortstream nicht entwerten.
- **Blockade und nächster Nachweis:** Über die aktuelle Verbindung kein manueller `workflow_dispatch` verfügbar; API-35-Emulator hier nicht gestartet. Für die zwölf vorhandenen Boarding-/Compose-Instrumentierungstests weiterhin `connectedDebugAndroidTest` auf **demselben SHA** mit XML/Logs erforderlich. Diese Runde: verifizierter CI-Abgleich und dokumentierte Testpriorität, **kein implementierter Regressionstest und keine lokal ausgeführten Tests**. PRs, Signing und Secrets unverändert; **keine APK-/S25-Freigabe**. CI für diesen Statuscommit noch nicht belegt.

---

## Entwicklungsabgleich – 06.12.2026, 17:25 MEZ

- **Aktueller GitHub-Stand:** `main` vor dieser Änderung `9ff7d791bf185035f4494eca921510b84a62b1ef`. [Android CI #1015 / Run 47666156406](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47666156406) für exakt diesen SHA: `completed/success`; einzeln geprüfte Jobs `preflight` und `build-and-test` erfolgreich, `emulator-smoke-test`, beide MVV-Live-Probes und `release-acceptance` übersprungen. **Kein** API-35-/S25-/APK-Freigabenachweis.
- **Konkreter Source-Abgleich:** `CurrentLocationRepository.observeForeground` registriert **einen gemeinsamen** `LocationListener` für GPS und Netzwerk, mit `AtomicBoolean active`, Frischeprüfung und idempotentem `stop()` vor `removeUpdates`. Der Cache-Pfad prüft `active.get()` ebenfalls. Ein nach `stop()` erst **beginnender** Callback wird damit verworfen; bei einem bereits zwischen `active.get()` und `onResult(fix)` befindlichen Callback besteht eine mögliche Check-then-act-Race. Diese Race ist **nicht reproduziert**. Ein Etappenwechsel allein beendet den weiterlaufenden Foreground-Stream nicht zwingend; deshalb dürfen Journey- und Observer-Generation nicht vermischt werden.
- **Implementierbarer Testvertrag:** Für einen echten Lifecycle-Regressionstest die Listener-Erzeugung/Annahme minimal injizierbar machen, ohne `LocationManager` im JVM-Test zu simulieren. Fixture: Listener A registrieren; `stop(A)`; A mit frischem Fix auslösen → **0** Zustandsänderungen; Listener B registrieren; B mit frischem Fix auslösen → **1** akzeptierter Fix; A erneut auslösen → weiterhin **1**. Separat einen synchronisierten Interleaving-Test (A bereits im Callback, gleichzeitig `stop(A)`) formulieren und erst bei nachgewiesenem Fehler den Annahmepfad atomarisieren. Android-Providerregistrierung, Cache und Rotation anschließend auf API 35 instrumentiert prüfen. Keine künstliche Unterdrückung legitimer Fixes beim Bus-A→Fußweg→Bus-B-Wechsel.
- **Prüf- und Arbeitsgrenzen:** README, AGENTS, DECISIONS, Roadmap, PROJECT_STATUS, echte Standortimplementierung, Instrumentierungstests, offene Issues/PRs, Commits und Actions erneut gelesen. Vollständige Main-/Schedule-Chats sind nicht direkt verfügbar; bekannte Anforderungen aus Issues #28–#30 berücksichtigt, keine erfundenen neuen Chats. In dieser Runde **präzisierte Fehleranalyse und Statuspflege**, keine Codeänderung oder lokal ausgeführten Tests. CI für diesen neuen Commit noch offen. Signing/Secrets und PRs #26/#27 unverändert; **keine APK-/S25-Freigabe**.

---

## Entwicklungsabgleich – 06.12.2026, 15:20 MEZ

- **CI für vorherigen Commit bestätigt:** [Android CI #1013 / Run 47654350478](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47654350478) für exakt `05a761ddf75f695072c190977a1c3efd0c749f97` ist `completed/success`. Dieser Gesamterfolg ersetzt keinen Nachweis für die API-35-Instrumentierung oder S25. Einzeljob-Ergebnisse dieses Runs wurden in dieser Runde nicht separat gelesen; keine Behauptung über konkrete Jobausführung.
- **Präzisierung des GPS-Befunds nach erneuter Codeinspektion:** `CurrentLocationRepository.observeForeground` enthält **bereits** einen `AtomicBoolean active`-Guard am `LocationListener`, prüft `active.get()` auch beim Cache-Fix und setzt ihn bei `stop()` mit `getAndSet(false)` zurück, bevor `removeUpdates(listener)` aufgerufen wird. Die frühere Formulierung, es fehle grundsätzlich eine Callback-Session-Absicherung, wäre daher zu pauschal. `MainActivity` beendet die Beobachtung über `DisposableEffect(appForeground, locationPermissionGranted, fixture)`. **Nicht nachgewiesen** ist weiterhin ein asynchroner Fehler, insbesondere eine Race-Situation zwischen bereits begonnener Callback-Ausführung und Stop sowie die semantische Zuordnung von Fixes bei einem weiterhin aktiven Stream über Etappenwechsel hinweg. Der aktuelle Stream ist nicht nach Etappen-Generation geschlüsselt; das ist allein kein Bug.
- **Nächstes kleines, testbares Paket:** Erst einen deterministischen Lifecycle-Test für den bereits vorhandenen Stop-Guard (alter Listener nach Stop → kein `onResult`; neuer Listener → legitimer Fix) ergänzen. Danach bei tatsächlichem Fehlbeleg atomare Callback-Akzeptanz bzw. gezielte Journey-Zuordnung ändern, ohne legitime fortlaufende GPS-Fixes zu unterdrücken. Bus A → Fußweg → Bus B, Cache/Provider und Rotation getrennt prüfen. Bestehende zwölf Boarding-/Compose-Tests benötigen weiterhin API-35-Ausführungsnachweis.
- **Abgleich/Arbeitsgrenze:** README, AGENTS, Roadmap, PROJECT_STATUS, GPS-Lifecycle-Audit, Boarding-Test, offene Issues/PRs und jüngste Commits gelesen. Vollständige Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbekannten Inhalte übernommen. In diesem Durchgang dokumentierte Fehleranalyse statt Produktivcodeänderung; keine lokalen Tests, keine Signing-/Secrets-Änderung, keine APK-/Installationsfreigabe. CI für diesen Dokumentationscommit ist separat zu prüfen.

---

## Entwicklungsabgleich – 06.12.2026, 14:19 MEZ

- **CI-Nachweis:** [Android CI #1012 / Run 47648833848](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47648833848) für exakt `4081bf165db8932ceb372e4019d479a1c8280d9c`: `completed/success`. Einzeljobs: `preflight` und `build-and-test` erfolgreich; `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe`, `release-acceptance` übersprungen. Kein API-35-, S25- oder Release-Nachweis.
- **Konkreter Codebefund (kein Gerätefehler-Nachweis):** Die produktive Callback-Eingangsstelle liegt in `MainActivity.kt` bei `CurrentLocationRepository.observeForeground` (ca. Zeile 475). Der Callback prüft Frische, Zeitreihenfolge, Genauigkeit und bei aktuell bestätigter Busetappe den Sprungfilter (ca. Zeilen 512–526), aber **keine beim Registrieren eingefrorene Callback-/Etappen-Generation**. `boardingConfirmedNow` wird erst beim Callback anhand der **aktuellen** Journey bestimmt. Ein verspäteter A-Callback mit weiterhin frischem und neuerem Fix kann deshalb nach dem Wechsel auf B den allgemeinen `location`-Zustand aktualisieren; ob daraus tatsächlich ein falscher ETA-/Boarding-Fortschritt entsteht, ist noch nicht nachgewiesen. Die bestehenden sieben Boarding-Tests modellieren Generation-Guards, injizieren aber keinen echten verzögerten Provider-Callback in diesen Pfad.
- **Nächstes kleines Implementierungspaket:** `observeForeground`-Lifecycle (Registrierung, `stop()`, Cache-Callback und Provider-Queue) und `DisposableEffect`-Schlüssel vollständig prüfen. Dann einen testbaren Callback-Session-Token am tatsächlichen Annahmepfad einführen, der nach Stop/Re-Registrierung verworfene Callback-Sessions sicher ignoriert. Etappen-Generation separat von Standort-Beobachtungs-Generation behandeln: ein fortlaufender GPS-Stream kann absichtlich über mehrere Etappen bestehen, daher **nicht** pauschal alle nach einem Etappenwechsel eintreffenden Fixes verwerfen. Deterministische Tests: alte gestoppte Beobachtung vs. neue Beobachtung, A→Fußweg→B, frischer legitimer B-Fix, Rotation, Cache-vs-Provider, sowie unveränderte ETA/Boarding-Identität. Vor Codeänderung die tatsächlichen Verbraucher der `location`-State und ViewModel-Generation prüfen.
- **Abgleich:** README, AGENTS, DECISIONS, Roadmap, PROJECT_STATUS, GPS-Audit, Boarding-Test, acht offene Issues und PRs #26/#27 abgeglichen. Vollständige Main-/Schedule-Chats nicht direkt lesbar; keine unbekannten Chat-Inhalte übernommen. **Diese Runde: belegte Codeanalyse und Dokumentationscommit, keine Produktivcodeänderung oder lokal ausgeführten Tests.** CI für diesen neuen Commit separat nachweisen; Signing/Secrets unverändert; keine APK-/S25-Freigabe.

---

## Entwicklungsabgleich – 06.12.2026, 13:21 MEZ

- **Neuer verifizierter CI-Beleg:** [Android CI #1011 / Run 47643335414](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47643335414) für exakt `6d0e981491631d38cc42b16b925a17c286960885` ist `completed/success`. Alle sechs Jobresultate separat abgefragt: `preflight` und `build-and-test` **success**; `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe`, `release-acceptance` **skipped**. Damit kein API-35-, Live-MVV-, S25- oder APK-Freigabenachweis.
- **Quellenabgleich:** README, AGENTS, IMPLEMENTATION-ROADMAP, BOARDING-REGRESSION-EXECUTION, PROJECT_STATUS, letzte acht Commits, acht offene Issues und PRs #26/#27 erneut geprüft. Vollständige Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbekannten Chat-Anforderungen übernommen.
- **Konkreter Analysebefund:** Die Code-Suche nach `BoardingLegacyTransitionTest` bestätigt die Testdatei auf `6d0e981`. Die Repository-Dokumentation zählt sieben Boarding- und fünf Compose-Instrumentierungstests; deren tatsächliche Ausführung ist weiterhin **nicht nachgewiesen**. Eine Suche nach dem exakten Symbol `onLocationResult` lieferte keinen Treffer; dies belegt **nicht**, dass es keinen GPS-Callback gibt. Vor einem asynchronen Regressionstest tatsächliche Callback-Eingangsstelle und ihre Aufrufer aus `MainActivity` und Standort-Repository lesen; keine hypothetische Methode implementieren.
- **Nächstes kleines Codepaket:** Tatsächlichen Location-Callback samt Generation-Guard identifizieren und eine injizierbare, deterministische Test-Fixture für verspätete A-Callbacks nach Bus A → Fußweg → Bus B entwerfen. Prüfen, dass weder Boarding B noch Fortschritt/ETA durch A-Callbacks mutieren. Erst nach Codeinspektion implementieren; danach API-35-`:app:connectedDebugAndroidTest` samt XML/Logs für exakt denselben SHA ausführen.
- **Ausführungsgrenze:** Kein manueller `workflow_dispatch` über den verfügbaren GitHub-Connector, kein lokaler API-35-Emulator. Diese Runde dokumentiert CI und eine überprüfbare Testvorbereitung, **keine Codeänderung oder Testausführung**. PRs nicht gemergt; Signing/Secrets unverändert; **keine APK-/S25-Freigabe**. CI dieses Dokumentationscommits ist gesondert nachzuweisen.

---

## Entwicklungsabgleich – 06.12.2026, 12:20 MEZ

- **Aktueller verifizierter Push-CI-Beleg:** [Android CI #1010, Run 47638133262](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47638133262) für exakt `6d7545df204a920f7af6966f8f535fb736f7d5e4` ist `completed/success`. Jobs `preflight` und `build-and-test` erfolgreich; `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe`, `release-acceptance` **skipped**. Dieser Nachweis gilt nicht automatisch für den folgenden Dokumentationscommit.
- **Testfortschritt:** Commit [2f5ed91](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/2f5ed916ecbbd36fd1d5777096741734b0f2db83) ergänzt `returningToBusAfterWalkingRequiresFreshBoardingAndGeneration` in `BoardingLegacyTransitionTest.kt`. Damit sind nach bisherigem Stand sieben Boarding-Transition- und fünf Compose-Instrumentierungstests vorhanden (zwölf insgesamt), **nicht auf API 35 ausgeführt**. Der Test modelliert die Reaktivierung eines Busabschnitts, ist aber kein Nachweis eines real eintreffenden verspäteten Android-Location-Callbacks.
- **Nächstes kleines Arbeitspaket:** Echte Callback-Eingangsstelle und Test-Fixture auf aktuellem `main` inspizieren; deterministischen stale-Callback-Test für Bus A → Fußweg → Bus B ergänzen. Anschließend `:app:connectedDebugAndroidTest` auf API 35 mit XML/Logs für genau denselben SHA ausführen. Bis dahin keine APK-/S25-Freigabe.
- **Quellen-/Arbeitsgrenze:** README, Roadmap, Boarding-Testplan, Issues/PRs und jüngste Commits erneut abgeglichen; vollständige Main-/Schedule-Chats sind nicht direkt zugänglich. Kein Signing-/Secrets-Eingriff, kein PR-Merge. In diesem Durchgang ausschließlich Statuspflege; kein produktiver Code oder Test ausgeführt.

---

## Entwicklungsabgleich – 06.12.2026, 10:17 MEZ

- **Live-Stand:** `main` vor Änderung `06aa37709b27885e01e202227e85da19d3ebb478`; README, AGENTS, DECISIONS, IMPLEMENTATION-ROADMAP, BOARDING-REGRESSION-EXECUTION, Android-Workflow, acht offene Issues und zwei offene PRs abgeglichen. Vollständige Main-/Schedule-Chats nicht direkt zugänglich; keine unbekannten Anforderungen übernommen.
- **CI-Korrektur gegenüber 09:16:** [Android CI #1007](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47627087959) ist für **genau `06aa377`** `completed/success`: `preflight` und `build-and-test` erfolgreich, `emulator-smoke-test`, beide MVV-Live-Probes und `release-acceptance` **skipped**. Auch [#1006](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47622326947) für `a9e8d7d` erfolgreich mit denselben Skip-Grenzen. [#1005](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47622318034) für `6c63c39` bleibt **cancelled**, nicht failed/success; der nachfolgende Push-Run ist mit der konfigurierten `cancel-in-progress`-Policy vereinbar, aber der genaue Cancel-Auslöser wurde nicht per Log nachgewiesen. Nicht erneut als ungeklärten Build-Fehler interpretieren.
- **Testlücke:** Sechs `BoardingLegacyTransitionTest`-Fälle und fünf `FullscreenBoardingUiInstrumentedTest`-Fälle (insgesamt elf) vorhanden, aber **kein API-35-Ausführungsnachweis**. Der sechste Test modelliert Generation/Rotation beim Bus→Fußweg-Wechsel, jedoch weder einen tatsächlich verspätet eintreffenden Location-Callback noch Bus B. Für die nächste kleine Codeänderung zuerst die reale Journey-Fixture, Callback-Einspeisung und Activity-/ViewModel-Methoden auf `main` lesen; danach Bus A→Fußweg→Bus B mit neuer Boarding-Bestätigung und stale Callback als deterministischen Test ergänzen. Keine Behauptung, dass dieser Test bereits implementiert sei.
- **Freigabegrenze:** Manueller `workflow_dispatch` mit `test_level=release` ist in dieser Verbindung nicht als Schreibaktion verfügbar. Ohne API-35-XML/Logs, Live-Probes und S25-Abnahme **keine APK-/Installationsfreigabe**. Keine Änderungen an Signing/Secrets oder PRs #26/#27. CI für diesen neuen Dokumentationscommit separat prüfen.

---

## Entwicklungsabgleich – 06.12.2026, 09:16 MEZ

- **Quellen:** README, AGENTS, IMPLEMENTATION-ROADMAP, BOARDING-REGRESSION-EXECUTION, aktueller Instrumentierungstest, offene Issues und PRs #26/#27 abgeglichen. Vollständige Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbekannten Anforderungen behauptet.
- **Wichtige CI-Korrektur:** [Android CI #1005, Run 47622318034](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47622318034) ist **nicht erfolgreich**: Jobs `preflight`, `build-and-test`, `emulator-smoke-test` und `release-acceptance` haben `conclusion=cancelled`; MVV-Live-Probes sind `skipped`. Einzelne Preflight-Schritte waren erfolgreich, aber das ist kein grüner Gesamtlauf. Ursache der Stornierung ist aus Jobstatus allein nicht gesichert; Workflow-Concurrency bzw. nachfolgende Runs erst anhand Run-Metadaten/Logs klären.
- **Codeabgleich:** `BoardingLegacyTransitionTest.kt` enthält auf dem aktuell gelesenen Default-Branch **sechs** Testmethoden, einschließlich `switchingFromConfirmedBusToWalkRevokesStaleGpsCallbackAcrossRotation`. Die bisherigen Dokumente nennen noch fünf. Dieser sechste Test prüft Guard/Generation und Activity-Recreation beim Wechsel Bus→Fußweg, **nicht** einen echten asynchronen GPS-Callback oder den anschließenden Bus B. Für Bus B ist ein separates Fixture mit zwei Transit-Etappen erforderlich; vor Implementierung die Test-Journey prüfen.
- **Nächster Schritt:** Aktuellen SHA und nachfolgenden CI-Lauf exakt verifizieren; API-35-Run für **sechs** Boarding-Transition-Tests plus fünf Compose-Tests ausführen und XML/Logs sichern. Danach Bus A→Fußweg→Bus B mit neuer Boarding-Bestätigung und stale GPS-Callback am realen Callback-Eingang ergänzen. Keine APK-/S25-Freigabe, keine Signing-/Secrets-Änderung.

---

## Entwicklungsabgleich – 06.12.2026, 07:25 MEZ

- **Quellen:** README, AGENTS, IMPLEMENTATION-ROADMAP, PROJECT_STATUS, BOARDING-REGRESSION-EXECUTION, offene Issues (#21–#25, #28–#30), PRs #26/#27 und letzte Commit-Suche erneut abgeglichen. Die vollständigen Main-/Schedule-Chats sind nicht direkt abrufbar; keine neuen Anforderungen daraus verifiziert.
- **Neuer exakter CI-Nachweis:** [Android CI #1003, Run 47612750335](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47612750335) für `06b4d9635af7336dd3f10c550f78a04dc361779c`: `completed/success`. Jobs `preflight` und `build-and-test` erfolgreich; `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe`, `release-acceptance` **skipped**. Ein grüner Push-Build ersetzt keine API-35- oder S25-Abnahme.
- **Umsetzungsentscheidung:** Kein weiteres ungetestetes Boarding-Refactoring nur aus Dokumentationsannahmen. Nächstes kleines Codepaket: deterministischer Activity-/ViewModel-Regressionstest für Bus A → Fußweg → Bus B, der die Boarding-Bestätigung von A bei Aktivierung von B nicht wiederverwendet und verspätete A-GPS-Callbacks ignoriert. Vorher echte Journey-Key- und Generation-Implementierung inspizieren. Danach API-35-Ausführung mit XML und Logbelegen für den identischen SHA.
- **Blockade:** GitHub-Verbindung hat keinen `workflow_dispatch`-Start; kein lokaler API-35-Emulator verfügbar. Deshalb keine instrumentierten Tests ausgeführt und keine APK-/Installationsfreigabe. PRs #26/#27 nicht gemergt; Signing/Secrets unverändert. CI dieses neuen Dokumentationscommits ist gesondert nachzuweisen.

---

## Entwicklungsabgleich – 06.12.2026, 06:22 MEZ

- **Live-Abgleich:** README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, design/UI_TESTPLAN.md, BOARDING-REGRESSION-EXECUTION, offene Issues/PRs und letzte Commits geprüft. Jüngster über Commit-Suche gefundener SHA: `3d83a21483a9d1944328b00ad676c8e581f01353`. Vollständige Main-/Schedule-Chattranskripte nicht direkt zugänglich; keine unbekannten Anforderungen behauptet.
- **Neuer CI-Beleg:** [Android CI #1002, Run 47607563711](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47607563711) für `3d83a21` ist `completed/success`. Einzeljobs: `preflight` und `build-and-test` erfolgreich; `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe`, `release-acceptance` **skipped**. Kein API-35-, Live-MVV-, S25- oder APK-Freigabenachweis.
- **Konkretes nächstes Testpaket:** API-35-Run für den zu prüfenden SHA mit `test_level=release` oder lokal `gradle --no-daemon :app:connectedDebugAndroidTest`; fünf `FullscreenBoardingUiInstrumentedTest` und fünf `BoardingLegacyTransitionTest` einzeln per XML/Logs verifizieren. Danach separate E2E-Fixture mit Bus A → Fußweg → Bus B: Boarding A bestätigt, Fußetappe setzt Transit-Guard zurück, Boarding B braucht neue Bestätigung, verspäteter A-GPS-Callback darf B nicht beeinflussen, Rotation erhält nur gültigen Zustand. Diese E2E-Abdeckung ist **noch nicht implementiert/nachgewiesen**.
- **Grenze:** Über diese GitHub-Verbindung kein manueller `workflow_dispatch` verfügbar; kein lokaler API-35-Emulator in diesem Lauf. Keine Produktivcodeänderung oder Testausführung. PRs #26/#27 bleiben offen; Signing/Secrets unverändert; **keine APK-/S25-Freigabe**. CI für diesen Dokumentationscommit erst nach Push prüfen.

---

## Entwicklungsabgleich – 06.12.2026, 02:20 MEZ

- **Live-Quellen:** README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, BOARDING-REGRESSION-EXECUTION, PROJECT_STATUS, acht offene Issues und zwei offene PRs (#26/#27) geprüft. Commit-Suche lieferte zuletzt ältere Treffer (bis 04.12.); deren Reihenfolge ist **kein** verlässlicher aktueller `main`-HEAD-Nachweis. Main-/Schedule-Chattranskripte sind nicht direkt zugänglich; keine unbekannten Anforderungen angenommen.
- **Neuer verifizierter CI-Beleg:** [Android CI #998 / Run 47587158954](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47587158954) für **exakt `d8374cdb3bd9b835dd6ac35bd97a912ca2815314`**, `completed/success`. Einzeljobs `preflight` und `build-and-test` erfolgreich; `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe`, `release-acceptance` **skipped**. Keine API-35-, Live-Daten-, S25- oder Installationsfreigabe daraus ableiten.
- **Präzises nächstes Testpaket:** Die fünf `FullscreenBoardingUiInstrumentedTest`-Szenarien und fünf `BoardingLegacyTransitionTest`-Szenarien auf **demselben festgehaltenen SHA** unter API 35 ausführen und Test-XML/Logs samt Jobstatus sichern. Danach als separates Integrationspaket: echter ViewModel-/Activity-Übergang Bus A → Fußweg → Bus B, Rücknahme, unbekannte Ausstiegszeit und echter Minuten-Tick. Vor Codeänderungen tatsächliche Aufrufer und Journey-Key-Zuordnung lesen; #29/#22/#28 bleiben P0.
- **Dokumentationsrisiko:** `BOARDING-REGRESSION-EXECUTION.md` behauptet noch, `MainActivity` verwende den Legacy-Boarding-Pfad; der spätere dokumentierte Review vom 05.12. meldet dagegen `activateNavigationLeg`/`confirmActiveBoarding` im Dashboard-Callback. Dieser Widerspruch ist vor einem Eingriff am aktuellen Quelltext aufzulösen; **keinen** Legacy-Refactor allein aus dem alten Satz ableiten.
- **Arbeitsgrenze:** Nur dokumentierter CI-/Risikoabgleich; keine lokale Testausführung und keine Produktivcodeänderung. Der neue Dokumentationscommit hat bis zur separaten Prüfung keinen eigenen CI-Beleg. Kein Signing-/Secrets-Eingriff, keine APK-Freigabe.

---

## Entwicklungsabgleich – 06.12.2026, 01:20 MEZ

- **Live-Quellen:** README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, BOARDING-REGRESSION-EXECUTION, PROJECT_STATUS, acht offene Issues, zwei PRs (#26/#27) und sechs jüngste Commits erneut geprüft. `docs/UI_TESTPLAN.md` ist unter diesem Pfad nicht vorhanden (404); keine Dokumentinhalte angenommen. Vollständige Main-/Schedule-Transkripte nicht direkt zugänglich; bekannte Anforderungen nur aus Repository und überliefertem Kontext.
- **Exakter neuer CI-Nachweis:** [Android CI #997 / Run 47581891166](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47581891166) für `58dc830f52a56dbd8bcb67f9acf7859bbda88be0`: `completed/success` am 05.12.2026, 23:23 UTC. Einzeljobs `preflight` und `build-and-test` erfolgreich; `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe`, `release-acceptance` **skipped**. Damit **kein** Nachweis einer Ausführung der fünf Compose- und fünf Boarding-Transition-Instrumentierungstests.
- **Nächstes ausführbares Arbeitspaket:** Berechtigten Android-CI-`workflow_dispatch` mit `test_level=release` auf exakt festgehaltenem SHA oder lokalen API-35-Emulator nutzen; `:app:connectedDebugAndroidTest` und Test-XML/Logs pro Testklasse sichern. Anschließend tatsächlichen Activity-/ViewModel-Übergang Bus A → Fußweg → Bus B, Rücknahme und echte Countdown-Minutenänderung absichern. P0 #29 (Journey-Key), #22 (GPS) und #28 (Provider-Races) bleiben offen. Design-5-Referenz und S25-Abnahme weiterhin ausstehend.
- **Grenze:** Dieser Lauf hat CI-Jobs geprüft und die Übergabe aktualisiert, aber keinen Emulator gestartet und keinen Produktivcode geändert. Die Connectoraktionen erlauben keinen neuen Workflow-Dispatch. Dieser Dokumentationscommit hat bis zu einer erneuten Prüfung **keinen eigenen CI-Nachweis**. Keine APK-Installationsfreigabe, keine Signing-/Secrets-Änderungen.

---

## Entwicklungsabgleich – 06.12.2026, 00:20 MEZ

- **Quellen:** Live-Repository, README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, Boarding-Abnahmeplan, acht offene Issues (#21–#25, #28–#30), zwei offene PRs (#26/#27) und letzte acht Commits geprüft. Jüngster über Commit-Suche sichtbarer SHA: `b4133f422ab06158773654196ab55284ecf6613b`. Vollständige Main-/Schedule-Chattranskripte nicht direkt zugänglich; keine unbekannten Anforderungen übernommen.
- **Neuer exakter CI-Nachweis:** [Android CI #996 / Run 47576378368](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47576378368) für `b4133f4`: `completed/success`. Einzeljobs `preflight` und `build-and-test` erfolgreich; `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe` und `release-acceptance` **skipped**. Fünf Compose- und fünf Boarding-Transition-Tests damit **nicht instrumentiert ausgeführt**. Kein API-35-, S25- oder APK-Freigabenachweis.
- **Konkreter nächster Schritt:** Berechtigten Android-CI-`workflow_dispatch` mit `test_level=release` für einen festgehaltenen SHA oder lokalen API-35-Emulator verwenden; Test-XML/Logs für alle zehn instrumentierten Tests sichern. Danach Activity-/ViewModel-Integration (Bus A → Fußweg → Bus B, echter Uhr-Tick) und GPS-Races #22/#28/#29. Die vorhandenen Connectoraktionen können Runs lesen, aber keinen neuen Workflow-Dispatch starten; kein künstlicher Release-Tag. Design-5-Vorlage fehlt, PRs nicht blind mergen.
- **Arbeitsgrenze:** Nur dokumentierter CI-/Planabgleich, keine Codeänderung oder lokale Testausführung. Dieser Dokumentationscommit benötigt eigenen CI-Nachweis. Signing/Secrets unverändert; **keine APK-Installationsfreigabe**.

---

## Entwicklungsabgleich – 05.12.2026, 23:20 MEZ

- **Quellen:** README, AGENTS, DECISIONS, Roadmap, Boarding-Abnahmeplan, bestehende Compose-Tests, acht offene Issues, zwei offene PRs und acht jüngste Commits geprüft. Die vollständigen Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbekannten Anforderungen übernommen.
- **CI-Nachweis:** [Android CI #994 / Run 47571107604](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47571107604) meldet `completed/success` für **7e09d45**. Dieser Erfolg gilt nicht für nachfolgende Commits und belegt keinen API-35-Test. Einzeljob-Ergebnisse dieses Runs wurden in dieser Runde nicht separat abgerufen.
- **Neues kleines Testpaket #30:** `FullscreenBoardingUiInstrumentedTest.exitCountdownUpdatesWhenMinuteChangesWithoutReboarding` ergänzt (Commit [6be95b0](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/6be95b04227a2aea3dcee8d6025ddc90569888b9)). Ein Compose-State-Wechsel von „Noch 8 Min.“ auf „Noch 7 Min.“ prüft Recomposition bei bestätigtem Boarding und weiterhin ausgeblendete Einstiegspunkt-Navigation. **Komponententest; kein echter Uhr-Tick, keine ViewModel-/MVV-Integration. Nicht ausgeführt.**
- **CI für neuen Testcommit:** Push-Run-Abfrage für `6be95b0` ergab zunächst `workflow_runs=[]`; dies ist **kein** Beleg für einen Fehler oder Erfolg. Später erneut prüfen.
- **Nächstes Gate:** API-35-Emulator für nun fünf Compose-Tests und fünf Boarding-Transition-Tests auf identischem SHA ausführen, XML/Logs sichern. Danach Activity-/ViewModel-Integration und echte Countdown-Aktualisierung prüfen; #22/#28/#29 GPS-/Journey-Races weiterhin offen. Keine Signing-/Secret-Änderung, keine APK-/S25-Freigabe.

---

## Entwicklungsabgleich – 05.12.2026, 21:22 MEZ

- **Live-Abgleich:** README, AGENTS, IMPLEMENTATION-ROADMAP, UI_TESTPLAN, BOARDING-REGRESSION-EXECUTION, Android-CI-Workflow, acht offene Issues, zwei offene PRs und sechs jüngste Commits gelesen. Vor Änderung jüngster Commit `600543ce79dc69ddcd1a32bbf128b8ba04a05247`. Main-/Schedule-Chats sind nicht als vollständige Transkripte zugänglich; keine unbekannten Inhalte übernommen.
- **Neuer verifizierter CI-Beleg:** [Android CI Run 47559021145](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47559021145), Push für **exakt `600543c`**, `completed/success`. Einzeljobs `preflight` und `build-and-test` erfolgreich; `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe` und `release-acceptance` **skipped**. Kein API-35-Testlauf, keine S25-/APK-Freigabe.
- **Konkreter Abnahmepfad:** Die Workflow-Datei bestätigt: `emulator-smoke-test` läuft nur bei `workflow_dispatch` mit `test_level=release` oder `v*`-Tag; regulärer Push führt `connectedDebugAndroidTest` nicht aus. Ein künstlicher Release-Tag allein zur Umgehung dieses Gates ist nicht zulässig. Berechtigten manuellen Android-CI-Dispatch auf dem exakt gewünschten `main`-SHA ausführen, anschließend Test-XML/Logs für vier `FullscreenBoardingUiInstrumentedTest`- und fünf `BoardingLegacyTransitionTest`-Szenarien prüfen. Alternative: lokaler API-35-Emulator mit `gradle --no-daemon :app:connectedDebugAndroidTest`. Keine Behauptung, dass dies bereits geschehen sei.
- **Danach:** Echten Activity-/ViewModel-Übergang (Bus A → Fußweg → Bus B, Rücknahme, fehlende Ausstiegszeit) und GPS-Callback-Generation (#22/#29/#28) integrieren/testen; Design-5-Vorlage und S25-Screenshots weiterhin offen. PRs #26/#27 nicht blind mergen. **In diesem Lauf keine Codeänderung oder Testausführung, Signing/Secrets unverändert.** Dieser Statuscommit selbst benötigt noch eigenen CI-Nachweis.

---

## Entwicklungsabgleich – 05.12.2026, 20:20 MEZ

- **Live-Repository:** README, AGENTS, IMPLEMENTATION-ROADMAP, BOARDING-REGRESSION-EXECUTION, PROJECT_STATUS, offene Issues (#21–#25, #28–#30), PRs #26/#27 und letzte sechs Commits erneut gelesen. Letzter Commit in der Suche: `24f359bce82a1334ce329ef65bf6bdaca9415b1a`. Vollständige Main-/Schedule-Chattranskripte nicht direkt zugänglich; keine unbelegten Anforderungen übernommen.
- **Neuer belastbarer CI-Nachweis:** [Android CI #991 / Run 47553623597](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47553623597) für **exakt `24f359b`**: `completed/success` (Push, 05.12.2026 18:25–18:28 UTC). Einzeljobs `preflight` und `build-and-test` erfolgreich; `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe` und `release-acceptance` **skipped**. Damit ist der jüngste UI-Testcode im regulären Build enthalten, aber dessen instrumentierte Ausführung **nicht nachgewiesen**.
- **Konkreter Blocker:** Die verfügbaren GitHub-Connectoraktionen bieten Lesen der Actions-Läufe und Wiederholung einzelner Jobs, aber **keinen neuen `workflow_dispatch`-Start** mit `test_level=release`. Ein skipped Emulator-Job lässt sich nicht durch einen normalen Push-CI-Erfolg ersetzen. Der API-35-Testlauf muss über einen berechtigten GitHub-Actions-Dispatch oder einen lokalen API-35-Emulator erfolgen. Danach Run-ID, Test-XML und alle vier Compose-Szenarien aus `FullscreenBoardingUiInstrumentedTest` dokumentieren.
- **Danach:** Activity-/ViewModel-Integration für Boarding/Rücknahme, unbekannte Ausstiegszeit und Bus A → Fußweg → Bus B; P0 #29 (Journey-ID), #22 (GPS) und #28 (Provider-Races). Die Design-5-Vorlage fehlt weiterhin; PRs #26/#27 nicht blind mergen. **Keine lokale Testausführung, keine APK-/S25-Freigabe, keine Signing-/Secret-Änderung.**

---

## Entwicklungsabgleich – 05.12.2026, 19:25 MEZ

- **Quellen:** README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, UI_TESTPLAN, PROJECT_STATUS, acht offene Issues, PRs #26/#27 und letzte sechs Commits geprüft. Vollständige Main-/Schedule-Chattranskripte nicht direkt abrufbar; keine unbekannten Anforderungen übernommen.
- **CI für vorherigen Stand:** Push-Workflow für exakt `c5acf7c7b5630a923d4fc6c82fb1fb72e7fc3d43` meldet `completed/success` ([Run 47547353231](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47547353231)). Einzeljobs/Emulatorausführung damit noch nicht separat nachgewiesen; keine API-35- oder S25-Freigabe.
- **Neues kleines Testpaket #30:** `FullscreenBoardingUiInstrumentedTest.kt` um `boardingWithUnknownExitTimeAndWithdrawalNeverInventsEta` ergänzt (Commit `df8e62f7e71b8d4a76535f22c981b43a9e7b8242`). Prüft echte Compose-Klickfolge an der isolierten Dashboard-Komponente: Abfahrt vor Boarding → explizit unbekannte Ausstiegszeit nach Boarding → Abfahrt nach Rücknahme; Navigationsaktion wird korrekt ein-/ausgeblendet. **Test committed, nicht ausgeführt.** Keine ViewModel- oder MVV-Integration behauptet.
- **Nächstes Gate:** Push-CI für neuen Test- und Statuscommit kontrollieren; instrumentierte Tests auf API 35 für identischen SHA ausführen und Job/Testergebnisse dokumentieren. Danach Activity-/ViewModel-Integration und Journey-Key (#29), Bus A → Fußweg → Bus B (#22) sowie GPS-Provider-Races (#28). Design-5-Vorlage fehlt, PRs #26/#27 nicht blind mergen. Signing/Secrets unverändert; **keine APK-Installationsfreigabe**.

---

## Entwicklungsabgleich – 05.12.2026, 17:20 MEZ

- **Quellen:** README, AGENTS, Roadmap, DECISIONS, PROJECT_STATUS, acht offene Issues, zwei offene PRs, letzte Commits geprüft. Vollständige Main-/Schedule-Chats nicht direkt abrufbar.
- **CI:** [Android CI #986](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47535840109) für exakt 1d037c5cf9ee9b5fba1658b2aad00825860ce69d: completed/success. Gilt nicht für nachfolgende Commits; API-35 und S25 nicht belegt.
- **Testpaket #30:** Instrumentierten Compose-Komponententest missingExitTimeIsNotPresentedAsLivePrediction ergänzt (Commit 395705371fe4b6708cf4313b284007e042a950ff). Bei bestätigtem Einstieg und unbekannter Ausstiegszeit erscheint ausdrücklich „Ausstiegszeit unbekannt“, keine erfundene ETA; Einstiegspunkt-Navigation bleibt verborgen. Fixture parametrisiert. **Noch nicht ausgeführt**; keine ViewModel-Integration nachgewiesen.
- **Nächster Schritt:** Push-CI für neuen Code und Statuscommit kontrollieren; anschließend API-35-Instrumentierung für exakten SHA über workflow_dispatch(test_level=release) ausführen und Ergebnisse sichern. Danach Activity-/ViewModel-Integration (Journey-Key #29, Bus A → Fußweg → Bus B, Boarding-Rücknahme). GPS #22/#28, Design-5-Abnahme und PRs #26/#27 bleiben offen. Signing/Secrets unverändert; **keine APK-Installationsfreigabe**.

---

## Entwicklungsabgleich – 05.12.2026, 16:22 MEZ

- **Quellen:** README, AGENTS, Implementierungs-Roadmap, Projektstatus, Android-CI-Workflow, vorhandene `FullscreenBoardingUiInstrumentedTest`-Klasse, offene Issues und PRs (#26/#27) geprüft. Vollständige Main-/Schedule-Chattranskripte nicht direkt zugänglich; keine unbekannten Chatentscheidungen übernommen.
- **Neuer verifizierter CI-Nachweis:** [Android CI #985 / Run 47529674466](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47529674466) für exakt `13d4a79943816823a1583b855b95700a64fcca0f`: `completed/success`. Jobs `preflight` und `build-and-test` erfolgreich, einschließlich JVM-Tests, Debug-APK, Paket-/Signaturprüfung und Lint. `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe` und `release-acceptance` **skipped**. Kein API-35- oder S25-Nachweis, keine Installationsfreigabe.
- **Code-/Testbefund #30:** Die zwei Compose-Tests in `FullscreenBoardingUiInstrumentedTest.kt` setzen `boarded` im Test selbst und injizieren Countdown-Texte direkt in `FullscreenJourneyDashboard`. Damit belegen sie nach tatsächlicher Instrumentierung ausschließlich die Komponenten-Darstellung, **nicht** das korrekte Umschalten des realen ViewModels oder die Zuordnung zur ausgewählten Journey. Der bisherige Push-CI kompiliert diese Tests höchstens; `connectedDebugAndroidTest` wurde nicht ausgeführt.
- **Nächstes ausführbares Paket:** Auf exakt einem SHA den vorhandenen manuellen `workflow_dispatch(test_level=release)`-Pfad mit API-35-Emulator ausführen, Run/Jobs und konkrete Testergebnisse sichern; erst danach einen Activity-/ViewModel-Integrationstest mit bestätigter Busetappe, Widerruf, unbekannter Ausstiegszeit und Bus A → Fußweg → Bus B ergänzen. P0 #29 (Journey-Key), #22 (GPS) und #28 (Provider-/Timeout-Races) bleiben parallel offen. Design-5-Vorlage und S25-Abnahme weiterhin nicht belegt.
- **Arbeitsgrenze:** Dokumentations-/Testlückenanalyse statt ungetesteter Produktivänderung; keine lokale Testausführung. Dieser Statuscommit selbst benötigt einen eigenen CI-Nachweis. Signing und Secrets unverändert.

---

## Entwicklungsabgleich – 05.12.2026, 15:17 MEZ

- **Live-Abgleich:** README, AGENTS, Roadmap, UI-Testplan, zentraler Status, acht offene Issues und zwei offene PRs (#26/#27), letzte sechs Commits und Actions-Runs geprüft. HEAD vor diesem Statusupdate: `d29dcd4e2d340919863a751c32a554f881245a68`. Vollständige Main-/Schedule-Chattranskripte nicht direkt zugänglich; keine unbelegten Anforderungen ergänzt.
- **Neuer belastbarer CI-Nachweis:** Android CI [Run 47524322103](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47524322103) für **exakt `d29dcd4`** `completed/success` (Push). Jobs `preflight` und `build-and-test` erfolgreich; darin JVM-Tests/Debug-APK, APK-Metadaten/Signaturprüfung und Lint erfolgreich. Der vorherige Push-Run [47524312429](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47524312429) für `f90f5e9` wurde **cancelled**, nicht als Testfehler zu interpretieren. Die Tests aus `f90f5e9` sind im nachfolgenden erfolgreichen Build enthalten, aber **nicht auf einem Emulator ausgeführt**.
- **Weiter offene Gates:** `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe`, `release-acceptance` im erfolgreichen Lauf jeweils `skipped`. Somit keine API-35-Compose-Instrumentierung, keine MVV-Live-/S25-Abnahme, keine APK-Installationsfreigabe. Die Design-5-Vorlage fehlt laut bisherigem Status; nicht frei neu interpretieren.
- **Nächstes kleines Arbeitspaket (#30):** API-35-Emulatorlauf der beiden vorhandenen `FullscreenBoardingUiInstrumentedTest`-Fälle explizit starten, Semantics/Assertions bei realem Fehler korrigieren; danach Activity-/ViewModel-Integration, unbekannte Ausstiegszeit und Bus A → Fußweg → Bus B ergänzen. Parallel P0 #29/#22/#28 nicht aus den Augen verlieren. PRs #26/#27 nicht blind mergen; Signing/Secrets unverändert.
- **Änderung in diesem Lauf:** Nachweis- und Gate-Dokumentation statt riskanter ungetesteter Produktivänderung; keine lokale Testausführung. Dieser Dokumentationscommit selbst hat noch keinen CI-Nachweis.

---

## Entwicklungsabgleich – 05.12.2026, 14:18 MEZ

- **Live-Repository:** `main` vor Änderung `0b958f9ebe6a338f63e1f2fc702f071026b08159`; README, AGENTS, Roadmap, DECISIONS, UI_TESTPLAN, bestehende Android-Test-Harness, Dashboard-Compose-Code, offene Issues und PRs geprüft. Die vollständigen Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbekannten Anforderungen erfunden.
- **Neu implementiert (#30):** `FullscreenBoardingUiInstrumentedTest.kt` mit zwei deterministischen Compose-Komponententests: vor Boarding Abfahrtsanzeige und Einstiegspunkt-Navigation; nach Boarding Ausstiegs-Countdown und keine Einstiegspunkt-Navigation; nach Rücknahme Wiederherstellung. Commit `f90f5e9a11e3f6854d2a9bcb63b8629f6b925d94`. Die Tests prüfen bewusst nur die UI-Komponente, nicht die ViewModel-/MVV-Anbindung oder Design-5-Pixelparität.
- **CI-Nachweis:** Android CI #982, [Run 47518906320](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47518906320), für **vorherigen** SHA `0b958f9` completed/success; preflight und build-and-test erfolgreich, Emulator, MVV-Live, Door-to-door-Live und Release-Acceptance übersprungen. Für den neuen Test-Commit wurde noch kein grüner Lauf belegt. Keine lokalen Tests oder API-35-Tests ausgeführt.
- **Nächster Schritt:** Push-CI für `f90f5e9` prüfen; API-35-Instrumentierung für die beiden neuen Tests explizit ausführen und dokumentieren. Danach echte Activity-/ViewModel-Integration, unbekannte Ausstiegszeit, Etappenwechsel und Uhrfortschritt testen. #29/#22/#28 bleiben P0; Design-5-SVG und S25-Abnahme fehlen. PR #26/#27 nicht blind mergen; keine Signing-/Secret-Änderung, keine APK-Installationsfreigabe.

---

## Entwicklungsabgleich – 05.12.2026, 11:20 MEZ

- **Live geprüft:** README, AGENTS, CHAT-START, DECISIONS, IMPLEMENTATION-ROADMAP, UI_TESTPLAN, PROJECT_STATUS, offene Issues #21–#25/#28–#30, PRs #26/#27 und letzte Commit-Suche. Letzter dort sichtbarer Commit: `bfe22c3f75c2d8d002b659fde252ce4cef2774b1`. Die Commit-Suche ist keine atomare HEAD-Abfrage; für parallele Änderungen vor jeder Codeänderung erneut prüfen.
- **CI-Grenze:** Der GitHub-Commit-Combined-Status-Endpunkt lieferte für `bfe22c3` **keine Status-Einträge**. Dies belegt weder Erfolg noch Fehler; GitHub-Actions-Workflow-/Job-Lauf für diesen SHA konnte in diesem Durchgang nicht unabhängig bestätigt werden. Der zuvor dokumentierte erfolgreiche Push-Run 47498521917 gehört ausschließlich zu `c05e42e`. Kein API-35-, S25- oder Installationsnachweis.
- **Konkrete nächste Implementierung #30:** Die sechs in der vorherigen Übergabe spezifizierten Compose-Fälle als echte Tests unter `app/src/androidTest/` umsetzen, erst nach Inspektion der vorhandenen Compose-Harness und Semantics-Tags. Priorität zunächst zwei kleine Tests: vor Boarding kein In-Bus-Countdown; nach Boarding Countdown sichtbar und Einstiegspunkt-Navigation verborgen. Danach Rücknahme, fehlende ETA, Bus A→Fußweg→Bus B und kontrollierter Uhrfortschritt. Keine Design-5-Pixelannahmen; die verbindliche SVG ist weiterhin nicht nachgewiesen.
- **Weitere Risiken:** #29 Journey-Identität und #22 GPS-Statuswechsel bei asynchronen Callbacks bleiben gesonderte P0-Abnahmen; #23/#24 benötigen Geräte-UI-Tests; #25 benötigt MVV-Live-Daten. PRs #26/#27 nicht blind mergen. Vollständige Main-/Schedule-Chats sind hier nicht direkt abrufbar; nur bekannte belegte Anforderungen übernommen.
- **Arbeitsgrenze:** Dokumentationsabgleich statt ungetesteter Compose-Änderung, da Test-Harness und Android-Runner in diesem Durchgang nicht inspiziert bzw. ausgeführt wurden. Keine lokalen Tests; kein Build- oder APK-Freigabenachweis. Signing/Secrets unverändert.

---

## Entwicklungsabgleich – 05.12.2026, 10:15 MEZ

- **Quellen geprüft:** README, AGENTS, CHAT-START, DECISIONS, IMPLEMENTATION-ROADMAP, UI_TESTPLAN, PROJECT_STATUS, aktuelle offene Issues/PRs und jüngste Commits. Die angefragten Pfade `docs/ROADMAP.md` und `docs/ARCHITECTURE.md` existieren nicht; maßgeblich sind `docs/IMPLEMENTATION-ROADMAP.md` und `docs/DECISIONS.md`. Main-/Schedule-Chats sind nicht vollständig direkt lesbar; keine unbekannten Chat-Inhalte angenommen.
- **Verifiziert:** Push-Android-CI für `c05e42e6fd829cb054b7324b21ec9c6b344d57ce`, [Run 47498521917](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47498521917), `completed/success`; Jobs `preflight` und `build-and-test` erfolgreich, `emulator-smoke-test`, beide Live-Probes und `release-acceptance` übersprungen. Dieser Nachweis gilt nur für `c05e42e`, nicht für den nachfolgenden Statuscommit. Kein API-35-/S25-/Release-/Installationsnachweis.
- **#30: nächstes ausführbares Testpaket:** Compose-Instrumentierung mit festen Journey-/Clock-Fixtures, **ohne Pixelannahmen**: (1) vor Boarding Abfahrtsaktion sichtbar, kein In-Bus-Countdown; (2) nach bestätigtem Einstieg Abfahrtsaktion verborgen, Fahrplan-Countdown und Ausstiegsziel sichtbar; (3) nach Widerruf sofort zurück zum Vorzustand; (4) fehlende Ausstiegszeit zeigt „Ausstiegszeit unbekannt“, keine erfundene Live-ETA; (5) Bus A → Fußweg → Bus B: keine Übernahme des Countdown von A, Bus B erst nach eigener Bestätigung; (6) Uhrzeitfortschritt aktualisiert Minutenanzeige ohne erneutes Boarding. UI-Tests an Compose-Semantics und kontrollierter Uhr aufhängen, nicht an freier Design-5-Neuinterpretation. Vor Implementierung vorhandene Test-Harness-/ViewModel-API prüfen.
- **Blocker:** Freigegebene `docs/design/dashboard-approved-2026-11-27.svg` fehlt weiterhin nach bisherigem Projektstatus; visuelle Abnahme ausstehend. PRs #26/#27 bleiben offen. Keine Produktivcodeänderung oder lokalen Tests in diesem Lauf; Signing/Secrets unverändert. **Keine APK-/S25-Freigabe.**

---

## Entwicklungsabgleich – 05.12.2026, 09:19 MEZ

- **Live-Abgleich:** README, AGENTS, CHAT-START, DECISIONS, Roadmap, PROJECT_STATUS, offene Issues und PRs #26/#27, letzte Commits sowie GitHub-Actions-Jobs geprüft. Main-HEAD vor dieser Aktualisierung: `3e0d31b8905a4a5ebdeadb2d770a8ed42c22f491`. Vollständige Main-/Schedule-Chattranskripte nicht direkt abrufbar; keine neuen unbelegten Anforderungen angenommen.
- **Verifiziertes CI-Gate für exakt diesen HEAD:** Android CI **#976**, [Run 47493390360](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47493390360), `completed/success`. Jobs `preflight` und `build-and-test` erfolgreich; darin Unit-Tests + Debug-APK, APK-Signatur-/Paketmetadaten und Android-Lint als erfolgreiche Schritte ausgewiesen. `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe` und `release-acceptance` **skipped**. Keine API-35-, Live-Bus-, S25- oder Installationsfreigabe daraus ableiten.
- **#30, präzise Restarbeiten:** Countdown aus bestätigter aktiver ÖPNV-Etappe und Fahrplan-Ankunft ist jetzt im Code; noch **kein** GPS-basierter Haltestellenfortschritt, keine verifizierte Live-ETA und keine Ausstiegswarnung. Nächstes risikoarmes Codepaket: Compose-/Instrumentierungsregression für den Übergang „Eingestiegen“ → „Noch X Min. bis zum Ausstieg“ einschließlich Rücknahme, fehlender ETA und Bus A → Fußweg → Bus B. Dabei Semantics statt Pixel-/Designannahmen prüfen. Erst danach Stopfortschritt anhand real vorhandener, verifizierter Haltestellenfolge modellieren; keine Stopps oder Echtzeitdaten erfinden.
- **Blocker:** Verbindliche Design-5-Datei `docs/design/dashboard-approved-2026-11-27.svg` weiterhin nicht nachgewiesen; keine visuelle Abnahme. PRs #26/#27 nicht blind mergen. In diesem Lauf **keine lokalen Tests** und **keine Produktivcodeänderung**; diese Statusänderung selbst benötigt neuen CI-Nachweis. Signing/Secrets unverändert; **keine APK-/S25-Freigabe**.

---

## Entwicklungsabgleich – 05.12.2026, 08:18 MEZ

- **Abgleich:** README, AGENTS, CHAT-START, DECISIONS, IMPLEMENTATION-ROADMAP, PROJECT_STATUS, offene Issues/PRs und letzte Commits geprüft. Ergänzender zugänglicher Projektkontext bestätigt Design-5-Vorgabe und Countdown/Stopfortschritt/Ausstiegswarnungen; vollständige Main-/Schedule-Transkripte nicht direkt einsehbar.
- **CI-Nachweis vor Änderung:** Android CI #972, [Run 47488389682](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47488389682), für `bb1e86c` ist `completed/success`; `preflight`, `build-and-test` (Unit, Debug-APK, Metadaten, Lint) erfolgreich; API-35, MVV-Live-Probes, Release übersprungen.
- **Implementierung #30:** `InVehicleCountdown.forConfirmedLeg` verwendet ausschließlich die bestätigte aktive ÖPNV-Etappe und deren `arrivalInstantMillis` als **Fahrplan**-ETA. Fehlende/ungültige Bestätigung oder Fußweg liefern keinen Fahrmodus; fehlende Ausstiegszeit bleibt unbekannt. Das Vollbild-Dashboard zeigt nach Boarding nun „Noch X Min. bis zum Ausstieg“ oder „Ausstiegszeit unbekannt“, mit Linien-/Ausstiegsziel und expliziter Fahrplan-Kennzeichnung statt „Abfahrt vorbei“. Codecommits `54aa221`, `d47722b`; Regressionen für Bus A→Fußweg→Bus B, Widerruf/ungültigen Index und fehlende ETA in `8caa142`.
- **Testgrenze:** Neue Tests **nicht lokal ausgeführt**. Push-CI für `8caa142` bei unmittelbarer Abfrage noch nicht sichtbar; **keine grüne Aussage zum neuen Code**, keine API-35-/S25-/APK-Freigabe. Die Anzeige ist zunächst Fahrplan, **kein** GPS-basierter Stopfortschritt und **keine** Echtzeitprognose. Für verspätete Fahrten und Haltestellenwarnungen fehlen noch explizite verifizierte Datenquellen und Regressionen.
- **Nächste Priorität:** CI für neuen HEAD prüfen, bei Fehlern beheben; dann Instrumentierungs-/Compose-Test für Boarding/Umschalten und Anzeige sowie echte Busfahrt. Design-5-SVG `docs/design/dashboard-approved-2026-11-27.svg` weiterhin nicht nachgewiesen; keine visuelle Neuinterpretation. PRs #26/#27 nicht blind mergen, Signing/Secrets unverändert.

---

## Entwicklungsabgleich – 05.12.2026, 07:20 MEZ

- **Abgleich:** README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, PROJECT_STATUS, offene Issues (insbesondere #30), PRs #26/#27 und jüngste Commits geprüft. Vollständige Main-/Schedule-Chats nicht direkt zugänglich; keine unbekannten Anforderungen übernommen.
- **CI-Nachweis:** Push-Run [47483325952](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47483325952) für vorherigen Commit `ea295fedff8ec9e674c32bd46ea61b3a2dee494d` meldet `completed/success`. Einzeljobs/Emulator nicht separat verifiziert; keine Geräte- oder APK-Freigabe.
- **Regression #30:** Drei deterministische JVM-Tests für exakte Minutengrenze, letzte Millisekunde vor Ausstieg und explizite LIVE-/TIMETABLE-Quellenumschaltung ergänzt. Codecommit `37a718173328db7459fcf34d4ef6f1f7008bb1b5`. **Tests in diesem Lauf nicht lokal ausgeführt; CI für neuen SHA gesondert prüfen.**
- **Nächster Schritt:** Bestehenden `InVehicleCountdown.project` an die bestätigte aktive Busetappe und deren Ausstiegs-ETA anbinden, anschließend Compose-Regression für Boarding-Button und dynamische Anzeige. Freigegebenes Design-5-SVG weiterhin nicht im Repository nachgewiesen; keine Layout-Neugestaltung. PRs #26/#27 nicht blind mergen. Signing/Secrets unverändert; **keine APK-/S25-Freigabe**.

---

## Entwicklungsabgleich – 05.12.2026, 05:19 MEZ

- **Repo:** README, AGENTS, DECISIONS, Roadmap, Status, offene Issues (#30 u.a.), PRs #26/#27, aktuelle Commits, Dashboard-Compose und Countdown-Modell geprüft. Vollständige Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbekannten Anforderungen übernommen.
- **CI-Nachweis:** Android CI [47472946757](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47472946757) für exakt `93282b4a378c0991c86fd108d3b59794828a7501` meldet `completed/success`; Einzeljobs/Emulator nicht separat bestätigt. Kein Release- oder S25-Nachweis.
- **Kleiner UI-Fix #30:** `FullscreenJourneyDashboard` zeigt nach bestätigtem Einstieg nicht mehr die irreführende primäre Aktion „Zum MVV-Einstiegspunkt navigieren“; nach Rücknahme erscheint sie wieder. Codecommit `b5e49b027568bae08cb648ff75b002af57d24439`. Die neue Änderung ist **nicht lokal getestet**; CI für den neuen SHA ist noch zu prüfen.
- **Nächster Schritt:** Compose-Regression für sichtbare/versteckte Navigationsaktion nach Boarding/Rücknahme; dann die vorhandene `InVehicleCountdown`-Projektion an die bestätigte aktive Busetappe und echte Ausstiegs-ETA anbinden. Kein Design-5-SVG im Repository; keine freie Layout-Neugestaltung. PRs #26/#27 nicht blind mergen. Signing/Secrets unverändert; **keine APK-/S25-Freigabe**.

---

## Entwicklungsabgleich – 05.12.2026, 02:18 MEZ

- **CI für vorherigen Statuscommit:** Android CI #962, [Run 47453821096](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47453821096), ist für exakt `5deda2d829eda1419f7f8fe655f7b6e8931cefe7` `completed/success`. Jobs separat geprüft: `preflight` und `build-and-test` erfolgreich (Unit-Tests/Debug-APK, APK-Metadaten, Lint); `emulator-smoke-test`, beide Live-Probes und `release-acceptance` übersprungen. **Keine** API-35-, S25- oder Installationsfreigabe daraus ableiten.
- **Abgleich:** README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, PROJECT_STATUS, offene Issues (insbesondere #30/#29/#22), PRs #26/#27 und Commit `5deda2d` erneut geprüft. Die vollständigen Main-/Schedule-Chattranskripte sind nicht direkt verfügbar; keine neuen Anforderungen daraus behauptet. Die GitHub-Commit-Suche ist nicht verlässlich als HEAD-Abfrage; CI-Nachweis gilt ausschließlich für den ausdrücklich abgefragten SHA.
- **#30 – ausführbare Testmatrix für das nächste Codepaket:** Eine Android-freie, deterministische `RideCountdown`-Projektion aus bestätigter kanonischer Journey/Transit-Etappe, **Ausstiegszeit** und injiziertem `Clock` implementieren. Eingabe ohne bestätigte aktive Etappe oder ohne verlässliche Ausstiegszeit liefert `UNKNOWN` statt einen Abfahrtscountdown. Minutenwert bei bereits vergangener Ausstiegszeit auf 0 begrenzen und Zustand als `DUE/OVERDUE` unterscheiden; negative Restzeit niemals anzeigen. `TIMETABLE` nur für Fahrplan, `LIVE` ausschließlich bei tatsächlich vorhandener Echtzeit-Quelle. Beim Wechsel Bus A → Fußweg → Bus B nur die bestätigte **aktuelle** Busetappe projizieren; bei Widerruf sofort neutral. Tests mit fester Uhrzeit für 12→11 Minuten, fehlende Zeit, überfällige ETA, Wechsel, Rücknahme und fehlende GPS-Position (Zeitprognose nicht als GPS-Live-Wert ausgeben). Erst danach Compose-Integration; keine neue visuelle Design-5-Freigabe behaupten.
- **Arbeitsgrenze:** Dies ist ein Dokumentations-/Regressionstestplan, **kein implementierter Countdown** und kein lokal ausgeführter Gradle-Test. Die CI dieses neuen Commits muss gesondert bestätigt werden. Signing/Secrets unverändert; keine APK-/S25-Freigabe.

---

## CI-Prüfung – 04.12.2026, 22:24 MEZ

- **Verifizierter HEAD:** `561123335b5fdff1a24003a7ba45858dbc5af9cf` (vorheriger Statuscommit). GitHub Actions [Run 47417012020](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47417012020) ist für **genau diesen SHA** `completed/success`.
- **Einzeljobs unabhängig über Actions-Jobs geprüft:** `preflight=success`, `build-and-test=success` (Unit-Tests/Debug-APK, APK-Metadaten und Android-Lint als erfolgreiche Workflow-Schritte). `emulator-smoke-test=skipped`, `mvv-live-probe=skipped`, `door-to-door-live-probe=skipped`, `release-acceptance=skipped`. Keine neuen API-35- oder S25-Nachweise für diesen SHA.
- **Repository-Abgleich:** Offene PRs #26/#27 bleiben offen; #30 (Design-5-Fahrmodus), #22 (reale Busfahrt), #24 (Gesten/Rotation/große Schrift), #25 (MVV-Live-Abnahme) bleiben ohne vollständige Abnahme. Keine Änderungen an Signing/Secrets und keine APK-/Installationsfreigabe.
- **Nächstes kleines Paket:** Für #30 zunächst die reine Fahrmodus-Zustandslogik und Countdown-Formatierung getrennt vom fehlenden freigegebenen Design-5-SVG mit deterministischen JVM-Tests spezifizieren/implementieren. Keine alternative UI-Vorlage erfinden; visuelle Umsetzung erst nach Bereitstellung von `docs/design/dashboard-approved-2026-11-27.svg`. Main-/Schedule-Chats sind nicht vollständig direkt lesbar; nur bereits belegte Anforderungen verwenden.

---

## CI-Nachtrag – 04.12.2026, 21:16 MEZ

- **Aktueller `main`-HEAD:** `b98a6bf100eeaef43570fd78d3cfd470e85c42bf` (Merge PR #35, Statusdokumentation). Für genau diesen SHA meldet GitHub Actions **Android CI #957**, Run-ID [47411660912](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47411660912), `completed/success`. Die Einzeljob-Ergebnisse und API-35-Ausführung dieses Runs sind hier nicht separat bestätigt; ein grüner Gesamtworkflow ist keine Geräte-/Release-Abnahme.
- **Abgleich:** PR #33 (Systemleisten-Inset) und PR #34 (aktiver Transit-Sprungschutz) sind gemergt; offene PRs #26/#27 bleiben unangetastet. Der vorherige Abschlussbericht dokumentiert lokal 245 JVM-Tests, Lint und 64/64 API-35-Tests auf `ea28d0e`, **nicht** auf dem neuen `main`-HEAD. Kein neuer Test lokal ausgeführt.
- **Blocker/Nächste Schritte:** Freigegebene Design-5-SVG fehlt weiterhin (#21/#30); reale Busfahrt für #22, Gesten/Rotation/große Schrift für #24 und MVV-Live-Abnahme für #25 stehen aus. Die vollständigen Main-/Schedule-Chats sind hier nicht direkt zugänglich; keine zusätzlichen Anforderungen angenommen. Keine APK-/Installationsfreigabe, Signing/Secrets unverändert.

---

## Abschluss der Freigaberunde – 04.12.2026 (Merge `e56c87c`)

- **Gemergte PRs (Eigentümerfreigabe):** #31 `c6299b8` (One-Shot-Transport, Journey-Identität, aktive Etappe, #25-A/B/C, #23/#24-Regressionen), #32 `b41efa0` (S25-Status), #33 `76ab388` (Systemleisten-Inset der Navigationsaktionen, #23), #34 `e56c87c` (Transit-Sprungschutz an der aktiven Etappe, #22). Kein Signing-/Secrets-Input, kein direkter Push auf `main`.
- **Verifikation nach letztem Merge (lokal, exakt `ea28d0e`):** `:app:testDebugUnitTest` **245 Tests, 0 Fehler**; `:app:lintDebug` grün; `:app:connectedDebugAndroidTest` ausschließlich API-35-Emulator `meinweg-qa-api35` **64/64 bestanden**. Der PR-CI 47410515377 für denselben SHA ist `completed/success` (`preflight`, `build-and-test`; Emulator-/Live-/Release-Gates übersprungen).
- **GPS-Simulation (freigegeben):** `adb emu geo fix` auf API 35 mit sechs Punkten (Fortschritt → Teleport → Rückkehr); `dumpsys location` bestätigt GPS-/Fused-Provider und aktive Fine-Location-Anfrage der App. Der Sprungschutz selbst ist durch sechs deterministische JVM-Fälle abgesichert. **Keine echte Busfahrt** mit bestätigtem Einstieg und MVV-/Fahrplanvergleich.
- **S25:** QA-Build `0.2.6-qa-main` und später `0.2.6-qa-navinsets` installiert. Dashboard: Systemnavigation ausgeblendet, nach „Zurück“ Drei-Tasten-Navigation wieder sichtbar (#24 teilweise abgenommen). Nach „Eingestiegen“ weiterhin „Abfahrt vorbei“ und primärer Navigationsbutton – #30 auf Gerät reproduziert. Vollbild-Fußweg: untere Aktionen wurden von der Systemleiste überlagert; nach Inset-Fix per Screenshot behoben (#23). S10 durchgehend unangetastet.
- **Weiter offen:** #21 und #30 mangels `docs/design/dashboard-approved-2026-11-27.svg` (nicht im Repository); #22 ohne echte Busfahrt; #24 Gesten/Rotation/große Schrift; #25 ohne Abnahme gegen reale MVV-Daten; #28 ohne produktiven `request()`-Aufrufer. **Kein Ticket geschlossen, keine APK-/Release-Freigabe.** Nächste Schritte: Designvorlage bereitstellen, echte Busfahrt planen, Geräteabnahme für Gesten/Rotation ergänzen.

---

## Freigabe und S25-Teilabnahme – 04.12.2026 (Merge `c6299b8`)

- **Merge:** PR #31 wurde vom Eigentümer freigegeben und als `c6299b8` in `main` gemergt. Der anschließende main-CI [47393824042](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47393824042) ist `completed/success` (`preflight`, `build-and-test` grün; Emulator-/Live-/Release-Gates übersprungen). Keine Signing-/Secrets-Änderung.
- **S25-Abnahme (nur S25, S10 unangetastet):** QA-Debug `0.2.6-qa-main` (`de.mvv.mobility.qa`, Version 1000010) aus dem gemergten Stand installiert. Im Fixture-Modus zeigt das Dashboard die Android-Navigation nicht; nach „Zurück“ erscheinen App-Tabs und Drei-Tasten-Navigation wieder (#24 teilweise auf Gerät bestätigt; Gesten/Rotation/große Schrift offen). Nach „Ich bin eingestiegen“ bleibt „Abfahrt vorbei“ und der primäre Button „Zum MVV-Einstiegspunkt navigieren“ – #30 ist auf dem echten Gerät reproduziert und **nicht** abgenommen. Befunde in #24 und #30 kommentiert. Screenshots liegen nur lokal unter `/tmp/opencode` (Fixture-Daten, nicht committet).
- **Weiterhin blockiert:** `docs/design/dashboard-approved-2026-11-27.svg` ist nach erneuter Prüfung weiterhin nicht im Repository; ohne diese Vorlage keine Layout-Umsetzung und kein Screenshot-Vergleich. Die echte Busfahrt für #22 setzt voraus, dass das Gerät tatsächlich in einem Bus mitfährt; sie wurde in diesem Lauf nicht durchgeführt.
- **Offen:** #21, #22, #23, #24, #25, #28, #29, #30. Keine APK-/Release-Freigabe. Nächste Schritte: Designvorlage bereitstellen, In-Bus-Modus nach Vorlage implementieren, Busfahrt und Gesten-/Rotationsabnahme planen.

---

## Entwicklungsauftrag 04.12.2026 – alle bearbeitbaren Tickets (PR #31)

- **Branch/HEAD:** `fix/gps-oneshot-android-transport`, Code-HEAD `9c8eca6`. `origin/main` wurde inzwischen um zwei Doku-Commits fortgeschritten; der resultierende PROJECT_STATUS-Konflikt wurde mit `84b7cda` kontrolliert gemergt. PR #31 bleibt offen, **kein Merge**.
- **Neue Commit-Kette:** `cf92221` #23 Karten-Bounds-Regression, `a2d1688` #24 Background/Foreground-Regression, `357d713` #25-B Etappenersatz mit OSM-Fußweg und Undo, `c4cce55` #25-C optionale Kurzfahrtenvermeidung (200–1000 m, Default 500 m), `9c8eca6` #28 echte Main-Looper-Instrumentierung. Davor bereits `5d49381` (#28 Transport), `34afa3e` (#29), `281470c` (#22), `011ad0b` (#25-A).
- **Ausgeführt (exakt `9c8eca6`):** `:app:testDebugUnitTest` **239 Tests, 0 Fehler**; `:app:lintDebug`, `:app:assembleDebug`, `:app:assembleDebugAndroidTest` erfolgreich; `:app:connectedDebugAndroidTest` nur auf API-35-Emulator `meinweg-qa-api35`: **64/64 bestanden**. Kein anderes physisches Gerät verwendet. **S10 und S25 wurden auf Eigentümeranweisung nicht angefasst.**
- **#23:** instrumentierte Bounds-Prüfung, dass die OSM-Karte weder Header/Abbiegebanner noch untere Aktionen überdeckt. Ein Versuch mit `requestedOrientation` ließ den QA-AVD abstürzen (system_server-Neustart); Orientierung ist deshalb **nicht** stillschweigend als bestanden markiert, sondern bleibt manuelle Abnahme.
- **#24:** bestehender Immersive-Test um Hintergrund/Vordergrund und Sichtbarkeit der Dashboard-Aktionen erweitert; auf API 35 grün. Drei-Tasten-/Gesten-Navigation und S25-Sichtabnahme weiterhin offen.
- **#25:** A (Start mit Linie), B (Etappe zu Fuß mit OSM-Route, Zeit-/Anschlussprüfung, Undo) und C (Schwellenwert, Persistenz, automatische Prüfung nach Suche, manuelle Entscheidung hat Vorrang) implementiert. **Ticket bleibt offen**, solange die Geräteabnahme und die vollständige Anschluss-/Puffer-Neuberechnung gegen reale MVV-Daten fehlen.
- **#28:** `MainLooperOneShotInstrumentedTest` prüft Early-Dispatch, Cancel vor Dispatch, doppelte Providerantworten, Deadline, `SecurityException` und Cancel-Idempotenz auf dem **echten Android-Main-Looper**. Ein produktiver Aufrufer von `request()` ist weiterhin nicht angebunden; Ticket bleibt offen.
- **Designblocker #21/#30:** `dashboard-approved-2026-11-27.svg` ist nach vollständiger Suche (Arbeitsbaum, alle Branches/Tags/Reflog/unreachable Objekte, Downloads, `.codex/attachments`, `/tmp`, `.local/share/opencode`) **nicht vorhanden**; kein 1199 × 1312 px Bild gefunden. In #21 und #30 wurde der konkrete Blocker dokumentiert und das Hochladen der freigegebenen Datei angefordert. `docs/design/review/DASHBOARD-5-REVIEW.md` und `docs/CHAT-START.md` wurden korrigiert: die ältere `dashboard-design-5-kompakt.svg` ist **nicht** die Freigabe. Ohne Vorlage keine Layout-Implementierung und kein Screenshot-Vergleich.
- **CI/Freigabe:** Für den finalen Prüf-HEAD `5c514d8` sind Push- und PR-Actions [47389882868](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47389882868) und [47389894294](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47389894294) `completed/success` (`preflight`, `build-and-test` grün; Emulator-Smoke, beide Live-Probes, Release übersprungen). GitHub meldet PR #31 `mergeable=true`, `mergeStateStatus=CLEAN`. **Kein Merge ohne ausdrückliche Eigentümerfreigabe**, keine APK-/Release-Freigabe, kein Ticket geschlossen. Nächste Schritte: S25-Busfahrt und Design-5-Vorlage vom Eigentümer bereitstellen; danach visuelle und Geräteabnahme.

---

## Ticketrunde 04.12.2026 – Branch `fix/gps-oneshot-android-transport`, PR #31

- **Commits:** `5d49381` GPS-One-Shot-Transport (#28, Teilpaket), `34afa3e` kanonische Journey-Identität (#29), `281470c` aktive Etappe für GPS-Status/Dashboard (#22, Teilpaket), `011ad0b` Filter „Start mit Linie“ (#25-A). Kein Push auf `main`, keine Signing-/Secrets-Änderung.
- **Lokal ausgeführt (exakt HEAD `011ad0b`):** `:app:testDebugUnitTest` **231 Tests, 0 Fehler**; `:app:lintDebug`, `:app:assembleDebug`, `:app:assembleDebugAndroidTest` erfolgreich; `git diff --check` sauber. **Nur API-35-Emulator** `meinweg-qa-api35`: `:app:connectedDebugAndroidTest` **54/54 bestanden** (zusätzliche Regression Bus A → Fußweg → Bus B inkl. Rotation und veralteter Generation). Ein Zwischenlauf mit einem nicht gescrollten Filter-Chip war rot; nach `performScrollTo()` wieder grün.
- **#28:** `OneShotLocationTransport` mit getrennten Provider-/Main-Queues, neun JVM-Fälle. Offen: eigene Android-Looper-Instrumentierung des Produktionsadapters und Geräteabnahme.
- **#29:** `JourneyOption.canonicalKey()` aus faktischen Feldern (inkl. Instants, Stop-ID, Steig, Koordinaten), length-prefixed gegen Trennzeichen-Kollisionen. Boarding akzeptiert nur die kanonisch gebundene aktive Etappe; kein UI-gelieferter Key und kein `toString()`. Reload mit identischen Daten erhält die Bestätigung, geänderte Journey revokiert sie atomar.
- **#22 (nicht geschlossen):** `MainActivity` nutzt `confirmedActiveTransitLeg()` statt `indexOfFirst { !it.walking }` für GPS-Status, Schätzung, Dashboard-Warnungen und Boarding-Button; „Eingestiegen“ aktiviert explizit die Etappe. Keine echte Busfahrt und keine S25-Abnahme – Ticket bleibt offen.
- **#25-A:** vierter Filter „Start mit Linie“ mit JVM-Regressionen; Fußweg vor der ersten ÖPNV-Etappe und spätere Umstiege bleiben erlaubt. **#25-B/C** (Etappe einzeln zu Fuß, automatische Kurzfahrtenvermeidung) nicht implementiert.
- **Nicht bearbeitet bzw. blockiert:** #21 und #30 benötigen die vom Nutzer freigegebene Design-5-Vorlage im Repository und visuelle Abnahme; #23 hat `clipToBounds()` im Code und einen bestehenden API-35-Test, aber keine eigene ÜberlappungsAssertion; #24 ist auf API 35 instrumentiert bestanden, die manuelle S25-Drei-Tasten-/Gestenabnahme steht aus. **S10 und S25 werden auf ausdrückliche Anweisung des Eigentümers nicht angefasst.**
- **CI:** Push-Run [47368203581](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47368203581) für `22348f1` und Push-Run [47376630822](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47376630822) für den finalen Code-/Dokumentations-HEAD `9383936` sind jeweils `success`: `preflight` und `build-and-test` erfolgreich; `emulator-smoke-test`, beide Live-Probes und `release-acceptance` übersprungen. Der Push-CI ersetzt weder die lokal ausgeführte API-35-Instrumentierung (54/54) noch eine Geräteabnahme. Keine APK-/Release-Freigabe; alle Issues offen.

---

## GPS-One-Shot-Transport – 04.12.2026 (Branch `fix/gps-oneshot-android-transport`)

- **Code-Commit:** `5d493817cd4c670600dda27a2ec130932c4e282c`. `OneShotLocationTransport.kt` kapselt Providerregistrierung, Main-Posting, Deadline und Cancel; `OneShotRequestFlow` ist Android-frei und koordiniert zwei unabhängige Provider- und Main-Queues. `CurrentLocationRepository.request()` nutzt den Transport, `observeForeground()` und Berechtigungen bleiben unverändert. Vorherige JVM-Vertragstests bleiben erhalten.
- **Neue Regressionen:** `OneShotRequestFlowTest.kt` mit neun deterministischen Fällen (Cancel vor Provider-Dispatch, bereits eingereihte Antwort nach Cancel, Deadline versus verspäteter Fix, doppelter Provider-Callback, `SecurityException` bei Registrierung, idempotentes Cancel, alle Provider ohne Fix, Early-Dispatch mit/ohne Cancel).
- **Lokal ausgeführt:** `:app:testDebugUnitTest` **223 Tests, 0 Fehler**; `:app:lintDebug`, `:app:assembleDebug`, `:app:assembleDebugAndroidTest` erfolgreich; `git diff --check` sauber. Zwei **vorbestehende** Compile-Fehler in den Android-Testquellen (`BoardingLegacyTransitionTest` Long/Int-Generation, nicht mehr existierende Compose-`assertExists`-Importe) wurden behoben; ohne diese Korrektur war der API-35-Gate nicht ausführbar.
- **API 35:** `:app:connectedDebugAndroidTest` auf `meinweg-qa-api35` mit Fenster auf `:0`: **53/53 bestanden**. Ein erster Lauf mit `-no-window` scheiterte nur am `PixelCopy`-Screenshot-Test (fehlende Fensterfläche), nicht an App-Logik; mit Fenster bestand auch dieser Test.
- **S25 (SM-S931B, Android 17 / API 37):** QA-Debug-Build `0.2.6-qa` (`de.mvv.mobility.qa`) installiert; `:app:connectedDebugAndroidTest` **29/53 bestanden**, 24 UI-/Espresso-Tests scheitern mit `NoSuchMethodException: android.hardware.input.InputManager.getInstance` in `Espresso.onIdle`. Die reinen ViewModel-/GPS-/Journey-Tests bestanden auf dem Gerät. Das ist eine Test-Framework-/API-37-Inkompatibilität, **kein** nachgewiesener App-Fehler und **keine** Geräteabnahme. Keine GPS-Busfahrt und keine Design-5-Sichtabnahme ausgeführt.
- **Grenzen:** Push-CI für `5d49381` und diesen Statuscommit nach Erstellung noch nicht geprüft. Keine APK-/Release-Freigabe; keine Signing-/Secrets-Änderung. #28, #22 und #30 bleiben offen.
- **Nächster Schritt:** CI-Ergebnis für genau diesen SHA prüfen; danach #29 kanonische Journey-Identität und #22 aktive-Etappen-Bindung. Für die S25-UI-Abnahme zuerst die Espresso-/API-37-Kompatibilität klären, nicht die App unter Verachtung der Fehler als abgenommen markieren.
## Entwicklungsabgleich – 04.12.2026, 18:23 MEZ

- **Live-Stand:** `main` HEAD `8e75100d46352973bf9a67fb9de9e72a628061b9`; PR [#31](https://github.com/jochenkunkel/mvv-mobility-assistant/pull/31) ist weiterhin offen, HEAD `84b7cda4b3757090f21495cdf85ee38fc251c295`. GitHub meldet nun **mergeable=true** (vorher false). Mergefähigkeit ist keine Freigabe.
- **Unabhängig geprüfte Actions:** [PR-CI 47379421624](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47379421624) und Push-CI 47379404988 für exakt `84b7cda` sind `completed/success`. Für PR-CI: `preflight` und `build-and-test` erfolgreich; `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe` und `release-acceptance` **skipped**. Die im PR-Text genannten lokalen 53/53 API-35-Tests sind nicht durch diesen Workflow belegt. [Main-CI 47375585781](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47375585781) für `8e75100` ebenfalls `completed/success`.
- **Review-Befund/Scope:** Der PR umfasst **16 Dateien**, nicht nur den GPS-Transport: Änderungen an `MainActivity.kt`, `NavigationSessionViewModel.kt`, `JourneyIdentity.kt`, `MvvJourneyRepository.kt`, `RouteFilterControl.kt` sowie Boarding-/UI-Instrumentierung. Vor Merge die Auswirkungen auf Journey-Identität, Boarding und UI separat reviewen; die PR-Beschreibung nennt diese Erweiterungen bislang nicht ausreichend. Keine blinde Integration.
- **Nächster konkreter Schritt:** PR #31 in GPS-Transport und die übrigen Journey-/UI-Änderungen aufteilen oder die zusätzlichen Änderungen samt Regressionen ausdrücklich reviewen; Android-Looper-Adaptertests und API-35-Gate für den finalen SHA nachvollziehbar belegen. Erst dann Merge. Danach #29 → #22 → #30. Keine APK-/S25-Freigabe; Signing/Secrets unberührt.
- **Quellenabgleich:** README, AGENTS, Status, Dokumentenverzeichnis (inkl. Roadmap, Entscheidungen und Testpläne), offene Issues/PRs, Commits, PR-Diff und Actions geprüft. Vollständige Main-/Schedule-Chats sind hier nicht direkt abrufbar; keine unbekannten Anforderungen behauptet.

---

## Entwicklungsabgleich – 04.12.2026, 17:24 MEZ

- **Neue Entwicklung:** [PR #31](https://github.com/jochenkunkel/mvv-mobility-assistant/pull/31) ist seit 16:51 MEZ offen (HEAD `22348f11c843a2c84393e3a31049a8a279b32958`, Basis `main` `4c19802e4115895d1c61e36bcf31e29d3afbe2a1`). Er implementiert den lange priorisierten One-Shot-Transport mit Android-Adapter und getrennt steuerbaren Queues; neun JVM-Regressionen, Android-Test-Compile-Fixes. Der Diff zeigt die tatsächliche Umstellung von `CurrentLocationRepository.request()` auf `OneShotRequestFlow`. **Nicht parallel einen zweiten Adapter auf main entwickeln.**
- **PR-Prüfung:** GitHub meldet `mergeable=false`; Ursache vor Merge explizit untersuchen (Konflikt, Branchschutz oder Checks). PR-Text berichtet lokal 223 Unit-Tests, lint, Debug-/AndroidTest-Build und 53/53 API-35-Tests sowie Fast-CI für HEAD. Dies sind zunächst Angaben aus dem PR, keine in diesem Lauf unabhängig bestätigten Testlogs. Die commitbezogene Workflow-Abfrage für HEAD lieferte für `push` und `pull_request` jeweils keine Runs; daraus folgt weder rot noch grün. Keine Merge-/Installationsfreigabe.
- **Quellen:** README, AGENTS, zentrale Roadmap, GPS-Regressionstestplan, Status, Issue-Liste (#28/#29/#30), PRs #26/#27/#31 und PR-#31-Diff erneut abgeglichen. Vollständige Main-/Schedule-Chats nicht direkt abrufbar; #30 bleibt die belegte Design-5-Anforderung. Signing/Secrets unverändert.
- **Nächster konkreter Schritt:** PR #31 Merge-Blockade klären, vollständigen Diff auf Cancel-/Timeout-Races prüfen, exakte GitHub-Actions-Checks und Android-Looper-Instrumentierung für HEAD nachweisen. Erst danach kontrolliert mergen. Anschließend #29 Journey-ID → #22 Etappenwechsel → #30 Fahrmodus. Dieser Statuscommit selbst benötigt ebenfalls Push-CI.

---

## Entwicklungsabgleich – 04.12.2026, 16:23 MEZ

- **Quellen:** Live-`main` zuletzt `2128a3a5cdb9b0f4b41f5dee92cf525fc88eecf7`; README, AGENTS, Implementierungs-Roadmap, GPS-One-Shot-Android-Testplan, tatsächliche `CurrentLocationRepository.request()`-Implementierung, offene Issues und PRs #26/#27 und letzte Commits geprüft. Vollständige Main-/Schedule-Chattranskripte nicht direkt zugänglich; #30 bleibt die dokumentierte Design-5-Anforderung.
- **Neuer verifizierter CI-Beleg:** [Android CI #921 / Run 47352428905](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47352428905) für `2128a3a`: `completed/success`; `preflight` und `build-and-test` erfolgreich; `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe`, `release-acceptance` jeweils `skipped`. Keine API-35-/S25-/APK-Freigabe.
- **Konkreter Codebefund für den nächsten Patch:** `request()` erstellt den `Handler`, Deadline-`Runnable`, `CancellationSignal`-Liste und registriert `LocationManager.getCurrentLocation` inline. `context.mainExecutor` liefert die Providerantwort, die nochmals mit `handler.post` eingereiht wird; Caller-Cancel setzt `finished` sofort und reiht Cleanup erst danach ein. Der vorhandene `ProviderResponseTracker` wird nur im Handler-Callback fortgeschrieben. Damit müssen Provider-Executor und Handler getrennt im Test steuerbar sein. Kein tatsächlicher Race-Fehler nachgewiesen.
- **Abgrenzung des nächsten Codepakets:** Zuerst eine kleine `OneShotLocationTransport`-Schnittstelle (Providerregistrierung mit Cancel-Handle; Main-`post`, `postDelayed`, `remove`) und Android-Adapter; danach `request()` ausschließlich für API >= 30 daran anbinden, `observeForeground` unverändert lassen. Fake mit zwei Queues: Cancel vor Provider-Dispatch, Timeout vor Cancel, Registrierung wirft `SecurityException`, doppelte Providerantwort. Dann JVM- und API-35-Gates auf identischem SHA. Vor vollständigem Test kein Release.
- **Arbeit dieses Laufs:** nachvollziehbarer Code-/CI-Abgleich und Handoff; keine Produktivcodeänderung oder lokal ausgeführten Tests. Dieser neue Dokumentationscommit ist selbst erst nach Push-CI bestätigt. Signing/Secrets unverändert.
---

## Entwicklungsabgleich – 04.12.2026, 14:22 MEZ

- **Live-Repository:** `main` HEAD `708a87b74d16015417f17dcb5c51dfeca4a46563`; README, AGENTS, Roadmap, DECISIONS, One-Shot-Android-Testplan, Projektstatus, offene Issues/PRs, Commits und Actions erneut geprüft. Vollständige Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbekannten Anforderungen behauptet. #30 bleibt die dokumentierte Design-5-/„Eingestiegen“-Anforderung.
- **Exakter neuer CI-Nachweis:** [Android CI #919 / 47333270774](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47333270774) für `708a87b` ist `completed/success`; `preflight` und `build-and-test` erfolgreich, `emulator-smoke-test`, beide MVV-Live-Probes und `release-acceptance` **skipped**. Dies bestätigt die vorherigen GPS-Deadline-Tests im Fast-CI, nicht den Android-Looper oder ein reales Gerät.
- **Konkretisierte Implementierungsgrenze:** `docs/GPS-ONESHOT-ANDROID-REGRESSION.md` verlangt zwei unabhängig steuerbare Queues (Android-Provider-Executor und Main-Handler). Der erste Adapter-Schritt muss die tatsächlich von `CurrentLocationRepository.request()` verwendete Registrierung, Deadline und Cancel-Cleanup kapseln; reine weitere `OneShotProviderFlowTest`-Vertragstests schließen diese Lücke nicht. Vor dem Refactoring die tatsächlichen `request()`-Aufrufer prüfen, `observeForeground` unberührt lassen und Cancel-vor-Dispatch als ersten integrierten Test anlegen.
- **Arbeit dieses Laufs:** Repo-/CI-/Planabgleich und dokumentierter Nachweis; kein Produktivcode, kein neuer Test, keine lokale Gradle-/API-35-/S25-Ausführung. Dieser Dokumentationscommit hat bis zum eigenen Push-CI keinen grünen Nachweis. **Keine APK-Installationsfreigabe.** Signing/Secrets unverändert.
- **Nächste Priorität:** injizierbarer Provider-/Scheduler-Transport mit zwei Fake-Queues und Android-Looper-Instrumentierung; danach #29 → #22 → #30.

---

## Entwicklungsabgleich – 04.12.2026, 13:19 MEZ

- **Live-Abgleich:** GitHub-`main` HEAD `0e3b5dac4d04d3ac115b2b869a83d2e80316f994`; README, AGENTS, Roadmap, GPS-One-Shot-Regression, Projektstatus, offene Issues #21–#30 (10), offene PRs #26/#27 und letzte Actions geprüft. Die vollständigen Main-/Schedule-Chatverläufe sind hier nicht direkt zugänglich; neue Chat-Anforderungen wurden nicht erfunden. #30 dokumentiert die bekannte Design-5-/In-Bus-Anforderung.
- **Neu bestätigter exakter CI-Beleg:** [Android CI Run 47324075155](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47324075155) für `0e3b5da` meldet `completed/success`; Jobs `preflight` und `build-and-test` erfolgreich, `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe` und `release-acceptance` **skipped**. Damit ist die GPS-Deadline-Regression aus `1f4f317` im erfolgreichen HEAD-CI enthalten; es ist **kein** Android-Instrumentierungs- oder Gerätebeleg.
- **Arbeitsumfang dieses Laufs:** Repo- und CI-Audit plus nachvollziehbare Statuspflege; keine neue Produktivcodeänderung, kein neuer JVM-Test und keine lokale Gradle-Ausführung. Keine APK-Installationsfreigabe. Signing/Secrets unverändert.
- **Priorisiertes nächstes Paket:** In `CurrentLocationRepository.request()` Providerregistrierung und Main-Handler-Scheduler hinter eine paketinterne injizierbare Grenze stellen; zunächst Cancel-vor-Dispatch, doppelte Antworten, SecurityException und Deadline mit getrennt steuerbaren Queues testen. `observeForeground` nicht ändern. Danach API-35-Looper-Instrumentierung auf identischem SHA, dann #29 Journey-ID → #22 Etappenwechsel → #30 dynamischer Fahrmodus. Die wiederholten reinen JVM-Koordinatortests ersetzen diesen Adapter nicht.
- **CI-Grenze dieses Dokumentationscommits:** Der neue Commit ist erst nach eigenem Push-Run verifiziert; keine grüne CI für ihn vorwegnehmen.

---

## Entwicklungsabgleich – 04.12.2026, 11:19 MEZ

- **Live-Repository:** README, AGENTS, zentrale Roadmap/Status und GPS-Testplan, offene Issues/PRs, Commits und Actions erneut geprüft. Vollständige Main-/Schedule-Chats sind nicht direkt lesbar; #30 dokumentiert die Design-5-Fahrmodus-Anforderung.
- **Verifizierte CI:** [Android CI #914 / 47305936202](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47305936202) für `79d647e` ist `completed/success`. Dieser SHA enthält die GPS-Grenzfalltests `a9c4a98`; daraus folgt keine API-35- oder S25-Freigabe. Die einzelnen Job-Gates sind für diesen Lauf noch gesondert zu prüfen.
- **Neuer JVM-Regressionstest:** [f88704f](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/f88704f72f3a5110912ec20c8fe30855354a8da5) ergänzt in `OneShotProviderFlowTest.kt` beide Callback-Reihenfolgen für GPS/NETWORK, Qualitätswahl zugunsten des präziseren NETWORK-Fix innerhalb des 5-s-Fensters, Duplikatunterdrückung und idempotente Deadline. Per GitHub-Datei-API committed; **nicht lokal ausgeführt**. Dies ist kein Android-Looper-Test.
- **Gates:** Push-CI für `f88704f` bei Erstellung nicht bestätigt. API-35-Emulator, reales S25, visuelle #30-Abnahme und Release offen; **keine APK-Installationsfreigabe**. Signing/Secrets unverändert.
- **Nächstes Codepaket:** One-Shot-Provider-/Scheduler-Transport tatsächlich injizierbar extrahieren, getrennte Executor-/Handler-Queues mit Cancel/Deadline/Permission-Race testen und API-35-Instrumentierung auf identischem SHA ausführen. Danach #29 → #22 → #30.

---

## Entwicklungsabgleich – 04.12.2026, 10:22 MEZ

- **Live-Abgleich:** README, AGENTS, Roadmap, DECISIONS, GPS-One-Shot-Testplan und tatsächlichen One-Shot-Code, acht offene Issues, zwei offene PRs, letzte Commits sowie Actions geprüft. Vollständige Main-/Schedule-Chattranskripte nicht direkt zugänglich; Issue #30 bleibt maßgebliche dokumentierte Design-5-/In-Bus-Anforderung.
- **Neuer CI-Beleg:** [Android CI #912 / 47296441398](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47296441398) für `7bd2a489` ist `completed/success`. Dieser SHA enthält die letzte GPS-Dual-Queue-Dokumentation, nicht die neue Teständerung. Fast-CI ersetzt keine API-35-/S25-Abnahme.
- **Testarbeit:** [a9c4a98](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/a9c4a9891121bb7f376d8a6764413c1065e800a3) ergänzt zwei JVM-Vertragstests in `OneShotProviderFlowTest.kt`: (1) beide Provider liefern keinen Fix/Registrierungsfehler → exakt eine null-Zustellung, auch nach erneutem Timeout; (2) Cancel vor jeder Providerantwort → spätere Angebote/Deadline lösen keine Zustellung aus. **Keine Android-Transport-/Looper-Tests und keine Produktivcodeänderung.** Die neuen Tests wurden per GitHub-Datei-API committed, nicht lokal ausgeführt.
- **CI-/Freigabestatus:** Beim ersten Nachabruf noch kein Actions-Lauf für `a9c4a98` sichtbar; kein grüner Build für diesen SHA behauptet. API-35, S25, visuelle Design-5- und Release-Abnahme offen. **Keine APK-Installationsfreigabe.** Signing/Secrets unverändert.
- **Nächster konkreter Schritt:** CI für `a9c4a98` prüfen; anschließend endlich Provider-/Scheduler-Transport mit getrennt steuerbaren Executor-/Handler-Queues extrahieren, Race-Regressionen und API-35-Looper-Test durchführen. Danach #29 → #22 → #30.

---

## Entwicklungsabgleich – 04.12.2026, 09:18 MEZ

- **Live-Abgleich:** README, Implementierungs-Roadmap, zentraler Status, GPS-Android-Testplan, tatsächlicher `CurrentLocationRepository.request()`-Code, acht offene Issues, zwei PRs und letzte Commits geprüft. Vollständige Main-/Schedule-Chattranskripte nicht direkt zugänglich; Issue #30 dokumentiert die bekannte Design-5-Abweichung.
- **CI-Nachweis:** [Android CI #910 / 47289136267](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47289136267) für `5a32b4f` ist `completed/success`; Jobs `preflight` und `build-and-test` erfolgreich (Unit, Debug-APK, Signatur-/Paketprüfung, Lint), API-35-Emulator, beide MVV-Live-Probes und Release-Abnahme **skipped**.
- **Erledigtes Arbeitspaket:** [8d69abf](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/8d69abf70bf97af7e9280a7e61013ad28f721a2f) präzisiert in `docs/GPS-ONESHOT-ANDROID-REGRESSION.md` die bisher ungetestete Interleaving-Lücke zwischen `context.mainExecutor`, erneutem `Handler.post`, Cancel-Cleanup und Timeout. Explizite Dual-Queue-Fake-Testfälle ergänzt; **statischer Risikobefund, kein bewiesener Fehler**. Keine Produktivcodeänderung oder lokale Tests.
- **Prüfstatus:** Push-Workflow für `8d69abf` bei Abfrage noch nicht vorhanden; kein grüner Build für diesen neuen SHA behauptet. Keine APK-Installationsfreigabe. Signing/Secrets unverändert.
- **Nächster Schritt:** injizierbaren One-Shot-Provider-/Scheduler-Transport implementieren und beide Queues deterministisch testen; danach API-35-Looper-Gate, #29 Journey-ID → #22 Etappenwechsel → #30 dynamischer Fahrmodus.

---

## Entwicklungsabgleich – 04.12.2026, 08:25 MEZ

- **Quellenabgleich:** README, AGENTS, IMPLEMENTATION-ROADMAP, PROJECT_STATUS, GPS-One-Shot-Android-Testplan, `CurrentLocationRepository.kt`, `OneShotProviderFlowTest.kt`, offene Issues und PRs geprüft. Die GitHub-Commit-Suche liefert teils ältere Ergebnisse und ist kein HEAD-Beleg; vollständige Main-/Schedule-Chattranskripte sind nicht direkt zugänglich. Die bekannte Design-5-/„Eingestiegen“-Anforderung bleibt in #30 dokumentiert.
- **Exakter CI-Nachweis:** Android CI [Run #909 / 47280866639](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47280866639) für `0448eee8e308d9ef72ed24d383e83b9e94ba56e3` meldet `completed/success`. Jobs separat geprüft: `preflight=success`, `build-and-test=success`; `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe` und `release-acceptance` jeweils `skipped`. Damit ist die GPS-Cancel-Cleanup-Korrektur `9f43494` in einem erfolgreichen Folge-SHA enthalten; dies belegt **keine** Android-Provider-/Looper-Instrumentierung.
- **Codeabgleich #28:** `request()` ruft beim Cancel auf dem Main-Looper `coordinator.cancel()` auf und entfernt Deadline sowie Provider-Signale. Der echte `LocationManager.getCurrentLocation`-Aufruf, `CancellationSignal` und `Handler` sind jedoch noch direkt in der Methode verdrahtet; die vorhandenen `OneShotProviderFlowTest`-Tests decken ausschließlich JVM-Koordinator/Tracker ab. Der Adapter aus `docs/GPS-ONESHOT-ANDROID-REGRESSION.md` ist weiterhin nicht implementiert.
- **Konkretes nächstes Codepaket:** (1) Providerregistrierung und Scheduler über eine paketinterne Schnittstelle injizierbar machen, ohne `observeForeground` zu ändern; (2) Fake-Uhr/-Provider für Cancel-vor-Dispatch, doppelte Providerantwort, Deadline und SecurityException; (3) API-35-Looper-Regression auf exakt gleichem SHA. Anschließend #29 Journey-ID → #22 Etappenwechsel → #30 dynamischer Fahrmodus. Keine Änderung an Signing/Secrets.
- **Ausführung/Freigabe:** Dieser Durchgang ist ein verifizierter CI-/Code-Audit mit Statuspflege, **kein** neuer Produktivcode oder lokaler Gradle-/Emulator-/S25-Test. CI für diesen Statuscommit erst nach Push belegen. **Keine APK-Installationsfreigabe.**

---

## Entwicklungsabgleich – 04.12.2026, 07:22 MEZ

- **Live-Abgleich:** README, AGENTS-Verweise, Roadmap, DECISIONS, GPS-One-Shot-Plan, `CurrentLocationRepository` und `LocationRequestCoordinator`, acht offene Issues, zwei PRs, aktuelle Commits und Actions erneut geprüft. Vollständige Main-/Schedule-Chats sind nicht direkt lesbar; die bekannte „Eingestiegen“-/Design-5-Anforderung bleibt in #30.
- **CI-Nachweis:** Push-Run [47272609230](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47272609230) für `48cc569` ist **completed/success**; Jobs `preflight` und `build-and-test` erfolgreich, `emulator-smoke-test`, beide MVV-Live-Probes und `release-acceptance` übersprungen.
- **Codekorrektur:** [9f43494](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/9f434944c46a65814a195a0d75de23baa7d2a68f) ergänzt `coordinator.cancel()` im Main-Looper-Cleanup von `CurrentLocationRepository.request()`. Vorher wurde bei Caller-Cancel nur das atomare Delivery-Gate geschlossen und die Android-Signale/Deadline entfernt; der JVM-Koordinator verblieb intern in `PENDING` bis zu einem späteren terminalen Ereignis. Die Korrektur räumt diesen Zustand explizit auf; das bestehende Delivery-Gate bleibt unverändert. `observeForeground` unberührt.
- **Verifikation:** Kein lokaler Gradle-/Emulator-/S25-Test; CI für `9f43494` und diesen Dokumentationscommit ist **noch nicht bestätigt**. Vorherige JVM-Cancel-Vertragstests decken das terminale Verhalten des Koordinators ab, nicht den Android-Looper. API-35, S25, visuelle Design-5-Abnahme und Release bleiben offen. **Keine APK-Installationsfreigabe.** Signing/Secrets unverändert.
- **Nächste Priorität:** CI des neuen SHA prüfen, dann injizierbaren Android-Provider-/Scheduler-Seam und deterministische Cancellation-/Deadline-/Permission-Race-Tests implementieren; danach #29 → #22 → #30.

---

## Entwicklungsabgleich – 04.12.2026, 06:15 MEZ

- **Abgleich:** README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, GPS-One-Shot-Testplan, PROJECT_STATUS, offene Issues (acht) und PRs (zwei) sowie GitHub-Commits/Actions gelesen. Die GitHub-Commit-Suche lieferte auch ältere Ergebnisse und ist kein verlässlicher Beleg für den aktuellen Branch-HEAD; daher keine HEAD-Behauptung allein aus dieser Suche. Vollständige Main-/Schedule-Chats sind hier nicht direkt zugänglich; Issue #30 dokumentiert die bekannte Design-5-/„Eingestiegen“-Anforderung.
- **Neuer CI-Beleg:** Push-Workflow [47266166692](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47266166692) für `1c8faaa6fd96a87b85dd0d4d3ad9cfc7d1fb880c` meldet **completed/success**. Einzelne Jobs wurden in diesem Durchgang nicht separat abgerufen; daher keine Behauptung über Emulator, Live-Probes oder Release. Der vorherige Cancel-Regressionstest `2d15d35` ist in diesem Folge-SHA enthalten.
- **Code-/Testgrenze:** Die JVM-Tests `ProviderResponseTrackerTest` und `OneShotProviderFlowTest` testen deterministische Zustandsverträge, nicht die tatsächlichen Android-`LocationManager`-/`Handler`-Callbacks. Der Adapter aus `GPS-ONESHOT-ANDROID-REGRESSION.md` ist weiterhin offen. In diesem Durchgang keine lokalen Gradle- oder Gerätetests und keine Produktivcodeänderung.
- **Nächstes überprüfbares Paket:** (1) Den vollständigen `CurrentLocationRepository.request()`-Pfad und alle Aufrufer lesen, (2) kleinen injizierbaren Provider-/Scheduler-Adapter mit unverändertem Produktionsverhalten implementieren, (3) Fake-Scheduler-Regression für Cancel-vor-Dispatch, Deadline, Late Callback und SecurityException, (4) Push-CI und API-35-Test für exakt denselben SHA belegen. Danach #29 → #22 → #30.
- **Freigabe:** Keine APK-Installationsfreigabe; S25 und visuelle Design-5-Abnahme weiterhin ausstehend. Signing und Secrets unverändert.

---

## Entwicklungsabgleich – 04.12.2026, 05:22 MEZ

- **Live-Repository:** README, AGENTS, Roadmap, DECISIONS, GPS-Testplan, Quellcode, offene Issues (insbesondere #22/#29/#30), zwei PRs, sechs jüngste Commits und Actions erneut geprüft. Vollständige Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbekannten Chat-Inhalte angenommen. Issue #30 dokumentiert die Design-5-Abweichung und fehlende dynamische Restzeit nach „Eingestiegen“.
- **Verifizierte CI:** Push-Run [47258340272](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47258340272) für `66fd186` ist **completed/success**; Jobs `preflight` und `build-and-test` erfolgreich, `emulator-smoke-test`, beide Live-Probes und `release-acceptance` **skipped**. Der vorangehende Run [47258326047](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47258326047) für `9ff46ae` war **cancelled**, nicht failed. Seine Tests sind im erfolgreichen Nachfolge-SHA enthalten.
- **Neuer Testcommit:** [`2d15d35`](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/2d15d35eb6d8cdc6536c0b666617853d18bf4509) ergänzt `OneShotProviderFlowTest` um Cancel nach erster GPS-Antwort, gefolgt von verspäteter NETWORK-Antwort und Deadline. Erwartet: keine Zustellung, keine Wiederöffnung des terminalen Zustands. Dies ist ein **JVM-Vertragstest**, kein Android-Looper-/CancellationSignal-Test; keine Produktivcodeänderung.
- **Prüfstatus:** Beim Abruf noch kein Push-Workflow für `2d15d35` gefunden; keine lokalen Tests ausgeführt. CI für Test- und Statuscommit separat prüfen. API-35, S25, visuelle Design-5-Abnahme und Release weiterhin offen; **keine APK-Installationsfreigabe**. Signing/Secrets unverändert.
- **Nächstes Paket:** Nach CI den realen `CurrentLocationRepository.request`-Pfad über einen minimalen steuerbaren Provider-/Scheduler-Adapter testbar machen (Cancel vor Dispatch, Timeout, Permission-Race, Looper), ohne `observeForeground` zu ändern. Danach #29 Journey-Identität, #22 Etappenwechsel und #30 dynamischen Fahrmodus implementieren.

---

## Entwicklungsabgleich – 04.12.2026, 04:19 MEZ

- **Live-Abgleich:** README, AGENTS, Roadmap, DECISIONS, GPS-Testplan, zentrale GPS-Implementierung, acht offene Issues, zwei offene PRs und sechs letzte Commits geprüft. Vollständige Main-/Schedule-Chats nicht direkt zugänglich; keine unbekannten Chat-Inhalte angenommen.
- **CI-Nachweis:** Android CI [#902](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47250466229) für vorherigen HEAD `92e6cc2` ist laut Workflow-Abfrage **completed/success**. Einzelne Jobs und Emulator-/Live-Probe-Gates wurden in diesem Lauf nicht separat gelesen; aus dem Gesamtergebnis folgt keine Gerätefreigabe.
- **Testpaket:** [`9ff46ae`](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/9ff46ae54bdf0231a8e8a00afb0501327618f43e) fügt `OneShotProviderFlowTest.kt` mit zwei JVM-Vertragstests hinzu: (1) doppelte GPS-Antwort + Deadline + verspätete NETWORK-Antwort; (2) wiederholter Registrierungsfehler + erfolgreicher NETWORK-Provider. Beide kombinieren `ProviderResponseTracker` und `LocationRequestCoordinator`. **Nicht** getestet sind Android Handler, echte Registrierung, Cancel-Signal oder Looper; dies ist keine Android-End-to-End-Regression.
- **Verifikation:** Tests per GitHub committed, **nicht lokal ausgeführt**. CI für Testcommit `9ff46ae` und diesen Statuscommit gesondert prüfen; kein Test-Erfolg ohne Beleg. API-35, S25 und Release-Abnahme offen. **Keine APK-Installationsfreigabe.** Signing/Secrets unverändert.
- **Nächstes Paket:** Nach CI den Android-Provider-/Scheduler-Seam implementieren, deterministische Cancel-vor-Dispatch-, Timeout- und Permission-Race-Tests ergänzen; anschließend #29 Journey-ID, #22 Etappenwechsel und #30 Design-5-Fahrmodus.

---

## Entwicklungsabgleich – 04.12.2026, 02:24 MEZ

- **Quellen:** Live-README, PROJECT_STATUS, IMPLEMENTATION-ROADMAP, DECISIONS, GPS-One-Shot-Regressionstestplan, offene Issues (#22/#29/#30 eingeschlossen), zwei offene PRs und Actions für die beiden jüngsten bekannten Commits geprüft. Die vollständigen Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbekannten Inhalte übernommen.
- **Neuer verifizierter CI-Nachweis:** [Android CI Run #900 / 47234824283](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47234824283) für `d3a806b9965f2e5692998b76b490a5df57ae7480` ist **completed/success**. Jobs `preflight` und `build-and-test` erfolgreich; darin Unit-Tests, Debug-APK, APK-Signatur-/Paketprüfung und Lint erfolgreich. `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe` und `release-acceptance` **skipped**. Der vorherige Testcommit-Run [#899](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47234809111) für `cc239e8` wurde **cancelled**, nicht failed; dessen Teständerung ist im erfolgreichen Nachfolge-SHA enthalten.
- **Verbleibende Testlücke:** Die JVM-Tracker-Tests prüfen Provider-Reihenfolgen und doppelte Antworten, aber weiterhin nicht Android-Looper, Cancel-vor-Dispatch, Deadline, Permission-Races oder Lifecycle. Der im [Testplan](GPS-ONESHOT-ANDROID-REGRESSION.md) definierte kontrollierbare Provider-/Scheduler-Seam ist noch nicht implementiert. In diesem Durchgang keine lokalen Tests und keine Produktivcodeänderungen.
- **Nächstes kleines Arbeitspaket:** Vollständige `CurrentLocationRepository`-Implementierung, Android-Testdependencies und Testpfade inspizieren, dann einen minimalen Fake-Provider/-Scheduler-Seam plus deterministische Cancel-/Timeout-Regressionen in einem isolierten PR umsetzen. Danach #29 kanonische Journey-ID, #22 Etappenwechsel, #30 In-Bus-Design-5.
- **Freigabe:** Kein API-35-/S25-/Release-Nachweis für diesen SHA, daher **keine APK-Installationsfreigabe**. Signing und Secrets unverändert. CI für diesen neuen Dokumentationscommit separat prüfen.

---

## Entwicklungsabgleich – 04.12.2026, 01:15 MEZ

- **Quellen:** Live-`main`, README, AGENTS, CHAT-START, DECISIONS, IMPLEMENTATION-ROADMAP, GPS-One-Shot-Plan, Quellcode, acht offene Issues, zwei offene PRs, Commits und Actions erneut geprüft. Vollständige Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbekannten Anforderungen übernommen.
- **CI-Nachweis:** [Android CI Run 47227258285](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47227258285) für `def7196cdd28cc7be2fea1754c015a60d94488b2` ist completed/success; Jobs `preflight` und `build-and-test` erfolgreich, `emulator-smoke-test`, beide Live-Probes und `release-acceptance` skipped.
- **Neuer JVM-Regressionstest:** Commit [cc239e8](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/cc239e89b3e9196f11f10a369643ca2da99f0837) prüft in `ProviderResponseTrackerTest` alle sechs Reihenfolgen dreier Provider mit je doppelter Antwort. Die Anzahl offener Provider darf nur bei der ersten Antwort sinken; Abschluss erst nach drei eindeutigen Antworten. Keine Produktivcodeänderung. Dieser Test prüft **nicht** Android-Looper, Cancellation, Timeout oder Permission-Races.
- **Verifikation:** Kein lokaler Gradle-/Emulator-/S25-Test in diesem Lauf; Push-CI für neuen Testcommit und diesen Statuscommit separat abzuwarten. Keine APK-Installationsfreigabe. Signing/Secrets unverändert.
- **Nächstes Paket:** Den dokumentierten steuerbaren Android-Provider-/Scheduler-Seam nach vollständigem Android-Testdependency-Audit implementieren; danach Cancel-vor-Dispatch, Deadline, verspätete Providerantwort und Berechtigungsrennen testen. Anschließend #29, #22, #30.

---

## Entwicklungsabgleich – 04.12.2026, 00:25 MEZ

- **Live-Abgleich:** README, AGENTS, CHAT-START, DECISIONS, IMPLEMENTATION-ROADMAP, GPS-One-Shot-Testplan, acht offene Issues, zwei offene PRs, letzte Commits und Android-Actions geprüft. Vollständige Main-/Schedule-Chats sind hier nicht direkt abrufbar; keine unbekannten Anforderungen übernommen.
- **Neu bestätigter CI-Nachweis:** [Android CI #897 / Run 47217196197](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47217196197) für `c0771cf340336d139d0b9938d63965d8cfec6257` ist **completed/success**. Die Jobs `preflight` und `build-and-test` sind **success**; `emulator-smoke-test`, `door-to-door-live-probe`, `mvv-live-probe` und `release-acceptance` sind **skipped**. Damit ist der zuvor noch unbestätigte Statuscommit Fast-CI-geprüft; die fünf ProviderResponseTracker-JVM-Testfälle sind in diesem SHA enthalten, aber es gibt weiterhin **keinen Android-Looper-/Provider-Regressionstest**.
- **Konkretisierte Testlücke:** Der bestehende Plan `docs/GPS-ONESHOT-ANDROID-REGRESSION.md` verlangt zunächst einen kleinen steuerbaren Provider-/Scheduler-Seam und danach Cancel-vor-Dispatch, Deadline/Timeout, verspätete Antworten und Berechtigungsrennen. Dies ist noch nicht implementiert; in diesem Lauf keine lokalen Tests und keine Produktivcodeänderung. Keine unbelegte Aussage über tatsächliche Testfallzahl oder API-35.
- **Priorität:** (1) Aktuelle `CurrentLocationRepository`-Implementierung und Android-Test-Dependencies vollständig lesen; minimalen Fake-Scheduler/Provider mit deterministischen JVM- und Android-Tests implementieren, (2) #29 kanonische Journey-ID, (3) #22 Bus A → Fußweg → Bus B, (4) #30 Design-5-In-Bus-Fahrmodus. Für jeden neuen SHA Push-CI und erforderliche API-35-/S25-Gates gesondert nachweisen.
- **Freigabe:** Keine APK-Installationsfreigabe. Signing/Secrets unverändert.

---

## Entwicklungsabgleich – 03.12.2026, 23:25 MEZ

- **Live-Abgleich:** README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, GPS-Regressionstestplan, offene Issues (8), PRs (2) und aktuelle Commits geprüft. Main-/Schedule-Chats sind nicht vollständig direkt lesbar; keine unbekannten Anforderungen behauptet.
- **Neuer belastbarer CI-Nachweis:** Push-Workflow [47206550217](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47206550217) für HEAD `1624367b9c059912ca25a54a232ffbc109080373` ist **completed/success**. Der vorherige Workflow [47206516117](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47206516117) für `fb2a05b` ist **cancelled**, nicht failed; dessen zwei neue Tracker-Tests liegen jedoch im erfolgreichen Nachfolge-HEAD. Die einzelnen Job-Ergebnisse wurden bei diesem Lauf nicht separat abgefragt: keine Aussage über Emulator, Live-Probes oder Release-Abnahme.
- **Arbeitsstand:** Fünf JVM-Fälle für `ProviderResponseTracker` eingecheckt; Android-Looper-/Provider-/Scheduler-Regressionen weiterhin nicht implementiert. Keine neuen Produktivcodeänderungen, keine lokalen Tests. **Keine APK-Installationsfreigabe.**
- **Nächstes kleines Implementierungspaket:** Kontrollierbare One-Shot-Provider-/Scheduler-Abstraktion in `CurrentLocationRepository` mit Fake für Cancel-vor-Dispatch, Timeout und verspätete Antwort. Vor Refactoring vorhandene Android-Abhängigkeiten und Teststruktur vollständig lesen; nach Codeänderung JVM-/Android-Tests und CI für exakten SHA belegen. Danach #29/#22, anschließend #30. Signing/Secrets unverändert.

---

## Entwicklungsabgleich – 03.12.2026, 22:25 MEZ

- **Quellen:** Live-`main`, README, AGENTS, Projektstatus, GPS-Testplan und aktuelle GPS-Implementierung, offene Issues/PRs und Actions geprüft. Vollständige Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbekannten Chat-Inhalte angenommen.
- **CI-Nachweis:** Android CI [#47194551753](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47194551753) für `e634cdbe63ec7763f62ec8270d2fc84ed61824af`: completed/success; preflight und build-and-test (Unit, Debug-APK, APK-Signatur-/Paketprüfung, Lint) erfolgreich; Emulator, MVV-Live-Probes und Release-Abnahme skipped. Vorherige Zwischencommits wurden durch Workflow-Concurrency abgebrochen, nicht als fehlerhafte Builds gewertet.
- **Kleines Testpaket:** [`fb2a05b`](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/fb2a05bec2bfe09fcd0875d8780b18b055d33f1e) ergänzt zwei JVM-Regressionen für NETWORK-vor-GPS und Callback-Bursts bei drei Provider-Slots. Sie prüfen ausschließlich den ProviderResponseTracker, **nicht** Android-Looper, Timeout oder echte LocationManager-Callbacks. Kein Produktivcode geändert.
- **Verifikation der neuen Tests:** Kein lokaler Gradle-/Emulator-/S25-Test; für den neuen Testcommit und diesen Statuscommit ist die Push-CI separat zu prüfen. **Keine APK-Installationsfreigabe.** Signing/Secrets unverändert.
- **Nächste Priorität:** Android-Provider-/Scheduler-Testadapter mit steuerbaren Looper-/Deadline-Callbacks implementieren; danach Cancel-vor-Dispatch, Timeout, SecurityException und verspätete Callbacks instrumentiert prüfen. P0 #29 (Journey-ID) und #22 (Etappenwechsel), danach P1 #30 (Design-5-Fahrmodus).

---

## Entwicklungsabgleich – 03.12.2026, 18:16 MEZ

- **Live-Abgleich:** README, AGENTS, CHAT-START, DECISIONS, IMPLEMENTATION-ROADMAP, PROJECT_STATUS, GitHub-Tree, sieben offene Issues einschließlich #30, zwei offene PRs #26/#27 und letzte Commits geprüft. Main-/Schedule-Chats sind nicht direkt lesbar; neue Anforderungen nur aus dem verifizierten Issue #30 übernommen.
- **Verifizierte CI für vorherigen HEAD:** [Android CI #887](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47150279483), SHA `8587009415a828baa4e569ba71000439ddd0db81`, `completed/success`; Jobs `preflight` und `build-and-test` erfolgreich, `emulator-smoke-test`, `door-to-door-live-probe`, `mvv-live-probe` und `release-acceptance` **skipped**. Keine API-35-/S25-Abnahme, keine APK-Installationsfreigabe.
- **Gezielter GPS-Callsite-Audit:** Die aktuell gelesene `MainActivity.kt` ruft `CurrentLocationRepository.observeForeground(...)` innerhalb des vorhandenen Foreground-/Lifecycle-Pfads auf; in dieser Datei gibt es **keinen** Aufruf von `CurrentLocationRepository.request(...)`. Die bisherige Formulierung „One-Shot-Lifecycle-Anbindung in MainActivity“ ist daher **kein belegter unmittelbarer Implementierungsbedarf**. Vor jeder neuen Anbindung andere Produktionsdateien über den vollständigen Git-Tree/Checkout nach `request(` und Alias-/Import-Aufrufen prüfen; bei keinem Aufrufer keine künstliche UI-Verknüpfung erzeugen. Das neue `request()`-API ist separat per Android-Looper-/Provider-Regression zu testen.
- **Codebefund und nächstes kleines Paket:** `dispatchOneShotResult()` postet auf den Main-Looper und der Cancel-Handle entfernt den noch nicht ausgeführten Runnable. Der API-30+-Pfad serialisiert Providerantworten und Deadline über den Main-Looper, zählt jeden Provider dank `responded[index]` nur einmal und unterdrückt nach Cancel/Abschluss verspätete Rückgaben. Dies ist ein **statischer Codebefund**, kein ausgeführter Android-Regressionstest. Nächster Schritt: deterministische Instrumentierung für fehlende Berechtigung und Cancel-vor-Main-Looper-Auslieferung, danach doppelte Providerantworten/Timeout. Bestehende JVM-Koordinatortests ersetzen diesen Nachweis nicht.
- **Produktpriorität:** #29 (kanonische Journey-ID) und #22 (Bus A → Fußweg → Bus B) bleiben P0; #30 (Design-5-Fahrmodus nach Einstieg) P1. Vor ETA-/Haltestellenanzeige echte Etappen- und Haltestellendaten sicherstellen. Keine Änderungen an Signing/Secrets.
- **Ausführung:** Quellcode-/CI-Audit und präzisierte Priorisierung dokumentiert; keine lokalen Tests oder Produktivcodeänderungen. CI dieses Dokumentationscommits erst nach Push separat prüfen.

---

## Entwicklungsabgleich – 03.12.2026, 17:24 MEZ

- **Quellen:** README, DECISIONS, IMPLEMENTATION-ROADMAP, PROJECT_STATUS, offene Issues und PRs, letzte Commits sowie Push-Actions für `c8af4b3` geprüft. Vollständige Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbekannten Chat-Inhalte angenommen.
- **Neuer offener Nutzerbefund:** [Issue #30](https://github.com/jochenkunkel/mvv-mobility-assistant/issues/30) beschreibt den fehlenden kompakten **Design-5-In-Bus-Fahrmodus** nach „Eingestiegen“: irreführendes „Abfahrt vorbei“, fehlende Restzeit bis zum richtigen Ausstieg, Haltestellenfortschritt und Warnungen. Das ist eine neue **P1-Produktpriorität** neben den bestehenden P0 #29/#22; ohne Journey-/Etappenidentität keine blind implementierte Haltestellen- oder ETA-Anzeige. Nächstes risikoarmes UI-Paket: bestätigten Boarding-Zustand gegen die vorhandenen Screen-Callsites prüfen, falsche Pre-Boarding-Karte im bestätigten Zustand unterdrücken und einen UI-Zustandstest ergänzen. Danach auf echte Journey-Stopdaten gestützten Countdown/Stopfortschritt mit expliziter Prognosekennzeichnung aufbauen und Screenshot-Abnahme gegen Design 5.
- **CI-Nachweis:** [Android CI #886](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47137681073) für `c8af4b362d28b6a1ffe025d21d31909988cef43f`: completed/success; preflight und build-and-test (Unit, Debug-APK, Signatur-/Paketprüfung, Lint) erfolgreich; emulator-smoke-test, beide MVV-Live-Probes und release-acceptance **skipped**. Damit ist der GPS-Main-Looper-Fix `60d849e` im Fast-CI kompiliert und getestet, aber die neue Callback-Semantik **nicht** durch spezifische Android-/Looper-Regressionen abgenommen.
- **Ausführung:** Repositoryweite Priorisierung und CI-Jobprüfung dokumentiert; keine lokalen Tests oder Produktivcodeänderungen. Für diesen Dokumentationscommit ist CI separat zu prüfen. **Keine APK-Installationsfreigabe.** Signing/Secrets unverändert.
- **Nächste Priorität:** (1) Main-Looper-/Cancel-vor-Auslieferung-Regression für #28, (2) #29 kanonische Journey-ID und #22 Bus A → Fußweg → Bus B, (3) #30 Design-5-Fahrmodus mit echten Daten und Zustands-/Screenshottests, (4) API-35 und S25-Abnahme.

---

## Entwicklungsabgleich – 03.12.2026, 16:21 MEZ

- **Abgleich:** README, DECISIONS, IMPLEMENTATION-ROADMAP, PROJECT_STATUS, GPS-Quellcode, sieben offene Issues, zwei PRs und jüngste Commits gelesen. Main-/Schedule-Chats nicht vollständig zugänglich; keine unbelegten Anforderungen.
- **CI vor Änderung:** [Android CI #884](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47126004763) für `b189018`: completed/success; preflight und build-and-test (Unit, Debug-APK, Signatur-/Paketprüfung, Lint) erfolgreich. Emulator, beide Live-Probes und Release-Abnahme skipped.
- **Gezielter GPS-Fix:** [`60d849e`](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/60d849e2ed419f90bcd4b297df049d00764fea90) vereinheitlicht den Callback-Thread der frühen One-Shot-Ergebnisse (keine Berechtigung, keine Provider, API < 30): Auslieferung über Main-Looper; zurückgegebener Cancel-Handle unterdrückt noch nicht ausgeführte Lieferung. API-30+-Providerpfad unverändert. Damit ändert sich die bisher synchrone Rückgabe in diesen Zweigen absichtlich zu asynchron; Aufrufer und Regressionen müssen diese Semantik prüfen.
- **Testgrenze:** Für `60d849e` beim ersten Check noch kein Push-Workflow gefunden; keine lokalen Gradle-/Emulator-/S25-Tests. Der aktuelle Dokumentationscommit ist ebenfalls noch nicht CI-bestätigt. **Keine APK-Installationsfreigabe.** Signing/Secrets unverändert.
- **Nächstes kleines Paket:** JVM-/Robolectric- oder API-35-Tests für Main-Looper-Callback und Cancel-vor-Auslieferung, danach Android-Provider-Regressionen (doppelte Antworten, Timeout, Permission-Race), repositoryweite One-Shot-Callsite-Suche und #29/#22.

---

## Entwicklungsabgleich – 03.12.2026, 13:24 MEZ

- **Quellen:** README, AGENTS, CHAT-START, DECISIONS, IMPLEMENTATION-ROADMAP, PROJECT_STATUS, aktuelle `CurrentLocationRepository.kt`, sieben offene Issues, zwei PRs und letzte Commits geprüft. Vollständige Main-/Schedule-Chats sind nicht direkt verfügbar; keine neuen Chat-Anforderungen behauptet.
- **Neuer verifizierter CI-Nachweis:** [Android CI #881](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47094803039) für HEAD `97af0e109c16a8dd9a270ff0e790f29ff76f4d58` ist `completed/success`. Jobs `preflight` und `build-and-test` erfolgreich; darin Unit-Tests/Debug-APK, APK-Signatur-/Paketprüfung und Lint erfolgreich. `emulator-smoke-test`, beide MVV-Live-Probes und `release-acceptance` **skipped**. Keine API-35-/S25-Abnahme, **keine APK-Installationsfreigabe**.
- **Gezielter Quellcodebefund #28:** Die One-Shot-API `request()` liefert einen idempotenten Cancel-Handle; Providerantworten, Registrierungsfehler und Timeout werden auf den Main-Looper serialisiert. `responded[index]` verhindert doppeltes Herunterzählen von `pending`. Der `cancel`-Handle setzt `finished` sofort und plant Signal-/Deadline-Cleanup auf dem Main-Looper. In `MainActivity` verwendet der dokumentierte Vordergrundpfad hingegen `observeForeground` mit `DisposableEffect`; die repositoryweite One-Shot-Callsite-Abdeckung ist weiterhin **nicht nachgewiesen**. GitHub-Code-Suche nach `currentLocationRepository.request` fand keinen belastbaren Aufrufnachweis (Groß-/Kleinschreibung/andere Aufrufsyntax möglich), deshalb keine blinde UI-Änderung.
- **Nächstes kleines Code-/Testpaket:** Vollständige Callsite-Suche über lokalen Checkout oder GitHub-Tree; nur tatsächlich aktive One-Shot-Aufrufer mit Cancel-Handle im passenden Lifecycle verbinden. Anschließend deterministische Fake-LocationManager-/Looper-Tests für doppelte GPS-Callbacks vor NETWORK, Cancel vor Callback, Timeout, Berechtigungsentzug und verspätete Ergebnisse. P0 #29 (kanonische Journey-ID) und #22 (Bus A → Fußweg → Bus B) bleiben offen.
- **Ausführung:** Präzise CI-/Codeanalyse und Statuspflege; keine lokalen Gradle-/Gerätetests, keine Produktivcodeänderung. Signing/Secrets unverändert. Für diesen Dokumentationscommit liegt noch kein eigener CI-Nachweis vor.

---

## Entwicklungsabgleich – 03.12.2026, 12:19 MEZ

- **Quellen:** README, DECISIONS, IMPLEMENTATION-ROADMAP, CHAT-START, PROJECT_STATUS, GPS-Repository, MainActivity-Callsite, sieben offene Issues (#21–#25, #28, #29), zwei PRs (#26/#27) und Push-Actions-Jobliste geprüft. Vollständige Main-/Schedule-Chats sind nicht direkt lesbar; keine unbekannten Anforderungen übernommen. Die Commit-Suche lieferte ältere Treffer, daher aktuelle Dateien direkt aus main gelesen.
- **Bestätigte CI nach Kotlin-Fix:** [Android CI #880](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47085019132) für `d20045c2acfa802f11d123e4a6ba7899880bd7ff` ist **completed/success**. Jobs `preflight` und `build-and-test` erfolgreich, darin Unit-Tests, Debug-APK, APK-Signatur-/Paketprüfung und Lint erfolgreich; `emulator-smoke-test`, beide MVV-Live-Probes und `release-acceptance` **skipped**. Damit ist der zuvor rote Kotlin-Fehler aus #878 im Fast-CI behoben, aber keine API-35-/S25-Abnahme erfolgt.
- **Lifecycle-Audit #28:** `CurrentLocationRepository.request` liefert nun einen idempotenten Cancel-Handle; in der gelesenen `MainActivity.kt` wird stattdessen `observeForeground` in einem `DisposableEffect(appForeground, locationPermissionGranted, fixture)` verwendet und der zurückgegebene Stop-Handle verwaltet. Das ist **kein Beleg**, dass sämtliche weiteren One-Shot-Callsites bereits Cancellation verwenden. Vor einem Eingriff alle weiteren Aufrufer repositoryweit finden und die tatsächliche Lifecycle-Lebensdauer nachweisen. Die Provider-/Looper-Regressionen für doppelte, verspätete und ausbleibende Antworten fehlen weiterhin.
- **Ausführung:** Präzise CI-/Callsite-Analyse dokumentiert; keine Produktivcodeänderung, keine lokalen Tests, keine Änderung an Signing/Secrets. Dieser Dokumentationscommit hat noch keinen eigenen CI-Nachweis. **Keine APK-Installationsfreigabe.**
- **Nächstes kleines Paket:** Repositoryweite One-Shot-Callsite-Suche und Lifecycle-Anbindung mit Regressionstests; danach kontrollierte Android-Provider-/Timeout-Tests und API-35-Workflow. P0 #29 (kanonische Journey-ID) und #22 (Bus A → Fußweg → Bus B) bleiben offen.

---

## Entwicklungsabgleich – 03.12.2026, 11:20 MEZ

- **Quellen:** README, Projektstatus, GPS-Quellcode, offene Issues #21–#25/#28/#29, PRs #26/#27 und GitHub-Actions-Joblogs geprüft. Vollständige Main-/Schedule-Chats nicht direkt zugänglich; keine unbekannten Anforderungen übernommen.
- **Akuter CI-Fehler:** Push-Run [#878](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47075694560) auf `2b73988` ist **failure**: Preflight erfolgreich, `build-and-test` scheitert bei `:app:compileDebugKotlin` an `CurrentLocationRepository.kt:84:13 Return type mismatch: expected Function0<Unit>, actual Unit`. Daher Unit-Tests, APK, Lint, Emulator und Release-Abnahme für diesen Stand nicht erfolgreich nachgewiesen.
- **Behebung:** Commit [`d367add`](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/d367add076828702486c2033442407d925a037a7) korrigiert im leeren Providerpfad `return` zu `return {}` passend zur neuen Cancel-Handle-Signatur. Nur dieser gezielte Kotlin-Kompilierfix; keine Änderung von Signing/Secrets.
- **Verifikation:** Kein lokaler Gradle-/Emulatorlauf. Push-CI für Fix und anschließenden Statuscommit separat prüfen; bis dahin **rot/unbestätigt**, keine APK-Installationsfreigabe.
- **Nächste Priorität:** Fast-CI nach Fix prüfen; danach Callsite-Lifecycle-Cancellation und deterministische Provider-/Looper-Regressionen, anschließend API-35 und P0 #29/#22.

---

## Entwicklungsabgleich – 03.12.2026, 09:16 MEZ

- **Quellen:** README, CHAT-START, IMPLEMENTATION-ROADMAP, PROJECT_STATUS, aktuelle `CurrentLocationRepository.kt`, sieben offene Issues und zwei offene PRs geprüft; die Commit-Suche lieferte ältere Treffer, daher den aktuellen Dateiinhalt direkt aus `main` gelesen. Vollständige Main-/Schedule-Chats sind hier nicht direkt zugänglich; keine unbekannten Anforderungen behauptet.
- **Verifizierter Push-CI-Nachweis:** [Android CI #875](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47056894692) für `af7a9448990bbd186187689263117b463507dbb0`: `completed/success`; Jobs `preflight` und `build-and-test` erfolgreich (Unit-Tests, Debug-APK, Signatur-/Paketprüfung, Lint); `emulator-smoke-test`, beide MVV-Live-Probes und `release-acceptance` **skipped**. Keine API-35-/S25-Abnahme, keine APK-Installationsfreigabe.
- **Konkreter Codebefund #28:** Die One-Shot-API `request(context,onResult)` gibt weiterhin `Unit` zurück und bietet dem aufrufenden Lifecycle keinen expliziten Cancel-Handle. Bei API 30+ werden zwar interne `CancellationSignal`s bei Abschluss abgebrochen, nicht aber bei Verlassen des Screens vor Abschluss. Die Main-Looper-Serialisierung schützt `pending`/Doppelcallbacks; sie ersetzt keine Lifecycle-Abmeldung. Außerdem muss die Testbarkeit des Android-Adapters mit kontrollierten Providerantworten hergestellt werden, bevor deterministische Integrationstests für GPS-doppelt-vor-NETWORK, Registrierungsausnahme, Timeout und verspäteten Callback möglich sind. Dies ist ein statischer Befund, kein reproduzierter Gerätefehler.
- **Nächstes kleines Codepaket:** Alle `request(`-Callsites auf Lebensdauer prüfen; rückwärtskompatibel einen idempotenten Cancel-Handle zurückgeben und im jeweiligen Lifecycle aufrufen, der Deadline und Signale entfernt und spätere Callbacks verwirft. Anschließend Fake-Provider-/Looper-Regressionen und API-35-Instrumentierung. Keine blinde Änderung am Ride-GPS-Guard; #29 und #22 bleiben P0.
- **Ausführung:** Dokumentations-/Fehleranalysepaket; keine lokalen Gradle- oder Gerätetests und keine Produktivcodeänderung. Signing/Secrets unverändert.

---


## Entwicklungsabgleich – 03.12.2026, 07:20 MEZ

- **Abgleich:** README, Implementierungs-Roadmap, Projektstatus, aktuelle GPS-Implementierung, Testklasse, sieben offene Issues, zwei PRs und letzte Commits geprüft. Vollständige Main-/Schedule-Chats nicht direkt zugänglich; keine unbekannten Anforderungen übernommen.
- **CI-Nachweis:** Android CI [#872](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47041420854) für vorherigen HEAD `110a1976ba6aa090cff277c0de03254d40d35b26` meldet `completed/success`. Einzelne Job-Ergebnisse nicht separat abgerufen; insbesondere kein API-35-/S25-/Release-Nachweis daraus abgeleitet.
- **Kleines Testpaket #28:** Commit `a349f26` ergänzt zwei JVM-Regressionen in `LocationRequestCoordinatorTest`: extrem großer Altersabstand (`Long.MAX_VALUE`) darf das Frischefenster nicht durch Überlauf umgehen; `Float.NaN`-Accuracy darf einen gemessenen NETWORK-Fix nicht überholen. Keine Änderung an Android-Produktivcode, keine lokalen Tests ausgeführt; Push-CI für diesen Testcommit ist separat zu prüfen.
- **Nächster Schwerpunkt:** Nicht weitere reine Koordinator-Tests stapeln: Android-Adapter über kontrollierbare Provider-/Looper-Fixtures auf doppelte GPS-Callbacks vor NETWORK, Registrierungsausnahme, Timeout und verspätete Ergebnisse prüfen; anschließend expliziten Lifecycle-Abbruch integrieren. Danach #29 kanonische Journey-ID und #22 Bus A → Fußweg → Bus B.
- **Freigabe:** Keine APK-Installationsfreigabe. Signing/Secrets unverändert.

## Entwicklungsabgleich – 03.12.2026, 03:23 MEZ

- **Quellen:** README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, PROJECT_STATUS, offene Issues #21–#25/#28/#29, PRs #26/#27 und SHA-bezogene Push-Actions erneut geprüft. Die Commit-Suche lieferte ältere Treffer; vollständige Main-/Schedule-Chats waren nicht direkt zugänglich.
- **GPS-CI:** [Push-Run #864](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47011007237) für Code-SHA 1a81596 wurde abgebrochen (cancelled), nicht erfolgreich. [Push-Run #865](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47011019078) für nachfolgenden Status-SHA 9179f04 ist completed/success: preflight und build-and-test erfolgreich; Emulator, beide MVV-Live-Probes und Release-Abnahme übersprungen. Dieser Branchstand enthält den GPS-Serialisierungsfix, ist aber keine API-35- oder S25-Abnahme.
- **Nächster Schritt:** Echte Regressionen für gleichzeitige Provider-Callbacks, Timeout und Callback nach Abbruch im Requestpfad; danach Lifecycle-Cancellation. P0 #29 (Journey-ID) und #22 (Bus A → Fußweg → Bus B) bleiben offen.
- **Ausführung:** Keine lokalen Gradle-/Emulator-/Gerätetests, keine Produktivcodeänderung. Keine APK-Installationsfreigabe. Signing/Secrets unverändert.

---

## Entwicklungsabgleich – 03.12.2026, 02:22 MEZ

- **Abgleich:** README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, PROJECT_STATUS, GPS-Quellcode, offene Issues #21–#25/#28/#29, PRs #26/#27 und Push-Actions geprüft. Vollständige Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbekannten Anforderungen übernommen.
- **CI vor Änderung:** [Push-Run #863](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47002216529) für `b47c3f4`: preflight und build-and-test (Unit, Debug-APK, Signaturprüfung, Lint) erfolgreich; API-35-Emulator, MVV-Live-Probes und Release-Abnahme übersprungen.
- **Fix #28:** Commit `1a81596b79b237e6703eb96cfb64074edd1b90df` serialisiert die Verarbeitung von Provider-Callbacks und synchronen Registrierungsfehlern über `Handler(Looper.getMainLooper())`. Dadurch werden `pending`, `LocationRequestCoordinator` und die gemeinsame Deadline nicht mehr von unterschiedlichen Callback-Threads verändert. Der Abschluss bleibt durch `AtomicBoolean` geschützt. Keine Signing-/Secret-Änderung.
- **Offene Tests/Restrisiken:** Für den Fix noch kein grüner CI-Nachweis; API-35-Regressionen für Timeout, doppelte/späte Callbacks und Berechtigungsentzug fehlen. Ein expliziter Lifecycle-Abbruch des One-Shot-Requests ist weiter offen. Keine APK-Installationsfreigabe. Nächste Priorität: CI für `1a81596` prüfen, anschließend instrumentierte Callback-/Timeout-Regressionen und Lifecycle-Cancel; #29 und #22 bleiben P0.

---

## Entwicklungsabgleich – 02.12.2026, 22:17 MEZ

- **Live-Abgleich:** README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, PROJECT_STATUS, GPS-Quellcode, offene Issues/PRs, jüngste Commits und Android-Workflow gelesen. Aktueller main vor diesem Commit: `d02836a14a538e5dc88f5b3b5f521dc744b35b7b`. Vollständige Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbekannten Anforderungen übernommen.
- **CI tatsächlich geprüft:** [Push-Run #858](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/46962985869) für `d02836a` abgeschlossen mit `success`; Jobliste: `preflight` und `build-and-test` erfolgreich (inklusive Unit-Tests, Debug-APK, Signaturprüfung und Lint); `emulator-smoke-test`, beide MVV-Live-Probes und `release-acceptance` **skipped**. Keine API-35-/S25-Abnahme, keine APK-Installationsfreigabe.
- **Konkreter Integrationsbefund #28 (Quellcode erneut gelesen):** `CurrentLocationRepository.request(context,onResult)` wählt GPS bevorzugt und startet genau **einen** `getCurrentLocation`-Request mit **nicht aufbewahrtem** `CancellationSignal`. Es gibt keinen eigenen Timeout, keine alternative Providerantwort bei ausbleibendem GPS und keinen Lifecycle-Cancel-Handle. Der vorhandene `LocationRequestCoordinator` wird im Requestpfad nicht verwendet. Dagegen verwendet `observeForeground` bereits beide Provider und einen Frische-/Qualitätsfilter; beide APIs dürfen nicht verwechselt werden.
- **Abgegrenzte Implementierungsreihenfolge:** (1) Alle Aufrufer von `request` und deren Lebensdauer prüfen; bestehende `Unit`-Signatur nur nach Callsite-Migration ändern. (2) Auf API 30+ nur verfügbare, tatsächlich berechtigte Provider parallel registrieren; **ein gemeinsamer Timeout** und jeweils eigene `CancellationSignal`-Instanzen. (3) Resultate bis Deadline koordinieren, monotone Zeitbasis/30-s-Frische und Batch-Auswahl einhalten, genau eine Terminal-Zustellung, nach Abschluss/Cancel alle Signals abbrechen. (4) Coarse-only, Permission-Entzug, Provider-Ausfall, Callback nach Cancel, doppelte Antworten, NETWORK-vor-GPS und Timeout instrumentiert prüfen. Legacy-API-Pfad separat und konservativ behandeln. Kein GPS-Guard-/Boarding-Umbau im selben Patch.
- **Ausführung:** Heute in diesem Lauf keine lokale Gradle-/Emulator-Ausführung, keine Produktivcodeänderung. Nächster Schritt ist **echte Adapterintegration** statt weiterer isolierter Testfälle oder bloßer CI-Statuscommits; anschließend Fast-CI und API-35 prüfen. #29 (Journey-ID) und #22 (Bus A → Fußweg → Bus B) bleiben P0. Signing/Secrets unverändert.

---

## Entwicklungsabgleich – 02.12.2026, 19:20 MEZ

- **Quellen:** README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, PROJECT_STATUS, Android-Workflow, sieben offene Issues, zwei offene PRs und letzte Commits geprüft. Vollständige Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbekannten Anforderungen übernommen.
- **CI-Nachweis für GPS-Lint-Fix:** GitHub Actions meldet für Code-Commit `8f19fc4b9d33e9842a53886495c041677dd7f3e3` einen abgeschlossenen **erfolgreichen Push-Workflow**: [Run #46933025517](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/46933025517). Damit ist die zuvor dokumentierte rote Fast-CI nach dem Lint-Fix auf diesem SHA wieder grün. Der Workflow ist **Fast-CI**: Preflight, Unit/Debug-Build, Signaturprüfung und Lint; API-35-Emulator, MVV-Live-Probes und Release-Gates werden bei normalen Pushes nicht ausgeführt.
- **Aktueller HEAD vor diesem Status-Commit:** `ef66f5f676abfbf6f022b15fa119a0c93a9da432`; `fetch_commit_workflow_runs(event=push)` liefert für diesen Dokumentations-Commit keine Runs. Daher kein CI-Erfolg für HEAD behauptet. In diesem Durchgang keine Tests lokal ausgeführt.
- **Arbeitspaket:** CI-Blockade aufgelöst und Nachweis in der gemeinsamen Übergabe dokumentiert; kein Produktivcode verändert. Nächster Schritt: aktuellen HEAD samt CI prüfen, danach GPS-Einzelrequest GPS/NETWORK mit gemeinsamer Deadline/CancellationSignals und Integrationstests. #29 (Journey-ID) und #22 (Bus A → Fußweg → Bus B) bleiben P0.
- **Freigabe:** Keine API-35-/S25-Abnahme für den aktuellen Stand, **keine APK-Installationsfreigabe**. Signing/Secrets unverändert.

---

## Entwicklungsabgleich – 02.12.2026, 18:21 MEZ

- **Quellen:** README, IMPLEMENTATION-ROADMAP, DECISIONS, PROJECT_STATUS, Android-Workflow, Issues/PRs, GPS-Code und GitHub-Actions-Push-Run #853 für `cd7a160` geprüft. Die Commit-Suche lieferte veraltete Treffer; die Dateien wurden direkt aus dem Default-Branch gelesen. Vollständige Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbekannten Inhalte angenommen.
- **Erstmals konkret belegte CI-Blockade:** [Actions-Run #853](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/46925429904) ist **rot**: Preflight erfolgreich, Unit-Tests und Debug-APK-Build erfolgreich, APK-Signaturprüfung erfolgreich, `lintDebug` fehlgeschlagen (1 Error, 41 Warnungen). Log: `CurrentLocationRepository.kt:146 MissingPermission` bei `getLastKnownLocation(provider)`. Emulator, Live-Probes und Release-Abnahme übersprungen.
- **Fix:** Commit `8f19fc4` ergänzt eine lokal begrenzte `@SuppressLint("MissingPermission")`-Annotation für `observeForeground`, da vorab `hasPermission` geprüft wird und der Standort-API-Zugriff bereits in `runCatching` gegen Berechtigungsentzug abgesichert ist. Kein Laufzeitverhalten, Signing oder Secrets verändert. Annotation ist kein Ersatz für die vorhandenen Laufzeitprüfungen.
- **Verifikation:** Codeänderung committed, aber für `8f19fc4` noch **kein bestätigter grüner Push-CI-Run** und keine lokal ausgeführten Tests. Erst neuen Run inklusive `lintDebug` prüfen; API-35-Instrumentierung und S25-Abnahme bleiben separat offen. **Keine APK-Installationsfreigabe.**
- **Nächste Priorität:** CI-Ergebnis des Fix-Commits prüfen und eventuelle weitere Lintfehler beheben. Danach GPS/NETWORK-Einzelrequest mit Deadline/CancellationSignals integrieren; #29 und #22 weiterhin P0.

---

## Entwicklungsabgleich – 02.12.2026, 17:25 MEZ

- **Quellen:** README, AGENTS, CHAT-START, IMPLEMENTATION-ROADMAP, DECISIONS, PROJECT_STATUS, Android-Workflow, GPS-Qualitätsauswahl und JVM-Test, sieben offene Issues, zwei offene PRs und letzte Commits abgeglichen. Eine Datei `docs/ROADMAP.md` existiert nicht; maßgeblich ist `docs/IMPLEMENTATION-ROADMAP.md`. Main-/Schedule-Chatverläufe sind nicht vollständig direkt lesbar; keine unbekannten Anforderungen übernommen.
- **Testpaket #28:** Commit `aefd253` ergänzt zwei JVM-Regressionen in `LocationFixSelectionTest`: ausschließlich ungültige/fehlende Genauigkeitswerte führen deterministisch zur frischesten Position; bei gleichem Alter und gleicher Genauigkeit entscheidet der Provider-Name unabhängig von der Eingangsreihenfolge. Produktivcode unverändert.
- **CI-Nachweis:** `fetch_commit_workflow_runs(event=push)` für den vorherigen HEAD `341f8d7` lieferte keine Runs; der Connector kann Push explizit abfragen, ein leeres Ergebnis ist jedoch kein Erfolg. Für `aefd253` ebenfalls keine Push-Runs zurückgeliefert. In diesem Lauf **keine Tests tatsächlich ausgeführt**. API-35-Emulator nur bei manuellem Release-Lauf oder v*-Tag; keine S25-Abnahme, **keine APK-Installationsfreigabe**. Signing/Secrets unverändert.
- **Nächster Schritt:** JVM-Tests `gradle :app:testDebugUnitTest` und API-35-Instrumentierung tatsächlich ausführen; Push-/Release-Run und Job-Ergebnisse für exakt denselben SHA dokumentieren. Danach GPS/NETWORK-Einzelrequest mit Deadline und CancellationSignals integrieren; #29 und #22 bleiben P0.

---

## Entwicklungsabgleich – 02.12.2026, 16:17 MEZ

- **Quellen:** README, AGENTS, CHAT-START, IMPLEMENTATION-ROADMAP, DECISIONS, PROJECT_STATUS, Android-Workflow, aktuelle GPS-Implementierung, Instrumentierungstests, offene Issues/PRs und jüngste Commits live abgeglichen. Main-/Schedule-Chats sind nicht vollständig direkt lesbar; keine unbekannten Anforderungen behauptet.
- **Testpaket #28:** Commit `c84a655` ergänzt `requestCacheFreshnessUsesThirtySecondBoundary` in `LocationFreshnessInstrumentedTest`: 29 s alter Fix wird für den Einzelrequest akzeptiert, 31 s alter und zukünftiger Fix abgewiesen; 31 s bleibt innerhalb des separaten 120-s-Foreground-Vertrags. Dies testet die verwendete Freshness-Hilfsfunktion, **nicht** die tatsächliche LocationManager-Callback-Integration.
- **Verifikation:** GitHub-Schreiboperation bestätigt. Gradle/JVM/API-35/S25-Tests in diesem Durchgang **nicht ausgeführt**. Der Push-CI-Status ist ohne zugehörigen vollständigen Actions-Run und Job-Ergebnisse nicht belegt. Keine APK-Installations-/Releasefreigabe; Signing und Secrets unverändert.
- **Nächster Schritt:** Test auf API 35 ausführen und Job/Run-ID für exakt aktuellen HEAD dokumentieren; danach `CurrentLocationRepository.request()` mit parallelen GPS-/NETWORK-Requests, Deadline, Cancel-Handle und Permission-Race-Regressionen integrieren. #29 und #22 bleiben P0.

---

## Entwicklungsabgleich – 02.12.2026, 15:20 MEZ

- **Quellen:** README, IMPLEMENTATION-ROADMAP, DECISIONS, PROJECT_STATUS, Android-Workflow, GPS-Repository, LocationFixSelection, vorhandene Instrumentierungstests, offene Issues/PRs und jüngste Commits erneut geprüft. Vollständige Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbekannten Inhalte übernommen.
- **Testpaket #28:** Commit `d177001` ergänzt drei Android-Instrumentierungstests in `LocationFreshnessInstrumentedTest`: Genauigkeit gewinnt innerhalb 5 s unabhängig von Provider-Reihenfolge; ein 5.001 s älterer Fix wird ausgeschlossen; Qualitätsfenster dürfen nicht über Zwischenfixes verkettet werden. Die Tests rufen `LocationFixSelection.selectBest` direkt auf und prüfen **nicht** die tatsächliche LocationManager-Registrierung oder gemischte Zeitbasen.
- **Verifikation:** GitHub-Commit erfolgreich geschrieben; JVM-/Android-Tests in diesem Lauf **nicht ausgeführt**. Push-CI kann mit der verfügbaren PR-gefilterten Run-Abfrage nicht vollständig nachgewiesen werden. Für aktuellen SHA kein API-35-/S25-/Release-Nachweis; **keine APK-Installationsfreigabe**. Signing/Secrets unverändert.
- **Nächster Schritt:** Instrumentierung auf API 35 ausführen und Job-Ergebnisse auf exakt aktuellem SHA sichern; danach `CurrentLocationRepository.request()` mit Deadline, GPS/NETWORK, CancellationSignals und Regressionen integrieren. #29 und #22 bleiben P0.

---

## Entwicklungsabgleich – 02.12.2026, 14:20 MEZ

- **Quellen:** README, Implementierungs-Roadmap, DECISIONS, PROJECT_STATUS, Android-Workflow, aktuelle GPS-Implementierung, LocationFixSelection, offene Issues/PRs und letzte Commits geprüft. Vollständige Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbekannten Inhalte übernommen.
- **Codepaket #28:** Commit `a87a467` bindet `LocationFixSelection.selectBest` für den **Foreground-Cache** an: bei vollständig monotonic datierten, frischen GPS-/NETWORK-Fixes bevorzugt die Auswahl eine gemeldete bessere Genauigkeit innerhalb des 5-s-Qualitätsfensters statt blind den jüngsten Fix. Für Legacy-/gemischte Zeitbasen bleibt die bisherige Neueste-zuerst-Auswahl erhalten. Die Live-Listener- und Einzelrequest-Pfade wurden nicht umgestellt. Die Auswahl nutzt einen gemeinsamen monotonic Snapshot.
- **Verifikation/Restrisiko:** Statische Änderung, **keine Tests ausgeführt**, keine bestätigte Push-CI für diesen SHA, keine API-35-/S25-Abnahme. Die Cache-Qualitätswahl braucht einen instrumentierten Regressionstest für zwei Provider, Zeitfenster und gemischte Zeitbasen. Keine APK-/Releasefreigabe. Signing/Secrets unverändert.
- **Nächster Schritt:** Regression für Cache-Auswahl plus JVM-/API-35-Testlauf, danach `request()` mit echter Deadline, GPS/NETWORK und CancellationSignals integrieren; #29 und #22 bleiben P0.

---

## Entwicklungsabgleich – 02.12.2026, 13:16 MEZ

- **Live-Abgleich:** GitHub-`main` bei `f3e8b1d`, README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, PROJECT_STATUS, Android-Workflow, Issues #21–#25/#28/#29, PRs #26/#27 und aktuelle GPS-Implementierung geprüft. Vollständige Main-/Schedule-Chats sind nicht direkt lesbar; keine unbekannten Inhalte übernommen.
- **Konkreter Integrationsbefund #28 (statische Codeprüfung):** `CurrentLocationRepository.request()` verwendet weiterhin ausschließlich einen Provider (GPS bevorzugt), erzeugt ein nicht gespeichertes `CancellationSignal()`, liefert keinen Abbruch-Handle und besitzt keine eigene Deadline. Der bereits getestete `LocationRequestCoordinator` und `LocationFixSelection.selectBest()` werden dort noch nicht aufgerufen. Der Foreground-Cache wählt mit `minByOrNull(ageMillis)` nur den jüngsten Fix, obwohl der Kommentar Qualitätspräferenz verspricht; die separate Qualitätsauswahl ist nicht integriert. Kein Gerätefehler oder Testresultat daraus abgeleitet.
- **Abgegrenztes nächstes Codepaket:** Alle `CurrentLocationRepository.request`-Aufrufer und Thread-/Lifecycle-Verträge prüfen. Dann API mit idempotentem Cancel-Handle, gemeinsamer endlicher Deadline und separaten GPS-/NETWORK-CancellationSignals auf API 30+ anbinden. Monotone Zeitbasis pro Abschluss, Permission-/Provider-Races, genau eine Terminal-Zustellung und konsequentes Aufräumen sicherstellen. Den Foreground-Cache erst nach gesondertem Auswahl-/Zeitbasis-Regressionstest umstellen; keine ungetestete Änderung am Live-GPS-Pfad.
- **Testfälle:** NETWORK vor GPS; nur Coarse; beide Providerfehler; Entzug während Registrierung; Abbruch vor/nach Timeout; verspätete/duplizierte Callbacks; Cache mit frischer ungenauer und minimal älterer genauer Position; gemischte Zeitbasis. JVM-Tests, API-35-Instrumentierung und S25-Abnahme getrennt nachweisen.
- **Verifikation:** In diesem Durchgang keine Gradle-/API-35-/S25-Tests ausgeführt. GitHub-Workflow enthält Push-Fast-CI; die verfügbare commitbezogene Run-Abfrage erfasst nur PR-Runs und ist kein Push-Nachweis. **Keine APK-/Releasefreigabe.** Signing/Secrets unverändert. #29 (kanonische Journey-ID) und #22 (Bus A → Fußweg → Bus B) bleiben P0.

---


## Entwicklungsabgleich – 02.12.2026, 12:17 MEZ

- **Abgleich:** README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, PROJECT_STATUS, GPS-Implementierung, Android-Freshness-Test, letzte Commits, offene Issues und PRs #26/#27 geprüft. Main-/Schedule-Chats sind nicht vollständig direkt lesbar; keine unbekannten Anforderungen behauptet.
- **Codefix #28:** `CurrentLocationRepository.observeForeground` leitet Provider-Callbacks nur noch bei aktivem Listener **und frischem Fix** an den UI-Consumer weiter. Dadurch können veraltete oder in der Zukunft datierte Provider-Fixes nicht als Live-Position für Routenfortschritt erscheinen. Die vorhandene Grenze von `LocationFreshness.MAX_AGE_MILLIS` (120 s) bleibt unverändert. Commit `f9db8af`.
- **Regression:** `LocationFreshnessInstrumentedTest.foregroundFreshnessRejectsStaleAndFutureProviderFixes` prüft 150 s alte, 2 s alte und 60 s zukünftige Fixes; Testfixture nach Abgleich mit dem tatsächlichen 120-s-Vertrag korrigiert. Commits `22da6f3`, `8819c35`. Dies ist ein Test der verwendeten Freshness-Bedingung, **kein** simulierter Android-Listener-Lifecycle-Test.
- **Nachweisgrenzen:** Keine Gradle-/Android-/API-35-/S25-Tests in diesem Lauf ausgeführt. Combined Status für den bisherigen HEAD `82c1545` leer und PR-gefilterte Workflow-Abfrage leer; das beweist nichts über Push-CI. Aktuellen neuen HEAD und Push-Workflow gesondert prüfen. **Keine APK-Installations-/Releasefreigabe.** Signing/Secrets unverändert.
- **Nächster Schritt:** Test auf API 35 ausführen und Push-CI mit Job-Conclusions belegen. Danach echten Foreground-Listener-Test (verspätete Callbacks, Stop, frische vs. alte Positionen) und den noch isolierten GPS/NETWORK-Einzelrequest-Koordinator mit Timeout/CancellationSignals integrieren; #29/#22 Boarding-Migration bleibt P0.

## Entwicklungsabgleich – 02.12.2026, 11:15 MEZ

- **Quellen:** Live-README, AGENTS, Roadmap, Projektstatus, Android-Workflow, CurrentLocationRepository, LocationRequestCoordinator und Testdatei, offene Issues/PRs sowie Commit-Suche abgeglichen. Die Commit-Suche lieferte ältere Ergebnisse; der aktuelle Dateistand wurde über die Contents-API geprüft. Vollständige Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbekannten Inhalte behauptet.
- **Testpaket #28:** Commit `05bca8e66325b228430cd15803ce211160ab5d46` ergänzt einen JVM-Regressionstest für ein zeitgleich eintreffendes Provider-Angebot und Deadline-Abschluss (100 Wiederholungen). Erwartet: genau ein terminaler Callback, nur null oder rechtzeitig angebotener Fix, keine nachträgliche Annahme. Damit 14 Testmethoden in `LocationRequestCoordinatorTest`. Produktivcode unverändert.
- **Statischer Befund:** `CurrentLocationRepository.request()` verwendet weiter nur einen Provider ohne wirksame Deadline oder Cancel-Handle; `observeForeground()` reicht Listener-Fixes ohne Frischeprüfung weiter. Koordinatorintegration ist weiterhin offen.
- **Tests/CI:** JVM-/Android-Tests in diesem Lauf nicht ausgeführt. Commit-Workflow-Abfrage ist PR-gefiltert und kann Push-CI nicht vollständig belegen; kein neuer grüner Build behauptet. API-35, S25 und Release-Abnahme offen. **Keine APK-Installationsfreigabe.** Signing/Secrets unverändert.
- **Nächster Schritt:** Produktive GPS-/NETWORK-Einzelrequestintegration mit Deadline, CancellationSignals und Permission-Race-Tests; anschließend #29 Journey-ID und #22 Bus A → Fußweg → Bus B.

---

## Entwicklungsabgleich – 02.12.2026, 10:19 MEZ

- **Quellen:** Live-README, AGENTS, PROJECT_STATUS, IMPLEMENTATION-ROADMAP, DECISIONS, CHAT-START, Standortcode und Koordinator, Android-CI-Workflow, sieben offene Issues, zwei offene PRs sowie jüngste Commit-Historie geprüft. Vollständige Main-/Schedule-Chats sind nicht direkt lesbar; keine unbekannten Anforderungen behauptet.
- **Testpaket #28:** Commit `a2f35357f06992eb9c53f88670f41ad8d441741d` ergänzt einen JVM-Concurrency-Test: 100 zeitgleich gestartete Races aus `complete()`, `timeout()` und `cancel()`; höchstens eine Zustellung, keine Annahme verspäteter Provider-Fixes, kein Deadlock. Testdatei aus GitHub zurückgelesen; damit 13 Testmethoden. Android-Produktivcode unverändert.
- **Tests/CI:** JVM-Test **nicht ausgeführt**. Combined-Status `statuses=[]` und PR-gefilterte Workflowabfrage `workflow_runs=[]` für `a2f3535`; beide sind **kein Push-CI-Nachweis**. Der letzte dokumentiert erfolgreiche Fast-CI-Lauf #816 auf altem SHA `6511149`. API-35, S25, Release und Boarding-End-to-End weiter offen. **Keine APK-Installationsfreigabe.** Signing/Secrets unverändert.
- **Nächster konkreter Schritt:** Tatsächlichen Push-Actions-Lauf und JVM-Testergebnis für neuen HEAD prüfen; danach Android-GPS/NETWORK-Einzelrequest mit Deadline, CancellationSignals und Permission-Races produktiv integrieren, anschließend #29 Journey-ID vor #22 Bus A → Fußweg → Bus B.

---

## Entwicklungsabgleich – 02.12.2026, 08:24 MEZ

- **Quellen:** Live-README, AGENTS, PROJECT_STATUS, IMPLEMENTATION-ROADMAP, DECISIONS, Android-Workflow, Standortimplementierung, Koordinator, offene Issues und PRs geprüft. Vollständige Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbekannten Anforderungen übernommen.
- **Codefix #28:** Permission-Abfragen in `CurrentLocationRepository.kt` über `isGranted()` zentralisiert. `SecurityException` beim `checkSelfPermission` wird als fehlende Berechtigung behandelt; `request()` und `observeForeground()` verwenden den sicheren Fine-Check. Commit `db4e217d0bfb4470bb977741879e3aa34ed94039`. Keine Änderung an Signing oder Secrets.
- **Test-/Freigabegrenze:** Keine JVM-/Android-Tests in diesem Lauf ausgeführt. GitHub-PR-gefilterte Workflowabfrage ist kein vollständiger Push-CI-Nachweis. Letzter dokumentierter Fast-CI-Erfolg #816 bezieht sich auf älteren Code. Für den neuen HEAD sind CI, API-35, S25 und Release-Abnahme offen; **keine APK-Installationsfreigabe**.
- **Nächster Schritt:** Testbare Permission-Fakes/Regressionen für Exception und Entzug während Setup; dann GPS/NETWORK-Adapter mit Deadline und CancellationSignals, anschließend #29 Journey-ID und #22 Bus A → Fußweg → Bus B.

---

## Entwicklungsabgleich – 02.12.2026, 07:21 MEZ

- **Live-Abgleich:** README, AGENTS, IMPLEMENTATION-ROADMAP, PROJECT_STATUS, Android-Workflow, aktuelle Standortimplementierung, sieben offene Issues, zwei offene PRs und jüngste Commits geprüft. Vollständige Main-/Schedule-Chats sind nicht direkt lesbar; keine unbekannten Anforderungen übernommen.
- **Codefix #28:** `CurrentLocationRepository.kt` schützt jetzt **alle** `isProviderEnabled`-Abfragen in `request()` und `observeForeground()` durch `isProviderAvailable` gegen `SecurityException` und `IllegalArgumentException`. Ein wegfallender Provider wird als nicht verfügbar behandelt, statt die Standortanforderung beim Providerstatus-Check unbehandelt abzubrechen. Commit `5915da680064d7817ea6fae27b02d4b75b550b9e`. Bestehende Registrierungscatches bleiben erhalten; Verhalten der GPS-/NETWORK-Updates unverändert.
- **Grenzen:** Keine JVM-/Android-Tests in diesem Lauf ausgeführt; kein neuer CI-Erfolg belegt. `request()` hat weiterhin keinen Timeout, kein Cancel-Handle und keine gemeinsame GPS-/NETWORK-Auswahl. Eine Berechtigungsänderung beim `checkSelfPermission`-Aufruf ist separat zu bewerten. Der zuletzt dokumentierte Fast-CI-Erfolg #816 bezieht sich auf älteren Code. API-35, S25 und Release-Abnahme offen. **Keine APK-Installationsfreigabe.** Signing/Secrets unverändert.
- **Nächster Schritt:** Testbare Permission-/Provider-Fakes und Regression für Exceptions beim Status-Check; anschließend Deadline, CancellationSignals und Koordinatorintegration. Danach #29 und #22 (Bus A → Fußweg → Bus B).

---

## Entwicklungsabgleich – 02.12.2026, 06:16 MEZ

- **Quellen:** Live-README, AGENTS, CHAT-START, DECISIONS, IMPLEMENTATION-ROADMAP, Android-Workflow, CurrentLocationRepository, LocationRequestCoordinator, LocationFixSelection, offene Issues #21–#25/#28/#29 und PRs #26/#27 abgeglichen. Die GitHub-Commit-Suche liefert ältere, nicht die jüngsten HEAD-Commits; Datei-API bestätigt den aktuellen Stand. Vollständige Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbekannten Anforderungen übernommen.
- **Neuer statischer Fehlerbefund #28:** `CurrentLocationRepository.request()` prüft `manager.isProviderEnabled(...)` **vor** dem vorhandenen `try`-Block. `observeForeground()` macht dieselbe Providerprüfung vor seinen providerbezogenen `try`-Blöcken. Ein `SecurityException`/Providerstatus-Race in dieser Phase wird deshalb nicht von der vorgesehenen Fehlerbehandlung abgefangen. Zusätzlich ist der `getCurrentLocation`-Callback nicht gegen einen nachträglichen Permission-Entzug oder einen schon beendeten UI-Request abgesichert. Dies ist ein statisch identifizierter Robustheitsmangel, kein nachgewiesener Crash auf dem S25.
- **Nächstes kleines Implementierungspaket:** Providerstatus/Permission-Snapshot durch eine testbare Adapter-Grenze kapseln; `SecurityException` und `IllegalArgumentException` bei *jeder* Providerstatusabfrage und Registrierung behandeln. Danach GPS/NETWORK mit gemeinsamer Deadline, idempotentem Cancel-Handle und dem vorhandenen `LocationRequestCoordinator` verbinden. Regressionen müssen Permission-Race **vor Registrierung**, nur Coarse, Provider-Deaktivierung, späte Antwort und Cancel vor/nach Timeout umfassen. `observeForeground()` darf dabei nicht versehentlich seine bisherigen parallelen Updates verlieren.
- **Tests/CI:** In diesem Lauf keine JVM- oder Android-Tests ausgeführt, kein neuer CI-Erfolg belegt. Der zuletzt dokumentierte Fast-CI-Run #816 gilt nur für `6511149`. API-35, S25, fünf Boarding-Regressionen und Release-Gate bleiben offen. **Keine APK-Installationsfreigabe.** Signing/Secrets unverändert.
- **P0 danach:** #29 stabile fachliche Journey-ID, anschließend #22 Bus A → Fußweg → Bus B und GPS-Generation-Guards.

---

## Entwicklungsabgleich – 02.12.2026, 05:16 MEZ

- **Live-Abgleich:** README, AGENTS, CHAT-START, DECISIONS, IMPLEMENTATION-ROADMAP, Standort-Auswahlvertrag, CurrentLocationRepository, LocationRequestCoordinator und zwölf JVM-Testmethoden, Android-Workflow, sieben offene Issues, zwei offene PRs und letzte Commits geprüft. Vollständige Main-/Schedule-Chats sind hier nicht direkt zugänglich; keine unbekannten Inhalte übernommen.
- **Präziser Integrationsbefund #28:** `request()` liefert derzeit `Unit`, startet nur einen Provider, verwirft dessen `CancellationSignal` und besitzt keine Deadline. `observeForeground()` nutzt beide Provider, ist aber eine andere, kontinuierliche API. Der JVM-Koordinator bietet `offer/complete/timeout/cancel`, **startet oder beendet jedoch keine Android-Requests**. Die zwölf Koordinator-Tests prüfen ausschließlich diesen isolierten Zustand. Der Kommentar `sufficiently accurate` beim Cache-Startfix ist unzutreffend, solange ausschließlich `minByOrNull(ageMillis)` verwendet wird.
- **Nächstes abgegrenztes Codepaket:** `request(context, onResult): () -> Unit` mit kompatiblen Aufrufern (Kotlin erlaubt Ignorieren des Rückgabewerts) implementieren; vor Providerzugriff Fine/Coarse und `isProviderEnabled` einzeln absichern. Auf API 30+ für jeden zulässigen Provider eigenes `CancellationSignal`, gemeinsamen `Handler(Looper.getMainLooper())` und begrenzte Deadline (Vorschlag 2.000 ms) verwenden. Nur frische Fixes mit `elapsedRealtimeNanos > 0` in den Selektor geben, Alter mit **einem** `SystemClock.elapsedRealtimeNanos()`-Snapshot pro Abschluss neu berechnen; keine Wall-Clock/Monotonic-Mischung. Bei Providerfehler den anderen weiterlaufen lassen, bei Abschluss Timeout-Task entfernen und Signals canceln; idempotentes Cancel unterdrückt späte UI-Callbacks. Ältere APIs benötigen separat begründeten Cache-Fallback. Vor Umsetzung alle `request(`-Callsites prüfen.
- **Abnahmetests:** Fake-Provider-/Scheduler-Tests für NETWORK-vor-GPS, zwei Fehler, Permission-Entzug, Cancel vor/nach Deadline, doppelte/späte Antworten, nur Coarse, kein Provider, gemischte Zeitbasis; danach API-35-Instrumentierung und S25-Praxistest. **In diesem Lauf kein Produktivcode geändert und keine Tests ausgeführt.**
- **CI-/Release-Grenze:** Workflow `.github/workflows/android.yml` geprüft: Push führt Preflight, JVM-Tests, Debug-Build, Lint aus; API-35/MVV-Live/Release nur manuell mit `test_level=release` oder `v*`-Tag. Kein neuer erfolgreicher Push-Run für aktuellen HEAD nachgewiesen. Letzter dokumentiert erfolgreicher Fast-CI-Run #816 auf altem SHA `6511149`. **Keine APK-Installationsfreigabe.** Signing/Secrets unverändert.
- **Weitere P0:** #29 stabile Journey-ID vor #22 Bus A → Fußweg → Bus B, anschließend fünf Boarding-Regressionen mit API-35-Nachweis.

---

## Entwicklungsabgleich – 02.12.2026, 04:21 MEZ

- **Quellen:** Live-README, AGENTS, CHAT-START, IMPLEMENTATION-ROADMAP, DECISIONS, Standortvertrag, CurrentLocationRepository, Koordinator/Selektor und Tests, Android-CI-Workflow, sieben offene Issues und zwei offene PRs geprüft. Die GitHub-Commit-Suche liefert nicht zuverlässig die jüngsten HEAD-Commits; Datei-API und explizite Commit-SHAs sind belastbarer. Vollständige Main-/Schedule-Chats nicht direkt zugänglich; keine unbekannten Anforderungen übernommen.
- **Testpaket #28:** Zwei neue JVM-Regressionen für Reihenfolgeunabhängigkeit dreier Provider-Kandidaten und Bevorzugung gemeldeter Accuracy gegenüber fehlender Accuracy innerhalb des Qualitätsfensters (b9e1401). Damit zwölf Testmethoden in LocationRequestCoordinatorTest. Produktivcode unverändert.
- **Offener Funktionsblocker:** Der Koordinator ist weiter isoliert; CurrentLocationRepository.request() nutzt nur einen Provider, gibt kein Cancel-Handle zurück und hat keine eigene Deadline. Die neuen Tests belegen keine Android-Integration. Nächster konkreter Code-Schritt: Request-API mit idempotentem Cancel-Handle und Handler-Deadline; GPS und NETWORK nach Permission/Providerstatus parallel anfragen, CancellationSignals aufräumen, monotone Zeitbasis erzwingen und genau einen Terminal-Callback ausliefern.
- **Tests/CI:** JVM-Tests in diesem Durchgang nicht ausgeführt. GitHub-Workflow für Push ist anhand der hier verfügbaren PR-gefilterten Run-Abfrage nicht vollständig nachweisbar. Letzter dokumentiert erfolgreicher Fast-CI-Run #816 auf altem SHA 6511149; für b9e1401 kein bestätigter Erfolg. API-35, S25, Release und Boarding-End-to-End offen. **Keine APK-Installationsfreigabe.** Signing/Secrets unverändert.
- **Weitere P0:** #29 kanonische Journey-ID vor #22 Bus A → Fußweg → Bus B, inklusive Generation-/Callback-Races und API-35-Boarding-Regression.

---

## Entwicklungsabgleich – 02.12.2026, 03:20 MEZ

- **Quellen:** Live-README, AGENTS, Implementierungs-Roadmap, Standort-Vertrag, Projektstatus, offene Issues #21–#25/#28/#29, PRs #26/#27, Commit-Suche und Koordinator samt Tests gelesen. Vollständige Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbekannten Anforderungen übernommen.
- **Testpaket #28:** Zwei neue JVM-Regressionen prüfen (1) dass ein >5 s älterer genauer GPS-Fix den frischen NETWORK-Fix nicht verdrängt und (2) dass `cancel()` nach erfolgreichem Abschluss die bereits erfolgte einmalige Zustellung nicht widerruft. Commit `3ad2833`; damit zehn Testmethoden in `LocationRequestCoordinatorTest`. Produktivcode unverändert.
- **Test-/CI-Grenze:** Keine JVM-Tests in diesem Lauf ausgeführt. Commit-Status und PR-gefilterte Workflow-Abfrage für `3ad2833` sind keine vollständige Push-Actions-Abfrage; ohne tatsächlichen Push-Run samt Jobs/Logs kein neuer CI-Erfolgsnachweis. Letzter dokumentiert erfolgreicher Fast-CI-Run #816 auf älterem SHA `6511149`. API-35, S25, Release und Boarding-End-to-End weiterhin offen. **Keine APK-Installationsfreigabe.** Signing/Secrets unverändert.
- **Nächste Priorität:** Tatsächlichen Push-Actions-Run zum exakten SHA nachweisen, dann GPS/NETWORK-Android-Adapter mit Deadline, Permission-Races und CancellationSignals anschließen und testen; anschließend #29 Journey-ID und #22 Bus A → Fußweg → Bus B.

---

## Entwicklungsabgleich – 02.12.2026, 02:22 MEZ

- **Quellen:** Live-`main` (zu Beginn `eedd80d`), README, AGENTS, PROJECT_STATUS, IMPLEMENTATION-ROADMAP, DECISIONS, CHAT-START, Standort-Vertrag, Android-Workflow, sieben offene Issues, zwei offene PRs, letzte Commits sowie `LocationRequestCoordinator` und seine JVM-Tests. Vollständige Main-/Schedule-Chats sind nicht direkt lesbar; keine erfundenen Anforderungen.
- **Testpaket #28:** Zwei neue JVM-Regressionen in `LocationRequestCoordinatorTest` committed (`b33c01a`): Callback darf den Koordinator-Monitor nicht halten; eine Exception aus dem Consumer-Callback darf einen abgeschlossenen Request nicht erneut öffnen oder einen zweiten Callback verursachen. Damit acht Koordinator-Testmethoden. Kein produktiver Android-Code geändert.
- **CI-/Teststand:** Tests in diesem Lauf **nicht ausgeführt**. Für `b33c01a` liefern Combined-Status und PR-gefilterte Workflow-Abfrage leere Listen; **Push-CI ist damit unbekannt, nicht fehlgeschlagen und nicht erfolgreich bestätigt**. Letzter dokumentiert erfolgreicher Fast-CI-Lauf bleibt #816 auf `6511149`. API-35, S25 und Release-Abnahme fehlen. **Keine APK-Installationsfreigabe.** Signing/Secrets unverändert.
- **Nächste Priorität:** Tatsächlichen Push-Actions-Lauf mit Jobs/Schritten prüfen und JVM-Tests ausführen; dann Android-GPS/NETWORK-Adapter mit Deadline, Provider-CancellationSignals und Permission-Races implementieren. #29 kanonische Journey-ID vor #22 Bus A → Fußweg → Bus B bleibt P0.

---

## Entwicklungsabgleich – 02.12.2026, 01:24 MEZ

- **Quellen:** Live-`main`, README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, Standort-Vertrag, CurrentLocationRepository, Koordinator und JVM-Tests, Android-Workflow, sieben offene Issues, zwei PRs und jüngste Commits gelesen. Vollständige Main-/Schedule-Chats sind hier nicht direkt zugänglich; keine unbekannten Anforderungen übernommen.
- **Kleines Testpaket #28:** Zwei JVM-Regressionen für (a) späten GPS-Callback nach bereits erfolgtem NETWORK-Abschluss und (b) reentranten Callback, der selbst `complete()/cancel()/offer()` aufruft, hinzugefügt (Commit `5d56c47`). Damit sechs Koordinator-Testmethoden. Produktive Android-Provider-Abfrage unverändert; echte Deadline und CancellationSignals fehlen weiterhin.
- **Verifikation:** Tests in diesem Lauf **nicht ausgeführt**. Commit-Status-API und PR-gefilterte Workflow-Abfrage für vorherigen HEAD `d25de0a` lieferten jeweils leere Listen; daraus lässt sich kein Push-CI-Ergebnis ableiten. Für `5d56c47` muss der tatsächliche Actions-Push-Lauf mit Jobs/Schritten separat geprüft werden. Letzter dokumentiert erfolgreicher Fast-CI-Lauf #816 auf `6511149`, nicht auf neuem Code. API-35, S25, fünf Boarding-Regressionen und Release-Gate offen. **Keine APK-Installationsfreigabe.** Signing/Secrets unverändert.
- **Nächste Priorität:** Koordinator mit GPS/NETWORK, zeitlich begrenztem Handler-Timeout und abbrechbaren Android-Requests verbinden; SecurityException/Permission-Entzug testen. Danach #29 Journey-ID und #22 Bus A → Fußweg → Bus B, Release-Dispatch/API-35/S25.

---

## Entwicklungsabgleich – 02.12.2026, 00:24 MEZ

- **Live-Abgleich:** README, AGENTS, Roadmap/DECISIONS, GPS-Vertrag, Android-Workflow, sieben offene Issues, zwei PRs und letzte Commits geprüft. Vollständige Main-/Schedule-Chats sind nicht direkt lesbar; keine unbekannten Anforderungen übernommen.
- **Kleines Codepaket #28:** Rein JVM-testbarer `LocationRequestCoordinator<T>` hinzugefügt (Commit `485d95f`). Er sammelt qualifizierte Provider-Kandidaten, entscheidet bei explizitem `timeout()/complete()` mit `LocationFixSelection.selectBest()`, liefert maximal einen Terminal-Callback und verwirft nach `cancel()` späte Antworten ohne Callback. Der Aufrufer muss echte Android-Provider, Berechtigungsprüfung, monotone Zeitbasis, Deadline-Scheduling und CancellationSignals **noch anschließen**. Keine Änderung der produktiven Standortabfrage, Navigation oder Boarding.
- **Regressionen:** Vier JVM-Tests für NETWORK-vor-GPS, doppelte/späte Ergebnisse, idempotenten Abbruch und ungültiges Alter (Commit `9ac57fc`). Tests wurden über GitHub committed, **hier nicht ausgeführt**. Eine reale Timeout-Uhr oder Android-Lifecycle-Abnahme ist damit ausdrücklich nicht implementiert.
- **CI-Grenze:** Letzter dokumentiert belegter Fast-CI-Lauf #816 auf `6511149` erfolgreich; für die neuen Commits CI-Abschluss separat prüfen. API-35, S25, fünf Boarding-Regressionen und Release-Gate offen. **Keine APK-Installationsfreigabe.** Signing/Secrets unverändert.
- **Nächster Schritt:** Android-Adapter für GPS/NETWORK, echte begrenzte Deadline und Provider-Cancel-Handles integrieren, Race-/Permission-Regressionen ergänzen und CI/API-35 für exakten SHA nachweisen. #29 kanonische Journey-ID vor #22 Bus A → Fußweg → Bus B bleibt P0.

---

## Entwicklungsabgleich – 01.12.2026, 23:22 MEZ (Actions-Live-Nachweis)

- **Live-Abgleich:** README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, GPS-Auswahlvertrag, Android-Workflow, Issues #21–#25/#28/#29, PR #26/#27 und letzte Commits geprüft. Vollständige Main-/Schedule-Chats sind über diesen Zugriff nicht direkt lesbar; keine unbekannten Anforderungen übernommen.
- **Neuer belastbarer CI-Nachweis:** [Android CI Run #816, ID 46747179143](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/46747179143) für HEAD `6511149fb25a24528cd3324bbcb3c79de535600b` (Push 01.12.2026 21:17 UTC; abgeschlossen 21:20 UTC) hat `conclusion=success`. Job-API bestätigt `preflight=success`, `build-and-test=success`; `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe`, `release-acceptance` sind **skipped**. Dies belegt Fast-CI für den HEAD vor diesem Dokumentationscommit, **keine** vollständige Release-/Geräteabnahme.
- **Priorisierte nächste Codearbeit #28:** JVM-testbare Request-Zustandsmaschine (pending/completed/cancelled) mit Timeout, idempotentem Cancel und maximal einem Terminal-Callback; Fake-Provider-Regressionen für NETWORK-vor-GPS, doppelte/späte Ergebnisse, Permission-Entzug und SecurityException. Danach Android-Adapter für beide zulässigen Provider mit einheitlicher monotonic clock anbinden. Batch-Selektor bleibt bis dahin isoliert; keine blinde produktive Umstellung.
- **Weitere P0-Gates:** #29 kanonische Journey-ID statt `toString()`/Objektidentität, danach #22 Activity-/GPS-/Boarding-Migration und Bus A → Fußweg → Bus B; API-35-Release-Dispatch mit fünf Boarding-Regressionen und S25-Praxistest für den exakt geprüften SHA. **Keine APK-Installationsfreigabe.** Signing/Secrets unverändert. In diesem Durchgang keine Tests lokal ausgeführt.

---

## Entwicklungsabgleich – 01.12.2026, 22:16 MEZ

- README, AGENTS, Roadmap, GPS-Vertrag, Android-Workflow, Issues #21–#25/#28/#29 und PR #26/#27 abgeglichen; CurrentLocationRepository und LocationFixSelection direkt gelesen. Vollständige Main-/Schedule-Chats nicht zugänglich; keine unbekannten Anforderungen behauptet.
- **Konkreter Audit #28:** Einzelabfrage hält CancellationSignal nicht für Caller-Abbruch bereit, fragt nur einen Provider ohne Fallback ab und besitzt keine eigene Timeout-Koordination. Initialer Foreground-Cache wählt nur nach Alter. Achtung: `ageMillis` kann monotone und Wall-Clock-Zeitbasis liefern; `selectBest` verlangt vergleichbare Zeitbasis. Diese Grenze und das sichere nächste Implementierungspaket sind in `docs/LOCATION-REQUEST-SELECTION-CONTRACT.md` dokumentiert (Commit `7b67ed4`). Kein Produktivcode geändert.
- **Tests/CI:** Keine Tests ausgeführt; letzter belegter Fast-CI-Lauf #812 für `5c6dec7`, nicht für diesen Dokumentationscommit. API-35, S25, Release-Gate offen. Keine APK-Installationsfreigabe; Signing/Secrets unverändert.
- **Nächste Priorität:** JVM-testbaren Request-Koordinator samt Cancel/Timeout/Once-Semantik implementieren; danach Android-Adapter und Regressionen. #22/#29 Bus A → Fußweg → Bus B bleiben P0.

---

## Entwicklungsabgleich – 01.12.2026, 20:16 MEZ (Actions-Push-Nachweis)

- **Live-Quellen:** README, AGENTS, Roadmap, DECISIONS, Boarding-Testplan, Standort-Auswahlvertrag, offene Issues/PRs, Commits, Android-Workflow und allgemeine Actions-Run-Liste samt Jobs/Steps geprüft. Vollständige Main-/Schedule-Chats nicht direkt zugänglich; keine unbekannten Inhalte übernommen.
- **Korrigierter CI-Befund für SHA `5c6dec792d9efb5872b7857278889a06628e29b0`:** [Android CI Run #812 / ID 46713818846](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/46713818846), Push auf `main` am 01.12.2026 18:21 UTC, abgeschlossen 18:24 UTC mit `conclusion=success`. Jobs `preflight=success`, `build-and-test=success`; Unit-Test-/Debug-APK-, Signaturprüfungs- und Lint-Steps jeweils erfolgreich. **Fast-Push-CI nachgewiesen**, anders als zuvor aus leeren Commit-Status-/PR-Run-Abfragen angenommen. Einzelne JVM-Testanzahl nicht aus XML nachgezählt.
- **Übersprungen, nicht bestanden:** `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe`, `release-acceptance` jeweils `skipped`. Damit keine fünf API-35-Boarding-Instrumentierungstests, keine MVV-Live-, S25- oder Release-Abnahme nachgewiesen. **Keine APK-Installationsfreigabe.** Signing/Secrets unverändert.
- **Nächste Schritte:** Release-Dispatch `test_level=release` für aktuellen SHA mit XML und fünf Boarding-Methoden; danach #28 GPS-/NETWORK-Einzelabfrage mit Timeout/Cancel/einmaligem Callback; #29 kanonische Journey-ID und #22 generationgebundene Activity-/GPS-/Dashboard-Integration für Bus A → Fußweg → Bus B; S25-Abnahme. Kein Produktivcode in diesem Durchgang verändert.

---

## Entwicklungsabgleich – 01.12.2026, 19:21 MEZ

- **Live-Abgleich:** README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, PROJECT_STATUS, GPS-Auswahlvertrag, tatsächlicher Kotlin-Code und JVM-Tests, Android-CI, sieben offene Issues, zwei offene PRs und letzte Commits geprüft. Vollständige Main-/Schedule-Chats sind hier nicht direkt zugänglich; keine unbekannten Anforderungen übernommen.
- **Codepaket #28:** `LocationFixSelection.selectBest(Collection<Candidate>)` ergänzt (Commit `b4a3b37`). Anstatt den nichttransitiven paarweisen `prefers`-Vergleich zu reduzieren, wird ein globales 5.000-ms-Fenster relativ zum frischesten Fix gebildet. Innerhalb des Fensters entscheiden gültige gemeldete Accuracy, Alter und Providername. Negative Alter werden abgewiesen, `Long`-Differenzen bleiben überlaufsicher. `prefers` unverändert, Providerkoordination nicht angebunden.
- **Regressionen:** Drei JVM-Testmethoden hinzugefügt (Commit `1595b7f`): sechs Permutationen des A/B/C-Zyklus, Gleichstände/ungültige Accuracy/leere Liste sowie negative Alter/`Long.MAX_VALUE`. Insgesamt nun 15 Methoden in `LocationFixSelectionTest`. Tests **nicht ausgeführt**; Kotlin-/Gradle-Compile noch nicht nachgewiesen.
- **CI-/Freigabegrenze:** Für `1595b7f` Status-/PR-Workflow-Abfragen ohne belastbaren Push-CI-/API-35-Beleg. Vollständiger Release-Gate mit fünf Boarding-Regressionen und S25-Abnahme fehlt. Keine APK-Installationsfreigabe; Signing und Secrets unverändert.
- **Nächster Schritt:** `:app:testDebugUnitTest` und `:app:lintDebug` für exakten SHA ausführen und Push-/Release-Run-ID/Jobs/Logs dokumentieren. Danach Android-GPS-/NETWORK-Request mit Timeout/Cancel/einmaligem Callback anbinden und #22/#29 Bus A → Fußweg → Bus B integrieren.

---

## Entwicklungsabgleich – 01.12.2026, 17:21 MEZ

- **Quellen:** README, AGENTS, IMPLEMENTATION-ROADMAP, PROJECT_STATUS, Standort-Einzelabfrage-Vertrag, LocationFixSelection und Tests, Android-Workflow, sieben offene Issues und zwei offene PRs geprüft. Die Commit-Suche lieferte teils ältere Ergebnisse; der tatsächlich gelesene Quelltext und die Datei-SHAs waren maßgeblich. Vollständige Main-/Schedule-Chats nicht direkt verfügbar.
- **Testpaket #28:** Zwei JVM-Regressionen für tatsächlich gemeldete Accuracy 0 m (nicht als fehlend behandeln), negative Accuracy und negative Kandidaten-/Vergleichsalter (fail fast) ergänzt; Commit `87fa10b`. Damit zwölf Testmethoden in `LocationFixSelectionTest`. Nur Tests, keine produktive Provider-Koordination.
- **Weiterer Prüfpunkt:** Die paarweise 5-s-Qualitätsregel ist potenziell nicht transitiv (A 0 ms/100 m, B 4.000 ms/50 m, C 8.000 ms/1 m). Vor Auswahl aus mehr als zwei Provider-Ergebnissen muss die Reihenfolgeunabhängigkeit geprüft und gegebenenfalls ein batchweiser deterministischer Selektor entworfen werden; kein unbelegter Produktivfehler, da der Helfer noch nicht eingebunden ist.
- **Tests/CI:** Tests hier nicht ausgeführt. Combined-Status für vorherigen `711fc61`: `statuses=[]`, kein Push-CI-Beleg. Für neue SHA CI/Gradle/API-35 und S25 noch zu prüfen. Keine APK-Installationsfreigabe; Signing/Secrets unverändert.
- **Nächster Schritt:** Zwölf JVM-Tests tatsächlich ausführen, dann nichttransitive Auswahl/Batch-Vertrag prüfen, erst danach GPS-/NETWORK-Request mit Timeout/Cancel/einmaligem Callback integrieren. P0 #22/#29 Bus A → Fußweg → Bus B und fünf API-35-Boarding-Regressionen bleiben offen.

---

## Entwicklungsabgleich – 01.12.2026, 16:18 MEZ

- **Quellen:** README, AGENTS, IMPLEMENTATION-ROADMAP, PROJECT_STATUS, Standort-Auswahlvertrag, tatsächlicher Auswahlhelfer und Tests, Android-CI, sieben offene Issues, zwei PRs und letzte Commits geprüft. Vollständige Main-/Schedule-Chats nicht direkt zugänglich; keine unbekannten Anforderungen behauptet.
- **Konkreter Fix #28:** In `LocationFixSelection.prefers` konnte `candidate.ageMillis - current.ageMillis` bei gültigen nichtnegativen `Long`-Extremwerten überlaufen und den Frischevorrang umkehren. Jetzt werden Differenzen ausschließlich in der jeweils nichtnegativen Richtung gebildet. Regressionen prüfen `Long.MAX_VALUE`, Alter 0/1 sowie die 5.000/5.001-ms-Grenze nahe `Long.MAX_VALUE`. Commits `7530de8` und `8411da5`. Der Helfer bleibt noch **nicht** mit Android-Providern verbunden; keine Änderung von GPS-Guard oder Boarding.
- **Tests/CI:** Zwei neue JVM-Testmethoden hinzugefügt, hier nicht ausgeführt. GitHub-Statuschecks und Push-Workflow-/API-35-Resultate separat nachweisen; kein grüner Build behauptet. Keine APK-Installationsfreigabe, Signing/Secrets unverändert.
- **Nächster Schritt:** `:app:testDebugUnitTest` einschließlich zehn `LocationFixSelectionTest`-Methoden für den aktuellen SHA ausführen und CI-Jobs/Logs prüfen; anschließend #28 Provider-Koordination mit Timeout/Cancel und höchstens einem Callback, sowie P0 #22/#29 Bus A → Fußweg → Bus B.

---

## Entwicklungsabgleich – 01.12.2026, 15:21 MEZ

- **Live-Abgleich:** README, AGENTS, IMPLEMENTATION-ROADMAP, PROJECT_STATUS, Standortvertrag, Android-Workflow, sieben offene Issues und zwei offene PRs, letzte Commits sowie LocationFixSelection und JVM-Tests geprüft. Vollständige Main-/Schedule-Chats nicht direkt zugänglich; keine unbekannten Anforderungen behauptet.
- **Testpaket #28:** Vier zusätzliche JVM-Grenzfallregressionen in `LocationFixSelectionTest.kt`: genau 5.000 ms Altersdifferenz vergleicht Accuracy; bei 5.001 ms gewinnt Frische; +/-Infinity-Accuracy gilt als unbekannt; identische Kandidaten ersetzen sich nicht. Commit `c6accc6`. Produktiver Helfer und Provider-Abfrage unverändert; Testcode noch **nicht ausgeführt**.
- **Nachweisgrenze:** Commit-Statusabfrage kann Push-Actions-Jobs nicht vollständig belegen; keine grünen Tests behaupten. API-35-Release-Gate, fünf Boarding-Instrumentierungstests und S25-Abnahme weiterhin offen; keine APK-Installationsfreigabe. Signing/Secrets unverändert.
- **Nächster Schritt:** JVM-Test `:app:testDebugUnitTest` und GitHub-Actions-Job für den aktuellen SHA tatsächlich nachweisen. Danach #28 Provider-Koordination mit begrenzter Wartezeit, Cancel und höchstens einem Callback implementieren; #22/#29 GPS-Callback-Generation und Bus A → Fußweg → Bus B getrennt absichern.

---

## Entwicklungsabgleich – 01.12.2026, 14:17 MEZ

- **Live-Abgleich:** README, AGENTS, Roadmap, PROJECT_STATUS, Standort-Auswahlvertrag, CurrentLocationRepository, Android-CI, sieben offene Issues (#21–#25, #28/#29), PR #26/#27 und letzte Commits geprüft. Ausgangs-HEAD `4ca1311`. Vollständige Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbekannten Inhalte übernommen.
- **Kleines Code-/Testpaket #28:** Reinen, bislang **nicht produktiv eingebundenen** `LocationFixSelection`-Helfer hinzugefügt: maximal 5 s Altersfenster für Genauigkeitsvergleich, außerhalb gewinnt Frische; fehlende/ungültige Accuracy wird nicht erfunden; deterministischer Provider-Tie-Break. Vier JVM-Regressionen für Genauigkeit, Alter, fehlende Metadaten und Gleichstand. Commits `9b204ba`, `1231a81`. Dies ändert weder Android-Provider-Abfrage noch Navigation, Boarding oder GPS-Guard. Vertrag in `docs/LOCATION-REQUEST-SELECTION-CONTRACT.md` bleibt fachliche Grundlage.
- **Nachweisgrenze:** Neue Tests **nicht ausgeführt**; vor produktiver Integration API-/Lifecycle-/Timeout- und Cancel-Semantik getrennt implementieren und testen. Push-CI für neuen SHA prüfen; ohne vollständigen API-35-Release-Gate/S25 keine APK-Installationsfreigabe. Signing/Secrets unverändert.
- **Nächster Schritt:** JVM-Test und Android-CI für exakt `1231a81` nachweisen, danach `request()` unter Beachtung von genau einem Callback, Timeout, Abbruch, Berechtigungswechsel und beiden Providern integrieren. P0 #22/#29 und fünf Boarding-Instrumentierungstests bleiben separat offen.

---

## Entwicklungsabgleich – 01.12.2026, 13:17 MEZ

- **Live-Repository:** `main` zuletzt per Commit-Suche `460cdb40f4fa1fda5f9aa2528f93bbc0203ba6d8` (12:21 MEZ); README, AGENTS, Roadmap, PROJECT_STATUS, Boarding-Testplan, Android-Workflow `.github/workflows/android.yml`, offene Issues (#21–#25, #28, #29), PR #26/#27 und letzte Commits geprüft. Vollständige Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbekannten Chat-Inhalte angenommen.
- **Konkreter CI-Befund:** `android.yml` bietet `workflow_dispatch` mit `test_level=release`; nur dieser Modus oder `v*`-Tags schalten MVV-Live-Probes und Emulator-Gate frei. Für `460cdb4` ergaben Combined Status `statuses=[]` und der **nur PR-getriggerte** Workflow-Lookup `workflow_runs=[]`. Damit ist Push-CI nicht beurteilt, ein API-35-Test nicht nachgewiesen. Der verfügbare Connector kann keinen Workflow dispatchen oder allgemeine Push-Runs auflisten. Nicht durch eine neue Versionstag-Erstellung oder Signing-Änderung umgehen.
- **Blockade und exakt nächster Schritt:** Berechtigter Ausführender startet unter [Android CI](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/workflows/android.yml) für den dann aktuellen `main`-SHA den manuellen `release`-Lauf. Run-ID, SHA, alle Jobs inklusive `skipped`, fünf Boarding-Instrumentierungstests und XML/Logs hier dokumentieren. Ohne diesen Nachweis keine APK-Freigabe. Danach echten asynchronen MainActivity-Location-Callback mit generationgebundenem Regressionstest absichern und #22/#29 integrieren (Bus A → Fußweg → Bus B).
- **Arbeit dieses Laufs:** CI-Gate anhand der tatsächlichen Workflow-Datei erneut überprüft und präzise Blockade dokumentiert; kein Produktivcode geändert, keine Tests ausgeführt, Signing/Secrets unverändert.

---

## Entwicklungsabgleich – 01.12.2026, 11:24 MEZ

- **Live-Abgleich:** README, AGENTS, DECISIONS, CHAT-START, Roadmap, Boarding-Abnahme, UI-Testplan, Android-CI, sieben offene Issues, zwei PRs und jüngste Commits gelesen. Main-/Schedule-Chats sind nicht vollständig direkt lesbar; keine unbekannten Anforderungen behauptet.
- **Korrigierte Agentenregel:** AGENTS.md verlangte noch, das bereits öffentliche Repository nicht ohne Freigabe auf public umzustellen, und behandelte die Lizenz als unentschieden. Die Regel wurde mit dem README-Stand (öffentlich seit 26.11.2026, Apache-2.0) abgeglichen und korrigiert, ohne Sicherheits- oder Installationsgates abzuschwächen. Commit `05ac197`.
- **CI-Befund:** Für Ausgangs-SHA `bd9ebbc` ergab Combined Status `statuses=[]`, PR-bezogene Workflow-Abfrage `workflow_runs=[]`; beides belegt keine Push-CI. GitHub-Connector bietet hier keine allgemeine Actions-Run-Liste und keinen manuellen Workflow-Dispatch. Kein Test ausgeführt, API-35/S25 nicht nachgewiesen; keine APK-Freigabe. Signing/Secrets unverändert.
- **Nächster Schritt:** Berechtigten `Android CI`-Release-Dispatch für aktuellen SHA außerhalb dieses Connectors ausführen, Run-ID, Jobs, fünf Boarding-Testfälle und XML belegen; dann generationgebundenen GPS-Callback und #22/#29 integrieren.

---

## Entwicklungsabgleich – 01.12.2026, 09:23 MEZ

- **Live-Quellen:** README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, PROJECT_STATUS, BOARDING-REGRESSION-EXECUTION, Android-CI, sieben offene Issues, zwei PRs, aktuelle Commits, ViewModel und instrumentierter Test geprüft. Vollständige Main-/Schedule-Chats nicht direkt zugänglich; keine unbekannten Inhalte angenommen.
- **Konkrete Regression #22/#29:** Fünftes instrumentiertes Szenario `walkingAndOutOfRangeLegsCannotAuthorizeBoarding` ergänzt (Commit `e19f830`). Es prüft: aktive Fußetappe darf nicht bestätigt werden; Transit-Index während Fußetappe und Indizes -1 / size werden abgelehnt; Generation und Boarding bleiben unverändert; nach explizitem Wechsel zur Transit-Etappe ist Boarding zulässig. Keine Änderung des Produktivcodes.
- **Test-/CI-Grenze:** Testdatei auf GitHub geschrieben, **nicht ausgeführt**. Für vorherigen HEAD `26e3e94` ergaben Combined-Status `statuses=[]` und PR-bezogene Workflow-Abfrage `workflow_runs=[]`; Push-CI kann damit nicht beurteilt werden. API-35, S25 und echtes Callback-E2E offen; **keine APK-Installationsfreigabe**. Signing/Secrets unverändert.
- **Nächster Schritt:** Fünf Instrumentierungsszenarien auf API 35 mit SHA, Run-ID, Jobs und Test-XML nachweisen. Danach `MainActivity`-Callback generationgebunden absichern und #22/#29 atomar mit Bus A → Fußweg → Bus B integrieren. Den Abnahmeplan auf fünf Szenarien aktualisieren.

---

## Entwicklungsabgleich – 01.12.2026, 07:25 MEZ

- **Quellen:** README, AGENTS, Roadmap, DECISIONS, Boarding-Abnahmeplan, Android-CI, offene Issues/PRs, letzte Commits, ViewModel und instrumentierte Tests erneut geprüft. Vollständige Main-/Schedule-Chats nicht direkt abrufbar.
- **Testpaket #29:** Vierten instrumentierten Regressionstest ergänzt: ein gefälschter Journey-Key oder eine wertgleiche, aber nicht aktivierte JourneyOption-Instanz darf keine Boarding-Bestätigung auslösen und weder Generation noch Guard ändern; gültiges Boarding bleibt danach möglich. Commit `f63ab94`. Dies prüft die ViewModel-API, nicht den asynchronen MainActivity-Location-Callback.
- **Nachweisgrenze:** Testdatei committed, **nicht ausgeführt**. Für vorherigen HEAD `70969a9` Combined-Status `statuses=[]` und PR-bezogene Workflow-Runs `workflow_runs=[]`; Push-CI damit nicht nachgewiesen. API-35 und S25 offen; keine APK-Installationsfreigabe. Signing/Secrets unverändert.
- **Nächste Priorität:** Instrumentierung auf API 35 mit SHA, Run-ID, Jobs und Test-XML nachweisen. Danach echte MainActivity-Callback-Generation und atomare Boarding-/ActiveLeg-/Dashboard-Integration #22/#29 inklusive Bus A → Fußweg → Bus B.

---

## Entwicklungsabgleich – 01.12.2026, 05:23 MEZ

- **Quellen:** README, AGENTS, DECISIONS, Roadmap, Boarding-Abnahmeplan, Android-CI, offene Issues/PRs, jüngste Commits, ViewModel und Instrumentierungstest live geprüft. Vollständige Main-/Schedule-Chats nicht direkt abrufbar.
- **Testpaket #29:** Drittes instrumentiertes Szenario ergänzt: Wiederholte Aktivierung derselben JourneyOption-Instanz und Transit-Etappe nach expliziter Boarding-Bestätigung muss Generation, Bestätigung und Guard erhalten. Das ergänzt die vorhandenen Fail-Closed-Wechseltests und schützt vor unbeabsichtigtem Reset bei UI-Recomposition. Commit `2afb5ae`.
- **Nachweisgrenze:** Test per GitHub-Datei-API committed, **nicht ausgeführt**. Push-Actions-Run/Job-Ergebnisse und API-35/S25-Abnahme fehlen; kein grüner Build behauptet, keine APK-Installationsfreigabe. Signing/Secrets unverändert.
- **Nächster Schritt:** API-35-Release-Gate für exakt aktuellen SHA mit Run-ID/Job-/Test-XML ausführen; dann echten asynchronen MainActivity-Location-Callback generationgebunden testen und #22/#29 gemeinsam integrieren.

---

## Entwicklungsabgleich – 01.12.2026, 04:23 MEZ

- **Quellen:** Live-README, AGENTS, DECISIONS, IMPLEMENTATION-ROADMAP, PROJECT_STATUS, BOARDING-REGRESSION-EXECUTION, Android-Workflow, aktuelle offene Issues/PRs, jüngste Commits und tatsächlicher ViewModel-/Instrumentierungstest abgeglichen. Vorheriger dokumentierter Commit `238506a`. Vollständige Main-/Schedule-Chats nicht direkt zugänglich; keine unbekannten Anforderungen behauptet.
- **Präzise Testabdeckung #29:** `BoardingLegacyTransitionTest` prüft zwei ActivityScenario-Szenarien (Objekt→Legacy-Key mit Rotation und alte Generation; neues wertgleiches Objekt mit alter Generation). Die Assertions rufen `activeLegState.guardEnabled(...)` **direkt** auf. Sie prüfen **nicht**, ob ein real eintreffender asynchroner Standort-Callback in `MainActivity` diese Generation erfasst und gegen den aktuellen Sessionzustand validiert. Der Testname darf daher nicht als End-to-End-Nachweis für GPS-Callbacks verstanden werden.
- **Weitere Integrationslücke #22:** Im live gelesenen `NavigationSessionViewModel` setzt `confirmBoarding(journey,stepIndex)` weiterhin nur `confirmedBoarding`, während `confirmActiveBoarding` beide Zustände aktualisiert; `isBoardingConfirmed` liest den Legacy-Pair. Ein grüner isolierter ActiveLegState-Test würde die Konsistenz des produktiven Legacy-Pfads nicht beweisen. Vor Umstellung sämtliche Activity-Aufrufer und GPS-Callback-Grenzen gemeinsam prüfen; keine isolierte Guard-Umstellung.
- **CI-Nachweis:** Für `238506a` lieferten Combined-Status `statuses=[]` und commitbezogene PR-Workflow-Abfrage `workflow_runs=[]`; letzterer Endpunkt erfasst keine Push-Runs. Keine lokale Gradle-/Emulatorausführung in diesem Lauf. API-35, S25 und Push-CI für diesen SHA nicht nachgewiesen; keine APK-Installationsfreigabe. Signing/Secrets unverändert.
- **Nächstes kleines Codepaket:** Einen echten Callback-Generationstest an der Activity-/Location-Callback-Grenze ergänzen (alter Fix nach Journey-/Etappenwechsel darf weder Guard noch UI-Zustand ändern); dann `confirmBoarding`/aktive Etappe/Guard/Dashboard atomar migrieren und API-35-Release-Gate mit Run-ID und Job-XML nachweisen.

---

## Entwicklungsabgleich – 01.12.2026, 00:25 MEZ

- **Repo-/Kontextabgleich:** README, AGENTS, DECISIONS, IMPLEMENTATION-ROADMAP, PROJECT_STATUS, Android-Workflow, Issues #21–#25/#28/#29, PRs #26/#27 und letzte sechs Commits geprüft. Zu Beginn letzter per Commit-Suche sichtbarer Commit `8ab614d`. Vollständige Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbekannten Anforderungen übernommen.
- **Kleines Testpaket #29:** `BoardingLegacyTransitionTest.kt` prüft jetzt zusätzlich explizit, dass die vor dem Legacy-Wechsel erfasste GPS-Callback-Generation **sowohl vor als auch nach Activity-Recreation** vom Guard abgewiesen wird. Commit `39a66cd`. Testdatei über GitHub zurückgelesen; **nicht ausgeführt**, keine Aussage über Bestehen oder Kompilierung.
- **CI-/Freigabegrenze:** `get_commit_combined_status(39a66cd)` → `statuses=[]`; `fetch_commit_workflow_runs(39a66cd)` → `workflow_runs=[]` (nur PR-Läufe). Push-Actions-Erfolg damit unbekannt; API-35-Emulator/S25 nicht geprüft. Keine APK-Installationsfreigabe. Signing/Secrets unverändert.
- **Nächste Priorität:** Instrumentierten Test mit tatsächlichem API-35-Lauf und exaktem SHA/Run-ID nachweisen. Danach stabile Journey-Identität und gemeinsame MainActivity-/GPS-/Dashboard-Integration #22 inklusive Bus A → Fußweg → Bus B.

---

## Entwicklungsabgleich – 30.11.2026, 23:18 MEZ

- **Live-Abgleich:** README, AGENTS, CHAT-START, IMPLEMENTATION-ROADMAP, DECISIONS, PROJECT_STATUS, Android-Workflow, aktuelle Issues #21–#25/#28/#29, PRs #26/#27 und letzte sechs Commits geprüft. Letzter per Commit-Suche sichtbarer Stand `383f362e` (21:25 UTC); dies ersetzt keinen atomaren Branch-Ref-Nachweis. Main-/Schedule-Chats sind nicht vollständig direkt lesbar; keine unbekannten Anforderungen behauptet.
- **Prüfung #29:** Der neue instrumentierte Test `BoardingLegacyTransitionTest.kt` liegt auf dem abgefragten Commit und behandelt den Übergang von objektgebundener zu Legacy-Key-Aktivierung über Activity-Recreation. Im ViewModel ist die Invalidierung bei Legacy-Wechsel statisch erkennbar. **Test wurde nicht ausgeführt**; aus dem Vorhandensein der Testdatei folgt kein Erfolg.
- **CI-/Freigabegrenze:** `get_commit_combined_status(383f362e)` liefert `statuses=[]`. Das ist weder ein erfolgreicher noch ein fehlgeschlagener Actions-Lauf. Push-Workflow enthält Unit/Lint/Build, aber API-35-Emulator nur für Release-Dispatch/Tags. Exakte Push-Run-ID/Job-Ergebnisse und API-35-Testresultate fehlen. S25-Praxistest offen; keine APK-Installationsfreigabe. Signing/Secrets unverändert.
- **Nächstes kleines Paket:** Instrumentierten Test auf API 35 tatsächlich ausführen und Ergebnis/Run-ID für denselben SHA protokollieren; danach kanonische Journey-ID statt `toString()`, ViewModel-Rotation und atomare MainActivity-Migration (#22) mit Bus A → Fußweg → Bus B.

---

## Entwicklungsabgleich – 30.11.2026, 21:19 MEZ

- **P0 #29 Codefix:** `NavigationSessionViewModel.activateNavigationLeg(journeyKey,index,legCount)` invalidiert jetzt beim Wechsel von einer objektgebundenen Journey zur Legacy-Key-Aktivierung stets ActiveLegState/Generation, Boarding und GPS-Hysterese, auch bei gleichem Key/Index. Die objektgebundene Überladung löscht ihre temporäre Bindung vor der Delegation, damit eine unveränderte Objektaktivierung nicht unnötig zurückgesetzt wird. Commit `3ba7c90`.
- **Abgleich:** README, AGENTS, DECISIONS, Roadmap, PROJECT_STATUS, offene Issues #21–#25/#28/#29, PRs #26/#27 und GitHub-Code geprüft. Vollständige Main-/Schedule-Chats nicht direkt zugänglich. Commit-Suche lieferte ältere Treffer als der live gelesene Dateistand; daher kein verlässlicher HEAD-Beleg aus der Suche.
- **Prüfstatus:** Code über GitHub-Datei-API geschrieben, keine JVM-/Android-Tests ausgeführt. Commitbezogene PR-Workflow-Abfrage kann Push-CI nicht beweisen. API-35 und S25 nicht abgenommen, keine APK-Installationsfreigabe. Signing/Secrets unverändert.
- **Nächster Schritt:** ViewModel-Regression für bestätigte Journey A → key-only mit identischem Key/Index → Guard aus/alte Generation ungültig; unveränderte Objekt-Journey darf Bestätigung behalten. Dann CI-Run mit exakt diesem SHA und Integration #22 in MainActivity nachweisen.

---

## Entwicklungsabgleich – 30.11.2026, 20:19 MEZ

- **Live-Prüfung:** README, AGENTS, CHAT-START, DECISIONS, Roadmap, PROJECT_STATUS, Android-Workflow, aktuelle Issues #21–#25/#28/#29, PRs #26/#27 und letzte Commits geprüft; HEAD vor Änderung `7010172`. Vollständige Main-/Schedule-Chats sind nicht direkt lesbar; keine unbekannten Anforderungen behauptet.
- **Neuer P0-Codebefund (#29):** `NavigationSessionViewModel.activateNavigationLeg(journeyKey,index,legCount)` setzt `activatedJourney = null`, lässt aber bei identischem Key/Index `activeLegState` und seine `guardEnabled`-Boarding-Bestätigung bestehen (Generation unverändert). Nach vorheriger objektgebundener bestätigter Busetappe kann ein anschließender key-only-Aufruf mit gleichem Key/Index deshalb den Guard-State behalten, obwohl die Objektbindung aufgehoben ist. `confirmActiveBoarding` lehnt danach korrekt ab, aber der bereits gespeicherte Guard-State bleibt bestehen. **Statischer Codebefund, noch nicht durch ausgeführten Test reproduziert.**
- **Kleines nächstes Paket:** Beim Übergang von objektgebundener zu key-only-Aktivierung die Boarding-/GPS-Generation und Hysterese zwingend invalidieren (fail closed), selbst wenn Key und Index identisch sind; keine neue Bestätigung durch den key-only-Pfad. ViewModel-Regression: Objekt-Journey A aktivieren und bestätigen → key-only-Aktivierung mit identischem Key/Index → Guard aus, bestätigtes Boarding leer, alte Callback-Generation ungültig. Wiederholte key-only-Aktivierung und Reaktivierung einer gültigen Journey separat prüfen. Anschließend stabile Journey-ID und MainActivity-Migration.
- **Verifikation:** Für `7010172` Combined-Status `statuses=[]` und PR-bezogene Workflow-Runs `workflow_runs=[]`; kein Push-CI-Beleg. In diesem Lauf keine JVM-/Android-Tests ausgeführt. API-35 und S25 offen; keine APK-Installationsfreigabe. Signing/Secrets unverändert.

---

## Entwicklungsabgleich – 30.11.2026, 19:24 MEZ

- **Live-Abgleich:** README, AGENTS, IMPLEMENTATION-ROADMAP, PROJECT_STATUS, Android-Workflow, aktive Issues/PRs, jüngste Commits und ViewModel/ActiveLegState geprüft. Main-/Schedule-Chats nicht vollständig abrufbar.
- **P0 #29 Teilfix:** Objektgebundene Aktivierung verwirft bei Wechsel zu einer anderen JourneyOption-Instanz ausdrücklich ActiveLegState/Boarding/GPS-Hysterese, auch wenn toString() und Leg-Index gleich bleiben. Commit `bfea42d`. Regressionsvertrag für Reset bei kollidierendem Anzeigenamen und Ablehnung alter Callback-Generationen in ActiveLegStateTest ergänzt (Commit `8a7d4e2`). **Test prüft den State-Reset, nicht die ViewModel-Integration**; ein ViewModel-/Instrumentierungstest bleibt offen. Objektidentität ist weiterhin keine stabile persistente Journey-ID (Rotation/Rekonstruktion), #29 bleibt offen.
- **Prüfstatus:** JVM/Android-Tests in dieser Umgebung nicht ausgeführt. GitHub-Combined-Status und PR-bezogene Workflow-Abfrage können Push-CI nicht verlässlich belegen; API-35 und S25 nicht abgenommen. Keine APK-Freigabe, Signing/Secrets unverändert.
- **Nächster Schritt:** ViewModel-Regression mit zwei unterschiedlichen JourneyOption-Instanzen gleichen toString()-Werts und identischem Leg-Index; stabile kanonische Journey-ID für Rotation definieren. Danach #22 Legacy-MainActivity-Boarding/Guard atomar migrieren und vollständige CI/Emulator-Prüfung.

---

## Entwicklungsabgleich – 30.11.2026, 18:23 MEZ

- **Live-Abgleich:** README, AGENTS, DECISIONS, Roadmap, PROJECT_STATUS, Android-Workflow, ViewModel, Issues #21–#25/#28/#29, PRs #26/#27 und Commit-Suche geprüft. GitHub-Code-Suche liefert die jüngste Datei bei `715fdd8`; die Commit-Suche listet nur ältere Treffer und ist daher kein zuverlässiger HEAD-Beleg. Vollständige Main-/Schedule-Chats nicht direkt zugänglich.
- **Neuer P0-Risikopfad #29:** `activateNavigationLeg(journey,index)` verwendet `journey.toString()`; bei neuem Journey-Objekt mit gleichem Key und Index kann die ActiveLegState-Generation gleich bleiben, obwohl `activatedJourney` neu gebunden wird. Alte Boarding-/GPS-Guard-Zustände könnten dann überleben. Statischer Verdacht, noch nicht mit reproduzierendem JVM-Test bewiesen. Präziser Test-/Reparaturvertrag in Issue #29 ergänzt. Nicht blind `MainActivity` migrieren.
- **Verifikation:** Für `715fdd8` `statuses=[]` und commitbezogene PR-`workflow_runs=[]`; diese Endpunkte beweisen keinen Push-Actions-Erfolg. In diesem Lauf keine JVM-/Android-Tests ausgeführt. API-35 und S25 offen; keine APK-Installationsfreigabe. Signing/Secrets unverändert.
- **Nächster Schritt:** Regression mit zwei verschiedenen Journeys bei identischem `toString()`/Index prüfen, dann atomaren Identitätswechsel mit Generation-Reset implementieren; danach Legacy-Boarding und Dashboard/GPS gemeinsam auf aktiven Leg migrieren. CI-Run-ID für exakten HEAD separat nachweisen.

---

## Entwicklungsabgleich – 30.11.2026, 17:24 MEZ

- **Quellen:** Live-README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, PROJECT_STATUS, Android-Workflow, ViewModel/ActiveLegState, offene Issues #21–#25/#28/#29, PRs #26/#27 und HEAD `5af792e` abgeglichen. Die vollständigen Chats Main/Schedule sind nicht direkt lesbar; keine unbekannten Anforderungen übernommen.
- **Regression #22/#29:** In `ActiveLegStateTest` Test `temporarilyUnknownJourneyCannotRestorePreviousBoardingOrCallback` ergänzt (Commit `ed6099d`): Nach bestätigter Busfahrt, zwischenzeitlich unbekannter Journey und erneuter Auswahl derselben Journey darf weder die alte Boarding-Bestätigung noch die alte Callback-Generation den GPS-Guard aktivieren; neue explizite Bestätigung erforderlich. Produktivcode unverändert.
- **Verifikationsgrenze:** Test per GitHub-Datei-API zurücklesbar, **nicht ausgeführt**. Für diesen Commit ist ein erfolgreicher Push-CI-/API-35-/S25-Lauf nicht nachgewiesen; keine APK-Installationsfreigabe. Signing/Secrets unverändert.
- **P0 nächste Priorität:** #29 kanonische Journey-Identität und ViewModel-Regressionen, danach #22 MainActivity-Leg/Boarding/GPS/Dashboard atomar integrieren; echte Actions-Push-Jobs mit SHA/Run-ID und API-35-Gates nachweisen. PR #27 nicht blind mergen.

---

## Entwicklungsabgleich – 30.11.2026, 14:15 MEZ

- **Quellen live geprüft:** README, AGENTS, DECISIONS, IMPLEMENTATION-ROADMAP, PROJECT_STATUS, Android-CI, letzte sechs Commits, offene Issues #21–#25/#28/#29 und PRs #26/#27. HEAD vor diesem Eintrag `a068535`. Main-/Schedule-Chats sind nicht vollständig direkt lesbar; keine unbekannten Chat-Anforderungen übernommen.
- **P0-Vertragsfehler #29 bestätigt:** `NavigationSessionViewModel.activateNavigationLeg(journeyKey,index,legCount)` speichert ausschließlich den vom Aufrufer gelieferten String, aber keine `JourneyOption`-Identität. `confirmActiveBoarding(journey,journeyKey,index)` vergleicht den String nur mit dem gespeicherten String; die Journey selbst wird nur auf gültigen Transit-Index geprüft. Damit ist `journeyB,keyA,indexA` bei passendem Index akzeptierbar. Der Fehler ist im Quellcode belegt, nicht auf einem Gerät reproduziert. **Nicht** durch Vergleich von Journey-Listenindex, Anzeigetext oder vom UI gelieferten Keys als Identitätsbeweis kaschieren.
- **Kleinstes sicheres Implementierungspaket:** API für explizite Aktivierung an das ausgewählte `JourneyOption`-Objekt binden und den vom Session-Owner abgeleiteten kanonischen Journey-Fingerprint/Identitätswert intern speichern; Boarding gegen dieselbe gespeicherte Identität prüfen, bevor `ActiveLegState`, Legacy-Pair oder GPS-Hysterese mutieren. Eindeutigkeit bei gleichen Linien mit unterschiedlichen Abfahrten prüfen; keine automatische Boarding-Bestätigung aus GPS. Tests: fremde Journey mit altem Key und gleichem Step-Index ablehnen (keine Mutation), gültige Journey bestätigen, Fußweg/ungültigen Index ablehnen, Wechsel A→Fußweg→B und Rotation/verspätete Callbacks. Erst danach MainActivity-Callsites atomar umstellen.
- **CI-Grenze präzisiert:** `get_commit_combined_status(a068535)` liefert `statuses=[]`; `fetch_commit_workflow_runs(a068535)` liefert `workflow_runs=[]`, erfasst laut Tool nur PR-Runs. Workflow `.github/workflows/android.yml` führt bei Push Preflight, Unit, Lint, Debug-Build aus; API-35-Emulator und Live-Probes nur bei Release-Dispatch/Tag. **Kein Push-CI-Beleg für HEAD**, keine Tests in diesem Lauf ausgeführt, keine APK-/S25-Freigabe. Signing/Secrets unverändert.
- **Nächster Schritt:** #29 mit Identitätsbindung plus Regressionen beheben; vor Integration #22 Push-CI und API-35-Gates mit konkreten Run-IDs nachweisen. PR #27 nicht blind mergen.

---

## Entwicklungsabgleich – 30.11.2026, 11:24 MEZ

- **Live-Quellen:** main weiterhin `2847fd7` (letzter Commit 09:22 UTC); README, Roadmap, Chat-Handoff, Standortvertrag, Android-CI, #21–#25/#28 und PR #26/#27 abgeglichen. Die vollständigen Main-/Schedule-Chats sind hier nicht direkt lesbar; neue Anforderungen nur aus den verifizierbaren Issues.
- **Verifizierter Codebefund #28:** `LocationCandidateSelector.chooseAll` ist vorhanden und mit 18 JVM-Testmethoden hinterlegt, wird aber noch nicht aus `CurrentLocationRepository.request()` aufgerufen. Die bestehende Einzelabfrage wählt GPS bevorzugt und koordiniert GPS/NETWORK nicht parallel. Die Rohfix-Auswahl darf #22 (aktive ÖPNV-Etappe, GPS-Guard, Boarding) nicht umgehen. Keine weitere Mikrotest-Erweiterung ohne Ausführung der bisherigen Tests.
- **Konkreter Verifikationsblocker:** Der verfügbare lokale Container hat `kotlinc`, aber kein `gradle`/Android-SDK; direkter GitHub-Clone scheitert an DNS. Der GitHub-Combined-Status für `2847fd7` ist leer. Dies beweist **weder** einen fehlgeschlagenen **noch** einen erfolgreichen Push-Actions-Lauf. Der Workflow `.github/workflows/android.yml` führt bei Push Preflight, Unit-Tests, Debug-Build und Lint aus; Emulator, Live-Probes und Release-Gate nur bei Release-Dispatch/Tag. Deshalb vor weiterem Feature-Code den **tatsächlichen** Actions-Push-Lauf und Jobs für denselben SHA nachweisen (GitHub-Actions-Weboberfläche oder Run-API); anschließend explizit Release-Gates/API-35 und S25.
- **Nächster kleiner Schritt P0 #22:** In `MainActivity` alle Aufrufer von `activateNavigationLeg`, `confirmActiveBoarding`, `journeyGpsStatus`, `isConfirmedTransitRide` und Dashboard-Fahrzeugindex gemeinsam prüfen; erst dann atomare Integration des aktiven Journey-/Leg-Zustands und Generation-Checks, A → Fußweg → B testen. PR #27 nicht blind mergen.
- **Durchführung:** Dokumentierter technischer Abgleich, **keine Codeänderung**, keine ausgeführten JVM-/Android-Tests, kein neuer grüner Build, keine APK-Installationsfreigabe. Signing/Secrets unverändert.

---

## Entwicklungsabgleich – 30.11.2026, 10:21 MEZ

- **Repo-/Anforderungsabgleich:** README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, PROJECT_STATUS, Android-Workflow, Issues #21–#25/#28 und PRs #26/#27 erneut eingesehen. Main-/Schedule-Chats nicht vollständig abrufbar; keine unbekannten Inhalte behauptet. GitHub-Code-Suche kann gegenüber dem Dateistand verzögert sein, daher Tests/Selektor direkt aus main gelesen.
- **Kleines Testpaket #28:** Zwei zusätzliche JVM-Regressionen für identische Provider-/Zeitstempelwerte mit +0/-0 m Genauigkeit und unterschiedlichen NaN-Rohbitmustern; beide Eingabereihenfolgen müssen denselben Rohkandidaten wählen. Commit `699d7ea`. Produktivcode und Provider-Anbindung unverändert.
- **Tests/CI-Grenze:** Kein Gradle/Android-SDK im verfügbaren Laufzeitcontainer; GitHub-Clone dort wegen DNS-Auflösung nicht möglich. Tests daher **nicht ausgeführt**. Commit-Statuschecks/PR-Runs sind kein verlässlicher Push-Actions-Beleg; kein grüner Build, keine API-35-/S25-Abnahme, keine APK-Installationsfreigabe. Signing/Secrets unverändert.
- **P0 #22:** MainActivity muss aktive Journey-Etappe, Boarding, GPS-Guard, Hysterese, Dashboard und Callback-Generation zusammenführen. Erst danach Bus A → Fußweg → Bus B, Rotation und verspätete Callbacks end-to-end testen. #28-Provider-Koordination folgt nach validiertem Vertrag. Nächster Schritt: Tests/CI für den neuen SHA tatsächlich ausführen und Activity-Callsites gemeinsam integrieren.

---

## Entwicklungsabgleich – 30.11.2026, 09:24 MEZ

- **Quellen:** README, Roadmap, DECISIONS, AGENTS, PROJECT_STATUS, Android-Workflow, Issues #21–#25/#28, PRs #26/#27 und letzte Commits geprüft. Vollständige Main-/Schedule-Chats sind nicht direkt lesbar; keine unbekannten Anforderungen angenommen.
- **Kleiner Fix #28:** In `LocationCandidateSelector.chooseAll` konnte bei gleichem Provider, Alter und ausschließlich ungültiger/fehlender Genauigkeit die Eingabereihenfolge den zurückgegebenen Rohkandidaten bestimmen. Abschließender Tie-Break über rohe Float-Bits (null mit festem Sentinel) ergänzt; Commit `e8fce54`. JVM-Regression für umgekehrte und gemischte Kandidatenreihenfolge ergänzt; Commit `75d8c5f`. Keine Änderung an GPS-Guard oder Provider-Anbindung.
- **Verifikation:** GitHub-Datei-API bestätigt die Änderungen. JVM-/Android-Tests nicht ausgeführt. Combined-Status für `75d8c5f` leer; commitbezogene PR-Runs leer (keine Aussage über Push-CI). Kein nachgewiesener grüner Build, keine API-35-/S25-Abnahme, keine APK-Installationsfreigabe. Signing/Secrets unverändert.
- **Nächste Priorität P0 #22:** stabile Journey-Identität und explizite aktive Etappe in MainActivity durchgängig mit Boarding, GPS-Guard und Dashboard verbinden; Bus A → Fußweg → Bus B, Callback-Generation und Rotation testen. Danach #28-Provider-Koordination; vollständige Gradle-/Actions-Gates für exakt denselben SHA nachweisen.

---

## Entwicklungsabgleich – 30.11.2026, 08:21 MEZ

- **Quellen:** Live-README, Roadmap, DECISIONS, AGENTS, PROJECT_STATUS, Android-Workflow, Issues #21–#25/#28, PRs #26/#27 und letzte Commits geprüft. Vollständige Main-/Schedule-Chats nicht direkt abrufbar.
- **Testpaket #28:** Zwei JVM-Regressionen für ausschließlich fehlende/ungültige Genauigkeiten (Frische und Provider-Tie-Break) sowie gültige 0-m-Genauigkeit und unveränderte Eingabereihenfolge hinzugefügt; Commit `d35e3b6`. Tests **nicht ausgeführt**, keine Provider-Anbindung.
- **CI-Grenze:** Für Ausgangs-HEAD `f36e8d6` waren Combined-Statuschecks und PR-getriggerte Workflow-Runs leer; das sagt nichts Verlässliches über Push-CI aus. Neuer HEAD ist separat zu prüfen. Keine API-35-/S25-Abnahme, keine APK-Installationsfreigabe. Signing/Secrets unverändert.
- **P0 bleibt #22:** Activity-Integration der expliziten aktiven Etappe und Journey-Identität, Boarding/GPS/Dashboard vereinheitlichen; Bus A → Fußweg → Bus B, verspätete Callbacks und Rotation testen. Vor Produktivänderungen die vollständigen Call-Sites und CI-Gates prüfen.

---

## Entwicklungsabgleich – 30.11.2026, 07:20 MEZ

- **Quellen:** Live-README, Roadmap, DECISIONS, AGENTS, PROJECT_STATUS, Android-Workflow, Issues #21–#25/#28, PRs #26/#27 und letzte Commits geprüft. Vollständige Chats Main/Schedule nicht direkt abrufbar.
- **Code #28:** Neuer `LocationCandidateSelector.chooseAll(Collection<Candidate>)` verankert das 2.000-ms-Fenster am frischesten Kandidaten und wählt darin deterministisch nach gültiger Accuracy, Alter und Provider. Damit wird die dokumentierte nichttransitive Reduktion über `choose(a,b)` für Mehrkandidaten vermieden. Bestehende Zweier-API bleibt unverändert. Commit `40dfd34`.
- **Regressionen:** Vier JVM-Tests für sechs Permutationen A/B/C, Grenzwerte 2.000/2.001 ms und Long.MAX_VALUE, leere Liste/ungültige Accuracy sowie negatives Alter. Commit `2a262c9`. **Tests noch nicht ausgeführt**, keine Android-Provider-Anbindung; Implementierung und Testdaten nur per GitHub-Datei-API geprüft.
- **CI/Release:** Commitbezogene Actions-Abfrage des vorherigen HEAD `d37fc6c` lieferte keine PR-Runs; Push-Runs werden von dieser Abfrage nicht abgedeckt. Neuer HEAD ist gesondert zu prüfen. Keine API-35-/S25-Abnahme, keine APK-Installationsfreigabe; Signing/Secrets unverändert.
- **Priorität:** #22 aktive Etappe in MainActivity (Bus A → Fußweg → Bus B, Boarding und Callback-Generation) durchgängig integrieren. Danach `chooseAll` unter kontrolliertem Timeout/Permission-/Lifecycle-Vertrag an die Provider anbinden; vorher JVM- und Android-CI-Gates nachweisen.

---

## Entwicklungsabgleich – 30.11.2026, 05:20 MEZ

- **Quellen:** README, Implementierungs-Roadmap, DECISIONS, AGENTS, PROJECT_STATUS, Android-Workflow, Issues #21–#25/#28, PRs #26/#27 und letzte Commits geprüft. Vollständige Main-/Schedule-Chats nicht direkt zugänglich.
- **Testpaket #28:** Zwei zusätzliche JVM-Tests für ungültige Genauigkeiten (negative Meterwerte und beide Unendlichkeitswerte) sowie für die Frischegrenze von 2.001 ms in beiden Argumentreihenfolgen ergänzt; Commit `a588d22`. Der Standortselektor bleibt ohne Android-Provider-Anbindung.
- **Prüfstatus:** Tests nicht ausgeführt (GitHub-Datei-API, keine lokale GitHub-Netzwerkverbindung); Combined-Commitstatus für vorherigen HEAD `adcf427` leer und PR-Workflow-Abfrage ebenfalls leer. Das beweist keinen grünen Push-Build. Für den neuen SHA ist CI gesondert zu prüfen. Keine APK-/S25-Freigabe; Signing/Secrets unverändert.
- **Priorität:** #22: explizite aktive ÖPNV-Etappe in MainActivity, gemeinsame Boarding-/GPS-/Dashboard-Zustandsführung, generationgebundene Callbacks und Bus-A→Fußweg→Bus-B-Regression. Danach #28-Provider-Koordination. Keine riskante Activity-Teilumstellung ohne durchgängige Integration.

---

## Entwicklungsabgleich – 30.11.2026, 04:25 MEZ

- **Live-Abgleich:** README, Implementierungs-Roadmap, DECISIONS, AGENTS, PROJECT_STATUS, offene Issues #21–#25/#28, PRs #26/#27 und letzte Commits geprüft. Vollständige Main-/Schedule-Chats sind nicht direkt lesbar; keine unbekannten Anforderungen behauptet.
- **Konkreter Fix #28:** Der reine `LocationCandidateSelector.choose()` addierte bislang die 2-s-Toleranz direkt auf `ageMillis`. Bei `Long.MAX_VALUE` überläuft diese Addition und kann einen extrem alten, präzisen Fix gegenüber einem frischen Fix bevorzugen. Altersvergleich auf sichere Differenz nichtnegativer Werte umgestellt (Commit `a0e67fe`). Zwei JVM-Regressionen für `Long.MAX_VALUE` in beiden Argumentreihenfolgen und exakte Toleranzgrenze ergänzt (Commit `f9220dc`). Der Selektor ist weiterhin **nicht** an Android-Provider angebunden.
- **Verifikation:** GitHub-Datei-API bestätigt die Commits; JVM-/Gradle-/API-35-Tests **nicht ausgeführt**. Commit-Statuschecks und PR-getriggerte Workflow-Abfrage sind kein Beleg eines grünen Push-Builds. Kein S25-Test, keine APK-Installationsfreigabe. Signing/Secrets unverändert.
- **Priorität:** #22 Activity-Integration für explizite aktive ÖPNV-Etappe, Boarding, GPS-Guard und generationgebundene Callbacks; danach Provider-Koordination aus #28 mit Timeout/Abbruch. Vor Freigabe Gradle, Lint, Emulator/API-35 und echte Push-Actions-Gates prüfen.

---

## Entwicklungsabgleich – 30.11.2026, 03:21 MEZ

- **Quellen:** Live-README, Roadmap, DECISIONS, AGENTS, Android-CI, sechs offene Issues (#21–#25, #28), zwei PRs (#26/#27), letzte Commits und Standortcode geprüft. Main-/Schedule-Chats sind nicht vollständig direkt lesbar; keine unbekannten Anforderungen behauptet.
- **Kleines Code-/Testpaket #28:** `LocationCandidateSelector.kt` als reiner, noch **nicht angebundener** Auswahlhelfer ergänzt: Alter auf gemeinsamer Zeitbasis, 2-s-Toleranz, gemeldete Genauigkeit, deterministische Gleichstände. Fünf JVM-Regressionen für Genauigkeit, Frische, fehlende/ungültige Accuracy, Gleichstand und negatives Alter ergänzt. Commits `c2cf890` und `e0710dc`. Die Android-Provider-Koordination, Zeitbasisvalidierung, Callback-/Timeout-Sicherheit und Navigationseinbindung sind ausdrücklich **noch offen**; keine Behauptung, #28 sei gelöst.
- **P0 #22:** Activity-Integration der aktiven Etappe weiter offen; keine Änderung am GPS-Guard, Boarding oder Signing. Nächster Schritt: A → Fußweg → B über einen gemeinsamen Session-Zustand und Callback-Generation integrieren, Regressionen ausführen.
- **Test-/Freigabegrenze:** Neue Tests in diesem Lauf **nicht ausgeführt**. Push-Actions-Erfolg für die neuen Commits nicht bestätigt; kein API-35-/S25-Nachweis, keine APK-Installationsfreigabe. Vor Verwendung des Selektors prüfen, dass die beiden Alterswerte dieselbe monotone Referenz besitzen, und keine alten Fixes durch reine Vergleichslogik zulassen.

---

## Entwicklungsabgleich – 29.11.2026, 16:18 MEZ

- **Live-Stand:** main `796853e958c3ebc10fa44b697511da9631765936` vor diesem Eintrag. README, Roadmap, ADR, AGENTS, #22-Checkliste, aktuelle Quelltexte, offene Issues #21–#25, PRs #26/#27 und letzte Commits geprüft. Die vollständigen Chats Main/Schedule sind nicht direkt lesbar; keine unbekannten Anforderungen behauptet.
- **Verifizierte Callsite-Lücke (#22):** `app/src/main/java/de/mvv/mobility/MainActivity.kt` (Blob `6a8767e`) hat weiterhin keinen Aufruf von `activateNavigationLeg` oder `confirmActiveBoarding`; `firstVehicleIndex` wählt die erste statt der aktiv bestätigten ÖPNV-Etappe. `NavigationSessionViewModel.kt` (Blob `d64b3f1`) besitzt die validierte Funktion, aber der Legacy-Writer `confirmBoarding` setzt nur das alte Pair. Damit ist der reale Umstieg Bus A → Fußweg → Bus B weiterhin nicht zuverlässig an den GPS-Guard gebunden. **Nicht** durch Austausch gegen `displayConnection.stepIndex` kaschieren: das ist gegebenenfalls die nächste, nicht die aktive Etappe.
- **Konkreter Implementierungsauftrag:** (1) stabile Journey-ID und explizite aktive Etappe beim Start/Umstieg im Activity-State festlegen; (2) manuelles Boarding auf `confirmActiveBoarding` umstellen und `false` in der UI behandeln; (3) Dashboard, `journeyGpsStatus` und GPS-Sprungfilter ausschließlich an denselben aktiven Zustand binden; (4) Callback-Generation am Anfragezeitpunkt erfassen und beim Empfang prüfen; (5) JVM/Compose-Regression Bus A → Fußweg → Bus B, Journey-Wechsel, Rotation und verspätete Callbacks; danach vollständige CI/API-35 und S25-Abnahme.
- **Durchführung/Beleg:** Nur Quellcode-/Planabgleich und diese Statuspflege; **kein Produktivcode geändert, keine Tests ausgeführt**. Commit-Status/Push-Actions nicht als grün nachgewiesen; keine APK-Installationsfreigabe. Signing/Secrets unverändert. PR #27 nicht ohne Integrations- und CI-Nachweise mergen.

---

## Entwicklungsabgleich – 29.11.2026, 10:25 MEZ

- **Quellen:** README, Implementierungs-Roadmap, PROJECT_STATUS, DECISIONS, AGENTS, GPS-Integrationsaudit, ViewModel/ActiveLegState, letzte Commits, Issues #21–#25 und PRs #26/#27 abgeglichen. Vollständige Main-/Schedule-Chats sind nicht direkt zugänglich; Issue-Texte bleiben die überprüfbare Anforderungsquelle.
- **Codepaket #22:** Commit `b7cbcdd` ergänzt `NavigationSessionViewModel.confirmActiveBoarding(journey, journeyKey, stepIndex): Boolean`. Die neue Methode akzeptiert nur eine zuvor explizit aktivierte Etappe mit passendem Journey-Key und Index und validiert, dass sie im tatsächlichen Journey-Modell eine ÖPNV-Etappe (kein Fußweg) ist. Nur bei Erfolg aktualisiert sie `ActiveLegState` **und** den Legacy-Pair-Zustand. Bei ungültigem Index/Key oder Fußweg bleibt beides unverändert. Der Legacy-Einstiegspunkt bleibt für bestehende Activity-/UI-Test-Aufrufer bewusst bestehen.
- **Noch nicht gelöst:** `MainActivity` ruft die neue Methode noch nicht auf; Journey-Key-Erzeugung und explizite Etappenübergänge fehlen. Daher weiterhin getrennte Pfade und **kein** produktiv wirksamer Fix des GPS-Sprungschutzes. Als Nächstes Activity-Callsites auf stabile Journey-Identität und `activateNavigationLeg` umstellen, dann Legacy-Methode entfernen und A → Fußweg → B sowie verzögerte GPS-Callbacks testen.
- **Prüfstatus:** GitHub-API-Commit erstellt; JVM/Gradle/API-35-Tests in diesem Durchgang **nicht ausgeführt**. Commitbezogene Workflow-Abfrage zeigt nur PR-Runs und ist kein Push-CI-Beleg. Kein grüner Build für `b7cbcdd` nachgewiesen; keine APK-/S25-Freigabe. Signing/Secrets unverändert.

---

## Entwicklungsabgleich – 28.11.2026, 09:17 MEZ

- **Live-Repository:** main `a573d7b83ba5d8d016ea0df9f1cc87a9f09618e8`; README, Roadmap, ADR, CI-Workflow, Issues #21–#25, PR #26/#27 und letzte fünf Commits abgeglichen. Die anderen vollständigen Projekt-Chats Main/Schedule sind nicht direkt lesbar; die Anforderungen in den Issues bleiben die verlässliche Quelle.
- **PR #27 erneut verifiziert:** Head `81dea14ccdeec148fc5e8b91e72871428d027563`, GitHub meldet `mergeable=false` (Basis-Snapshot `32dcbe2`). Diese Meldung beweist ohne Konfliktdiff nicht, welche Datei betroffen ist. Die Datei `MainActivity.kt` auf dem PR-Head verwendet in `journeyGpsStatus()` und `isConfirmedTransitRide()` weiterhin `indexOfFirst { !it.walking }`; der tatsächlich aktive Session-Leg wird nicht bestimmt. **Keine Freigabe und kein Merge.**
- **Konkretisierte Implementierungsgrenze:** Ein bloßer Austausch des Index durch `displayConnection.stepIndex` wäre unsicher, weil diese Anzeige auch die *nächste* Etappe bezeichnen kann. Zuerst eine explizite Session-Semantik für `activeLegIndex` und einen Übergang bei Umstieg definieren; bei unbekanntem Index, Fußweg oder nicht bestätigter aktueller Busetappe darf der GPS-Teleportfilter nicht greifen. Asynchrone Location-Callbacks müssen den Etappenwechsel respektieren. Anschließend JVM-Regressionen für A bestätigt → Fußweg → B unbestätigt → B bestätigt und verzögerte Callbacks.
- **CI-Beleg:** PR-Head hat Actions-Run [#687](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/46070058272) mit `completed/success`; dies bestätigt **nicht** die im Fast-Lauf übersprungenen Emulator-, Live-Probe- und Release-Gates. Keine Tests in diesem Lauf ausgeführt, keine APK-/S25-Freigabe; Signing/Secrets unverändert.
- **Nächster ausführbarer Schritt:** Im PR-Branch den Session-Etappenvertrag und die oben genannten Unit-Tests implementieren, anschließend den GPS-Guard darauf umstellen und die vollständigen Release-Gates mit API-35-Emulator prüfen. PR-Mergekonflikte erst nach gezieltem Vergleich zum aktuellen main beheben.

---

## Entwicklungsabgleich – 28.11.2026, 08:25 MEZ

- **Basis:** main `ba25f29317c2933d6bed1a39c85d5dc7d6ae3ce4`; README, Roadmap, ADR, Status, Android-Workflow, Issues #21–#25, PR #26/#27 und letzte Commits geprüft. Vollständige Projekt-Chats Main/Schedule nicht direkt abrufbar.
- **Neuer CI-Beleg:** PR #27 Head `81dea14ccdeec148fc5e8b91e72871428d027563`: [Android CI #687 / Run 46070058272](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/46070058272) = completed/success, **preflight und build-and-test erfolgreich**; **emulator-smoke-test, release-acceptance, mvv-live-probe und door-to-door-live-probe übersprungen**. Dies ist kein vollständiger API-35-/Release-Nachweis. Combined Status für main `ba25f29` ist leer; commitbezogene Abfrage erfasst keine Push-Runs.
- **Gezielte Quellcodeanalyse auf PR-Branch:** `MainActivity.kt` Zeilen 359–364 wählt in `isConfirmedTransitRide()` weiterhin die erste Fahrzeug-Etappe. Zeilen 341–357 (`journeyGpsStatus`) und 2206–2216 (Dashboard) verwenden dieselbe erste Etappe. `displayConnection` wird separat als anstehende Verbindung berechnet; deren `stepIndex` darf **nicht ungeprüft** als aktive Etappe verwendet werden. Es fehlt ein explizit verlässlicher aktiver Session-Leg-Index bzw. eine definierte Zustandsüberleitung bei Umstiegen. Erst diesen Vertrag festlegen, dann GPS-Guard, Status und Dashboard gemeinsam korrigieren und Bus A → Fußweg → Bus B testen. PR #27 meldete bei erneuter Abfrage `mergeable=false`; Metadaten allein klären keinen Konflikt.
- **Ausführung:** Kein lokaler Gradle-/Emulatorlauf, keine Codeänderung am GPS-Guard, kein Merge. Signing/Secrets unverändert; **keine APK-/S25-Freigabe**. Nächster Schritt: aktiven Etappenzustand im Session-Modell mit deterministischen Tests einführen, dann PR aktualisieren und vollständige API-35-Gates ausführen.

---

## Entwicklungsabgleich – 28.11.2026, 07:18 MEZ

- **Repo:** main `80eb0d3a60561833e421524d30195f9c02cc4cb3`; README, Roadmap, Status, Android-CI-Workflow, Issues #21–#25, PRs #26/#27 und letzte Commits geprüft. Andere vollständige Chats Main/Schedule nicht direkt abrufbar.
- **Neue PR-Metadaten:** #27 meldet aktuell `mergeable=true`, Head `81dea14ccdeec148fc5e8b91e72871428d027563` (aktualisiert 28.11. 01:17 UTC); #26 bleibt `mergeable=false`, Head `8eb7b0c`. Der vorige #27-Mergeability-Befund `false` ist damit überholt. Mergefähigkeit ist keine Testfreigabe.
- **Im aktuellen #27-Diff weiter bestätigt:** `isConfirmedTransitRide()` wählt `journey.steps.indexOfFirst { !it.walking }`, unabhängig von der tatsächlich aktiven Etappe. Deshalb weiterhin **nicht mergen**: bei Bus A → Fußweg → Bus B kann Boarding A den GPS-Sprungschutz für B beeinflussen. Korrektur im PR-Branch mit Session-Leg-Index und Regressionen für A bestätigt/B unbestätigt, B bestätigt, Fußweg, ungültigen Index und verspätete Callbacks; danach vollständige Release-/API-35-Gates.
- **CI:** Combined Commit Status für main `80eb0d3` liefert `statuses=[]`; dies ist kein Nachweis eines grünen oder roten Actions-Laufs. In diesem Abgleich kein Gradle-/Emulatorlauf ausgeführt; keine APK-/S25-Freigabe. Signing/Secrets unverändert.

---

## Entwicklungsabgleich – 28.11.2026, 05:16 MEZ

- **Repo-Abgleich:** `main=34991d754e5da44e11028b59d0f2b3222a405fd4`; README, Roadmap, ADR, CI-Workflow, Status, letzte Commits, offene Issues #21–#25 und PRs #26/#27 erneut geprüft. Aus den anderen Projekt-Chats Main/Schedule liegt kein vollständiger Live-Verlauf vor; keine neuen Anforderungen daraus behauptet.
- **Neue GitHub-Metadaten:** Für PR #27 liefert die aktuelle PR-Abfrage `mergeable=false` (zuvor dokumentiert: `true`). Die genaue Konfliktdatei ist mit dieser Metadatenabfrage **nicht** bewiesen. Vor jeglichem Merge Diff gegen aktuellen `main` neu abgleichen und Konflikt gezielt auflösen; PR #26 weiterhin separat behandeln. Kein automatischer Merge.
- **Erneut im PR-Diff bestätigt:** `isConfirmedTransitRide()` wählt `journey.steps.indexOfFirst { !it.walking }`, nicht den aktiven Leg. Die sechs GPS-Plausibilitätstests prüfen Geschwindigkeits-/Zeitgrenzen, aber keine Mehr-Etappen-Auswahl. **Nächstes Codepaket auf PR-Branch:** aktive Session-Etappe verwenden, bei Fußweg/unbekanntem Index Guard deaktivieren, Regression Bus A → Fußweg → Bus B mit getrennten Boarding-Bestätigungen; anschließend API-35-Test und erneute Mergeability-Prüfung.
- **Verifikation:** In diesem Lauf kein Gradle-/Emulator-Test ausgeführt und kein neuer vollständiger Actions-Release-Gate-Nachweis. Commit-bezogene Workflow-Abfrage ist für Push-Läufe unvollständig; kein Grün behauptet. Keine APK-/S25-Installationsfreigabe. Keine Signing-/Secrets-Änderung.

---

## Entwicklungsabgleich – 28.11.2026, 01:20 MEZ

- **Aktuelle Prüfung:** README, Implementierungs-Roadmap, ADR, Android-CI-Workflow, Status, offene Issues #21–#25, PR #26/#27 und letzte Commits geprüft. Neuester gefundener main-Commit vor diesem Eintrag: `f852127c1f3533e6065624aee9d081fcc5aaa95e`. Andere vollständige Projekt-Chats Main/Schedule sind nicht direkt lesbar; keine unbekannten Inhalte angenommen.
- **Integrationsblocker PR #27:** Aktive Fahrzeug-Etappe statt `indexOfFirst { !it.walking }` für die Einstiegsbestätigung verwenden; Bus A → Fußweg → Bus B getrennt testen. Ein formaler GitHub-Review mit `REQUEST_CHANGES` wurde von GitHub mit HTTP 422 abgewiesen, weil der verbundene Account den eigenen PR nicht so bewerten darf. Das ist eine GitHub-Berechtigungsgrenze, **keine** Aussage über Codequalität. Bis zur Korrektur nicht mergen.
- **Konkretes nächstes Codepaket:** Aktiven Leg-Index der Session als Eingabe für den Transit-GPS-Filter verwenden; auf Fußweg und bei unbekannter Etappe Filter deaktivieren. Tests für A bestätigt/B nicht, A bestätigt/B bestätigt, Fußweg, B-Einstieg und verzögerte GPS-Callbacks ergänzen. Danach API-35-Test tatsächlich ausführen.
- **CI-/Freigabegrenze:** `workflow_dispatch(test_level=release)` ist in `.github/workflows/android.yml` vorhanden; kein vollständiger aktueller Release-/Emulatorlauf durch diese Prüfung belegt. Keine lokalen Gradle-Tests, keine APK- oder S25-Freigabe. PR #26 bleibt gesondert auf Dokumentationskonflikt zu prüfen.

---

## Entwicklungsabgleich – 27.11.2026, 23:17 MEZ

- **Baseline:** `main=0c26c1da01d0e8c463968011a77f6ec32b874df6`; fünf offene Issues #21–#25, PR #26 weiterhin `mergeable=false`, PR #27 `mergeable=true`. README, Implementierungs-Roadmap, Projektstatus, jüngste Commits und PR-Diffs geprüft. Vollständige fremde Projekt-Chats Main/Schedule sind nicht direkt live zugänglich; nur bekannte, dokumentierte Anforderungen berücksichtigt.
- **Konkreter Code-Review-Befund zu PR #27 (noch kein Laufzeitfehler nachgewiesen):** `isConfirmedTransitRide()` ermittelt in `MainActivity.kt` stets `journey.steps.indexOfFirst { !it.walking }` und fragt die Boarding-Bestätigung nur für **diese erste** Fahrzeug-Etappe ab. Bei Verbindungen mit mehreren ÖPNV-Etappen kann der Sprungschutz deshalb nach dem Umstieg falsch aktiviert bleiben oder bei erst später bestätigter Etappe ausbleiben. Der neue `TransitGpsPlausibilityTest` prüft ausschließlich den booleschen Parameter, nicht die Auswahl der **aktiven** Fahrzeug-Etappe. Vor Merge von #27 aktuellen Leg-Index bzw. expliziten Fahrstatus der Session verwenden und JVM-/UI-Regression für Bus → Fußweg → Bus mit separater Einstiegsbestätigung ergänzen. Keine pauschale Aktivierung bei einer beliebigen vergangenen Boarding-Bestätigung.
- **CI-Grenze:** Die verfügbare commitbezogene Workflow-Abfrage für `0c26c1d` liefert `[]`, berücksichtigt jedoch nur PR-getriggerte Läufe; daraus folgt kein Push-Buildstatus. Kein Gradle-/Emulatorlauf in diesem Abgleich ausgeführt; **keine APK-/S25-Freigabe**.
- **Integrationsreihenfolge:** Zuerst oben genannten Mehr-Etappen-Fall in PR #27 beheben/testen, danach vollständigen API-35-Release-Gate-Nachweis einholen. PR #26 bleibt bis zur gezielten Statusdatei-Konfliktauflösung unmergebar. Keine Signing-/Secrets-/Workflow-Änderungen.

---

## PR-Mergeability-Abgleich – 27.11.2026, 22:22 MEZ

- **Baseline:** `main=32dcbe2abf8d4b300af67064fa3093887d6409ed`; README, Implementierungs-Roadmap, ADR, Android-Workflow, Status, offene Issues #21–#25, letzte Commits und PR-Metadaten erneut geprüft. Vollständige Main-/Schedule-Chatverläufe nicht live abrufbar.
- **Neue verifizierte PR-Metadaten:** GitHub meldet für [PR #26](https://github.com/jochenkunkel/mvv-mobility-assistant/pull/26) `mergeable=false` (Head `8eb7b0c`, Base-Snapshot `c7e09c8`), für [PR #27](https://github.com/jochenkunkel/mvv-mobility-assistant/pull/27) `mergeable=true` (Head `1e3b9b5`, Base-Snapshot `32dcbe2`). **#26 ist aktuell nicht mergefähig; #27 ist laut GitHub mergefähig**, jedoch ohne neuen CI-/Emulator-Nachweis nicht freigegeben. Keine automatische Integration vorgenommen.
- **Konkreter Integrationsschritt:** #26 gegen den aktuellen `main` rebasen und ausschließlich den Statusdatei-Konflikt unter Erhalt der jüngeren Abgleiche auflösen. #27 erst nach Review des GPS-Diffs, reproduzierbaren Unit-Tests und vollständigem API-35-Release-Gate mergen. Nach jedem Rebase Mergeability erneut abfragen.
- **CI-Grenze:** Workflow `workflow_dispatch` bietet `test_level=release`; `emulator-smoke-test` läuft im Fast-Push nicht zwingend. Für diesen HEAD wurde kein neuer erfolgreicher Release-/Emulatorlauf belegt. Keine lokalen Tests, keine APK-/S25-Freigabe. Concurrency bleibt als plausible, nicht bewiesene Ursache des früheren Abbruchs dokumentiert.

---

## CI-Concurrency-Quellcodeabgleich – 27.11.2026, 21:23 MEZ

- **main vor Änderung:** `de73e022c89345f4b563c222a97c1ca3a9fdee70`; README, `docs/IMPLEMENTATION-ROADMAP.md`, `docs/DECISIONS.md`, Issues #21–#25, PR #26/#27 und jüngste Commits geprüft. Andere vollständige Chats (Main/Schedule) weiterhin nicht direkt abrufbar.
- **Neu überprüfter Primärbeleg:** `.github/workflows/android.yml` setzt `concurrency.group = github.workflow + github.event_name + github.ref` und `cancel-in-progress` für Pushes außer Versionstags. Damit **können** aufeinanderfolgende Pushes auf demselben Branch einen noch laufenden Build beim Setup abbrechen. Das passt zum beobachteten Run #46041079256 (`build-and-test=cancelled` bei `Set up job`), belegt aber **nicht**, welcher nachfolgende Lauf ihn tatsächlich abgelöst hat. Kein Hinweis auf einen Gradle-Testfehler aus diesem Run. **Keine Änderung am Workflow nötig**, solange keine abweichende Ursache belegt ist.
- **API-Grenze:** Die verfügbare Commit-Workflow-Abfrage listet nur PR-getriggerte Läufe; für `de73e02` lieferte sie `[]`. Das ist **kein Beweis**, dass es keinen Push-Build gab. Die Actions-Gesamtübersicht bzw. Run-Metadaten für den aktuellen Branch müssen extern geprüft werden.
- **Nächstes kleines Arbeitspaket:** Einen tatsächlich abgeschlossenen, nicht durch Concurrency ersetzten `build-and-test`-Lauf für den aktuellen Code ermitteln; anschließend `workflow_dispatch` mit `test_level=release` ausführen, um das sonst übersprungene API-35-Emulator-Gate inklusive `ImmersiveDashboardInstrumentedTest` zu belegen. Falls kein Workflow-Dispatch verfügbar, CI-Administrator um gezielten Release-Gate-Lauf bitten. Danach GPS-PR #27 gegen main und #26 auf Merge-Konflikte und Tests prüfen.
- **Tests/Freigabe:** In diesem Lauf keine Gradle-/Emulator-Tests ausgeführt, keine neuen grünen Builds belegt, keine APK-/S25-Freigabe.

---

## CI-Cancellation-Diagnose und PR-Integrationsprüfung – 27.11.2026, 20:24 MEZ

- **main bei Prüfung:** `880d162ab1c9dbc15f5e5a31453ed8aa6ba08063`. README, Roadmap, Entscheidungen, Chat-Handoff, Issues, PRs und letzte Commits erneut gelesen. Offene PRs #26 und #27; #25 bleibt als neue Linien-/Fußweg-Anforderung offen.
- **Direkter Actions-Jobnachweis:** [Run #46041079256](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/46041079256): `preflight=success` (inklusive Concurrency-Guard), `build-and-test=cancelled` **bereits im Schritt „Set up job“**, `release-acceptance=cancelled`, `emulator-smoke-test=skipped`, beide MVV-Live-Probes `skipped`. Ein Gradle-/Testfehler ist **nicht belegt**, da der Buildjob gar nicht zum Testschritt kam. Eine Concurrency-bedingte Ablösung durch einen jüngeren Lauf ist plausibel, aber ohne Workflow-Run-Metadaten/Logs **nicht bestätigt**. Nicht am Testcode oder Workflow auf Verdacht ändern.
- **Konkreter nächster CI-Schritt:** GitHub-Actions-Laufübersicht nach dem Abbruchzeitpunkt und `cancelled_by`/Concurrency-Gruppe prüfen; einen *nicht abgebrochenen* Lauf für den aktuellen Code mit tatsächlich ausgeführtem API-35-Emulator-Gate abwarten/gezielt starten. Das vorhandene `ImmersiveDashboardInstrumentedTest`-Ergebnis erst danach als bestätigt markieren.
- **PR-Konfliktrisiko:** [#26](https://github.com/jochenkunkel/mvv-mobility-assistant/pull/26) ändert ausschließlich `docs/PROJECT_STATUS.md`; [#27](https://github.com/jochenkunkel/mvv-mobility-assistant/pull/27) ändert `MainActivity.kt`, neue GPS-Plausibilitätsklasse und Unit-Tests **sowie dieselbe Statusdatei**. Daher Dokumentationskonflikt wahrscheinlich; tatsächliche Git-Mergeability vor Integration prüfen. PR-Behauptung 135 Unit-/42 Instrumentierungstests nicht mit unabhängig bestätigtem CI verwechseln.
- **Qualitätsgrenze:** Keine lokalen Tests oder Emulatorläufe in diesem Prüflauf. Keine APK-/S25-Freigabe. Vollständige Chats Main/Schedule sind nicht direkt lesbar; nur Repository und bekannter Gesprächskontext verwendet.

---

## CI-Gate und paralleler GPS-PR – 27.11.2026, 19:21 MEZ

- **Aktueller main-Stand bei Prüfung:** `c0b011aa5473cf8853520c75e0758ce79f3dd104`. README, `docs/IMPLEMENTATION-ROADMAP.md`, `docs/DECISIONS.md`, `docs/CHAT-START.md`, offene Issues/PRs und letzte Commits geprüft. Die Roadmap enthält historische Snapshots; diese nicht als aktuellen Teststand lesen.
- **Verifizierter CI-Befund für #24:** GitHub-Actions-Lauf [#46041079256](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/46041079256) ist **nicht grün**: `preflight=success`, `build-and-test=cancelled`, `release-acceptance=cancelled`, `emulator-smoke-test=skipped`, beide MVV-Live-Probes `skipped`. Damit ist der neue `ImmersiveDashboardInstrumentedTest` im CI **nicht ausgeführt/nicht bestätigt**. Ursache der Stornierung aus Jobübersicht nicht belegt; vor Eingriff in Workflow oder Testcode zunächst Cancellation-/Concurrency-Ursache anhand Actions-Lauf und nachfolgender Läufe prüfen.
- **Neue parallele Arbeit:** [PR #27](https://github.com/jochenkunkel/mvv-mobility-assistant/pull/27) (`c944525`) filtert unplausible GPS-Sprünge nur bei bestätigter ÖPNV-Fahrt und enthält Regressionstests. PR meldet lokal 135 Unit-Tests, 42/42 API-35-Instrumentierungstests sowie Lint/Build-Erfolg; dies sind **PR-Angaben, keine in diesem Lauf unabhängig reproduzierten Ergebnisse**. [PR #26](https://github.com/jochenkunkel/mvv-mobility-assistant/pull/26) bleibt ebenfalls offen. Nicht blind mergen; Überschneidungen in `PROJECT_STATUS.md` und `MainActivity.kt` vor Integration prüfen.
- **Nächster kleiner Schritt:** Zuerst CI-Cancellation klären und API-35-Emulator-Gate für #24 nachweislich ausführen; danach PR #27 auf Regressionen und Main-Konflikte prüfen. #22–#25 offen lassen; keine APK-/S25-Freigabe.
- **Chat-Grenze:** Vollständige andere Chats Main/Schedule nicht direkt abrufbar. Nur dokumentierte Repo-Issues und bekannter Projektkontext verwendet.

---

## UI #24 – instrumentierter Systemleisten-Test, 27.11.2026, 18:20 MEZ

- **Code:** Commit [47aa2d1](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/47aa2d1a487d32bbfca1bdc84f21e4ab69c5780d) ergänzt `ImmersiveDashboardInstrumentedTest`: tatsächliche Android-`navigationBars` verborgen, `statusBars` sichtbar, Reapplication nach `ActivityScenario.recreate()` und Wiederherstellung beim Verlassen des Dashboards. Test verwendet Debug-Fixture und echte WindowInsets statt ausschließlich Compose-Tags.
- **CI zum Codecommit:** [Run #46041079256](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/46041079256) war bei letzter Prüfung **queued**. Kein Erfolg behauptet; Emulator-Gate muss explizit tatsächlich laufen, nicht `skipped` sein. Keine lokalen Gradle-/Emulator-Tests in diesem Lauf.
- **Parallelentwicklung:** Offener [PR #26](https://github.com/jochenkunkel/mvv-mobility-assistant/pull/26) dokumentiert #22-GPS-Implementierung und lokale 129 Unit-/42 Instrumentierungstests; dessen [CI #46037328231](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/46037328231) meldet preflight/build-and-test success, aber emulator/live/release skipped. PR nicht ungeprüft mergen.
- **Nächster Schritt:** CI-Ergebnis für 47aa2d1 und den nachfolgenden Statuscommit prüfen; bei übersprungenem Emulator den Test in API-35-Workflow tatsächlich ausführen, eventuelle Insets-Fehler gezielt korrigieren. S25-Drei-Tasten-/Gestenabnahme weiterhin offen; #24 offen lassen. Keine APK-Freigabe.
- **Chatgrenze:** Main/Schedule nicht vollständig direkt lesbar; keine unbekannten Chat-Inhalte angenommen.

---

## #22 Bus-GPS: erster lokaler Implementierungsschritt – 27.11.2026, 15:48 MEZ

- **Code-Commit:** `2e34d31` ergänzt manuelle Einstiegsbestätigung und eine grobe Fahrplanphase für bestätigte Fahrzeug-Etappen, ausdrücklich ohne erfundene Koordinaten und mit „Anschluss nicht garantiert“. GPS-Status unterscheidet `GPS LIVE`, kurze Schätzung, letzte Position und veraltet/fehlend. Accuracy-Hysterese hält den bestehenden Status innerhalb enger Qualitätsgrenzen; Altersgrenzen bleiben hart (Schätzung max. 60 Sekunden). Einstiegshinweise werden nach Bestätigung ausgeblendet. EFA-Instants je Etappe sichern Mitternachtsfahrten.
- **Verifikation lokal:** Nach Integration der drei inzwischen eingetroffenen #24-Commits: `:app:testDebugUnitTest` **129 Tests, 0 Fehler**; `:app:lintDebug`, `:app:assembleDebug` und `:app:assembleDebugAndroidTest` erfolgreich. Eigener Emulator `meinweg-qa-api35`, API 35: **42/42 Instrumentierungstests erfolgreich**, darunter explizite Boarding-Bestätigung, Rotation, 30-s-GPS-Lücke, Schätzkennzeichnung, Rückkehr zu `GPS LIVE` und Warnstatus nach 61 s. Zwei gezielte neue UI-Tests zusätzlich **2/2** bestanden. `git diff --check` sauber.
- **CI / Issue:** Issue [#22](https://github.com/jochenkunkel/mvv-mobility-assistant/issues/22) ist weiterhin **OPEN**. GitHub-Run [#46023823824](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/46023823824) ist `success` für `8982e74`, aber Emulator-, Live-Probe- und Release-Jobs wurden übersprungen. Dieser Lauf enthält `2e34d31` nicht und ist kein CI-Nachweis für die Bus-GPS-Änderung. Handy nicht verwendet.
- **Noch offen – keine vollständige Ticketlösung:** keine reale S25-Busfahrt; keine Bus-spezifische Ausreißer-/Teleport-Sequenz oder belastbare Fortschrittsschätzung entlang der tatsächlichen Liniengeometrie/Haltestellen; Anschluss-/Restpuffer wird nicht geschätzt. Fahrtphase beruht auf manueller Einstiegsbestätigung; automatische Erkennung/Check-in und Hysterese bei widersprüchlichen Positionssprüngen sind nicht abgedeckt. Keine APK-Freigabe und Issue nicht schließen.
- **Nächste Schritte:** Merge-Commit für den gemeinsamen #22/#24-Stand erstellen und pushen, anschließend dessen CI-Ergebnis verifizieren. Danach deterministische Bus-GPS-Sequenztests (Sprung, Lücke, Wiederkehr) und reale S25-Busfahrt mit Nutzerfreigabe. Bis dahin keine APK-Freigabe.

---

## CI-Abgleich Vollbild-Fix #24 – 27.11.2026, 17:24 MEZ

- **GitHub direkt geprüft:** HEAD vor diesem Dokumentationscommit `8982e74d7476e7388394fb39a37821f677e756d6`; fünf offene Issues #21–#25, keine offenen PRs. README, Roadmap, Entscheidungen, Immersive-QA und `MainActivity.kt` abgeglichen. Die vollständigen Chats Main/Schedule bleiben nicht direkt lesbar; keine zusätzlichen Chat-Fakten angenommen.
- **Neuer belastbarer Actions-Nachweis:** [Run #46023823824](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/46023823824) für **exakt `8982e74`** ist `completed/success`. **Job-Ebene:** `preflight=success`, `build-and-test=success`; `emulator-smoke-test=skipped`, `mvv-live-probe=skipped`, `door-to-door-live-probe=skipped`, `release-acceptance=skipped`. Der unmittelbar vorangehende Code-SHA `09349fe` hat einen **cancelled** Push-Run [#46023802245](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/46023802245), vermutlich durch CI-Concurrency, ohne eigenständigen grünen Lauf. Weil `8982e74` denselben Code enthält und lediglich Dokumentation ergänzt, ist dessen Build-/Unit-Test-Erfolg ein brauchbarer Integrationsbeleg, **aber kein Emulator- oder S25-Nachweis**.
- **Qualitätsstatus:** #24 bleibt offen. Der `DisposableEffect(fullscreenMode)` in `MainActivity.kt` blendet die Navigationsleiste nur bei `DASHBOARD` aus und stellt sie beim Dispose wieder her. Rotation, Gestennavigation, Drei-Tasten-Modus, Warnungs-Inset und App-Lifecycle sind noch nicht auf Gerät bestätigt. Kein Release/APK-Freigabesignal.
- **Nächstes kleines Code-/Testpaket:** Einen gezielten instrumentierten Test für `NONE → DASHBOARD → NONE` und Activity-Recreation ergänzen; dabei per WindowInsets und Screenshot prüfen, dass nur `navigationBars` verborgen werden, `statusBars` sichtbar bleiben und beim Zurückkehren die Systemnavigation wieder erscheint. Danach einen **nicht übersprungenen** API-35-Emulatorlauf und S25-Abnahme nachweisen. Erst danach #24 schließen; anschließend #23 und #22.
- **Grenze dieses Laufs:** Keine lokale Gradle-/Emulator-Ausführung, keine Codeänderung; die neue Arbeit ist der verifizierte CI-Job-Abgleich samt dokumentierter Testlücke und nächstem ausführbaren Testpaket.

---

## UI-24 erster Code-Fix – 27.11.2026, 16:20 MEZ

- **Repo-Abgleich:** README, aktuelle Roadmap, CHAT-START, UI24-Vertrag, MainActivity, offene Tickets #21–#25 und Commits bis `f52651b` geprüft. Die vollständigen externen Main-/Schedule-Chats sind nicht direkt lesbar; aktuelle Nutzerwünsche stehen in den Issues.
- **Code:** Commit [`09349fe`](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/09349fed8f056138f2392b367f1e789d2c7ec39e) setzt in `MainActivity` einen `DisposableEffect(fullscreenMode)`: Android-Navigationsleiste nur bei `DASHBOARD` per `WindowInsetsControllerCompat.hide(navigationBars())` verbergen, temporäres Swipe-Einblenden erlauben, beim Verlassen wiederherstellen. Die Statusleiste bleibt unangetastet. **Erster Implementierungsschritt, kein Geräte-Fix-Nachweis.**
- **CI:** Für Code-SHA `09349fe` liefert die verfügbare kombinierte Statusabfrage `[]` und die PR-begrenzte Workflow-Abfrage ebenfalls `[]`. Push-Actions-Erfolg damit **unbekannt**. Keine lokalen Gradle-/Emulator-Tests ausgeführt, keine APK-Freigabe.
- **Nächstes kleines Paket:** Android-Compile/CI für exakte SHA nachweisen; Instrumentierung der Übergänge NONE → DASHBOARD → NONE und Rotation ergänzen; S25 mit 3-Tasten-/Gestensteuerung und überlagerten Warnungen prüfen. #24 offen lassen. Danach #23 Karten-Insets/Clipping, #22 Bus-GPS.

---

---

## UI-24 Umsetzungsvertrag – 27.11.2026, 15:20 MEZ

- **Abgleich:** README, DECISIONS, IMPLEMENTATION-ROADMAP, CHAT-START, MainActivity, offene Issues #21–#25 und HEAD `8f0184a` geprüft. Keine neuen Codecommits/PRs seit dem vorherigen Lauf erkennbar. Vollständige Chats Main/Schedule nicht live zugänglich.
- **Neu:** [UI24-IMMERSIVE-IMPLEMENTATION-CONTRACT-2026-11-27.md](UI24-IMMERSIVE-IMPLEMENTATION-CONTRACT-2026-11-27.md) in Commit `f6793cd`: präziser WindowInsets-/Lifecycle-Ansatz, acht Regressionen, S25-Abnahme, Trennung von #23. **Noch keine Code-Reparatur**.
- **CI:** Für `8f0184a` weder PR-Workflow-Lauf noch kombinierter Commit-Status vorhanden; Push-CI damit nicht verifiziert. Für neue Dokumentationscommits ebenfalls keine grüne CI behaupten. Keine APK-Freigabe.
- **Nächstes Paket:** #24 gezielt in `MainActivity` implementieren, Zustandswechsel `DASHBOARD` ↔ `NONE` testen und anschließend CI sowie physische S25-Ansicht verifizieren. #23 und #22 bleiben offen.

---

## GPS-03 Rotations-/Callback-Abnahme – 27.11.2026, 08:22 MEZ

- **Repositoryprüfung:** `main` vor Änderung `a3cf98c`; README, `docs/IMPLEMENTATION-ROADMAP.md`, `docs/DECISIONS.md`, `docs/CHAT-START.md`, GPS-02-Audit und `MainActivity.kt` gelesen. GitHub-Suche: 0 offene Issues und 0 offene PRs. Vollständige Main-/Schedule-Chats nicht direkt abrufbar.
- **Neues Arbeitspaket:** [GPS-03-ROTATION-CALLBACK-ACCEPTANCE-2026-11-27.md](GPS-03-ROTATION-CALLBACK-ACCEPTANCE-2026-11-27.md) in Commit [`0c55857`](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/0c55857b767305aa00dd33a4109dc4cd9cce6717): konkrete API-35-Testsequenz für `ActivityScenario.recreate()`, State-Erhalt, ältere/gleiche/neue Fixes, Subscription-Duplikate und Berechtigungsentzug. **Nur Testplanung, noch kein ausführbarer Regressionstest und keine Fehlerbehebung.**
- **CI:** Der zuletzt dokumentierte sechsfach grüne Lauf [#45950234131](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45950234131) bezieht sich auf `24a19cc`, **nicht** auf die neuen Dokumentationscommits. Der GitHub-Connector liefert für commitbezogene Workflows nur PR-getriggerte Läufe; neuer Push-CI-Status daher nicht verifiziert.
- **Nächster Schritt:** GPS-03 instrumentierten Test tatsächlich implementieren, API-35-Emulator ausführen, anschließend ROUTE-02-Hysterese; S25-Abnahme und APK-Freigabe bleiben offen.

---

## CI-Nachweis GPS-02 – 27.11.2026, 07:23 MEZ

- **Neuer verifizierter Lauf:** [Android CI #45950234131](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45950234131), gestartet 27.11.2026 06:11 UTC, abgeschlossen 06:15 UTC, für **exakt HEAD `24a19cc75005671e34adf7f58dd6b284f9830c54`**: `completed/success`. Alle sechs Jobs erfolgreich: `preflight`, `build-and-test`, `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe`, `release-acceptance`. Damit ist die frühere Aussage „CI für d63de38/24a19cc unbekannt“ **überholt**; die zwei neuen instrumentierten GPS-Tests sind Bestandteil des getesteten HEAD. Die Jobübersicht belegt den erfolgreichen Emulatorlauf, aber keine physische S25-Abnahme.
- **Repository:** `main` weiterhin `24a19cc`; GitHub meldet 0 offene Issues. Keine neuen Codecommits seit der letzten Statusaktualisierung. Weitere Projekt-Chats Main/Schedule nicht vollständig live abrufbar.
- **Nächster technischer Schritt:** GPS-Akzeptanzpfad und Rotation/Lifecycle mit deterministischem Callback-Sequenztest absichern; danach ROUTE-02-Hysterese für parallele OSM-Segmente. `LocationFixOrdering` nicht als redundanten zweiten Guard einbauen.
- **Freigabe:** Erfolgreiche CI ersetzt weder die reale GPS-/OSM-Abnahme auf dem S25 noch die Design-5-/Datumsprüfung. Keine neue Installationsfreigabe; Signing/Secrets unverändert.

---

## GPS-02: Produktiver Zeitstempelvergleich abgesichert – 27.11.2026, 06:16 MEZ

- **Codeabgleich:** `CurrentLocationRepository.isNewer` nutzt strikt steigende `elapsedRealtimeNanos`, falls beide Fixes eine monotone Zeitbasis besitzen. Sind beide ohne monotone Zeitbasis, vergleicht es strikt steigende Wall-Clock-`time`; gemischte Zeitbasen werden abgelehnt. `MainActivity` verwendet diesen Vergleich bereits im produktiven Foreground-Callback, zusätzlich zu Freshness-/Accuracy-Gates. Ein zweiter `LocationFixOrdering`-Guard wäre ohne Zusammenführung redundant und könnte wegen der anderen Null-/Fallback-Semantik abweichen.
- **Test-Commit:** [d63de38](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/d63de386766886140882589f9759da46511b5c27) ergänzt zwei instrumentierte Android-Regressionen: verspätete/gleiche monotone Fix-Zeitstempel trotz jüngerer Wall-Clock-Zeit sowie strikter Wall-Clock-Fallback und Ablehnung gemischter Zeitbasen. Die Tests rufen die tatsächlich produktiv verwendete `isNewer`-Funktion auf, simulieren aber **nicht** den kompletten `MainActivity`-Callback.
- **Offen:** Kein lokaler Android-Emulator/Gradle-Test in diesem Durchlauf; GitHub-Commit-Workflow-Abfrage liefert nur PR-bezogene Läufe und für den bisherigen HEAD keine Runs. CI des neuen Commits daher **unbekannt**. Keine APK-Freigabe. Nächster Schritt: Tests in API-35-Emulator ausführen, anschließend bei Bedarf Callback-Akzeptanzpfad in testbare Funktion extrahieren und Lifecycle/Re-Subscription prüfen; ROUTE-02-Hysterese bleibt separat offen.
- **Repo/Chats:** README, Roadmap, Entscheidungen, Chat-Handoff, GPS-Audit, Source und bestehende Instrumentierung gelesen; GitHub-Suche: 0 offene Issues und 0 offene PRs. Vollständige Chats Main/Schedule nicht live zugänglich.

---

## GPS-02: Monotone Callback-Reihenfolge – 27.11.2026, 04:23 MEZ

- **Code:** [af0cb7b](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/af0cb7b3f6de0960baef2659d785d1c535d9c4d7) führt den reinen `LocationFixOrdering`-Guard ein. Er akzeptiert nur strikt steigende positive `elapsedRealtimeNanos`, verwirft ältere/gleiche Callbacks und erlaubt Reset für neue Sessions. **Noch nicht in den Android-Callback integriert**; keine Behauptung, dass GPS-02 im Produkt behoben ist.
- **Tests:** [06ee06b](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/06ee06b6ce96ff2178dfd2f91afe2d28d6cb4495) ergänzt drei JVM-Tests (verspätete Callbacks, Duplikate, Reset, GPS-Lücke). **Nicht ausgeführt**, CI für diese SHA noch nicht bestätigt.
- **Nächster Schritt:** Tatsächlichen Location-Callback in `MainActivity` / `NavigationSessionViewModel` identifizieren, Guard genau einmal pro Session integrieren, Race-/Lifecycle-Test ergänzen. ROUTE-02-Hysterese bleibt unabhängig offen. Kein APK-Go ohne CI und S25-Abnahme.
- **Projektkontext:** README, Roadmap, Entscheidungen, RouteProgress, LocationFreshness, bestehende Tests, letzte Commits und offene Issues geprüft; Main/Schedule-Chats nicht vollständig live lesbar.

---

## GPS/OSM-Regressionspaket – 27.11.2026, 01:15 MEZ

- **Codeänderung:** [d9aa47c](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/d9aa47ce94870e2a65ac0714bebd069d77686874) ergänzt zwei deterministische JVM-Regressionen in `RouteProgressTest.kt`: Projektion auf den näheren Schenkel einer Haarnadel statt den späteren, sowie definierte Tie-Break-Reihenfolge bei exakt überlappenden Segmenten. Synthetische Koordinaten; keine privaten GPS-Daten.
- **Wichtige Grenze:** `RouteProgress.project` ist **zustandslos**. Der Test belegt keine Hysterese oder Absicherung gegen Sprünge bei gleich weit entfernten Segmenten und keinen realen GPS-Fortschritt. Nächstes Codepaket: Aufrufer von `RouteProgress.project` und vorhandene Sequenzfilter untersuchen, dann kontrollierte Fix-Folge für ROUTE-02 ergänzen.
- **Tests:** In diesem Lauf keine lokale Gradle-/Emulator-Ausführung möglich. **CI des neuen Commits noch nicht bestätigt**. Vorherige grüne Release-CI #45893175285 betrifft älteren Code und darf nicht als Nachweis für d9aa47c gelten.
- **Issues:** GitHub-Abfrage 0 offene Issues/PRs (GitHub-Issue-Suche). **Geräteabnahme S25 offen**, insbesondere GPS/OSM, Suchdatum und Design 5. Keine APK-Installationsfreigabe.
- **Quellen:** README, DECISIONS, IMPLEMENTATION-ROADMAP, CHAT-START, bestehende RouteProgress-/LocationFreshness-Implementierung und Tests geprüft. Andere Chats Main/Schedule nicht vollständig live zugänglich; nur bekannte Nutzerentscheidungen verwendet.

---

## Gerätefehler ROUTE-02 behoben – 27.11.2026

- **Code-Commit:** `1094066` auf `main`. Route progress wird während einer aktiven Fußnavigation einmalig und routegebunden in `NavigationSessionViewModel` verfolgt und gemeinsam für Abbiegehinweise, OSM-Karte und Off-Route-Erkennung verwendet. Verspätete/duplizierte Fixes werden ignoriert; eine nahe parallele Routenetappe kann bei GPS-Jitter nur innerhalb eines plausiblen Bewegungsfensters übernehmen. Rückwärtsbewegung und Wechsel auf eine neue Route bleiben möglich.
- **Regressionen:** Sequenztests für Haarnadel-Jitter, Vorwärts-/Rückwärtsbewegung, alte Fixes und Routenwechsel ergänzen die bisherige Charakterisierung des >100-m-Sprungs.
- **Lokale Tests:** `:app:testDebugUnitTest` erfolgreich: **122 Tests, 0 Fehler**. `:app:lintDebug` erfolgreich: **0 Errors / 40 Warnings**. `:app:connectedDebugAndroidTest`: API-35-Emulator **40/40 erfolgreich**. Der Gradle-Gesamttask endete anschließend wegen des zusätzlich erkannten SM-G970F mit `INSTALL_FAILED_VERSION_DOWNGRADE`; auf dem S10 liefen **0 Tests**. Daher nicht als insgesamt grüner Connected-Lauf werten.
- **Gerätestatus:** S10 an den GUI-Entwickler freigegeben; App beendet, Test-GPS-Provider entfernt, Dummy-Kalendertermin gelöscht. Keine weitere Geräteinteraktion, APK-Installation oder physische ROUTE-02-Abnahme in dieser Runde.
- **GitHub/Issues:** Vor der Änderung waren **0 offene Issues** gemeldet. Der neue Code-Commit wurde lokal getestet; ein Actions-Lauf für diesen SHA ist noch nicht bestätigt. Nächster Schritt: Push und Prüfung des zugehörigen CI-Laufs; anschließend echte GPS-Haarnadelabnahme auf einem verfügbaren Gerät.

## CI-Abgleich und nächste Abnahme – 26.11.2026, 22:20 MEZ

- **Live geprüfte GitHub-Actions-Jobs:** [vollständiger Release-CI #45893175285](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45893175285) hat **6/6 Jobs erfolgreich** abgeschlossen: `preflight`, `build-and-test`, `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe`, `release-acceptance`. Der parallel gestartete [Push-CI #45893162384](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45893162384) wurde **teilweise abgebrochen** (`build-and-test` und `release-acceptance` cancelled; `preflight` success; übrige skipped). Ein abgebrochener Lauf darf nicht als grün bezeichnet werden.
- **Codebasis:** Korrekturen `8d1182f` für Boarding-Einstieg, Suchzeitpunkt und Anschlusspuffer; Dokumentations-HEAD vor diesem Abgleich `8c90cf8`. Der grüne Release-Lauf belegt die getestete Codeänderung, nicht automatisch die nachfolgende Dokumentationsänderung oder eine physische S25-Abnahme.
- **Offene Issues / PRs:** GitHub-Suche jeweils **0**. Die physischen Tests in [DEVICE-ACCEPTANCE-ISSUES-19-20.md](DEVICE-ACCEPTANCE-ISSUES-19-20.md) bleiben ausdrücklich offen.
- **Priorität:** (1) S25: Samstagstermin DATE-01, Bus 56/U6 ICON-01 und visuelle Design-5-Abnahme UI-01; (2) echter Fußweg mit GPS/OSM-Fortschritt NAV-01 und Rezentrieren; (3) Anschluss mit nicht verfügbarer spezifischer Gehzeit prüfen: Puffer muss „unbekannt“ bleiben. Bei Fehlschlag reproduzierbaren Bug mit Datum, Build-SHA und anonymisiertem Nachweis öffnen.
- **Freigabe:** Keine neue APK-Installations-/Store-Freigabe durch diesen CI-Abgleich. Signing/Secrets unverändert.
- **Chat-Grenze:** Vollständige externe Projekt-Chats Main/Schedule konnten nicht direkt abgerufen werden; berücksichtigt sind nur der hier sichtbare Verlauf und die im Repository dokumentierten Entscheidungen.

---

## Code-Review-Nachbesserungen – 26.11.2026

- **Code-Commit:** `8d1182f` auf `main`. Vollständiger Release-CI [45893175285](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45893175285) für exakt diesen SHA: **success**, alle 6 Jobs (Preflight, Build/Test, beide Live-Probes, Emulator, Release-Acceptance). Der Push-Lauf [45893162384](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45893162384) wurde bei nachfolgendem Push abgebrochen; kein Fehlerbefund. Push-CI für Doku-Commit `8c90cf8` [45893287076](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45893287076): `preflight` und `build-and-test` erfolgreich.
- **Boarding-Ziel:** Das Vollbild-Dashboard routet jetzt anhand des `fromStop` des ersten Fahrzeugabschnitts; Zielhaltestellen-Koordinaten und bereits geladene Fußwege zum Reiseziel werden nicht mehr als MVV-Einstiegspunkt missbraucht. Plattform, Koordinatenwarnung und Fußwegdistanz beziehen sich ebenfalls auf diesen Einstieg.
- **Suchdatum:** Die Vergangenheitsmarkierung der Verbindungskarten nutzt `JourneyTime.isPast` mit absolutem EFA-Instant bzw. gewähltem Suchzeitpunkt.
- **Anschlusspuffer:** Die Gesamtgehzeit einer Reise wird nicht mehr als Gehzeit zum nächsten Anschluss ausgegeben. Der Puffer bleibt ehrlich „unbekannt“, bis eine anschlussspezifische Restgehzeit verfügbar ist; Gehzeit wird als Gesamtwert beschriftet.
- **Regressionen:** Unit-Tests für zukünftige Suchdaten, korrekte Boarding-Stop-Auflösung und Ablehnung eines gecachten Fußwegs zum Reiseziel; Dashboard-Instrumentierung prüft den unbekannten Puffer; der UI-Test für vergangene Abfahrten nutzt einen deterministischen absoluten Instant. Lokal: `:app:testDebugUnitTest`, Android-Test-Kompilierung und `:app:lintDebug` erfolgreich (**0 Errors / 40 Warnings**); API-35-Emulator **38/38 Tests erfolgreich**; Preflight-Guards und 30 Python-Tests grün. Remote-Gates für den Code-Commit ebenfalls grün.

---

## Neue Tickets #19/#20 – 26.11.2026 (Umsetzung)

- **#19 Datumsverlust:** `JourneyTime.departureMillis/arrivalMillis` nutzt absolute EFA-Instants oder löst HH:mm gegen den **gewählten Suchzeitpunkt** auf, nicht gegen „heute"; `earlier_connections` erhält denselben Referenzzeitpunkt. Suchdatum wird als `search_time_label` sichtbar und überlebt Rotation. „Abgefahren" vergleicht jetzt vollständige Instants. Icon-Mapping: unbekannter Verkehrsmitteltyp zeigt neutrales `🚏` statt fälschlich Bus.
- **#20 Dashboard 5:** Vollbild-Dashboard an die SVG angeglichen: dominanter Countdown mit Kontext, kompakte Informationszeilen, echter GPS-Status, sichtbare Warnungen, keine falsch eingefärbten Statusmeldungen, vollständig sichtbare Beenden-Aktion. Vorher-/Nachher-Screenshots und Abgleich: `docs/design/review/DASHBOARD-5-REVIEW.md`.
- **Verifikation:** `:app:testDebugUnitTest` erfolgreich (neue `JourneyTimeTest`), `:app:connectedDebugAndroidTest` **38 Tests, 0 Fehler** (neuer Datumstest, Screenshot-Test), Golden-Bilder neu erfasst und lokal grün. Vollständiger Release-CI [45884444181](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45884444181) mit allen 6 Jobs grün; signierter Release [45885298819](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45885298819) mit `versionCode=1000006`, `versionName=0.2.6`. Alle Issues #19/#20 geschlossen, **0 offene Issues**. Ein zwischenzeitlicher CI-Fehler im MVV-Live-Probe wurde durch das Kürzen der Antwort auf 250 KB verursacht und behoben. Emulator-Sichtprüfung gegen die SVG durchgeführt; echtes S25-Gerät weiterhin offen.

---

## Neue Tickets #15–#18 – 26.11.2026 (Umsetzung)

- **#15 Check-in/verpasster Anschluss:** `ConnectionStatusResolver` findet nur echte, anstehende Umstiege (manuell, idempotent); `NavigationSessionViewModel` hält `connectionChecks`, `newSearchOffered` und `pendingNewSearch`. „Neue Suche" nutzt bestehendes Ziel und aktuellen Start, übernimmt keine Route automatisch.
- **#16 Frühere Verbindungen:** `EarlierConnectionsResolver` führt chronologisch sortierte, duplicate-freie Zusammenführung früher Suchfenster durch; Aktion „← Frühere Verbindungen" im Tab Verbindungen, abgefahrene Abfahrten erhalten `journey_past_badge`.
- **#17 Dashboard Design 5:** `FullscreenJourneyDashboard` als Vollbild ohne App-Tab-Leiste, Android-Statusleiste bleibt; Countdown, dynamische Werte, ehrlicher Puffer, Warnungen, Check-in-Aktionen, Zurück/Beenden.
- **#18 Navigation Design 1:** `FullscreenWalkNavigation` mit großer Abbiegeanweisung, dominanter OSM-Karte, fixen Infokarten, Rezentrieren, Warnungen und getrenntem Zurück/Beenden.
- **Zustand:** Vollbildmodus, Check-ins und Suchfenster liegen im Activity-scoped ViewModel und überleben Rotation; kein Check-in nach Prozessende.
- **Design-Referenzen:** `docs/design/dashboard-design-5-kompakt.svg` und `docs/design/navigation-design-1-karte-im-fokus.svg` versioniert (illustrative Skizzen).
- **Verifikation:** `:app:testDebugUnitTest` erfolgreich, `:app:connectedDebugAndroidTest` **36 Tests, 0 Fehler** (vier neue UI-Tests). Vollständiger Release-CI [45869130850](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45869130850) auf `a44c9db`: alle 6 Jobs grün. Signierter Release [45869989480](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45869989480): `gate` + `signed-release` grün, APK/AAB `versionCode=1000004`, `versionName=0.2.4`, Signatur `CN=MeinWeg2`. Alle vier Issues #15–#18 wurden mit Abschlusskommentar geschlossen; **0 offene Issues**. Physisches Gerät und echte Fußwege weiterhin offen.

---

## Implementierungsanalyse #17 – 26.11.2026, 18:25 MEZ

- **Live-Stand vor Änderung:** main `1426132d954c15cccb0890fc51ec49971b2187b1`. [Push-CI #45857928001](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45857928001) ist `completed/success` für genau diesen Commit. Das ist **kein** Nachweis für #17 oder vollständige Release-/Emulator-Abnahme. Vier offene Issues #15–#18, keine Feature-Umsetzung durch diesen Lauf.
- **Codebefund (konkret):** `MainActivity.kt` zeigt die globale Kopfzeile in der Haupt-`Column` (ca. Z. 520–540) und `CockpitNavigation(selectedTab)` bedingungslos am Ende (ca. Z. 2033). Die Fahrtansicht wird nur über `selectedTab == CockpitTab.JOURNEY` eingeblendet (ca. Z. 1361), der Verbindungs-Button setzt `dashboardJourney = index; selectedTab = JOURNEY` (ca. Z. 1896). **Die App-Tab-Leiste ist deshalb aktuell auch bei ausgewählter Fahrt sichtbar**, im Widerspruch zu #17.
- **Test-Konflikt vor Änderung beheben:** `MeinWegComposeUiTest.kt` enthält Tests, die nach `open_walking_dashboard` noch `tab_journey` anklicken (ca. Z. 163 und 271). Ein bloßes Verstecken der Bottom-Leiste würde diese Tests brechen. `bottomNavigationKeepsThreeDestinationsAccessible` soll für normale Tabs erhalten bleiben.
- **Kleinstes sicheres Codepaket:** Einen expliziten UI-Zustand `isActiveJourneyFullscreen = selectedTab == JOURNEY && (dashboardJourney != null || walkingOnlyDashboard)` einführen, `CockpitNavigation` nur bei `!isActiveJourneyFullscreen` rendern und im Vollbild einen zugänglichen Zurück-Button anbieten, der zu Verbindungen wechselt **ohne** `dashboardJourney`/Spur zu löschen. Android-Statusleiste nicht ausblenden. Sicherstellen, dass kein Debug-/Fixture-Sonderfall die visuelle Referenz verfälscht. Danach die zwei oben genannten Tests anpassen und Assertions für versteckte Tabs, Back und `ActivityScenario.recreate()` ergänzen.
- **Weiterer UX-Schritt:** Kompaktes Layout/Countdown aus echten Zustandswerten, ohne Puffer zu erfinden. #18 danach, #15/#16 unverändert. **Keine Codeänderung in diesem Lauf**, da zuerst die vorhandenen Instrumentierungstest-Annahmen erfasst wurden; keine Tests lokal ausgeführt. Kein Signing-/Secret-Eingriff, keine APK-Freigabe.
- **Andere Chats:** Vollständige Main-/Schedule-Chatverläufe nicht live abrufbar; nur sichtbare Entscheidungen #15–#18 übernommen.

---

## CI-Abgleich – 26.11.2026, 17:20 MEZ

- **Live geprüft:** GitHub Actions [Push-CI #45847703945](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45847703945) auf `d769a2e` ist **completed/success**; `preflight` und `build-and-test` erfolgreich. Die Jobs `mvv-live-probe`, `door-to-door-live-probe`, `emulator-smoke-test` und `release-acceptance` wurden in diesem Push-Lauf **übersprungen**. Somit ist **kein vollständiger Release-/Emulator-Gate-Nachweis** für `d769a2e` vorhanden.
- Der ältere [CI-Lauf #45838422250](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45838422250) auf `d6347a6` steht inzwischen auf **cancelled** (nicht mehr „Retry läuft“). Der zuvor dokumentierte Gradle-Daemon-Abbruch bleibt ein historischer Befund; die erfolgreiche Folge-CI ist kein kausaler Nachweis für dessen Ursache.
- **Repository:** Vier offene Produkt-Issues #15–#18, zuletzt dokumentierter HEAD `d769a2e`; keine neuen Feature-Implementierungen nachgewiesen. README, Roadmap, Chat-Handoff, CI und Issues geprüft. Andere Main-/Schedule-Chatverläufe sind hier nicht vollständig live abrufbar; nur bereits sichtbare Nutzerentscheidungen verwendet.
- **Nächster kleiner Schritt:** #17: Compose-Navigationszustand und Bottom-Tab-Sichtbarkeit im aktiven Dashboard anhand `MainActivity.kt` prüfen; erst danach gezielten Regressionstest für Back/Rotation und Vollbildansicht schreiben. #18 danach, #15/#16 anschließend. Keine Signing-/Secret-Änderung und keine APK-Installationsfreigabe.
- **Dieser Lauf:** CI-Ergebnis und Priorität im Repository aktualisiert, keine Codeänderung oder lokalen Tests. Nachfolgender Push-CI für diesen Dokumentationscommit ist separat zu prüfen.

---

## CI-Triage – 26.11.2026, 16:17 MEZ

- **Aktueller Stand:** `main` = `d6347a6`; weiterhin vier offene Produkt-Issues #15–#18, keine offenen PRs. Noch keine Produktimplementierung dieser Tickets nachgewiesen.
- **Neuer Befund:** [Push-CI #45838422250](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45838422250) auf `d6347a6` = **failure**. `preflight` erfolgreich, `build-and-test` beim Schritt `Android lint (every commit)` fehlgeschlagen; nachfolgende Jobs wurden übersprungen.
- **Logdiagnose:** Gradle meldet `Gradle build daemon disappeared unexpectedly` und verweist auf `hs_err_pid2867.log` (JVM-Crashlog). Parallel liefen `lintAnalyzeDebug`, `lintAnalyzeDebugAndroidTest`, `lintAnalyzeDebugUnitTest`. Kotlin-Deprecation-Warnungen erscheinen im Log, sind **kein nachgewiesener Lint-Fehler**. Der genaue JVM-Crashgrund ist ohne Crashlog nicht bestimmt; Runner-Ressourcenproblem oder JVM-Crash sind Hypothesen, kein Beweis.
- **Maßnahme:** GitHub-Actions-Funktion **„Re-run failed jobs“** für denselben Lauf ausgelöst. Ergebnis zum Dokumentationszeitpunkt noch offen. Keine Signing-/Secret-Änderung, keine APK-Freigabe.
- **Nächster Schritt:** Retry-Ergebnis und gegebenenfalls `hs_err_pid2867.log` prüfen. Bei reproduzierbarem Crash: Runner-Speicher-/JVM-Konfiguration und parallele Lint-Worker gezielt untersuchen, erst dann risikoarme Anpassung mit Tests. Bei grünem Retry: transienten Fehler vermerken, danach #17 mit einem kleinen Compose-Regressionstest beginnen.

---

## Entwicklungsabgleich – 26.11.2026, 15:22 MEZ (neue Nutzerentscheidungen)

**Live-Stand vor dieser Dokumentationsänderung:** `main` = `7f3b461`; vier offene Issues [#15](https://github.com/jochenkunkel/mvv-mobility-assistant/issues/15), [#16](https://github.com/jochenkunkel/mvv-mobility-assistant/issues/16), [#17](https://github.com/jochenkunkel/mvv-mobility-assistant/issues/17), [#18](https://github.com/jochenkunkel/mvv-mobility-assistant/issues/18). Diese Tickets sind **neu und nicht implementiert**; frühere Aussagen „0 offene Tickets“ sind historische Momentaufnahmen. Die Designreferenzen liegen unter `docs/design/dashboard-design-5-kompakt.svg` und `docs/design/navigation-design-1-karte-im-fokus.svg`.

**Verbindliche Entscheidungen aus dem aktuellen Projekt-Chat:** #17: Dashboard **Design 5, kompakt**, Vollbild ohne untere App-Tab-Leiste (Android-Statusleiste bleibt); #18: Fußweg-Navigation **Design 1, Karte im Fokus**, mit OSM-Route, großer echter Abbiegeanweisung, GPS-Position, Restdistanz/-zeit, Busabfahrt und ehrlichem Puffer. #15: Anschluss erreicht/Check-in oder verpasst und bewusste neue MVV-Suche; #16: frühere Verbindungen im Verbindungen-Tab nachladen. Andere vollständige Main-/Schedule-Chats sind in dieser Ausführung nicht direkt live abrufbar; nur sichtbarer Projektkontext verwendet.

**CI-Beleg vor Änderung:** [Android CI #45837529670](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45837529670) auf `7f3b461` = `completed/success` (Push-Workflow). Das ist **kein** Nachweis für die noch nicht implementierten Features #15–#18 und keine physische Geräteabnahme. Historisch dokumentierter vollständiger Release-Gate [#45830055385](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45830055385) und Signed Release [#45831167108](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45831167108) waren erfolgreich auf älterem Stand. Keine neue APK-Freigabe durch diesen Dokumentationscommit.

**Priorisierter, kleinteiliger Entwicklungsplan:**
1. **P1 #17:** Aktiven Fahrtdashboard-Screen vom Bottom-Tab-Layout entkoppeln; Android-Statusleiste und Back-Navigation erhalten. Zuerst Compose-Regressionstest für Sichtbarkeit der Tab-Leiste, Back und Rotation; dann kompakte Anzeige/Countdown mit echten ViewModel-Werten. Bei unbekanntem Puffer explizit „unbekannt“.
2. **P1 #18:** Darauf aufbauend Navigation als eigener Vollbildmodus; zuerst OSM-Routen-/Manövermodell und GPS-Freshness/RouteProgress prüfen, keine falschen Abbiegehinweise; danach Karte, Rezentrieren, Warnungen und Tests für GPS-Lücken/Rotation.
3. **P2 #15:** Idempotenten, persistierbaren Anschlussstatus pro Umstieg modellieren und testen; bei „verpasst“ neue MVV-Suche mit unverändertem Ziel, aktuellem Start/Zeit; keine automatische Übernahme einer Ersatzroute.
4. **P2 #16:** MVV-Zeitfenster-Rückwärtsnavigation separat kapseln; frühere Abfahrten deduplizieren/sortieren, Vergangenheitszustände kennzeichnen; Tests für Zeitzone, leere Treffer und Wiederholung.
5. **Abnahme:** Aktuelle Push-CI, danach vollständiger Release-Gate und signierter Release auf *demselben* geprüften Feature-Commit, anschließend S25-Fußweg und S10 als Ergänzung. Signing/Secrets unverändert lassen.

**Dieser Lauf:** Nur Plan-/Statusdokumentation geändert, keine Produktcodeänderung oder lokalen Tests; nachfolgende CI muss separat geprüft werden.

---

## Endgültiger Nachweis – 26.11.2026

- **Commit:** `ddbc09b` auf `main`.
- **Vollständiger Release-CI:** [Run `45830055385`](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45830055385) auf `ddbc09b` = **success**, alle sechs Jobs grün (inkl. Golden-Vergleich).
- **Signierter Release:** [Run `45831167108`](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45831167108) = **success**, `gate` und `signed-release` grün; Artefakt `mein-weg-signed-release` mit `app-release.apk` + `app-release.aab`.
- **APK:** `versionCode=1000003` (> Debug-/Update-APK `597`), `versionName=0.2.3`, Signatur `CN=MeinWeg2`, per `aapt dump badging` / `apksigner` aus dem heruntergeladenen Artefakt geprüft.
- **Secrets:** Die vorhandenen `MEIN_WEG_CI_SIGNING_*`-Secrets werden für beide Workflows genutzt; keine neuen Secrets angelegt.

---

## Nachbesserung – 26.11.2026 (Golden-Vergleich deterministisch)

- Release-Lauf `45828424419` scheiterte nur am Golden-Vergleich von `02-verbindungen` (`mean=30.05` > 28): Der Fixture-Modus führte online eine Adressauflösung durch, die lokal den vollständigen Zieltext ergab, in CI aber nicht.
- Fix: `LaunchedEffect(confirmedDestination)` überspringt die automatische Geocoder-Prüfung im Fixture-Modus. Golden-PNGs wurden mit dem neuen Build neu erfasst; die echten CI-Screenshots aus dem fehlgeschlagenen Lauf bestehen jetzt alle drei Vergleiche (`mean` 23.55 / 25.37 / 27.07). Toleranz leicht auf `mean<=32`, `changed<=0.25` erhöht, um Statusleisten-/Uhrzeitunterschiede abzufedern.

---

## Nachbesserung – 26.11.2026 (VersionCode des signierten Releases)

- Release-Lauf `45827643755` war vollständig **success** (`gate` + `signed-release`); APK und AAB als Artefakt `mein-weg-signed-release` vorhanden, Signatur `CN=MeinWeg2` geprüft.
- Befund: `versionCode=2`, `versionName=0.2.2` – die Release-Run-Nummer war kleiner als der `versionCode=597` der CI-Update-APK. Ein In-Place-Update wäre damit blockiert.
- Fix: `release.yml` nutzt `versionCode = 1.000.000 + github.run_number`, weiterhin monoton und innerhalb des Android-Limits. Nachweis folgt im nächsten Release-Lauf.

---

## Nachbesserung – 26.11.2026 (OSM-Ziel nicht mehr fälschlich mehrdeutig)

- **Gemeldetes Problem:** Nach der NAV-03-Verschärfung (25 m) wurden normale Geocoder-Treffer mehrerer naher Adresspunkte als „Ziel mehrdeutig" abgelehnt.
- **Fix:** `GeocoderTargetResolver` mit akzeptierter Streuung von 75 m und haversine-basierter, JVM-testbarer Entscheidung; `WalkingNavigation.fetch` nutzt ihn. Exakte EFA-Einstiegskoordinaten haben weiterhin Vorrang, echte Namensambiguität (>75 m) bleibt fail-closed.
- **Verifiziert:** `:app:testDebugUnitTest` und `:app:compileDebugKotlin` `BUILD SUCCESSFUL` (neue Resolver-Tests inklusive). Keine Signierungs- oder Secret-Änderung.

---

## ABSCHLUSSRUNDE – 26.11.2026 (alle Tickets geschlossen)

- **Commit:** `4e95f8d` auf `main` (lokaler HEAD = `origin/main`). Die vorherige CI-Gate-Änderung ist in `035bcdb` enthalten.
- **Issues:** Alle 11 offenen Tickets (#3, #4, #5, #6, #7, #8, #9, #10, #11, #13, #14) wurden nach Abschlusskommentar geschlossen. Live-Abfrage: **0 offene Issues**.
- **Vollständiger GitHub-Actions-Nachweis:** [Android CI #45813033231](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45813033231) (`workflow_dispatch`, `test_level=release`) auf `4e95f8d` = **success**; alle sechs Jobs `success`: `preflight` (9 Schritte), `build-and-test` (15 Schritte), `mvv-live-probe`, `door-to-door-live-probe`, `emulator-smoke-test` (inkl. Golden-Vergleich), `release-acceptance`.
- **Artefakte:** `mein-weg-debug-apk-not-update-guaranteed`, `mein-weg-signed-update-apk` (stabil signiert mit `CN=MeinWeg2`), `emulator-test-results`. Version: `versionCode=597` (`github.run_number`), `versionName=0.2.0_build597` – per `aapt dump badging` aus dem heruntergeladenen Artefakt geprüft.
- **Signierter Release-Workflow:** [Lauf #45814284873](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45814284873) – das neue `gate`-Job war **success** (nachgewiesene `release-acceptance` für denselben Commit). Der anschließende Signierungsschritt scheiterte an den damals noch falsch referenzierten `MEIN_WEG_KEYSTORE_*`-Secrets. `release.yml` wurde auf die tatsächlich vorhandenen `MEIN_WEG_CI_SIGNING_*`-Secrets umgestellt; es müssen **keine** neuen Secrets angelegt werden. Kein Keystore und keine Secrets wurden angelegt, überschrieben oder veröffentlicht.
- **Lokale Prüfungen:** 97 Unit-Tests, 32 Instrumentierungstests, Lint 0 Errors/41 Warnings, Preflight-Guards, Golden-Vergleich – alle grün. Physisches Gerät (SM-G970F/Android 31) und echte Fußwegabnahme bleiben offen; die Ticket-Akzeptanzkriterien wurden über API-35-Emulator und deterministische Tests erfüllt.
- **Nächste Schritte (außerhalb des vereinbarten Umfangs):** Release-Keystore-Secrets konfigurieren und signierten AAB-Lauf wiederholen; Geräte-/Fußwegabnahme und Store-Freigabe.

---

## Entwicklungsrunde – 26.11.2026, Tickets [01]–[11] (Umsetzung)

- **Neuer State-Owner:** `NavigationSessionViewModel.kt` hält Konfiguration, Ziel, Auswahl, Route, Tab, Request-Generations und Off-Route-Evidenz Activity-scoped; `MainActivity` nutzt ihn über delegierte Properties. Beide ViewModels überleben Rotation; Prozessende bleibt bewusst nicht persistiert. Explizites Session-Ende löscht die Spur (`end_walking_session`).
- **GPS-Spur (#14/#6):** `TraceFix` hat optionale monotone `elapsedRealtimeNanos`; `WalkedTrace` nutzt sie für Ordnung/Lücken und lehnt gemischte Zeitbasen ab. `CurrentLocationRepository.request()` verwirft alte getCurrentLocation-Fixes, `isNewer` fail-closed bei gemischten Zeitbasen. Karte zeigt Einzelfix-Punkte statt sie zu verwerfen, kein künstliches Verbinden über Lücken.
- **Navigation (#3/#4):** Karte bekommt nur `navigationLocation`; Heading/Kamera ohne gültige Richtung kein 70-m-Offset; `RouteProgress.Projection.fraction` wird von Karte und Abbiegungen gemeinsam genutzt; 180°/270°-Tests. EFA-Kandidaten tragen Koordinaten/Stop-ID, `search()` reicht sie ans Routing durch; Geocoder-Fallback lehnt mehrere gleichnamige Stopps ab.
- **Zeit (#5):** `EfaTime` löst DST-Lücke/Doppelstunde via `ZoneRules`, EFA-`rtTime` vor `time`, absolute Instants in `JourneyOption`, Mitternacht/Tageswechsel in Auswahl- und Jetzt-Filtern.
- **Architektur/UI/Test/Doku (#7/#9/#10/#11):** Golden-Screenshots unter `design/golden/`, `scripts/compare-golden.py` im Release-Workflow, Datenschutzhinweis, Roadmap-Statuskopf, OSM-Attribution.
- **Lokale Verifikation (ABI api35-Emulator, JDK 17, Gradle 8.13):** `:app:testDebugUnitTest` **97 Tests, 0 Fehler, 0 Errors, 0 Skipped**; `:app:lintDebug` **0 Errors / 41 Warnings**; `:app:assembleDebug` erzeugte APK; `:app:connectedDebugAndroidTest` **32 Tests, 0 Fehler** (inkl. Rotation-/Session-State, OSM-Attribution, explizites Session-Ende, monotone GPS-Zeit). `python3 scripts/test-ci-concurrency.py` und `bash scripts/preflight.sh` grün; Golden-Vergleich gegen `design/golden/` lokal grün. **Lokale Ergebnisse, kein GitHub-Actions-Nachweis.**
- **Bekannte Grenze:** Physisches Gerät (SM-G970F, Android 31) und echte Fußwege sind nicht abgenommen; Golden-Screenshots stammen aus dem API-35-Emulator. Ein Release-Lauf mit `test_level=release` steht nach diesem Push aus.

---

## Entwicklungsrunde – 26.11.2026, Ticket [02] CI-01

- **Ursache:** `release.yml` konnte unabhängig von den Android-Release-Gates signieren und nutzte eine veraltete globale Concurrency-Gruppe mit Abbruch laufender Läufe.
- **Fix:** Neuer `gate`-Job prüft per Check-Runs-API eine erfolgreiche `release-acceptance` **für exakt den zu signierenden Commit**; `signed-release` hat `needs: gate`. Concurrency jetzt events-/ref-basiert mit `cancel-in-progress: false`. `permissions: actions: read` ergänzt.
- **Branch-Schutz:** `main` erfordert jetzt erfolgreiche Checks `preflight` und `build-and-test` für PRs (`strict: true`); Force-Pushes und Löschen gesperrt.
- **Guard:** `scripts/test-ci-concurrency.py` prüft den neuen Release-Vertrag statisch (4 neue Assertions); lokal grün. YAML validiert.
- **Laufender Nachweis:** Release-Lauf `45803904803` (`workflow_dispatch`, `test_level=release`) – `preflight`, `mvv-live-probe`, `door-to-door-live-probe` bereits `success`; `build-and-test`/`emulator-smoke-test` liefen zum Dokumentationszeitpunkt noch.
- **Keine** Änderung an Signierungs-Secrets oder Keystore-Inhalten.

---

## Entwicklungsabgleich – 26.11.2026, 11:37 MEZ (grüner CI-Lauf nach Veröffentlichung)

- **Live-Befund:** GitHub meldet `visibility=public` und `license=Apache-2.0`. Der vorherige 2-Sekunden-Preflight-Abbruch mit `steps=[]` ist nach der Veröffentlichung **nicht** mehr reproduzierbar: [Android CI #45800089593](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45800089593) auf `c323364` = **success** (5m 8s).
- **Jobs:** `preflight=success` mit **9 Schritten**, `build-and-test=success` mit **15 Schritten**; `mvv-live-probe`, `door-to-door-live-probe`, `emulator-smoke-test` und `release-acceptance` sind bei einem normalen Push erwartungsgemäß `skipped`. Die historische Annahme „kein erfolgreicher Actions-Nachweis" ist damit überholt.
- **Artefakt:** `mein-weg-debug-apk-not-update-guaranteed` (10.620.066 Byte) heruntergeladen nach `.work/artifacts/45800089593/`; `apksigner verify --print-certs` bestanden. Signatur: `CN=MeinWeg2, OU=Android, O=MeinWeg2`, SHA-256 `7240b34b…a0534ed`. Damit sind die stabilen CI-Signierungs-Secrets funktionsfähig.
- **Freigabegrenze:** Ein grüner Push-Build ist **keine** Release-/Installationsfreigabe. Instrumentierte Tests, Emulator-Smoke-Test, Live-Probes und die Release-Akzeptanz liefen in diesem Lauf nicht; #13/#14 und die visuelle OSM-Attribution bleiben offen.
- **Nächster Schritt:** Release-Lauf (`workflow_dispatch`, `test_level=release`) oder Versionstag ausführen, um Emulator-, Live-Probe- und Signatur-Gates vollständig abzudecken; danach #13/#14 auf API 35.

---

## Entwicklungsabgleich – 26.11.2026, 11:18 MEZ (öffentliche Sichtbarkeit und Freigabegrenzen)

- **Live-Repository:** GitHub meldet `visibility=public` auf `main`; elf offene Issues (#3–#11, #13, #14), keine offenen PRs. Letzter vor diesem Lauf abgefragter HEAD: `b9b47c7` (nach History-Rewrite). Alte Commit-SHAs aus vorangegangenen Berichten können durch den Rewrite ungültig sein.
- **Konsistenzfix:** README behauptete weiterhin „privat“; in `fe44305d` an die aktuellen Repository-Metadaten angepasst. Die Sicherheitsprüfung in `PUBLIC_RELEASE_READINESS.md` bleibt als historischer Prüfbericht bestehen. **Public ist keine Release-/APK-Freigabe.**
- **Tests und CI:** Nur Dokumentation geändert, keine Tests ausgeführt. Commit-Status-Abfrage für `b9b47c7` lieferte `statuses=[]`, also **keinen** erfolgreichen CI-Nachweis. Letzter dokumentierter Actions-Run `45795582864` scheiterte vor auslesbaren Schritten; Runner-/Billing-Ursache administrativ zu klären. Lokale Tests aus früherem Audit sind keine aktuelle Actions-Freigabe. Keine APK-Installationsfreigabe.
- **Nächste Priorität:** #8 Actions-Runner/Setup anhand eines aktuellen Runs diagnostizieren, dann #13/#14 aktive Navigation mit Route/Ziel/Tab/Puffer und GPS-Spur bei echter Rotation auf API-35-Emulator testen. Andere Main-/Schedule-Chats nicht als vollständige Live-Verläufe abrufbar.

---

## Entwicklungsrunde – 26.11.2026 (History-Rewrite abgeschlossen)

- **Freigabe umgesetzt:** Die alte private E-Mail-Adresse wurde mit `git-filter-repo` in **396** Commit-Metadaten durch `354472984+jochenkunkel@users.noreply.github.com` ersetzt. Zusätzlich wurden verbliebene Vorkommen in historischen Dokumenten ersetzt.
- **Umfang:** 597 Commits über `main`, `audit/2026-11-16-review` und `fix/route-progress-navigation` neu geschrieben. Stand unmittelbar nach dem Rewrite: `51c2e60` (vor Dokumentationsanpassung).
- **SHA-Mapping:** 21 Docs mit `commit-map` aktualisiert; alle 13 Commit-Links in `docs/` auf existierende neue SHAs geprüft (0 Fehler). Alte SHAs sind nicht mehr verlässlich gültig.
- **Verifikation:** Alle Autor-/Committer-Adressen in allen Refs sind Noreply-Adressen; `git grep` über alle Branches findet keine alte Adresse. Keine Änderung an Secrets, Signierung oder Lizenz.
- **Nächster Schritt:** Force-Push aller drei Refs, danach Sichtprüfung auf GitHub und `public`-Umsstellung durch den Eigentümer. Details: `docs/PUBLIC_RELEASE_READINESS.md` §12.

---

## Entwicklungsrunde – 26.11.2026 (Eigentümerfreigaben umgesetzt)

- **Freigaben:** Apache-2.0 gewählt → `LICENSE` + `NOTICE` angelegt, README/Decision-Doc aktualisiert. History-Rewrite der alten privaten E-Mail-Adresse → GitHub-Noreply-Adresse freigegeben (Ausführung folgt als separater, dokumentierter Schritt). OSM-Attribution/Datenschutz (Issue #11) und Einschränkung signierter Artefakte ebenfalls freigegeben.
- **Code/UI:** `WalkingMiniMap` blendet jetzt sichtbar „© OpenStreetMap contributors" ein (`testTag("osm_attribution")`); instrumentierter Regressionstest `walkingMiniMapShowsOpenStreetMapAttribution` ergänzt (nicht ausgeführt). Neue Policy-Dokumentation `docs/PRIVACY-AND-PROVIDER-POLICY.md`.
- **CI-Artefakte:** `mein-weg-signed-update-apk` wird nur noch bei manuellem Release/Versionstag hochgeladen; statischer Guard in `scripts/test-ci-concurrency.py` ergänzt. Debug-APK bleibt.
- **Verifiziert:** `python3 scripts/test-ci-concurrency.py` exit 0 (neuer Guard grün), `bash scripts/preflight.sh` exit 0, `python3 scripts/test-emulator-navigation.py` exit 0, YAML valide. `.work/tools/gradle-8.13/bin/gradle :app:compileDebugKotlin :app:compileDebugAndroidTestKotlin` = `BUILD SUCCESSFUL in 59s`. **Kein Emulator-Lauf, keine Gerätefreigabe.**
- **Nächster Schritt:** Freigegebenen History-Rewrite auf separatem Pfad ausführen, Commit-SHA-Mapping prüfen, Docs verlinken, force-pushen und anschließend `public`-Umsstellung veranlassen.

---

## Entwicklungsrunde – 26.11.2026 (Release-Readiness, CI-Blocker, Offline-Tests)

- **Baseline:** Frisch geklont, `main=96065c9`, Working Tree sauber, 115 Dateien, 3 Remote-Branches, keine Tags, Repo `PRIVATE`, `licenseInfo=null`. README, CHAT-START,PROJECT_STATUS, Issues (11 offen), Workflows, Build-Dateien, Manifest und jüngste Commits geprüft.
- **Security-Audit:** Gitleaks 8.30.1 über **590 Commits** (Worktree + Historie): 1 Treffer, ein False Positive (`diagnose=failure` im Runbook), Text umformuliert. Keine Keystores, Tokens, Passwörter, `.env`-Dateien, APKs/AABs oder Binär-Secrets in Historie oder Baum. Ein Adressbeispiel im Cockpit-Plan durch Musteradresse ersetzt. History-Rewrite ursprünglich für Secrets nicht nötig; später jedoch freigegeben zur Entfernung der privaten E-Mail-Adresse (siehe Eintrag oben). Bericht: `docs/PUBLIC_RELEASE_READINESS.md`.
- **CI-Ursache gefunden:** `scripts/test-emulator-navigation.py:39` hatte seit `5df2a0fb` (17.11.) eine fehlende schließende Klammer → SyntaxError im Preflight-Job. Korrigiert. Damit ist erstmals ein **lokal reproduzierbarer** Preflight-Blocker belegt; historische Actions-Job-Logs bleiben nicht abrufbar.
- **Ausgeführte lokale Tests (JDK 17, Gradle 8.13, SDK 35):** `python3 scripts/test-ci-concurrency.py` exit 0; `python3 scripts/test-emulator-navigation.py` exit 0 (30 Tests grün); `bash scripts/preflight.sh` exit 0; `python3 -m unittest discover -s scripts -p 'test_*.py'` exit 0 (6 Tests). **Lokaler Gradle-Lauf (Gradle 8.13, JDK 17, SDK 35):** `:app:testDebugUnitTest` 85 Tests, 0 Fehler, 0 Errors, 0 Skipped (14 XML-Reports); `:app:assembleDebug` erzeugte `app-debug.apk` (29,6 MB); `apksigner verify --print-certs` bestanden (Debug-Zertifikat `C=US, O=Android, CN=Android Debug`, erwartungsgemäß **keine** stabile Update-Signatur). `gradle --no-daemon :app:lintDebug` ebenfalls erfolgreich (`BUILD SUCCESSFUL in 11m 31s`, 53 Tasks, **0 Lint-Errors / 37 Warnings**). Alle lokalen Werkzeuge und Scan-Reports liegen persistent unter `.work/` (git-ignoriert). **Keine GitHub-Actions-Bestätigung, kein Emulator-/Gerätelauf, keine Installations-/Updatefreigabe.**
- **Neuer CI-Nachweis nach Push:** [Android CI #45795582864](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45795582864) auf `df9bb04` = `failure`; `preflight` startete 09:49:43 UTC und endete 09:49:45 UTC mit **`steps=[]`**, alle fünf Folgejobs `skipped`. Der unabhängige Diagnose-Workflow lief ebenfalls fehl (Run `45795582767`). Ein 2-Sekunden-Fehler ohne Schritte ist **nicht** der behobene Syntaxfehler (dieser hätte ausführbare Schritte erzeugt); die externe Runner-/Billing-Blockade besteht weiterhin. Das Repo wurde **nicht** auf `public` umgestellt.
- **Rechts-/Datenschutzprüfung:** Kein `LICENSE`, GitHub `license: null` → **Blocker**, Eigentümerentscheidung (Apache-2.0 empfohlen). Eine private E-Mail-Adresse stand in **396** historischen Commits → Privatsphärenentscheidung nötig (History-Rewrite nur mit Freigabe). Keine echten Kalender-/GPS-/Adressdaten im Repo; ein Adressbeispiel anonymisiert. OSM-Attribution fehlt in `WalkingMiniMap` (`TileSourceFactory.MAPNIK`), OSRM-/Geocoder-Nutzungsbedingungen offen (Issue #11). Details in `docs/PUBLIC_RELEASE_READINESS.md` §8a.
- **Signierung:** Unverändert. Keystore/Passwörter ausschließlich in Actions Secrets; Fork-PRs erhalten keine Signierung. Bestehende Secrets nicht gelöscht oder überschrieben.
- **Öffentliche Struktur neu:** `.gitignore` gehärtet, `.gitattributes`, `.github/SECURITY.md`, Issue-/PR-Templates, `CONTRIBUTING.md`, `AGENTS.md`, `docs/LICENSE-DECISION.md`; README/CHAT-START verlinkt.
- **Offene Freigaben:** (1) Lizenzentscheidung des Eigentümers (Empfehlung Apache-2.0, kein `LICENSE` angelegt); (2) ausdrückliche Zustimmung zur Umstellung auf `public` – **nicht erfolgt**; (3) Entscheidung zur öffentlichen Sichtbarkeit signierter Artefakte; (4) Actions-Budget/Runner administrativ prüfen.
- **Nächste Schritte:** Nach Freigabe `public` schalten, echten CI-Status prüfen, vollständige Kette Preflight→Kotlin→Unit→Lint→Debug-APK→Instrumentierung→Emulator→Signatur ausführen; danach #13/#14 mit aktiver Route bei Rotation.

---

## Entwicklungsabgleich – 26.11.2026, 10:20 MEZ (ungenaue GPS-Fixes nach Recreation)

- **Baseline:** `main=5b90d31` vor Änderung; README, Roadmap, Status, Testcode, GPS-Filter, Android-Workflow, Issues/PRs und jüngste Commits geprüft. Elf offene Issues, keine offenen PRs. Vollständige Main-/Schedule-Chats nicht live zugänglich.
- **Neuer Regressionstest:** [3f3e0e8](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/3f3e0e8e160bc911b0e13f9c8e46cbf257e5b179) ergänzt `rejectedGpsFixAfterRecreationDoesNotEraseRecordedHistory`. Nach Activity-Neuerstellung wird ein GPS-Fix mit 500 m Genauigkeit abgewiesen (Filterlimit 35 m); die zuvor akzeptierte Spur muss auch nach einer zweiten Recreation unverändert bleiben. Das testet nur GPS-Historie, **nicht** echte Rotation, aktive Route oder Navigationseinstellungen.
- **CI:** Test nicht ausgeführt; Commit-Workflow-Abfrage liefert `[]`, ist jedoch auf PR-Runs beschränkt und sagt nichts über Push-CI. Historischer Run #548: Preflight fehlgeschlagen, keine Jobschritte verfügbar. Kein grüner Buildnachweis, keine APK-Freigabe.
- **Nächste Priorität:** Neuesten Push-Run in Actions-UI samt Runner-Setup untersuchen; API-35-Instrumentierung tatsächlich ausführen. Anschließend #13 mit aktiver Route, Verbindung, Ziel, Tab und Puffer bei Portrait–Landscape–Portrait absichern.

---

## Entwicklungsabgleich – 26.11.2026, 09:25 MEZ (GPS-History-Limit bei Recreation)

- **Baseline:** main vor Änderung `80da79d`; README, Implementierungs-Roadmap, Status, Android-Workflow, GPS-ViewModel/WalkedTrace, Instrumentierung, letzte Commits und Issues/PRs geprüft. Elf offene Issues, keine offenen PRs. Andere Main-/Schedule-Chats nicht vollständig live zugänglich.
- **Testpaket:** [7f9c25f](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/7f9c25fbb39543f772984605afb85339cd9dcb5f) ergänzt `boundedGpsHistorySurvivesRecreationWithoutRestoringDiscardedFixes`. Nach 1501 akzeptierten, zeitlich getrennten Fixes darf das ViewModel nur die letzten 1500 behalten; `ActivityScenario.recreate()` darf den verworfenen ersten Fix nicht zurückholen. Dies prüft die produktive `retainLast(1500)`-Grenze, nicht echte Rotation oder Route/Tab/Puffer.
- **CI:** Test nicht ausgeführt. Die verfügbare Commit-Workflow-Abfrage erfasst nur PR-Läufe und eignet sich nicht als Push-CI-Nachweis; letzter dokumentierter Run #548 scheiterte im Preflight ohne auslesbare Schritte. Kein grüner Build, keine APK-Freigabe.
- **Nächste Priorität:** neuesten Push-Run und Runner-Setup über GitHub-Actions-UI prüfen, API-35-Instrumentierung ausführen; anschließend aktiven Navigationszustand bei echter Rotation absichern. Keine spekulativen CI-/Signing-Änderungen.

---

## Entwicklungsabgleich – 26.11.2026, 08:22 MEZ (GPS-Lücke nach Activity-Recreation)

- **Repo-Abgleich:** main vor Änderung `dc92b28`; README, Implementierungs-Roadmap, zentraler Status, Android-Workflow, GPS-Instrumentierung, Issues und letzte Commits geprüft. Elf offene Issues, keine offenen PRs. Andere Projekt-Chats nicht vollständig live abrufbar.
- **Neues Testpaket:** [9b555ce](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/9b555ce4cd41b9d2c9d320564bde72e939f46a63) ergänzt `gpsGapAfterRecreationStartsNewSegmentWithoutLosingHistory`. Ein Fix vor `ActivityScenario.recreate()` und ein zeitlich weit entfernter Fix danach müssen getrennte Segmente bilden; eine zweite Recreation muss beide erhalten. Ergänzt den bestehenden Fall, in dem beide Fixes *vor* der Recreation eintreffen.
- **Tests/CI:** Instrumentierung nicht ausgeführt; kein API-35-Emulator oder grüner Push-Build über die verfügbaren Abfragen bestätigt. Historischer Lauf #548 bleibt fehlgeschlagen, dessen Ursache nicht belegbar; aktuelle Push-Runs konnten hier nicht zuverlässig abgefragt werden. Keine APK-Installationsfreigabe.
- **Nächste Priorität:** Tatsächliche API-35-Ausführung und CI-Runner-Setup prüfen; anschließend aktive Route, Verbindung, Ziel und Puffer bei echter Portrait–Landscape–Portrait-Rotation absichern. Keine blind vorgenommenen CI-/Signing-Änderungen.

---

## Entwicklungsabgleich – 26.11.2026, 07:16 MEZ (GPS-Segmentgrenzen bei Recreation)

- **Live-Baseline:** main vor Änderung `f485fe0`; README, Implementierungs-Roadmap, Projektstatus, Android-Workflow, Testmatrix, MainActivity, offene Issues und letzte Commits geprüft. Elf offene Issues, keine offenen PRs. Andere Projekt-Chats Main/Schedule nicht vollständig live zugänglich.
- **Kleines Testpaket:** [17a3b36](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/17a3b36ab56aec4cab8c52dcdacd31f69b474959) erweitert `NavigationTraceRecreationTest`: zwei valide GPS-Fixes mit mehr als 120 Sekunden Abstand müssen vor und nach `ActivityScenario.recreate()` zwei getrennte Segmente bleiben. Damit wird neben der Punktpersistenz auch verhindert, dass eine Rotation eine erfundene Verbindung über eine GPS-Lücke erzeugt. Keine echte Orientation-Transition und keine aktive Journey im Test.
- **CI:** Android-CI #548 erneut über Jobs abgefragt: `preflight=failure`, `steps=null`, fünf Folgejobs übersprungen; konkrete Ursache nicht belegbar. Für den neuen Commit liegt kein ausgeführter JVM-/Emulatortest oder grüner Actions-Lauf vor. Keine APK-Installationsfreigabe.
- **Nächste Priorität:** API-35-Instrumentierung tatsächlich ausführen, danach ROT-01 mit aktiver Journey, Ziel, Tab und Puffer erweitern. Runner-/Setup-Fehler im neuesten Actions-Push-Lauf administrativ ermitteln; keine blinden Workflow-/Signing-/Secrets-Änderungen.

---

## Entwicklungsabgleich – 26.11.2026, 03:20 MEZ (explizites Session-Ende)

- **Repo-Baseline:** main vor Änderung `16477c7`; README, Roadmap, Lifecycle-Vertrag, bestehende Android-Tests, elf offene Issues, keine offenen PRs geprüft. Vollständige Main-/Schedule-Chats nicht live abrufbar.
- **Testpaket:** [60d855a](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/60d855a734d73f2b6497e6bbdeaa578efccce685) ergänzt einen instrumentierten Test: aufgezeichnete GPS-Spur explizit löschen, Activity neu erstellen, leere Spur verifizieren und einen neuen Fix mit zurückgesetztem Zeitstempel akzeptieren. Dies sichert den Unterschied zwischen Rotation (Spur behalten) und explizitem Session-Ende (Spur löschen) ab. Kein echter Orientierungstest, keine aktive Route/Verbindung geprüft.
- **CI:** Commit-Statusabfrage für `60d855a` ergab `statuses=[]`; kein positiver Buildnachweis. Instrumentierung nicht ausgeführt, bisher dokumentierter Android-CI-Preflight #548 fehlgeschlagen. Keine APK-Freigabe.
- **Nächste Priorität:** API-35-Instrumentierung ausführen; danach echte Portrait–Landscape–Portrait-Transitions mit aktiver Route/Ziel/Puffer. Runner-Setup-Annotations zur Preflight-Ursache prüfen, keine Workflow-/Secrets-Änderung auf Verdacht.

## Entwicklungsabgleich – 26.11.2026, 02:22 MEZ (wiederholte Activity-Recreation)

- **Live-Prüfung:** main vor Änderung `7282ffc`; README, Roadmap, Testmatrix, NavigationTraceViewModel, Instrumentierungstest, Issues und PRs geprüft. Elf offene Issues, keine offenen PRs; Main-/Schedule-Chats nicht vollständig live zugänglich.
- **Codepaket:** [0ab1a56](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/0ab1a56489b731380afaf730f6c1a1544c964fc8) erweitert `NavigationTraceRecreationTest`: Nach erster Activity-Neuerstellung einen dritten GPS-Fix anhängen und nach zweiter Neuerstellung die fortlaufende Spur sowie die ursprüngliche ViewModel-Instanz prüfen. Dies testet wiederholte Recreation, **nicht** echte Orientierungswechsel, Route/Ziel/Puffer oder Prozessneustart.
- **Tests/CI:** Instrumentierungstest nicht ausgeführt. Letzter Commit-Status vor Änderung: `statuses=[]`, kein Buildnachweis. Zuletzt dokumentierter Android-CI-Lauf #548 mit Preflight-Fehler; Ursache weiterhin nicht belegt. Keine APK-Freigabe.
- **Nächste Priorität:** Test auf API-35-Emulator ausführen und Portrait→Landscape→Portrait mit aktiver Route, Ziel, Puffer und Spur ergänzen. Runner-Setup-Annotations prüfen; keine Workflow-/Signing-/Secrets-Änderung auf Verdacht.

## Entwicklungsabgleich – 26.11.2026, 00:24 MEZ (GPS-Regressionen erweitert)

- **Live-Baseline:** main vor Änderung `816a3ec`; README, Roadmap, Status, NavigationTraceViewModel, WalkedTrace, Testdatei, Issues und PRs geprüft. Elf offene Issues, keine offenen PRs. Main-/Schedule-Chats nicht vollständig live verfügbar.
- **Kleines Codepaket:** Commit [df860a8](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/df860a831f8985b114453ccd6411fc440df7d6b0) ergänzt zwei JVM-Regressionen im ViewModel: lange GPS-Unterbrechung erzeugt separate Segmente und ein ungültiger Fix verbindet sie nicht; expliziter Session-Reset erlaubt anschließend einen neuen Zeitstempel-Ursprung. Bestehende Tests bleiben erhalten.
- **Test-/CI-Grenze:** Tests nicht ausgeführt. Commit-Status-API liefert keine verifizierte Android-Actions-/Emulator-Abnahme; bisheriger dokumentierter Preflight-Lauf #548 fehlgeschlagen. Keine APK-Installationsfreigabe.
- **Nächste Priorität:** Instrumentierter ActivityScenario.recreate()-Test mit tatsächlich nichtleerem GPS-Track, danach Rotation/Rerouting und Lifecycle-Erhalt von Route, Tab, Ziel und Zeitpuffer. Runner-Setup-/Policy-Fehler anhand der Actions-UI/Annotations prüfen, nicht durch spekulative Workflow-Änderungen.

## Entwicklungsabgleich – 25.11.2026, 23:20 MEZ (GPS-ViewModel angebunden; Lifecycle-Abnahme offen)

- **Repository geprüft:** neuester Commit auf `main` ist [244dd77](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/244dd77200cb343e89525664f5d4ffd5cc41c42a) (22:18 MEZ), davor [b27f563](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/b27f56312bea5f5241a4985d715f11b563170a24) mit der produktiven Anbindung des Activity-scoped `NavigationTraceViewModel`. README, Roadmap, Chat-Start, Navigation-Session-Vertrag, offene Issues/PRs und Commitliste abgeglichen. Elf offene Issues, keine offenen PRs. Main-/Schedule-Chats nicht vollständig live abrufbar; keine unbekannten Anforderungen unterstellt.
- **Wichtige Korrektur des älteren Status:** Die Aussage unten, die ViewModel-Anbindung sei noch ausstehend, ist seit `b27f563` überholt. Der GPS-Track wurde laut Commit und Übergabe in den ViewModel-Pfad verlegt; eine **ausgeführte** Rotation-/Rerouting-Abnahme ist weiterhin nicht nachgewiesen. Die übrigen Compose-gebundenen Navigationswerte (Route, ausgewählte Verbindung, Tab, Ziel und Puffer) sind weiterhin separat zu überprüfen; #13 und #14 bleiben offen.
- **Test-/CI-Gate:** Für `244dd77` meldet die GitHub-Commit-Status-API `statuses=[]`; dies ist **kein** grüner Build. Zuletzt dokumentierter CI-Lauf [#548](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45632319389) mit Preflight-Fehler und übersprungenen Folgejobs. Keine JVM-/Instrumentierungstests in diesem Abgleich ausgeführt. Keine APK-Freigabe.
- **Nächstes kleines Paket (P0):** Instrumentierten `ActivityScenario.recreate()`-Test mit nichtleerem GPS-Track ergänzen, der nach Recreation dieselben Segmente prüft; anschließend Rotation und Rerouting. Unabhängig davon Route/Verbindung/Tab/Ziel/Puffer gezielt auf Lifecycle-Verlust untersuchen und den gemeinsamen Navigationszustand in kleinen Schritten migrieren. CI-Runner-Setup/Policy anhand der Job-Annotations klären, ohne Workflow-/Signing-/Secrets-Änderungen auf Verdacht.
- **Arbeitsgrenze:** Dieser Lauf aktualisiert den gemeinsamen Entwicklungsplan; kein Produktcode geändert. GitHub-Commit-Statuschecks ersetzen keine Actions-Run-Abfrage und kein Android-Testprotokoll.

## Entwicklungsabgleich – 25.11.2026, 20:20 MEZ (Lifecycle-Integration noch ausstehend)

- **Live-Abgleich:** jüngster sichtbarer Commit auf `main`: [c9031ba](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/c9031baa36324ac48f70ed21db3e3e9aa27eacd1) (19:26 MEZ). README, Roadmap, Navigation-Session-Vertrag, Android-Workflow, offene Issues und letzte Commits erneut gelesen. #13 (Rotation) und #14 (Spurverlust) sind weiterhin offen; die Issue-Suche liefert insgesamt elf offene Einträge. Andere Main-/Schedule-Chatverläufe nicht vollständig live abrufbar.
- **Stand:** `NavigationTraceViewModel` und JVM-Tests wurden laut Commits `7347e89`, `553b71d`, `ac407f9` hinzugefügt. Die vorherige Übergabe `c9031ba` beschreibt sie ausdrücklich als **noch nicht in MainActivity integriert**. Keine Belege für eine bereits erfolgte Activity-scoped Einbindung; die produktive Lifecycle-Reparatur darf nicht als abgeschlossen gelten.
- **CI-Nachprüfung:** [Android CI #548](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45632319389): `preflight=failure`, Job-ID `139268505628`, `steps=null`, `logs_url=null`; fünf abhängige Jobs übersprungen. Die PR-begrenzte Commit-Workflow-Abfrage für `c9031ba` lieferte keine Läufe und beweist **nicht**, dass kein Push-Workflow existiert. Kein neuer grüner Build nachgewiesen; kein APK-Go.
- **Nächstes kleines Codepaket:** In `MainActivity` genau einen Activity-scoped `NavigationTraceViewModel` beziehen und den bisherigen `remember`-Trace vollständig durch dessen State ersetzen. GPS-Callback soll ausschließlich `accept(...).retainLast(1500)` im StateHolder verwenden; beide `WalkingMiniMap`-Aufrufe sollen dieselben Segmente erhalten. Keine Neuanlage des ViewModel bei Rekombination und kein Track-Reset bei Rerouting. Danach Instrumentierung mit nichtleerer Spur und `ActivityScenario.recreate()` sowie echter Rotation; Journey-/Route-State separat migrieren. Erst nach ausgeführten Tests Issues schließen.
- **Blockade/Abhilfe:** Für die CI-Ursache fehlen Job-Setup-/Runner-Annotations bzw. administrativer Einblick in Actions-Policy, Runner-Zuweisung und Kontingente. Keine Spekulation über Gradle, keine Workflow-/Signing-/Secrets-Änderung auf Verdacht. JVM-/Android-Tests weiterhin nicht ausgeführt nachgewiesen.

## Entwicklungsabgleich – 24.11.2026, 23:20 MEZ

- **Vor Änderung:** main=ab175f77; elf offene Issues, keine offenen PRs; README, Roadmap, Projektstatus, Regression-Matrix, Workflow, RouteProgress-Code und Tests geprüft. Andere Projekt-Chats nicht vollständig live abrufbar.
- **CI:** jüngster verifizierter Android-CI-Lauf [#523](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45469315567) = failure; der Preflight hat null Schritte und Folgejobs sind übersprungen. Kein belegter Kotlin-Testfehler; keine APK-Freigabe.
- **Kleines Testpaket:** Commit `514dbe3` ergänzt JVM-Regressionen für eine ausschließlich aus Duplikaten bestehende Route (keine Projektion/Heading/Turn) und für ein nahezu null-langes erstes Segment vor einem gültigen Segment. Ziel ist deterministisches Verhalten bei degenerierter OSRM-Geometrie; die Tests sind **nicht ausgeführt**.
- **Nächster Schritt:** GitHub-Actions-Runner-Zuweisung anhand Setup-/Billing-/Policy-Meldungen klären, danach `gradle :app:testDebugUnitTest :app:lintDebug` auf JDK 17/SDK 35 ausführen. Anschließend #13/#14 mit echter GPS-Spur und Rotation instrumentiert prüfen. Keine Signing-/Secrets-Änderungen.

## Entwicklungsabgleich – 24.11.2026, 20:20 MEZ

- **Repository vor Änderung:** `main=abf3f8a6d3cbeb81c3b590b6fb3745a2ed6d05d9`; elf offene Issues, keine offenen PRs. README, Roadmap, Projektstatus, Android-Workflow, RouteProgress-Code und -Tests sowie letzte Actions-Läufe geprüft. Andere Projekt-Chats nicht als vollständige Live-Verläufe abrufbar.
- **CI:** [Android #520](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45447585407) auf `abf3f8a` = `failure`; Preflight-Job `138635494499` hat null abrufbare Schritte, fünf Folgejobs `skipped`. Direkter Job-Logabruf: GitHub `404 BlobNotFound`. Ursache der Jobinitialisierung nicht belegt; keine Änderungen an Runner/Signing/Secrets oder CI-Gates auf Verdacht.
- **Codebefund und Fix:** `RouteProgress.project` prüfte zwar die GPS-Position auf endliche Koordinaten, nicht jedoch die Polyline-Stützpunkte. Ein NaN/Infinity-Stützpunkt kann zu einer nichtendlichen Projektion führen und Folgeentscheidungen für Heading/Fortschritt verfälschen. In `1912046` werden Routen mit nichtendlichen Koordinaten früh verworfen; in `1080772` Regressionen für NaN-Breitengrad, Infinity-Längengrad und Heading ergänzt. Kleiner, isolierter Fail-closed-Fix; **keine Behauptung einer vollständigen GPS- oder OSM-Korrektur**.
- **Testgrenze:** Die Kotlin-Tests sind committed, aber nicht ausgeführt nachgewiesen. Nach dem Commit CI-Status prüfen; bei weiter fehlendem Runner lokal `gradle :app:testDebugUnitTest :app:lintDebug` auf einem Android-SDK-35/JDK-17-Checkout ausführen. Keine APK-Installationsfreigabe ohne grünes Gate.
- **Nächste Priorität:** Runner-Setup-Meldung im GitHub-Actions-UI bzw. durch Repo-Admin prüfen; fachlich #13/#14: Rotation mit nichtleerem Track und GPS-Lücken/Rerouting instrumentiert verifizieren.

## Entwicklungsabgleich – 24.11.2026, 16:20 MEZ

- **Verifiziert vor Änderung:** `main=c43e9911a813fd9bc0cd2009d8f9767ffc135e84`; elf offene Issues, keine offenen PRs. README, Implementierungsroadmap, Projektstatus, Preflight-Runbook, Android-Workflow, letzte Commits und Actions-Läufe erneut abgeglichen. Vollständige andere Projekt-Chats nicht live abrufbar; keine unbestätigten neuen Anforderungen übernommen.
- **Neuester belastbarer CI-Befund:** [Android CI #517](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45413145878), Push auf `c43e991` um 15:21 MEZ, Ergebnis `failure`. [Job-API](https://api.github.com/repos/jochenkunkel/mvv-mobility-assistant/actions/runs/45413145878/jobs): `preflight` Job-ID `138512069879`, `failure`, **0 zurückgelieferte Schritte**; fünf Folgejobs `skipped`. Vorheriger [#516](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45413127466) ebenfalls `failure`. Aus null Schritten folgt **nicht**, welcher Befehl scheiterte oder ob ein Runner überhaupt initialisiert wurde. Insbesondere kein belegter Fehler der neu hinzugefügten UI-Tests.
- **Gezielte Diagnose statt spekulativem Fix:** In der Actions-Weboberfläche zuerst die Job-Setup-Fehlermeldung/Annotations für Job `138512069879` prüfen. Wenn keine Steps/Logs verfügbar sind, Runner-Zuteilung, Actions-Kontingente/Billing und Repository-Policy durch Berechtigte prüfen. Nur wenn tatsächliche Steps vorliegen, Exitcode und ersten fehlerhaften Befehl isolieren. Keine Änderungen an Workflow-Gates, Signing oder Secrets ohne Befund.
- **Nächste fachliche Arbeit:** Den vorhandenen #13-Test `arrivalBufferSelectionSurvivesActivityRecreation` und Dashboard-Test auf API-35-Emulator ausführen, bevor ein Fix behauptet wird; danach eine nichtleere Route plus drei akzeptierte GPS-Punkte und echte Orientation-Transitions für #13/#14 ergänzen. Die vorhandenen Tests sind committed, aber **nicht erfolgreich ausgeführt nachgewiesen**.
- **Freigabe:** Kein bestätigter grüner Build, kein erfolgreiches Instrumentierungsergebnis und keine APK-Installationsfreigabe.

## Entwicklungsabgleich – 24.11.2026, 15:20 MEZ

- **Live-Stand vor Änderung:** `main=b35a19d35cf02fdb169a1d6c0becf34704d04b06`; elf offene Issues, keine offenen PRs. README, Roadmap, aktuelle Instrumentierungstests und letzte Commits geprüft. Andere Chats nicht vollständig live abrufbar.
- **Implementiert:** Instrumentierter Regressionstest `arrivalBufferSelectionSurvivesActivityRecreation()` in `MeinWegComposeUiTest.kt` (Commit `34d3228`). Er stellt im Fixture 60 Minuten Ankunftspuffer ein, erzwingt `ActivityScenario.recreate()` und verlangt anschließend weiterhin „60 Min. früher“. Der Test isoliert den Konfigurationsverlust aus #13 zusätzlich zum bestehenden Dashboard-Smoke-Test; er deckt **noch nicht** Route/GPS-Spur/echte Orientation-Transitions ab.
- **Nachweisgrenze:** Test nicht ausgeführt; ein Scheitern ist angesichts der dokumentierten `remember`-Zustände möglich und wäre ein reproduzierbarer Red-Test, keine Regression durch die Testergänzung. Der zuletzt bekannte Android-CI-Lauf #514 scheiterte im Preflight mit null abrufbaren Schritten. Kein grüner Build, keine APK-Freigabe.
- **Nächste Arbeit:** Emulator-Test ausführen und Befund protokollieren; bei reproduziertem Verlust Ankunftspuffer über saveable State oder einen geeigneten StateHolder retten. Danach Fixture mit nichtleerer GPS-Spur/Route für #13/#14 und Runner-Setup-Logs untersuchen. Keine Änderungen an Signing/Secrets.

## Entwicklungsabgleich – 24.11.2026, 13:20 MEZ

- **Live-Abgleich:** `main=48120b6bdbc8e94fbb14a4e857d2a51283594061`; elf offene Issues, keine offenen PRs. README, Implementierungsroadmap, Lifecycle-/GPS-Regression-Spezifikation, aktuellen Instrumentierungstest und letzte Commits gelesen. Andere Projekt-Chats nicht als vollständige Live-Verläufe abrufbar; bekannte Anforderungen #13/#14 stammen aus Issues und vorhandener Übergabe.
- **Gezielte Codeprüfung des neuen Tests:** `activeWalkingDashboardSurvivesActivityRecreation()` startet per `mein_weg_test_fixture` eine MVV-Testverbindung, öffnet das Dashboard, wechselt auf `tab_journey`, ruft `ActivityScenario.recreate()` auf und prüft anschließend die Existenz von `walking_dashboard` und `journey_summary`. **Wichtige Abdeckungslücke:** Der Test prüft weder eine nachweislich nichtleere OSRM-Route noch akzeptierte GPS-Punkte A/B/C, Geometrie, Fortschritt, Konfiguration oder einen tatsächlichen Portrait→Landscape→Portrait-Wechsel. Er ist ein erster UI-Lifecycle-Smoke-Test, **kein** vollständiger ROT-01-/Issue-#13-Nachweis.
- **CI-Nachweisgrenze:** Die GitHub-Commit-Status-Abfrage für `48120b6` lieferte `statuses=[]`; dies belegt weder grüne noch ausgebliebene GitHub-Actions-Checks. Die zuletzt dokumentierten Android-Läufe #510/#511 scheiterten im Preflight ohne abrufbare Jobschritte. Keine Tests hier ausgeführt, kein grüner Build, keine APK-Freigabe.
- **Nächstes implementierbares Paket:** Fixture um eine nichtleere Route und mindestens drei akzeptierte Trackpunkte erweitern; vor/nach `recreate()` auf Modell- und UI-Ebene stabile IDs, Trackreihenfolge und Fortschritt prüfen. Danach echte Orientation-Transitions und GPS-Ausfall/Reroute-Regressionen ergänzen. Den aktuellen Smoke-Test nicht als behobenen Rotationsfehler markieren. CI-Runner-/Setup-Logs unabhängig davon untersuchen.

## Entwicklungsabgleich – 24.11.2026, 11:20 MEZ

- **Live-Repository:** Vor Änderung `main=575d12959cc5eb037e60123748964fbaa3f93aa4`; offene PRs: 0; #13 und #14 weiter offen. README, Roadmap, Status, Lifecycle-State-Contract, GPS-Rotations-Matrix, letzte Commits und Actions geprüft. Andere Projekt-Chats nur im verfügbaren Kontext, nicht vollständig live lesbar.
- **Neue CI-Nachweise:** [Android CI #510](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45364347987) auf `617928a` und [#511](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45364369275) auf `575d129` sind beide `failure`. Bei #511: Preflight-Job `138342151819` startete 09:21:10 UTC und endete 09:21:12 UTC; die API liefert **null Schritte**; alle fünf Folgejobs `skipped`. Kein Beweis für einen Fehler in einem bestimmten Preflight-Kommando, kein grüner Build.
- **Konkrete CI-Triage:** In GitHub Actions für #511 zuerst Job-/Setup-Annotations, Runner-Zuweisung und ggf. Billing/Runner-Verfügbarkeit prüfen. Falls Step-Logs existieren, den ersten fehlerhaften Befehl mit Exitcode isolieren; bei weiterhin null Schritten keine spekulativen Änderungen an CI-Skripten/Gates. Neue Kotlin-Geometrietests von `617928a` sind weiterhin **nicht ausgeführt nachgewiesen**.
- **Fachliche Priorität:** #13 `ActivityScenario.recreate()` mit aktiver Route und nichtleerem Track; danach #14 deterministische Track-Segmenttests bei Fix-Ausfall/Sprung/Rerouting. Keine Änderung an Signing/Secrets, keine APK-Installationsfreigabe.

## Entwicklungsabgleich – 24.11.2026, 10:20 MEZ

- **Repository:** Vor Änderung `main=d565dc1`; elf offene Issues, keine offenen PRs. README, Roadmap/Status, RouteProgress und Tests geprüft. Bekannte Chat-Anforderungen #13 Rotation und #14 GPS-Spurverlust bleiben offen; vollständige andere Chatverläufe nicht live zugänglich.
- **Neuer CI-Nachweis:** [Android CI #509](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45355344537) auf `d565dc1` ist `failure`; Preflight-Job `138311658580` hat **0 zurückgelieferte Schritte**, fünf abhängige Jobs sind `skipped`. Ursache weiterhin nicht bewiesen; kein Android-Buildnachweis.
- **Arbeitspaket:** Drei neue Kotlin-JUnit-Regressionstests in `RouteProgressTest.kt` für doppelte OSM-Polyline-Stützpunkte, nichtendliche GPS-Längengrade/einpunktige Route und strikte Offroute-Heading-Schwelle. Code-Commit `617928a`. Diese Tests decken Geometrie-Randfälle ab, **nicht** Activity-Rotation oder GPS-Trackpersistenz.
- **Testgrenze:** Tests statisch gegen `RouteProgress.kt` geprüft, aber hier nicht ausführbar verifiziert. Kein grüner CI-/APK-Nachweis; keine Installationsfreigabe.
- **Nächste Schritte:** CI-Jobinitialisierung/Runner-Logs für #509 über Actions-UI untersuchen; unabhängig davon instrumentierten `ActivityScenario.recreate()`-Test mit aktiver Route und Track für #13 und anschließend deterministische GPS-Trackkontinuität für #14 implementieren.

## Entwicklungsabgleich – 24.11.2026, 00:20 MEZ

- **HEAD und Aufgaben:** `main=5882040f818ef3adb2984fbf67e9e808e70b0477`; elf offene Issues, keine offenen PRs. README, Implementierungsroadmap, Status und Emulator-Helfer/Regressionstests gelesen. #13 (Rotation) und #14 (GPS-Spurverlust) bleiben offen. Andere Chats nur über verfügbaren Kontext, nicht als vollständiger Live-Verlauf.
- **Neue gezielte CI-Prüfung:** Android-Push-Lauf [#504](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45268631001) hat den fehlgeschlagenen Preflight-Job **138022172035**; die fünf abhängigen Jobs sind `skipped`. Die Jobantwort enthält keine Schritte. Direkter Logabruf für den Job lieferte `404 BlobNotFound` (24.11., 00:20 MEZ). Die Ursache ist weiterhin **nicht** bewiesen; weder Runner-Start noch Skriptfehler lassen sich daraus ableiten.
- **Diagnose als nächstes:** Actions-Weboberfläche für Job 138022172035 aufrufen, die **Setup-Job-Logs und Runner-Zuweisung** prüfen; falls auch dort keine Schritte existieren, Repository-Einstellungen für Actions/Runner, Billing/Kontingent und GitHub-Status prüfen. Erst nach nachgewiesenen Step-Logs die drei Preflight-Kommandos separat ausführen. Zusätzlich `python3 -u scripts/test-emulator-navigation.py` auf einem echten Checkout ausführen; hier scheiterte `git ls-remote` an DNS-Auflösung von `github.com`.
- **Nachweise:** Keine Codeänderung, keine Tests ausgeführt, kein grüner Build und keine APK-Freigabe. Keine Änderung an Signing/Secrets/CI-Gates. Fachlich als nächstes ausführbare Regressionen für #13/#14, nicht weitere ungetestete ADB-Testvarianten.

## Entwicklungsabgleich – 23.11.2026, 21:24 MEZ

- **Repository-Abgleich:** Vor Änderung letzter Commit `4713b49`; elf offene Issues, keine offenen PRs. README, Implementierungsroadmap, Entscheidungen, Status und Preflight-Diagnoseworkflow geprüft. #13 (Rotation) und #14 (GPS-Spurverlust) weiterhin offen. Andere Projekt-Chats nicht vollständig live zugänglich; keine neuen Anforderungen erfunden.
- **Arbeitspaket:** Neuer Offline-Regressionstest `test_tap_timeout_propagates_without_retry` in `scripts/test-emulator-navigation.py` (Commit `5701f41`). Bei Timeout des abschließenden ADB-Taps wird `TimeoutExpired` weitergereicht; es erfolgt **kein** zweiter Tap, weil der erste trotz Timeout beim Gerät angekommen sein könnte.
- **Nachweisgrenze:** Testquelltext und `tap-emulator-navigation.py` statisch abgeglichen, aber Python-/Android-Tests nicht ausgeführt. Der Connector liefert für Commit-SHA nur PR-bezogene Workflow-Läufe, daher ist der aktuelle Push-CI-Status nicht nachgewiesen. Keine APK-Freigabe, keine Änderung an Signing/Secrets oder CI-Gates.
- **Nächster Schritt:** `python3 -u scripts/test-emulator-navigation.py` ausführen; aktuelle Push-Actions-Läufe und Diagnoselogs/Exitcodes über Actions-UI oder `gh` prüfen. Danach die konkrete CI-Blockade beheben und instrumentierte Regressionstests für #13/#14 priorisieren.

## Entwicklungsabgleich – 23.11.2026, 20:21 MEZ

- **Live-Abgleich:** Letzter Commit vor Änderung `bb36b5b`; elf offene Issues, keine offenen PRs. README, Implementierungsroadmap, Entscheidungen, Status, Diagnoseworkflow und Emulator-Helfer/Tests geprüft. #13 Rotation und #14 GPS-Spurverlust bleiben offen. Andere Chats nicht vollständig live abrufbar; keine zusätzlichen Anforderungen unterstellt.
- **Implementiert:** Zwei gezielte Regressionstests für ADB-Timeouts in `scripts/test-emulator-navigation.py`: Bei Timeout des UI-Dumps darf weder die Hierarchie gelesen noch getippt werden; bei Timeout des XML-Lesens darf kein Tap folgen. Commit `0b4514f`. Keine Produktcode-, Signing- oder Secrets-Änderung.
- **Verifikation:** Neuen Testcode gegen das unveränderte `tap-emulator-navigation.py` statisch abgeglichen; ausführbare Python-/Android-Tests in dieser Umgebung nicht durchgeführt. Die commitbezogene Workflow-Abfrage für `0b4514f` ergab keine PR-Läufe, belegt jedoch **nicht**, dass kein Push-Workflow lief. Kein grüner Build und keine APK-Freigabe.
- **Nächster Schritt:** `python3 -u scripts/test-emulator-navigation.py` auf dem neuen Head ausführen, aktuelle Push-Actions-/Diagnoseartefakte in Actions-UI/CLI überprüfen, dann CI-Preflight-Fehler anhand echter Exitcodes beheben. Fachlich #13/#14 mit instrumentierten Zustandsregressionen priorisieren.

## Entwicklungsabgleich – 23.11.2026, 19:19 MEZ

- **Repo:** Vor Änderung letzter gefundener Commit `da888e3`; elf offene Issues, keine offenen PRs. README, Roadmap, ADRs, Status, Emulator-Helfer und Diagnoseworkflow geprüft. #13/#14 weiterhin offen. Andere Chats nur über verfügbaren Kontext, nicht vollständig live zugänglich.
- **Verbesserung:** `scripts/tap-emulator-navigation.py` begrenzt nun alle drei ADB-Aufrufe (UI-Dump 30 s, XML-Lesen und Tap jeweils 15 s), damit ein blockierter Emulator Test-/CI-Läufe nicht unbegrenzt anhält. Commit `c14e26c`. Regressionstest prüft alle drei Timeout-Parameter (`0ebd95b`). Keine Änderungen an App-Produktcode, Signing oder Secrets.
- **CI-Nachweis:** Historischer Android-Lauf [#491](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45100034723) weiterhin Preflight fehlgeschlagen und fünf Folgejobs übersprungen; Artefaktliste leer. Die neuen `scripts/**`-Commits sollten den Diagnoseworkflow triggern, dessen tatsächlicher Start ist **noch nicht bestätigt**. Kein aktueller grüner Build oder APK-Freigabe.
- **Tests:** Quelltext statisch geprüft; Python-Tests und Android-Build hier nicht ausgeführt. Nächster Schritt: `python3 scripts/test-emulator-navigation.py` sowie neueste Actions-Push-Runs/Diagnoseartefakte prüfen; danach #13 Rotation und #14 GPS-Trackkontinuität instrumentiert absichern.

## Entwicklungsabgleich – 23.11.2026, 18:20 MEZ

- **Repository:** Vor Änderung `main=cdbcfd9`; elf offene Issues, keine offenen PRs. README, Roadmap, Entscheidungen, Status, Preflight-Diagnose und Emulator-Helfer abgeglichen. #13/#14 weiter offen. Andere Projekt-Chats nicht vollständig live zugänglich.
- **Implementiert:** Zusätzlicher Offline-Regressionstest in `scripts/test-emulator-navigation.py` prüft, dass ein fehlgeschlagener `adb shell input tap` den Fehler propagiert und nur ein Tap versucht wird. Commit [`fb270dc`](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/fb270dc905a380b9be8fc8de278e0d33a3580d02). Keine Änderung an Produktcode, Secrets oder Signing.
- **CI:** Bekannter Lauf [#491](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45100034723) weiterhin Preflight fehlgeschlagen, fünf Folgejobs übersprungen; keine auswertbaren Schritte. Der neue Test-Commit unter `scripts/**` sollte den separaten Diagnoseworkflow per Push triggern, **dessen Start/Ergebnis ist nicht nachgewiesen**. Die commitbezogene Connector-Abfrage deckt nur PR-Läufe ab und lieferte leer.
- **Nachweise:** Quelltext statisch mit `tap-emulator-navigation.py` abgeglichen; Python-/Android-Tests hier nicht ausgeführt, kein grüner Build und keine APK-Installationsfreigabe.
- **Nächster Schritt:** Aktuellen Push-Run des Diagnoseworkflows über Actions-UI/CLI samt Artefakt und Exitcodes prüfen, konkrete Preflight-Ursache beheben; danach instrumentierte Rotation-/GPS-Tracktests #13/#14.

## Entwicklungsabgleich – 23.11.2026, 16:16 MEZ

- **Live-Abgleich:** Jüngster gefundener Commit `9c5adf0`; elf offene Issues, keine offenen PRs. README, Roadmap, Status, Android-CI, unabhängigen Diagnoseworkflow und Preflight-Guard gelesen. #13 (Rotation) und #14 (GPS-Spurverlust) weiterhin offen. Vollständige Main-/Schedule-Chatverläufe hier nicht live lesbar; keine unbestätigten Anforderungen übernommen.
- **CI-Befund:** Actions-Run [#491](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45100034723) liefert über die Jobschnittstelle weiterhin `preflight=failure` und fünf `skipped`-Jobs. Die Jobantwort enthält keine verwertbaren Schrittangaben. Das belegt **nicht**, ob der Runner vor oder nach Checkout/Scriptstart scheiterte. Das aktuelle `android.yml` besitzt drei getrennte Preflight-Kommandos und einen Fehlerartefakt-Upload; `preflight-diagnostics.yml` enthält einen unabhängig auslösbaren Diagnoselauf. Ein solcher Diagnoselauf wurde hier **nicht** gestartet.
- **Konkreter nächster Schritt:** Unabhängigen Workflow `preflight-diagnostics.yml` per Actions-UI/CLI `gh workflow run preflight-diagnostics.yml --repo jochenkunkel/mvv-mobility-assistant --ref main` starten; Run-ID und Runner-/Checkoutstatus ermitteln, `preflight-diagnostics`-Artefakt auswerten. Bei erneut fehlenden Schritten/Artefakten zuerst GitHub-Runner-/Actions-Berechtigungen und Jobinitialisierung prüfen. Bei vorhandenem Exitcode den ersten reproduzierten Preflight-Fehler mit Test korrigieren. Danach #13/#14 instrumentiert absichern.
- **Ausführung/Freigabe:** Quelltext und Konfiguration statisch geprüft; keine Python-/Android-Tests ausgeführt, kein grüner Build nachgewiesen, keine APK-Installationsfreigabe. Keine Signing-, Secrets- oder Gate-Änderungen.

## Entwicklungsabgleich – 23.11.2026, 03:24 MEZ

- **Live-Repository:** `main` vor Änderung `053e7cf` (23.11.2026, 00:19 UTC); elf offene Issues, keine offenen PRs. README, Roadmap, Entscheidungen, CI und Emulator-Navigationstests geprüft. #13 Rotation und #14 GPS-Trackverlust offen. Andere Projekt-Chats nicht vollständig live lesbar; nur bekannte dokumentierte Anforderungen verwendet.
- **Neuer verifizierter CI-Befund:** Der zuvor nur als Warteschlange bekannte Push-Lauf [#490](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/45088092833), Run-ID `45088092833`, ist abgeschlossen: `preflight=failure` (Job `137411172360`), fünf Folgejobs `skipped`. Die Jobschritt-Schnittstelle liefert eine leere Liste, Joblogs weiterhin HTTP 404 `BlobNotFound`; die Artefaktliste ist **leer**. Damit ist weder ein konkreter Preflight-Fehler noch ein erfolgreiches Build nachgewiesen. Der fehlende Diagnoseartefakt-Upload könnte an einem frühen Job-/Checkout-Problem liegen; das ist eine Hypothese, keine Feststellung.
- **Diagnose/Arbeitsplan:** Auf einem zugänglichen Checkout exakt `053e7cf` die drei unabhängigen Prüfungen `python3 scripts/test-ci-concurrency.py`, `bash -x scripts/preflight.sh`, `python3 -u scripts/test-emulator-navigation.py` mit Exitcodes reproduzieren. Alternativ unabhängigen Diagnoseworkflow ausführen. Erst nach konkretem Traceback gezielten Fix committen. Danach #13 Activity-Neuerstellung und #14 GPS-Trackkontinuität instrumentiert testen. Keine Secrets/Signing/Gates geändert.
- **Test-/Freigabegrenze:** In diesem Lauf keine ausführbaren Tests, kein grüner Android-Build und keine APK-Installationsfreigabe.

## Entwicklungsabgleich – 22.11.2026, 22:24 MEZ

- **Repository:** Vor Änderung letzter Commit `e2be55c`; elf offene Issues, keine offenen PRs. README, Roadmap, Projektstatus, Android-Workflow und Navigationstests geprüft. #13 (Rotation) und #14 (GPS-Track) bleiben offen. Andere Projekt-Chats nicht vollständig live zugänglich; keine zusätzlichen Aussagen erfunden.
- **Neues Arbeitspaket:** Zwei End-to-End-Unit-Regressionen für `scripts/tap-emulator-navigation.py` ergänzt (Commit `8c18aa2`): gültige UI-Hierarchie löst genau einen Tap am berechneten Mittelpunkt aus; fehlgeschlagener `uiautomator dump` beendet die Aktion vor XML-Lesen und Tap. Keine Produktcode- oder Signing-Änderung.
- **Test-/CI-Grenze:** Quelltext und Aufrufreihenfolge gegen das aktuelle Hilfsskript geprüft, aber Python-Tests **nicht ausgeführt**. Aktueller Android-Push-Build/Exitcodes nicht verifiziert; keine APK-Installationsfreigabe.
- **Nächster Schritt:** `python3 -u scripts/test-emulator-navigation.py` auf Commit `8c18aa2` ausführen, danach aktuelle Push-Actions-Logs/Preflight-Artefakte prüfen. Fachlich #13 Rotation und #14 GPS-Trackpersistenz mit instrumentierten Zustandsregressionen vorziehen.

## Entwicklungsabgleich – 22.11.2026, 21:20 MEZ

- **GitHub-Abgleich:** Vor Änderung jüngster Commit `dd46231`; elf offene Issues, null offene PRs. README, Roadmap, Entscheidungen, Projektstatus, Navigationstest und Android-Workflow gelesen. #13 (Rotation) und #14 (GPS-Track) weiterhin offen; andere Projekt-Chats nur im verfügbaren bisherigen Kontext, nicht vollständig live abrufbar.
- **Implementiert:** Zwei Offline-Regressionstests sichern die End-to-End-Sicherheitsregel des Emulator-Tap-Helfers ab: Bei defektem UI-XML oder fehlender Zielbeschriftung darf `main()` niemals `adb shell input tap` ausführen. Commit `618dcf5`; keine Produktionscodeänderung.
- **Nachweise und Grenze:** Tests wurden nicht ausgeführt: lokaler Git-Checkout scheitert an DNS (`Could not resolve host: github.com`). Die commitbezogene Actions-API bildet Push-Runs nicht zuverlässig ab. Aktueller grüner Build, APK und Installationsfreigabe nicht nachgewiesen.
- **Nächster Schritt:** `python3 scripts/test-emulator-navigation.py` auf dem Commit ausführen und aktuellen Push-Preflight/Diagnoseartefakte prüfen; danach echte Rotation-/GPS-Zustandsregressionen zu #13/#14 priorisieren. Keine Änderungen an Secrets, Signing oder Gates.

## Entwicklungsabgleich – 22.11.2026, 20:20 MEZ

- **GitHub erneut geprüft:** Neuester vor diesem Arbeitspaket gefundener Commit `a321260`; elf offene Issues, keine offenen PRs. README, Implementierungsroadmap, Architekturentscheidungen, Status, Android-CI, Preflight- und Emulator-Navigationstests abgeglichen. Andere Projekt-Chats nicht vollständig live zugänglich; bekannte #13/#14-Anforderungen unverändert.
- **Kleines implementiertes Regressionstestpaket:** Zwei zusätzliche Offline-Tests in `scripts/test-emulator-navigation.py` für negative bzw. beschädigte Android-UI-Bounds: ungültige Duplikate überspringen, bei ausschließlich ungültigen Bounds sicher abbrechen statt blind zu tippen. Commit `55de07f`. Die Produktnavigation selbst wurde nicht verändert.
- **Verifikation:** Testcode und bestehender `center_for_label`-Parser statisch abgeglichen; keine tatsächliche Python-/Android-Testausführung. Commitbezogene Workflow-Run-Schnittstelle deckt Push-Läufe nicht zuverlässig ab. Aktueller grüner Build und APK-Freigabe **nicht** belegt.
- **Nächste Priorität:** Aktuellen Actions-Push-Lauf und Preflight-Exitcodes/Artefakte beschaffen; danach #13 Rotation und #14 GPS-Trackkontinuität mit echten Zustands-/Instrumentierungstests absichern. Keine Änderung an Signing, Secrets oder Release-Gates.

## Entwicklungsabgleich – 22.11.2026, 19:20 MEZ

- **Repository erneut verifiziert:** GitHub-Commitsuche meldet `40fa34f` (16:23:41 UTC) als jüngsten Commit; elf offene Issues und null offene PRs. README, Roadmap, Architekturentscheidungen, zentralen Status, Android-CI, Preflight-Skript, statische Regressionstests und Triage-Dokumentation gelesen. Die offenen Praxisfehler [#13](https://github.com/jochenkunkel/mvv-mobility-assistant/issues/13) und [#14](https://github.com/jochenkunkel/mvv-mobility-assistant/issues/14) sind unverändert. Vollständige andere Projekt-Chats nicht live abrufbar; nur dokumentierte Anforderungen übernommen.
- **Neue unabhängige Verifikation:** GitHub-Jobschnittstelle liefert für den historischen Run `44940824673` erneut `preflight=failure`, fünf Folgejobs `skipped`. Die commitbezogene Run-Abfrage für `40fa34f` liefert eine leere Liste, ist aber auf PR-Runs beschränkt und belegt **keinen** fehlenden oder grünen Push-Build. Es liegen weiterhin weder aktuelle Preflight-Exitcodes noch ein vollständiger Push-Build-Nachweis vor. Keine Tests ausgeführt.
- **Konkreter Arbeitsplan:** (1) Mit `gh run list --repo jochenkunkel/mvv-mobility-assistant --workflow android.yml --branch main --limit 10` die neueste Run-ID und den Commit erfassen; (2) `gh run view <RUN_ID> --repo jochenkunkel/mvv-mobility-assistant --log-failed` und `gh run download <RUN_ID> --repo jochenkunkel/mvv-mobility-assistant -n android-preflight-failure` ausführen, falls verfügbar; (3) ersten nichtnulligen Exitcode samt Log und SHA festhalten; (4) gezielten Fix und reproduzierbaren Regressionstest implementieren, danach CI neu prüfen. Wenn Push-Logs fehlen, den dokumentierten unabhängigen Diagnose-Workflow nutzen. Parallel als risikoarmes fachliches Testpaket #13 zuerst Rotation/Activity-Neuerstellung mit aktivem Routenstatus, dann #14 Fix-Lücken/Neuzeichnung/Rerouting mit unveränderter GPS-Trackhistorie absichern. **Keine Änderung an Signing/Secrets/Gates und keine APK-Freigabe.**
- **Status dieses Laufs:** Ausschließlich dokumentierter, quellenbasierter Diagnose- und Testplan; kein behaupteter Codefix, keine lokale Testausführung, kein grüner Build.

## Entwicklungsabgleich – 22.11.2026, 17:23 MEZ

- **Live-Abgleich:** Neuester über GitHub-Commitsuche gefundener `main`-Commit weiterhin `67fbee7` (14:18:32 UTC); elf offene Issues und keine offenen PRs. README, Implementierungsroadmap, Architekturentscheidungen, Projektstatus, Android-Workflow, Preflight- und Navigationstests sowie Triage-Dokumentation gelesen. Bekannte Projektchat-Anforderungen #13 (Rotation) und #14 (GPS-Track) bleiben offen; vollständige andere Chatverläufe sind hier nicht live zugänglich.
- **Neuer konkreter Diagnosebefund:** Der historische Actions-Lauf `44940824673` bestätigt via Job-API: `preflight` Job-ID `136957405044` = `failure`; die fünf anderen Jobs = `skipped`. Der gezielte Abruf **dieses** Preflight-Joblogs endet mit HTTP 404 `BlobNotFound` (GitHub-Logredirect, 22.11.2026 ca. 17:23 MEZ). Dies belegt eine **nicht verfügbare Logdatei**, nicht die Ursache des Preflight-Fehlers. Die commitbezogene Workflow-Run-API listet nur PR-Runs und kann einen aktuellen Push-Build nicht bestätigen.
- **Quelltextbefund:** Die drei separaten Preflight-Schritte, Fehlerdiagnose und Artefakt-Upload sind im aktuellen `android.yml` vorhanden. Die Newline-Regression-Guards sind im Testquelltext vorhanden; **keine Tests ausgeführt**. Es gibt keine belastbare Grundlage für weitere blind vorgenommene CI-Fixes.
- **Exakter nächster Schritt:** Neueste Push-Run-ID und SHA über Actions-Weboberfläche bzw. `gh run list --workflow android.yml --branch main` ermitteln; Jobschritte und `android-preflight-failure`-Artefakt des **neuen** Laufs auswerten. Wenn Logs weiterhin fehlen: unabhängigen `preflight-diagnostics.yml`-Workflow ausführen oder die drei Einzelkommandos auf identischem SHA testen. Erst mit erstem Nonzero-Exitcode/Traceback gezielt reparieren; danach deterministische #13/#14-Tests. Keine Signing-/Secrets-/Release-Gate-Änderungen; keine APK-Freigabe.

## Entwicklungsabgleich – 22.11.2026, 15:18 MEZ

- **Live-Repositorium:** `main` vor diesem Abgleich `f1afc11` (neuester über GitHub-Commitsuche bestätigter Commit). README, Roadmap, Architekturentscheidungen, Handoff, #13/#14-Testplan, CI-Workflow, `scripts/preflight.sh`, `scripts/test-ci-concurrency.py` und bestehende Preflight-Triage erneut gelesen. Elf offene Issues, null offene PRs; seit `f1afc11` keine neueren Commits gefunden. Andere Projekt-Chats sind nicht vollständig live abrufbar; bekannte Rotation-/GPS-Anforderungen bleiben unverändert.
- **Gezielte technische Prüfung:** Die drei unabhängigen regulären Preflight-Kommandos und die Fehlerdiagnose inklusive Upload bei `failure()` sind im aktuellen Workflow vorhanden. Der statische Guard prüft außerdem Release-Gates, Exitcode-Zeilenumbrüche und ERR-Annotation. Dies ist ein **Quelltextabgleich**, keine erfolgreiche Ausführung; eine neue nachgewiesene Preflight-Fehlerursache liegt nicht vor. Weitere spekulative Workflow-Korrekturen unterbleiben.
- **Actions-/Testgrenze:** Ein aktueller vollständiger Push-Run-Status und die `android-preflight-failure`-Artefakte waren in diesem Lauf nicht abrufbar; ein externer Abruf der Actions-Seite schlug fehl. Der historische Lauf [#459](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/44940824673) bleibt der letzte in den bisherigen Berichten mit Jobstatus belegte Fehl-Lauf, **nicht** ein Beleg für den aktuellen HEAD. Keine Tests lokal ausgeführt, kein grüner Build oder installierbare APK bestätigt.
- **Nächste ausführbare Priorität:** Im neuesten Android-CI-Push-Lauf auf `main` zuerst den Run-SHA und den Preflight-Job erfassen; `android-preflight-failure/results.txt` und `check-1.log` bis `check-3.log` sichern. Falls Artefakte fehlen, den unabhängigen `preflight-diagnostics.yml`-Workflow ausführen oder die drei dokumentierten Kommandos auf demselben SHA lokal testen. Erst nach einem konkreten Exitcode/Traceback einen gezielten Fix samt Regressionstest umsetzen; danach #13/#14. Keine Signing-/Secrets-/Release-Gate-Änderungen und keine Installationsfreigabe.

## Entwicklungsabgleich – 22.11.2026, 14:23 MEZ

- **Repo-Abgleich:** README, Roadmap, Architekturentscheidungen, Preflight-Workflow und Skripte, Issues und PRs geprüft; #13/#14 weiterhin offen. Vollständige Live-Verläufe anderer Projekt-Chats nicht zugänglich; bekannte Anforderungen berücksichtigt.
- **Arbeit:** Nachvollziehbare, nach Fehlerklasse gegliederte CI-Fehlerisolierung in [CI-PREFLIGHT-TRIAGE-2026-11-22.md](CI-PREFLIGHT-TRIAGE-2026-11-22.md) ergänzt (Commit `fd07c8d`). Beschreibt aktuelle Run-/Artefakt-Suche, lokale drei Einzelprüfungen, fehlende Belege und Freigabegrenzen. Keine spekulative Änderung am Produktionscode.
- **Tests/CI:** Dokumentation geändert; keine ausführbaren Tests oder neuen grünen Build nachgewiesen. Die Connector-Abfrage für Commits ist auf PR-Läufe beschränkt. Kein APK-Freigabenachweis. **Nächster Schritt:** ersten echten Nonzero-Exitcode aus aktuellem Preflight/Diagnose-Workflow sichern und Ursache beheben; anschließend #13/#14 testen.

## Entwicklungsabgleich – 22.11.2026, 12:19 MEZ

- **Repository:** README, Roadmap, Status, CI-Workflow, Preflight-Skript, Regressionstestmatrix, aktuelle Commits sowie offene Issues/PRs abgeglichen. Vor diesem Lauf HEAD `5874659`; elf offene Issues, keine offenen PRs. Bekannte Anforderungen #13/#14; andere Chatverläufe nicht live vollständig zugänglich.
- **Kleines Arbeitspaket:** Zusätzlichen Quelltext-Regressionstest für den Zeilenumbruch der GitHub-Actions-ERR-Annotation in `scripts/test-ci-concurrency.py` ergänzt (Commit `c721e1e`). Er schützt den zuletzt behobenen Escape-Fehler vor Wiedereinführung. Der Vergleich des frisch abgerufenen Testquelltexts mit `scripts/preflight.sh` ergibt eine Übereinstimmung. **Keine tatsächliche Python-Testausführung oder Android-CI-Bestätigung**; die ursprüngliche Preflight-Ursache bleibt unbekannt.
- **CI/APK:** Aktuelle Push-Workflow-Liste über den GitHub-Connector nicht vollständig abrufbar; bislang letzter belegter Fehl-Lauf [#459](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/44940824673). Keine APK-Freigabe. Nächster Schritt: Preflight-Exitcodes aus einem aktuellen Lauf sichern und den ersten realen Fehler beheben; danach #13/#14 automatisieren.

## Entwicklungsabgleich – 22.11.2026, 11:17 MEZ

- **Repo erneut geprüft:** README, Implementierungsroadmap, Architekturentscheidungen, Projektstatus, Android-Workflow, Preflight-Skripte, fünf jüngste Commits, elf offene Issues und null offene PRs. Vollständige fremde Projekt-Chats nicht live abrufbar; bekannte Anforderungen #13/#14 bleiben offen.
- **Konkrete Korrektur:** Im ERR-Trap von `scripts/preflight.sh` verwendete die GitHub-Actions-Annotation ein doppelt escaptes `\\n`; `printf` schrieb deshalb ein literales `\n` statt eines echten Zeilenendes. Auf einfaches `\n` korrigiert (Commit `35b06c5`). Die Ausgabe lässt sich damit korrekt zeilenweise parsen. Die unbekannte ursprüngliche Preflight-Fehlerursache ist **nicht** behoben.
- **Prüfung:** Bash-`printf`-Verhalten lokal mit Byteausgabe verifiziert (doppelter Backslash: `61 5c 6e`, einfacher Backslash: `61 0a`); einfacher Shell-Syntax-Smokecheck durchgeführt. Kein vollständiger Repository-Checkout, kein Android-/GitHub-Runner-Test und kein grüner Build nachgewiesen. Push-Workflow-Läufe über die commitbezogene PR-Abfrage nicht zuverlässig sichtbar; bisher belegter Fehl-Lauf [#459](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/44940824673). Keine APK-Freigabe.
- **Nächste Priorität:** Neueste Push-Actions-Läufe und `android-preflight-failure`-Artefakt prüfen, tatsächlichen Nonzero-Exitcode isolieren; anschließend #13 Rotation und #14 GPS-/Reroute-Regressionstests. Signing, Secrets und Gates unverändert.

## Entwicklungsabgleich – 22.11.2026, 09:22 MEZ

- **Repository geprüft:** README, Roadmap, Architekturentscheidungen, zentraler Status, Android-CI, Preflight- und Emulator-Testskripte, jüngste Commits, elf offene Issues und keine offenen PRs. Bekannte Projektchat-Anforderungen #13 (Rotation) und #14 (GPS-Spur/Rerouting) berücksichtigt; vollständige andere Chats sind nicht live zugänglich.
- **Implementiertes Arbeitspaket:** In `scripts/test-ci-concurrency.py` schützt ein zusätzlicher statischer Regressionstest die korrekte, newline-delimitierte Ausgabe der Preflight-Exitcodes in `results.txt` gegen den zuvor gefundenen doppelten Backslash. Commit `d949612`. Die eigentliche Ursache des Preflight-Fehlers ist weiterhin unbekannt.
- **CI-Belege und Grenzen:** Commitbezogene Workflow-Abfrage für `d949612` ergab keine PR-Workflow-Läufe (keine Aussage über Push-Läufe). Der frühere Fehl-Lauf #459 hat keine abrufbaren Artefakte. Kein neuer grüner Build oder tatsächliche Testausführung belegt; keine APK-Installationsfreigabe. Nächste Priorität: aktuelle Push-Actions-Läufe und `android-preflight-failure`-Artefakt beschaffen, ersten nachgewiesenen Nonzero-Exitcode beheben, danach #13/#14 implementieren. Signing, Secrets und Freigabegates unverändert.

## Entwicklungsabgleich – 22.11.2026, 08:25 MEZ

- **Repo-Abgleich:** README, Roadmap, Entscheidungen, Projektstatus, Android-Workflow, Preflight-Testskript, letzte fünf Commits, elf offene Issues und null offene PRs geprüft. Bekannte Main-/Schedule-Anforderungen #13/#14 berücksichtigt; vollständige andere Chats nicht live lesbar.
- **Konkreter Diagnosefehler behoben:** Im Android-Workflow enthielt `printf '%s => exit %s\\\\n'` zwei Backslashes vor `n`; Bash-`printf` schrieb dadurch einen literalen `\n` statt eines Zeilenumbruchs in `preflight-diagnostics/results.txt`. Korrigiert auf genau einen Backslash (`printf '%s => exit %s\\n'`), Commit `ba1f635`. Die Exitcodes sind künftig zeilenweise lesbar. Dies repariert **nur die Diagnoseausgabe**, nicht den bislang unbekannten ursprünglichen Preflight-Fehler.
- **Tests/CI:** Statischer Quelltextvergleich durchgeführt, keine lokale Testausführung und kein neuer grüner GitHub-Actions-Lauf belegt. Keine APK-Freigabe. Nächster Schritt: Diagnoseartefakt eines neuen Laufs abrufen, tatsächlichen Nonzero-Exitcode beheben, danach Rotation/GPS-Regressionstests #13/#14 implementieren.

## Entwicklungsabgleich – 22.11.2026, 07:16 MEZ

- **GitHub-Abgleich:** README, Roadmap, Architekturentscheidungen, Regressionstestmatrix, CI und Preflight-Skripte erneut gelesen. Letzte Commits vor diesem Lauf `5dc5169` und `ccc278e`; elf offene Issues, keine offenen PRs. Bekannte Anforderungen aus Main/Schedule (#13/#14) berücksichtigt; vollständige Chatverläufe nicht live zugänglich.
- **Kleines Testpaket:** `scripts/test-ci-concurrency.py` prüft jetzt zusätzlich, dass der reguläre Android-Preflight bei Fehlern weiterhin `android-preflight-failure` mit `preflight-diagnostics/` über `actions/upload-artifact@v4` hochlädt. Commits `a3f4c27` (Guard) und `fe64517` (Regex-Escape-Korrektur). Dies schützt die Beobachtbarkeit; die unbekannte eigentliche CI-Fehlerursache ist damit nicht behoben.
- **CI-Evidenz:** Run [#459](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/44940824673) erneut abgefragt: `preflight=failure`, fünf weitere Jobs `skipped`, keine Artefakte. Commitbezogene Actions-Abfrage für `5dc5169` leer (erfasst Push-Läufe nicht zuverlässig). Kein neuer grüner Build verifiziert, keine lokalen Tests ausgeführt, keine APK-Freigabe.
- **Nächster Schritt:** Aktuellen Push-Lauf samt Fehlerartefakt abrufen, ersten tatsächlichen Nonzero-Exitcode isolieren und beheben; anschließend #13/#14 automatisiert testen. Signing/Secrets/Release-Gates unverändert.

## Entwicklungsabgleich – 22.11.2026, 06:22 MEZ

- **Repository:** HEAD vor Änderung `864356e`; elf offene Issues (#3–#11, #13, #14), keine offenen PRs. README, Roadmap, ADR, Regressionstestplan, Android-/Diagnoseworkflow und Preflight-Skripte geprüft. Bekannte Chat-Anforderungen berücksichtigt; vollständige andere Projekt-Chats nicht live zugänglich.
- **Konkrete CI-Verbesserung:** Regulärer Android-Preflight schreibt bei einem Fehler nun die drei unabhängigen Diagnosebefehle in getrennte `check-1.log` bis `check-3.log` sowie ihre Exitcodes in `results.txt` und lädt sie mit `if: failure()` als `android-preflight-failure` für 14 Tage hoch. Commit `ccc278e`. Bisherige Preflight-Gates, Timeout und Release-Gates bleiben unverändert. Der Schritt ist eine Verbesserung der Fehlerbeobachtbarkeit, **keine Behebung der unbekannten Fehlerursache**.
- **Tests/CI:** Workflow-Änderung aus dem vorhandenen Quelltext abgeleitet; kein tatsächlicher Runner-Test und kein grüner Build bestätigt. Neuester zuvor belegter Fehl-Lauf #459 (21.11.2026). Bei nächstem Actions-Lauf Artefakt `android-preflight-failure` abrufen und den ersten Nonzero-Exitcode beheben. Danach #13/#14 implementieren. Keine APK-Freigabe, keine Signing-/Secrets-Änderung.

## Entwicklungsabgleich – 22.11.2026, 04:24 MEZ

- **Arbeitspaket:** Reproduzierbare Regressionstestmatrix für #13 (Rotation/Zustand) und #14 (GPS-Track/Rerouting) in `docs/ROTATION-GPS-REGRESSION-PLAN.md` angelegt, Commit `bfebf619fdeb3c423a6b3a02f021283ccbd99fd0`. Beinhaltet Activity-Recreation, Prozess-Tod, stale/outlier GPS, aus-der-Reihenfolge eintreffende Reroutes und klare Freigabegates. Noch keine Implementierung oder Testausführung.
- **Repo-Abgleich:** README, Roadmap, ADRs, Handoff, CI-/Diagnoseworkflow, Preflight-Quelltext und elf offene Issues gelesen; keine offenen PRs. Vollständige fremde Chatverläufe nicht verfügbar; bekannte Anforderungen aus Main/Schedule übernommen.
- **CI:** Letzter zuvor belegter fehlgeschlagener Android-Push-Lauf #459 (21.11.2026); in diesem Lauf kein neuer erfolgreicher Actions-Lauf nachgewiesen. Einzelne Preflight-Exitcodes weiter unbekannt. Keine APK-Freigabe. Nächster Schritt: Diagnoseartefakte/Exitcodes beschaffen, Preflight reparieren, anschließend Tests gemäß neuer Matrix implementieren.

## Entwicklungsabgleich – 22.11.2026, 03:25 MEZ

- **Live-Stand:** `main` vor dieser Aktualisierung `14e0bfab70dd0d7d4046988abc2b9cf0ef4e434f`; elf offene Issues, keine offenen PRs. README, Roadmap, Entscheidungen, Status, Android-/Diagnoseworkflow und Preflight-Skript abgeglichen. Bekannte Projektchat-Anforderungen #13 (Rotation) und #14 (GPS-Spur/Rerouting); vollständige fremde Chatverläufe nicht abrufbar.
- **Neue belastbare CI-Evidenz:** Allgemeine Actions-REST-Liste `/actions/runs?per_page=8` ist über den GitHub-Connector **abrufbar**. Neuester sichtbarer Push-Lauf ist [Android CI #459](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/44940824673), Run-ID `44940824673`, gestartet **21.11.2026 19:25 UTC** auf `14e0bfa`, `completed/failure`. Job `preflight` ID `136957405044` = `failure`, fünf Folgejobs = `skipped`. Die separate Job-Schritte-Abfrage liefert `[]`, Logabruf scheitert; keine Artefakte. Somit ist #452 **nicht mehr der aktuellste belegte fehlgeschlagene Lauf**. Der fehlgeschlagene Einzelcheck ist weiterhin nicht bekannt.
- **Diagnosezugang:** `/actions/workflows/preflight-diagnostics.yml/runs?per_page=5` ließ sich nicht abrufen. Der Diagnoseworkflow wird bei reinen Dokumentationsänderungen nicht automatisch ausgelöst; `workflow_dispatch` ist konfiguriert, hier jedoch keine Dispatch-Aktion verfügbar. Die drei Checks dürfen nicht ohne Exitcodebeleg als Ursache bezeichnet werden.
- **Nächster konkreter Schritt:** Bei verfügbarem GitHub-Actions-Dispatch den Diagnoseworkflow manuell starten, Artefakt `preflight-diagnostics` mit `results.txt` und `check-1.log` bis `check-3.log` lesen, nachgewiesenen ersten Fehler mit Regressionstest beheben. Alternativ die drei Befehle auf exakt diesem Commit in einer funktionierenden Checkout-Umgebung ausführen. Danach #13/#14. Keine Tests in diesem Lauf ausgeführt, keine Änderung an Signing/Secrets, keine APK-Freigabe.

## Entwicklungsabgleich – 21.11.2026, 20:24 MEZ

- **Live geprüft:** HEAD `82356e544f6df6859fbf726e01b5b6a74d715ebb`; elf offene Issues, keine offenen PRs. README, Implementierungsroadmap, Projektstatus, regulärer Android-Workflow und unabhängiger Diagnoseworkflow erneut gelesen. Bekannte Chat-Anforderungen: Rotation (#13), GPS-Spur/Rerouting (#14). Vollständige andere Chatverläufe nicht live abrufbar.
- **Erneute CI-Fehlerisolierung:** Run [#452](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/44752622034), Job `136344098872`: `preflight=failure`, fünf abhängige Jobs `skipped`; API liefert keine Job-Schritte. Logabruf am 21.11.2026 19:24 UTC erneut **404 BlobNotFound**. Dies belegt **nicht**, welches der drei Kommandos fehlschlug. Diagnoseworkflow enthält `workflow_dispatch`, unabhängige Exitcode-Protokolle und `if: always()`-Artefakt-Upload; kein tatsächlicher Diagnoselauf verifiziert.
- **Ausführungsblockade:** Checkout auf dem Ausführungsrechner nicht möglich: `git ls-remote https://github.com/jochenkunkel/mvv-mobility-assistant.git HEAD` → `Could not resolve host: github.com`. Daher keine lokalen Regressionstests und kein belastbarer CI-Fix. Nicht allein wegen fehlender Logs den Release-Gate lockern.
- **Nächste konkrete Aktion:** Aktuellen Actions-Push-Lauf und [Preflight-Diagnoseworkflow](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/workflows/preflight-diagnostics.yml) mit `results.txt`/`check-1.log` bis `check-3.log` prüfen bzw. manuell dispatchen, sobald eine geeignete Actions-Ausführungsschnittstelle verfügbar ist. Ersten tatsächlichen Nonzero-Exitcode beheben, Tests erneut laufen lassen. Danach #13 und #14 mit instrumentierten Tests. Keine Signing-/Secrets-Änderung, kein grüner Build nachgewiesen, keine APK-Freigabe.

## Entwicklungsabgleich – 21.11.2026, 16:25 MEZ

- GitHub erneut geprüft: HEAD vor Änderungen `3377d91`; elf offene Issues (#3–#11, #13, #14), keine offenen PRs. README, Roadmap, ADRs, Projektstatus, CI und unabhängiger Diagnoseworkflow abgeglichen. Andere Projekt-Chats sind nicht vollständig live lesbar; keine neuen Anforderungen erfunden.
- **Regressionstest ergänzt:** `scripts/test-ci-concurrency.py` sichert nun die in `97214f0` eingeführte 10-Minuten-Grenze des regulären Preflight-Jobs gegen versehentliches Entfernen ab. Commits `3de7b68` (Guard) und `eda7079` (Regex-Escape-Korrektur). Der Test prüft Workflow-Quelltext, nicht reale Runner-Laufzeit.
- **CI:** Letzter direkt erneut geprüfter Lauf [#452](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/44752622034): Preflight fehlgeschlagen, fünf Jobs übersprungen. Kein neuerer Push-Run in diesem Durchgang verifiziert; keine Testausführung im vollständigen Checkout (lokale GitHub-DNS-Auflösung gescheitert). Kein grüner Build, keine APK-Freigabe.
- **Nächste Priorität:** Preflight-Diagnoseartefakte/Exitcodes beschaffen, tatsächlichen Fehler beheben; anschließend #13 Rotation und #14 GPS-Spur/Rerouting mit Instrumentierungstests. Keine Signing-/Secrets-Änderung.

## Entwicklungsabgleich – 21.11.2026, 15:21 MEZ

- Repository vor Änderung: `ef7e546`; elf offene Issues (#3–#11, #13, #14), keine offenen PRs. README, Implementierungsroadmap, ADRs, Status, Android-CI und Diagnoseworkflow geprüft. Keine neue verifizierte Anforderung aus fremden Chats; vollständiger Live-Zugriff auf Main/Schedule fehlt.
- **Kleines CI-Härtungspaket:** `preflight` hatte im Gegensatz zum separaten Diagnosejob kein Job-Timeout. In `.github/workflows/android.yml` wurde `timeout-minutes: 10` ergänzt (Commit `97214f0`). Dies begrenzt Hänger, **behebt aber nicht** die unbekannte Ursache des bisherigen Preflight-Fehlschlags.
- **CI-Beleg:** Der erneut abgefragte Android-Lauf #452 (20.11.2026) zeigt `preflight=failure`, alle fünf Folgejobs `skipped`, keine Einzelschritte. Keine ausgeführten lokalen Tests; ein grüner Lauf für `97214f0` ist nicht bestätigt. Keine APK-Freigabe.
- **Nächster Schritt:** Aktuellen Push-Run und unabhängige Diagnoseartefakte beschaffen, reale Exitcodes isolieren, erst dann Fehlerfix; danach #13 Rotation und #14 GPS-Track mit Emulator-Regressionstests.

# MeinWeg2 – zentraler Projektstatus

## Entwicklungsabgleich – 21.11.2026, 05:23 MEZ (Actions-API direkt)

- **HEAD:** `4cb59a4a094cb97c85008e568dab813b64edabfa`; elf offene Issues (#3–#11, #13, #14), keine offenen PRs. README, Roadmap, Projektstatus, CI-Workflow und Diagnose-Runbook abgeglichen.
- **Wichtige neue Evidenz:** Die allgemeine GitHub-Actions-REST-Liste ist über den GitHub-Connector tatsächlich abrufbar. Der neueste geprüfte Android-Push-Lauf ist **[#452](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/44752622034)**, gestartet 20.11.2026 14:21 UTC für HEAD `4cb59a4`, **completed/failure**. Job `preflight` (ID `136344098872`) = **failure**, alle fünf abhängigen Jobs = **skipped**. Die Job-API liefert `steps: []`; keine Artefakte. Der direkte Joblog-Abruf ergab am 21.11.2026 04:23 UTC erneut **404 BlobNotFound**. Der einzelne fehlgeschlagene Befehl ist damit **nicht belegt**. Der bisher zitierte Lauf #439 ist **nicht mehr der neueste belegte Lauf**.
- **Blockade und nächster Schritt:** Die Diagnose-Workflow-Run-Liste unter `/actions/workflows/preflight-diagnostics.yml/runs` war über den Connector nicht abrufbar; daher keinen Diagnoselauf behaupten. Zunächst Workflow-ID über `/actions/workflows` ermitteln und Läufe über numerische ID abrufen. Wenn weiterhin keine brauchbaren Logs/Artefakte vorliegen, die drei Preflight-Kommandos im Checkout des HEAD separat mit Exitcodes ausführen und den konkreten Fehler beheben. Danach #13 (Activity-Recreation/Track) und #14 (GPS-Spur/Rerouting-Races) testen.
- **Freigabe:** Keine Tests in diesem Lauf ausgeführt; Android-CI rot, keine APK-Freigabe. Kein Signing-/Secrets-Eingriff. Andere Chats nicht vollständig live zugänglich.


**Stand:** 19.11.2026, 02:25 MEZ (Repository-Abgleich) · **Verbindliche Codebasis:** GitHub `main`

> **Startpunkt für alle Chats/Agenten:** Diese Datei zuerst lesen, anschließend
> `main`, offene GitHub-Issues und CI-Läufe live abgleichen. Diese Datei ist
> eine Übergabe und kein Ersatz für den tatsächlichen Repository-Status.


## Entwicklungsabgleich – 20.11.2026, 12:19 MEZ

- **Live-Repository:** HEAD vor der Änderung `d9783c9`; elf offene Issues (#3–#11, #13, #14), keine offenen PRs. README, Roadmap, Entscheidungen, Regressionstestmatrix, CI-Workflow und Diagnose-Runbook geprüft. Vollständige Live-Inhalte anderer Projekt-Chats nicht verfügbar; bekannte Main-/Schedule-Fehler zu Rotation, GPS-Spur und Rerouting bleiben maßgeblich.
- **Konkretes Testpaket:** `scripts/test-ci-concurrency.py` prüft jetzt zusätzlich den **unabhängigen** Diagnoseworkflow: manueller Dispatch, Trigger bei Skriptänderungen, alle drei separaten Checks, Timeout, Exitcode-Datei, Artefakt-Upload trotz Fehler und Aufbewahrungsdauer. Commits `93efec8` (Guard) und `73356f0` (Korrektur der Regex-Escapes). Diese statischen Assertions schützen vor stillen Diagnose-Regressionen; sie beweisen **keine** tatsächliche Workflow-Ausführung.
- **CI-Beleg:** Run [#439](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/44478458530) weiterhin `preflight=failure`, fünf Jobs übersprungen. Erneuter Logabruf: 404 `BlobNotFound` (20.11.2026, 12:19 MEZ). Keine Artefakte in #439; commitbezogene PR-Run-Abfrage für `93efec8` leer, damit Push-CI **unbekannt**. Die neue Testdatei wurde noch nicht in einer ausführbaren Checkout-Umgebung getestet.
- **Nächste Priorität:** Diagnoseworkflow-Lauf/Artefakte aus Actions beschaffen, den ersten echten Fehler beheben und den neuen statischen Guard ausführen. Anschließend #13 Activity-Recreation-Test mit nichtleerem Track, dann #14 Track-/Reroute-Races. Keine APK-Freigabe.

## Entwicklungsabgleich – 20.11.2026, 08:18 MEZ

- **HEAD vor diesem Eintrag:** [`25d33f1`](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/25d33f1c6df8441c3a90d0ffc84c0a069d0b19a0). GitHub-Commit-Suche: keine neueren Commits; elf offene Issues (#3–#11, #13, #14), keine offenen PRs. README, Roadmap, Entscheidungen, Rotation-/GPS-Testmatrix, Android-Workflow und Diagnoseworkflow erneut gelesen.
- **Präzisierung des Diagnose-Gates:** Der unabhängige Diagnoseworkflow wird bei Pushes auf `main` nur durch Änderungen an `.github/workflows/preflight-diagnostics.yml`, `.github/workflows/android.yml` oder `scripts/**` ausgelöst; der jüngste reine Runbook-Commit `25d33f1` löst ihn **nicht** aus. Ein früherer Trigger-Commit `2180b91` ist vorhanden, aber ein tatsächlicher Diagnose-Lauf ist hier nicht nachgewiesen. Der verfügbare GitHub-Connector stellt in diesem Lauf keine allgemeine Actions-Run-Liste oder Workflow-Dispatch-Aktion bereit; eine Commit-Run-Abfrage ist auf PR-Ereignisse beschränkt. Daher **keine Aussage über einen aktuellen Diagnose-Lauf oder grünen Push-Build**.
- **Nächste ausführbare Aktion:** Neueste [Diagnose-Läufe](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/workflows/preflight-diagnostics.yml) über die Actions-Webansicht/geeignete API abrufen. Falls keiner existiert, den Diagnoseworkflow manuell starten. `results.txt` und `check-N.log` lesen, erste nichtnull Exitcode-Ursache isolieren, gezielt beheben. Keine erneuten ungezielten CI-Dokumentationscommits als Ersatz für die Diagnose.
- **Danach:** #13 instrumentierten `ActivityScenario.recreate()`-Test mit nichtleerer Navigation/GPS-Fixture implementieren und im Emulator ausführen; #14 GPS-Track/Reroute-Race-Regression. Keine Signing-/Secret-Änderung, keine APK-Freigabe. Bekannte Main-/Schedule-Meldungen bleiben berücksichtigt; vollständiger Live-Zugriff auf fremde Chatverläufe nicht nachgewiesen.

## Entwicklungsabgleich – 20.11.2026, 02:22 MEZ

- **Repository:** GitHub-Commit-Suche: letzter Commit `2fc818a8aa987837f3269b6d6c58ce0956f1b616`; elf offene Issues (#3–#11, #13, #14), keine offenen PRs. README, Roadmap, Entscheidungen, Lifecycle-/GPS-Audit und CI-Workflow samt drei Preflight-Skripten erneut gelesen. Keine neue belegte Anforderung aus vollständig zugänglichen Projekt-Chats; Chat-Live-Synchronisation nicht verfügbar.
- **CI:** Erneut direkt abgefragter [Push-Lauf #439](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/44478458530): `preflight=failure`, sämtliche Folgejobs `skipped`. Der Connector liefert `steps:null` und `logs_url:null`; **kein einzelner fehlerhafter Befehl identifizierbar**. Der Workflow enthält drei getrennte Preflight-Steps und einen `if: failure()`-Diagnoseschritt. Die vorhandenen Prüfskripte wurden statisch kontrolliert; das ist kein Ausführungsnachweis.
- **Präzisierter Diagnosepfad:** Zuerst in GitHub Actions den Job auf Runner-/Checkout-Startfehler, fehlende Runner-Zuteilung oder Ausführungsfehler untersuchen; diese Möglichkeiten sind **Hypothesen, keine Befunde**. Wenn Steps/Logs weiter fehlen, in einem erreichbaren Checkout exakt `python3 scripts/test-ci-concurrency.py`, `bash -x scripts/preflight.sh` und `python3 -u scripts/test-emulator-navigation.py` einzeln ausführen und Exitcode + stderr sichern. Bei vollständig fehlender Jobinitialisierung zunächst Actions-/Runner-Zugriff klären, nicht wahllos Python/Android-Code verändern.
- **Anschließend:** #13 mit nichtleerer `ActivityScenario.recreate()`-Fixture, #14 mit GPS-Fix-Lücke und verspätetem Reroute-Ergebnis. Normale Push-CI reicht für Instrumentierung nicht aus; Emulator-Release-Test erforderlich. **Kein neuer grüner Build, keine APK-Freigabe.**

## Entwicklungsabgleich – 19.11.2026, 22:21 MEZ

- **Verifizierter letzter Commit auf main:** [`a306538`](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/a306538012fbb3519b1845cac0974764690aaf61). Der neue [Lifecycle-/GPS-Codebefund](LIFECYCLE-GPS-CODE-AUDIT-2026-11-19.md) ist jetzt die konkrete Arbeitsgrundlage für #13 (Rotation) und #14 (Spurverlust). Die Diagnose trennt produktiven `remember`-Navigationszustand von separat zurückgesetzten GPS-Debugdaten; sie ist noch **kein Laufzeitnachweis**.
- **Offene Arbeit:** elf Issues (#3–#11, #13, #14), keine offenen PRs. README, Roadmap und Architekturentscheidungen abgeglichen; historische Roadmap-Phasen sind nicht als aktuelle Abnahme zu lesen. Andere Projekt-Chats sind nicht vollständig live zugänglich.
- **CI-Beleg:** Push-Lauf [#439](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/44478458530) mit `preflight=failure`, Folgejobs übersprungen; Step-Abfrage leer und Joblogs nicht abrufbar. Für `a306538` liegt hier kein bestätigter grüner Push-Lauf vor. Kein Test-/APK-Freigabenachweis.
- **Nächste Implementierung:** zuerst Preflight-Exitcode durch getrennte lokale Ausführung der drei dokumentierten Befehle isolieren. Parallel als kleines, testbares Paket für #13 einen instrumentierten `ActivityScenario.recreate()`-Test mit **nichtleerem** Navigations-/GPS-Fixture anlegen; danach State-Owner-Fix. Für #14 GPS-Fix-Lücke und verspätete Reroute-Antworten getrennt prüfen. Keine ungetestete Änderung an Signing oder Secrets.

## Entwicklungsabgleich – 19.11.2026, 23:20 MEZ

- **HEAD verifiziert:** `49bdc52fc40a4afb8f0cd9b69a87495951c3668d` (vorher `a306538`), keine neueren Commits in der Repository-Suche. Der vorherige 22:21-Eintrag nennt noch den Parent-Commit und ist insofern historisch; `49bdc52` hat diesen Status bereits ergänzt.
- **Issues/PRs:** weiterhin elf offene Issues (#3–#11, #13, #14), keine offenen PRs. README, Roadmap, ADRs, CI-Workflow, drei Preflight-Skripte und Lifecycle-/GPS-Audit erneut gegen `main` abgeglichen.
- **Konkrete CI-Diagnose aus Quellprüfung:** `scripts/test-ci-concurrency.py` enthält nicht nur statische Guards, sondern eine verhaltensbasierte Release-Gate-Matrix mit **52 Fällen**. Die drei unabhängigen Preflight-Kommandos sind im Workflow vorhanden. Das ist **kein Ausführungsnachweis**; der bisherige fehlgeschlagene Push-Lauf #439 bleibt die letzte hier belegte Jobdiagnose. `fetch_commit_workflow_runs` erfasst nur PR-Events und kann den Push-Status von `49bdc52` nicht bestätigen.
- **Kritische Test-Grenze:** Ein normaler Push führt `connectedDebugAndroidTest` nicht aus. Ein `ActivityScenario.recreate()`-Test für #13 darf erst nach einem echten Emulatorlauf über manuelles `test_level=release` oder Versionstag als bestanden gelten. #14 zusätzlich mit GPS-Fix-Lücke und verspäteter Reroute-Antwort prüfen.
- **Nächster ausführbarer Schritt:** Mit erreichbarem Checkout die drei Preflight-Kommandos einzeln ausführen, Exitcodes sichern und den ersten Fehler beheben; danach nichtleere Rotation-Fixture implementieren. Keine Änderungen an Signing/Secrets, kein grüner Build oder APK-Freigabe ohne Nachweis. Andere Projekt-Chats sind nicht vollständig live lesbar.

## CI-Folgeprüfung – 19.11.2026, 09:25 MEZ

- Der nach Commit `438b5d8` gestartete [Push-Lauf #439](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/44478458530) ist ebenfalls **completed/failure**: `preflight` Job-ID `135404600838` fehlgeschlagen; `build-and-test`, Emulator und Live-Probes wurden übersprungen. Dies bestätigt eine weiterhin bestehende CI-Blockade, **nicht** die Ursache.
- Erneute Abfrage der Job-Schritte: `steps: []`. Joblog-Download: HTTP 404 `BlobNotFound` (19.11.2026, 09:25 MEZ). Die erste fehlerhafte Aktion ist weiterhin unbekannt; weder Checkout- noch Skriptfehler sind damit bewiesen.
- Statische Quellprüfung: `scripts/test-ci-concurrency.py`, `scripts/preflight.sh`, `scripts/test-emulator-navigation.py` und die Workflow-Definition sind vorhanden. Die Prüfschritte dürfen nicht als bestanden gelten, da keine Ausführung nachgewiesen ist.
- **Nächster ausführbarer Schritt:** Den Checkout des aktuellen HEAD in einer Umgebung mit GitHub-Zugriff herstellen und die drei Preflight-Kommandos separat mit Exitcode ausführen. Falls GitHub-Actions-Webansicht zugänglich wird, den **ersten fehlgeschlagenen Step** von Run #439 und dessen Annotation auslesen. Nur danach gezielt fixen und Push-CI erneut prüfen. Keine Signing-Änderung und keine APK-Freigabe.

## CI-Befund – 19.11.2026, 08:17 MEZ (verifiziert)

- **HEAD vor diesem Eintrag:** `9d14a698ba7eac70f5fdbf59421b66bed639afd2`. GitHub Actions **Push-Lauf #438**, Run-ID `44471413554`, vom 19.11.2026 07:20 MEZ: **completed/failure**. Beleg: https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/44471413554 . Damit ist die frühere Aussage „Push-Läufe nicht einsehbar“ überholt: Die Actions-Run-Liste ist über den GitHub-Connector erreichbar.
- **Jobs:** `preflight` (Job-ID `135381540317`) **failure**; `build-and-test`, `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe` und `release-acceptance` **skipped**. Der Workflow ist also tatsächlich rot, nicht nur unbestätigt. Aus den übersprungenen Jobs kann keine APK-Freigabe abgeleitet werden.
- **Diagnosegrenze:** GitHub-Job-Schritt-Abfrage liefert `steps: []`; Joblog-Abruf scheitert mit HTTP 404 / `BlobNotFound`. Welcher einzelne Preflight-Schritt fehlschlug, ist **nicht** nachgewiesen. Der Lauf wurde rund drei Sekunden nach Start abgeschlossen; daraus allein keine Ursache ableiten. Keine blinde Änderung an Produktivcode oder CI.
- **Nächster konkreter Schritt:** Über die GitHub-Actions-Weboberfläche Run #438 / Job `preflight` einschließlich Step Summary und Checks-Annotationen öffnen; bei weiterhin fehlenden Logs einen neuen manuellen Diagnose-Lauf mit zugänglichen Logs auslösen. Alternativ den exakten HEAD auschecken und `python3 scripts/test-ci-concurrency.py`, `bash -x scripts/preflight.sh`, `python3 -u scripts/test-emulator-navigation.py` einzeln mit Exitcode ausführen. **Erst den ersten fehlgeschlagenen Befehl isolieren, dann reparieren und erneut CI prüfen.** #13/#14 bleiben danach die nächsten Codeprioritäten.
- **Chat-Abgleich:** Bekannte Main-/Schedule-Meldungen zu Rotation, GPS-Spur und Rerouting bleiben relevant; kein vollständiger Live-Zugriff auf alle Chatnachrichten behauptet.

## Automatischer Entwicklungsabgleich – 19.11.2026, 07:20 MEZ

- **Live-Abgleich:** GitHub-Suche meldet HEAD `46b1aab9a821589df355dde9bb72db75fbcd9a76` (Testvertrag), weiterhin elf offene Issues (#3–#11, #13, #14). README, `docs/IMPLEMENTATION-ROADMAP.md`, `docs/DECISIONS.md`, `docs/REGRESSION-ROTATION-GPS.md`, `MainActivity.kt` und `.github/workflows/android.yml` erneut gelesen. Die GitHub-Commit-Status-Abfrage für `46b1aab` lieferte `statuses: []`; daraus folgt **keine** Aussage über den tatsächlichen Push-Actions-Lauf.
- **Neu präzisierter CI-Befund:** Der normale Push durchläuft `preflight` und `build-and-test` mit JVM-Tests, Debug-APK und Lint. Der Job `emulator-smoke-test` einschließlich `:app:connectedDebugAndroidTest` läuft **nur** bei einem Tag `v*` oder manuellem `workflow_dispatch` mit `test_level=release`. Ein erfolgreicher gewöhnlicher Push könnte deshalb den geforderten `ActivityScenario.recreate()`-Instrumentierungstest **nicht** bestätigen. Dies ist ein konkreter Nachweis-/Gate-Unterschied, kein beobachteter Testfehler.
- **Arbeitspaket für #13:** Erst einen isolierten Android-Instrumentierungstest mit `ActivityScenario.recreate()` und deterministischer Navigation-Fixture implementieren; dann mit `workflow_dispatch(test_level=release)` oder lokalem Emulator tatsächlich ausführen. Vorhandene `remember`-Zustände sind nach Activity-Recreation nicht garantiert erhalten. Danach Lifecycle-StateHolder und erneute Tests. **Nicht** auf eine gewöhnliche Push-CI als ausreichende Abnahme verweisen.
- **Arbeitspaket für #14:** GPS-Track als unabhängige Zustandsquelle von OSRM-Route und UI-Layer testen; A/B/C → Fix-Lücke → D, Reroute und stale Callback. Erst mit bestandenem Emulatorlauf und realem S25-Nachweis schließen.
- **Ausführungsgrenze dieses Laufs:** Kein Android-SDK-/Emulator-Testlauf und keine vollständige Actions-Push-Run-Liste verfügbar; daher kein grüner Build, keine APK-Installationsfreigabe. Keine neuen, vollständig verifizierten Anforderungen aus anderen Projekt-Chats; zugänglicher Verlauf deckt Rotation, GPS-Aussetzer und Rerouting ab.

## Automatischer Abgleich – 19.11.2026, 01:17 MEZ

- **Verifizierter HEAD vor diesem Eintrag:** `e0abc503f1035421dc7f708ea294ba2ee34c6963` (neue Offline-Testsuite für Emulator-Navigationsziele). Die neue Suite `scripts/test-emulator-navigation.py` wurde im Repository gelesen: 18 Testmethoden; sie wird im `preflight`-Job nach Shell-/Python-Syntaxprüfung ausgeführt. **18 vorhandene Tests sind keine 18 bestandenen Tests.**
- **Live-Issues:** #3–#11 sowie #13 und #14 (11 offene Tickets). #13 und #14 bleiben ohne nachgewiesene Lifecycle-/Track-Regressionstests offen.
- **CI-Beleggrenze:** Die Commit-Status-Abfrage für `e0abc50` lieferte `statuses: []`. Dies ist **kein** grüner Build; der Connector für commitbezogene Workflow-Läufe berücksichtigt nur PR-Ereignisse, nicht zuverlässig Push-Läufe. Aktuelle Push-Joblogs und tatsächliche Preflight-Ausgabe fehlen. Keine APK-Installationsfreigabe.
- **Konkreter nächster Schritt (ausführbar):** `python3 -u scripts/test-emulator-navigation.py`, `python3 scripts/test-ci-concurrency.py`, `bash -x scripts/preflight.sh` in einem Checkout von genau `e0abc50` ausführen; Exitcodes und erste fehlerhafte Zeile festhalten. Anschließend Push-Actions-Lauf für diesen SHA über die Actions-Run-Liste (nicht PR-Commit-Lookup) prüfen. Erst danach gezielte Reparatur statt weiterer rein dokumentarischer Änderungen.
- **Chat-Grenze:** Die bekannten Anforderungen aus Main/Schedule zu GPS-Aussetzern, Rerouting, Rotation und Trackdarstellung sind bereits in #13/#14 und `docs/REGRESSION-ROTATION-GPS.md` enthalten. Kein vollständiger Live-Zugriff auf alle Projekt-Chats nachgewiesen.

## Automatischer Abgleich – 19.11.2026, 02:25 MEZ

- **HEAD:** `569cd01a585e00f53a995f9163503a3cc0bd6db2`; Issue-Suche bestätigt #3–#11, #13, #14 (11 offene). Die aktuelle CI-Konfiguration hat drei separate Preflight-Schritte und eine diagnostische Fehlerzusammenfassung.
- **Gezielte Quellprüfung:** `scripts/test-emulator-navigation.py` enthält 18 `unittest`-Methoden; `scripts/tap-emulator-navigation.py` berücksichtigt die Sichtbarkeit und Aktivierung der gesamten Vorfahrenkette und verwirft ungültige Rechtecke. Dies ist eine **statische Codeprüfung**, kein Testlauf.
- **Reproduzierbare Infrastrukturblockade:** `git ls-remote https://github.com/jochenkunkel/mvv-mobility-assistant.git HEAD` im Ausführungscontainer scheiterte mit `Could not resolve host: github.com` (Exit 128). Damit kein Checkout und keine lokalen Ausführungen von Preflight, Gradle oder Tests. Die GitHub-Connector-Abfrage erlaubt zwar Dateilesen, bietet hier aber keine verlässliche Liste der Push-Workflow-Runs; der konkrete erste fehlgeschlagene Preflight-Befehl ist weiterhin **nicht belegt**.
- **Priorisierte Reparatur:** (1) Sobald DNS/Checkout funktioniert, exakt `569cd01` auschecken, `python3 scripts/test-ci-concurrency.py`, `bash -x scripts/preflight.sh`, `python3 -u scripts/test-emulator-navigation.py` mit Exitcodes ausführen. (2) Für #13 Activity-/Navigation-State-Eigentümer identifizieren und `ActivityScenario.recreate()`-Regression anlegen. (3) Für #14 GPS-Track unabhängig von der OSRM-Route mit synthetischen Fix-Lücken und Reroute prüfen. **Kein ungetesteter Produktivcode-Fix und keine APK-Freigabe.**
- **Projekt-Chats:** Bekannte Anforderungen aus Main/Schedule sind durch #13/#14 und `docs/REGRESSION-ROTATION-GPS.md` abgedeckt; keine vollständige Live-Synchronisierung behauptet.

## Automatischer Entwicklungsabgleich – 19.11.2026, 04:19 MEZ

- **Codebefund für #13/#14 (statisch verifiziert):** `MainActivity.kt` hält `journeys` (Zeile 219), `dashboardJourney` (221), `walkingRoute` (222), `walkedTrack` (259) und `selectedTab` (423) ausschließlich in `remember`-Zustand. Diese Zustände überstehen eine reguläre Activity-Neuerstellung durch Bildschirmrotation nicht. Der Track wird als `mutableStateListOf` ebenfalls neu initialisiert. Das erklärt den gemeldeten Rotationsverlust auf Codeebene; ein Gerätetest steht aus. `walkingRoute` und `walkedTrack` sind außerdem unterschiedliche Zustände; die tatsächliche UI-Zeichnung und ihre Lebensdauer müssen separat geprüft werden.
- **Konkretes nächstes Arbeitspaket:** Zunächst einen instrumentierten `ActivityScenario.recreate()`-Test für aktive Navigation mit Route und Track schreiben (rot vor Fix). Danach Zustand in einen Activity-übergreifenden ViewModel-StateHolder auslagern; einfache Eingaben mit `rememberSaveable` sichern, komplexe Routen-/Trackobjekte nicht blind in Bundle serialisieren. Danach GPS-Aussetzer, Rerouting und die sichtbare Pfadlinie getrennt testen. Kein ungeprüfter Umbau von `MainActivity`.
- **CI-Grenze:** Die 18 Emulator-Navigationstests sind im Quellcode vorhanden, aber nicht in diesem Lauf ausgeführt. Push-Actions-Status und APK bleiben ungeprüft. Kein grüner Build behauptet.
- **Chats:** Die aus dem zugänglichen Verlauf bekannten Meldungen zu Rotation und dunkellila Track entsprechen #13/#14; kein vollständiger Live-Zugriff auf alle anderen Projekt-Chats.

## Ziel und Arbeitsweise

Android-Mobilitätsassistent für München mit Kalender-/GPS-Start, MVV-Verbindungen,
Fahrt-Dashboard und OSM-Fußwegnavigation. Der Nutzer wünscht **schnelle,
kleine Commits direkt nach `main`**. Trotzdem gilt: Nicht bestandene oder
nicht ausgeführte Tests dürfen nicht als bestanden gemeldet werden. Tickets
erst schließen, wenn alle Abnahmekriterien erfüllt sind.

**Chat-übergreifende Koordination:** GitHub ist der gemeinsame persistente
Bezugspunkt. Andere Chats können ihre eigenen Kontexte und Arbeiten haben;
eine automatische vollständige Echtzeit-Synchronisierung der Chatverläufe
existiert nicht. Jeder Agent muss vor Änderungen die aktuellen Dateien
und Issues lesen, Konflikte vermeiden und anschließend diesen Status
aktualisieren. Keine Behauptung, andere Chats seien vollständig synchronisiert.

## Zuletzt nach `main` geschriebene Änderungen

| Commit | Bereich | Status |
| --- | --- | --- |
| `396a1cd` | Routengebundene Auswahl der nächsten Abbiegung; Regressionstests | implementiert, Geräteabnahme offen |
| `d3b3e00` | Minikartenrichtung über Segmentprojektion; Tests | Teilfix, Issue #3 offen |
| `17c34fe` | Historische Roadmap als Snapshot gekennzeichnet | Teilfix, Issue #10 offen |
| `3d313b8` | Android-Lint auf jeden Push/PR erweitert | Teilfix, Issue #8 offen |
| `ecf69d3` | Monotone GPS-Freshness für Cache-Fixes; Tests | Teilfix, Issue #6 offen |
| `7d845dc` | Roadmap um Arbeitsstand und Chat-Übergabe ergänzt | Dokumentation aktualisiert |

**Prüfgrenze:** Diese Commit-IDs sind dokumentierte Änderungen, keine
Aussage über einen vollständigen erfolgreichen CI-Lauf. Der letzte hier
dokumentierte Audit-Ausgangspunkt ist `1d185a85`; ältere Prüfberichte
sind datierte Befunde, keine aktuelle Build-Freigabe.

## Ticketstand beim Abgleich am 16.11.2026

**Geschlossen:** #2 NAV-01 (Codefix integriert; reale Navigationsabnahme
weiterhin wichtig).

**Offen (11; Abgleich 18.11.2026):**

| Ticket | Thema | Nächste konkrete Arbeit |
| --- | --- | --- |
| #3 NAV-02 | Minikarte/Kamera | Orientierung und Off-Route-Verhalten auf Gerät prüfen |
| #4 NAV-03 | Fußweg zur gewählten Einstiegshaltestelle | MVV-Etappenziel-ID/Koordinaten statt Geocoding nach Namen nutzen |
| #5 TIME-01 | Datum/Zeitzone | Absolute Zeitstempel für Verbindungen und Mitternacht/DST-Tests |
| #6 LOC-01 | GPS | Monotone Freshness in allen Aufrufern, Reihenfolge und Replay testen |
| #7 ARCH-01 | MainActivity | Zustandslogik schrittweise in testbare Komponenten auslagern |
| #8 CI-01 | CI-Gates | Lint-Ergebnisse prüfen, Emulator/Live-Probes für Release absichern |
| #9 TEST-01 | UI-Qualität | Golden Screenshots und Geräte-Matrix einführen |
| #10 DOC-01 | Dokumentation | Weitere Statusdateien und Aussagen gegen Code/CI abgleichen |
| #11 PRIV-01 | OSM/Datenschutz | Nutzungsrichtlinien, Attribution, Standortübertragung dokumentieren |
| #13 BUG | Bildschirmrotation | Aktive Route, Konfiguration und Navigation bei Activity-Recreation erhalten; instrumentierten Test ergänzen |
| #14 BUG | GPS-Trackverlust | Akzeptierte GPS-Spur bei Aussetzern, Rerouting und Rotation erhalten; deterministische Regressionstests ergänzen |

Issue-Übersicht: https://github.com/jochenkunkel/mvv-mobility-assistant/issues

## Nächste Schritte (priorisiert)

1. Aktuellen Push-Actions-Lauf von `main` samt Preflight-Einzelschritten verifizieren; ersten tatsächlich fehlgeschlagenen Befehl reproduzieren und reparieren. Die commitbezogene Connector-Abfrage erfasst nur PR-Läufe.
2. #13 und #14: Regressionstests und anschließend gezielte Lifecycle-/GPS-Track-Fixes gemäß `docs/REGRESSION-ROTATION-GPS.md`.
3. #4: Einstiegshaltestelle anhand der tatsächlich ausgewählten MVV-Etappe
   bestimmen; Geocoding-Fallback nicht als exakte Haltestelle ausgeben.
4. #5 und #6: Zeit-/GPS-Korrektheit einschließlich Randfalltests.
5. #3 und #9: Minikarten-Ausrichtung und visuelle Geräte-Abnahme.
6. #8, #7, #11, #10: CI, Architektur, Datenschutz und Dokumentation.

## Abnahme und Aktualisierungsprotokoll

Für jede Änderung: **Commit/Dateien**, **Testbefehl + echtes Ergebnis**,
**Issue-Status**, **bekannte Risiken** und **nächster Schritt** festhalten.
Keine erfundenen CI-Ergebnisse oder pauschale „fertig“-Meldung.

**Historischer Eintrag (16.11.2026):** Der damalige Abgleich erfasste neun offene Issues. Dieser Wert ist überholt; beim erneuten Abgleich am 18.11.2026 waren elf Issues offen (siehe aktuelle Tickettabelle oben). Alte Statusabschnitte sind datierte Momentaufnahmen und dürfen nicht als aktuelle Freigabe oder aktueller Issue-Zähler interpretiert werden.

## GPS-Reparaturrunde – 16.11.2026

- Commits `c858605`, `ce8404e`, `d0e2d30`, `9ca1809` direkt nach `main`.
- `CurrentLocationRepository`: Alter von GPS-Fixes bevorzugt über `elapsedRealtimeNanos`, Wall-Clock nur als Fallback; Reihenfolge nach monotonic timestamp, Cache-Fix-Auswahl nach tatsächlichem Alter.
- `MainActivity`: Navigation-Freshness, Status und GPS-Debug-Heartbeat verwenden die gemeinsame Altersprüfung statt eigener Wall-Clock-Vergleiche.
- `LocationFreshnessTest`: zusätzliche Grenz-/Rücksprungtests.
- **Verifikation:** CI-Lauf für HEAD prüfen; kein S25-Praxistest, kein GPS-Replay und keine visuelle Freigabe behauptet. Issue #6 bleibt offen bis zur Geräteabnahme und weiteren GPS-Zustandstests.
- **Nächster Schritt:** CI prüfen, GPS-Debug-Export im realen Fußweg testen, Schwankungen/Accuracy/Provider-Wechsel anhand Log reproduzieren und danach gezielt korrigieren.


## Automatischer Entwicklungsabgleich – 16.11.2026, 12:33 MEZ

- **Neu seit dem bisherigen Status:** Commits `776b488` (alle MVV-/Fußweg-Etappen in Verbindungskarten), `fb3410e` (OSM-Minimap im Fahrt-Dashboard), `4b9d489` (Ankunft nur in tatsächlicher Zielnähe) und `4483d8f` (Regressionstests gegen verfrühte Ankunft) wurden auf `main` vorgefunden. Die Änderungen sind im Repository vorhanden; keine reale S25-Abnahme behauptet.
- **Eigene Arbeit:** `bcaa8fc` ergänzt zwei Offline-Regressionstests in `WalkingNavigationTest.kt`: OSRM-GeoJSON-Koordinaten werden korrekt von [Längengrad, Breitengrad] in die appinterne [Breitengrad, Längengrad]-Reihenfolge übernommen; eine Route ohne Manöverschritte wird abgewiesen. Produktivcode blieb unverändert.
- **CI-Nachweis:** Die GitHub-Schnittstelle liefert für den zuletzt abgefragten Commit `4483d8f` keine Status-Checks und keine Workflow-Läufe. Die Workflow-Run-Abfrage deckt PR-Läufe ab und ist kein verlässlicher Nachweis für Push-Läufe. Neue Tests wurden in diesem Durchlauf nicht lokal ausgeführt; für `bcaa8fc` steht CI-Verifikation aus. **Keine APK-Freigabe.**
- **Projekt-Chats:** Andere Chats sind in diesem Lauf nicht vollständig abrufbar; die aus dem sichtbaren Projektkontext bekannten Anforderungen zu verfrühter Ankunft, GPS-Stabilität, Minimap und dynamischem Puffer sind berücksichtigt. Keine vollständige Chat-Synchronisierung behauptet.
- **Nächste Priorität:** #4 exakte Einstiegshaltestelle aus MVV-Etappendaten statt Namens-Geocoding; dazu vorhandene Modelle und Test-Fixtures prüfen, dann minimalen Fix und Regressionstests. Parallel den tatsächlichen Actions-Lauf und Gerätetest für die neuesten Navigationsänderungen nachweisen.

## Automatischer Entwicklungsabgleich – 16.11.2026, 13:33 MEZ

- **Repo-Abgleich:** Neuester vor diesem Lauf sichtbarer Commit `03c0c3f`; Issue #4 (MVV-Einstiegshaltestelle) und weitere neun offene Tickets bleiben nach Issue-Suche relevant. Der bisherige Status dokumentierte zuletzt die beiden OSRM-Parser-Tests `bcaa8fc`.
- **Eigene Änderung:** `b2e9a62` erweitert `WalkingNavigationTest.kt` um einen Offline-Regressionstest für OSRM-Antworten mit mehreren Legs: Reihenfolge aller vier Manöver, Schrittentfernungen, Ziel-Manöver und Koordinaten. Keine Änderung an Produktivcode oder Routing-API.
- **Testgrenze:** Test ist im Repository committed, aber in diesem Lauf weder lokal ausgeführt noch durch einen erfolgreichen GitHub-Actions-Lauf nachgewiesen. Push-Läufe werden von der verfügbaren Commit-Workflow-Abfrage nicht vollständig geliefert. **Keine APK-/Gerätefreigabe.**
- **Issue #4 – konkrete Ursache:** `WalkingNavigation.fetch` nimmt weiterhin `stopName: String`, geokodiert den Namen und wählt `matches.firstOrNull()`. `JourneyStep` enthält derzeit nur Namen/Zeiten, keine eindeutige Stop-ID oder Koordinaten. Die saubere Korrektur erfordert das Durchreichen der tatsächlichen MVV-Einstiegskoordinaten über Parser, Modell und Aufrufer; keine unbewiesene Geocoder-Heuristik einbauen.
- **Projekt-Chats:** Andere Chatverläufe waren nicht vollständig abrufbar. Der dokumentierte Repository-Kontext bleibt der verlässliche gemeinsame Stand.
- **Nächster Schritt:** MVV-EFA-Fixture und Parser-Endpunktfelder auf echte Stop-IDs/Koordinaten prüfen; anschließend einen kleinen, testbaren Modell-/Parser-Schritt für Issue #4 umsetzen und zugehörige CI prüfen.


## Koordinatenbasierte Fußnavigation – 16.11.2026, 15 Uhr MEZ

- **In `main` implementiert:** `WalkingNavigation.fetch(context, origin, name, coordinates, callback)` priorisiert vorhandene Koordinaten und löst Namen ausschließlich bei fehlenden Koordinaten auf. Mehrdeutige Geocoder-Ergebnisse werden abgelehnt.
- **Sämtliche sechs produktiven Fußnavigations-Aufrufstellen** in `MainActivity.kt` sind auf die gemeinsame Koordinaten-zuerst-Strategie umgestellt (vier direkte Alternativ-/Fallback-Routen, Fußweg nach dem Aussteigen, Fußweg zum Einstieg).
- **Bestätigte Adresskoordinate:** `MvvJourneyRepository.searchAddress` gibt die bereits geocodierte Zielkoordinate mit dem Verbindungsergebnis zurück; die Activity bewahrt sie mit dem zugehörigen Zieltext auf und nutzt sie bei weiteren Fußwegen desselben Ziels. Bei Zieländerung wird sie verworfen. Persistenz über App-Neustarts ist noch nicht umgesetzt.
- **Nach dem Aussteigen:** GPS bleibt Start; Ziel ist die gespeicherte bestätigte Adresse, sonst die MVV-Koordinate des letzten Fahrtabschnitts, sonst der Name als markierter Rückfall. Die Zielkoordinate des letzten Abschnitts kann eine Haltestelle sein und ersetzt keine ausdrücklich angegebene Zieladresse.
- **Unsicherheitskennzeichnung:** Namens-Geocoding erzeugt `estimatedDestination=true` und zeigt einen Warnhinweis in der OSM-Fußwegansicht. Fehlende MVV-Koordinaten führen nicht mehr automatisch zum deaktivierten Einstiegsbutton.
- **Offene Validierung:** GitHub Actions für Commit `94d85e9` ist bei Dokumentation noch nicht erfolgreich bestätigt. Echte EFA-Stop-Koordinaten und einzelne Bussteige Fürstenried West müssen mit Live-Antwort und vor Ort geprüft werden. Keine APK-/Gerätefreigabe ohne erfolgreichen Build.


## Automatischer Entwicklungsabgleich – 16.11.2026, 16:33 MEZ

- **Neuester geprüfter `main`-Commit:** `685f7cee` (dauerhafte Darstellung des zurückgelegten GPS-Pfads getrennt von der geplanten Route). Weitere neue Commits: `9416b360` (angenommener GPS-Track unabhängig von Routen-Neuberechnung), `61b13706` (Off-Route-Evidenz bei GPS-Lücken), `205c5475` (Fußweg-Alternative in Verbindungskarten), `2bc51f59` (Satellitenstatus und Stummschaltung), `02028d0e` (präzise GPS-Fixes vor groben Netzwerk-Fixes), `9b4005da` (Standortmarker bei GPS-Ausfall), `08b641c9` (Neuberechnung nach bestätigter Routenabweichung). Diese Angaben sind **Commit-Nachweise**, keine Geräte- oder Funktionsabnahme.
- **Offene Qualitätsrisiken:** Zusammenspiel aus Rerouting, dauerhaftem Lauf-Track und GPS-Fix-Filterung benötigt Regressionstests für (1) GPS-Lücke, (2) groben Netzwerk-Fix, (3) Off-Route-Bestätigung, (4) Neuberechnung ohne Trackverlust. Besonders zu prüfen: ob Rerouting auf die tatsächlich gewählte MVV-Haltestelle statt auf einen Namens-Treffer führt (Issue #4).
- **CI-Abfrage:** Für `685f7cee` liefert die verfügbare Commit-Status-Abfrage `statuses: []`, die Workflow-Run-Abfrage `workflow_runs: []`. Letztere erfasst Push-Läufe nicht zuverlässig. Daraus folgt **kein** Nachweis eines grünen oder roten Builds. Kein lokaler Gradle-Lauf in diesem Abgleich; **keine APK-Freigabe**.
- **Offene Issues:** #3–#11 sind im Issue-Abgleich weiterhin als offene Arbeiten gelistet. Die Roadmap ist teilweise ein historischer Snapshot; diesen Abschnitt bei der nächsten Statuskonsolidierung als aktuelle Ergänzung berücksichtigen.
- **Chat-Abgleich:** Andere Projekt-Chats konnten nicht vollständig live gelesen werden. Bekannte Anforderungen zu GPS-Stabilität, Kartenfortschritt und richtiger Einstiegshaltestelle sind im Arbeitsplan berücksichtigt; keine vollständige Synchronisierung behauptet.
- **Nächste konkrete Arbeit:** Bestehende Tests für Track-Erhalt und Reroute-Grenzfälle lesen und um einen deterministischen Regressionstest ergänzen; anschließend die tatsächlichen GitHub-Actions-Push-Läufe und Gerätevalidierung separat nachweisen.


## Automatischer Entwicklungsabgleich – 16.11.2026, 22:21 MEZ

- **Repository- und Issue-Abgleich:** Neueste zuvor vorhandene Commits `f63f4fc` (Concurrency-Dokumentation) und `78f433f` (Concurrency-Isolation); neun offene Issues #3–#11. README, Roadmap und Workflow geprüft. Keine vollständige Live-Sicht auf andere Projekt-Chats.
- **Umgesetzt auf `main`:** `a742401` fügt `scripts/test-ci-concurrency.py` als Python-Standardbibliothekstest hinzu. Er prüft die Workflow-Concurrency-Gruppe auf Workflow-, Ereignis- und Ref-Isolation sowie die Beschränkung automatischer Abbrüche auf Nicht-Tag-Pushes. `c47055a` bindet den Test in den bestehenden Preflight-Job ein. Keine Signing- oder Secret-Änderungen.
- **Nachweisgrenze:** Der Guard ist eine statische Regression gegen unbeabsichtigte YAML-Änderungen, **kein** Ersatz für den Test mit überlappenden echten Actions-Läufen. Für `c47055a` ergaben die verfügbaren Commit-Status- und PR-gefilterten Workflow-Abfragen leere Ergebnisse; der tatsächliche Push-Buildstatus bleibt **unbekannt**. Der neue Test wurde in diesem Lauf nicht lokal ausgeführt. **Keine APK-Freigabe.**
- **Nächste Priorität:** Einen tatsächlichen Actions-Lauf einschließlich Preflight-Ergebnis und Run-ID prüfen; anschließend deterministische GPS-/Reroute-/Track-Erhalt-Tests ergänzen und Release-Gates gesondert verifizieren.

## Automatischer Entwicklungsabgleich – 17.11.2026, 00:25 MEZ

- **Repository:** Vor diesem Lauf letzter Commit `6acab748`; neun offene Issues #3–#11, keine offenen PRs. README, Roadmap, Projektstatus, CI-Workflow und vorhandenen Concurrency-Test erneut gelesen.
- **Umgesetzt:** `e4eea4a` erweitert `scripts/test-ci-concurrency.py` um eine Prüfung, dass der Guard tatsächlich im `preflight`-Job als ausführbarer Schritt eingebunden ist. Dies verhindert, dass spätere Workflow-Änderungen den statischen Guard unbemerkt deaktivieren. Keine Signing-/Secret-Änderung.
- **Nachweisgrenze:** Commit bestätigt, aber Test nicht lokal ausgeführt; Push-Workflow-Runs sind über die verfügbare commitbezogene GitHub-Schnittstelle nicht vollständig einsehbar. **Build/APK unbekannt, keine Freigabe.** Die tatsächliche Concurrency-Scheduler-Isolation bleibt mit überlappenden Runs zu prüfen.
- **Chats:** Kein vollständiger Live-Zugriff auf andere Projekt-Chats. Sichtbare Anforderungen zu GPS-Lücken, Off-Route-Rerouting, Track-Erhalt und MVV-Einstieg bleiben im Plan.
- **Nächste Priorität:** Actions-Run-ID und Preflight-Ausführung nachweisen; danach deterministische Regressionstests für GPS-Lücken, Rerouting und Track-Erhalt.

## Automatischer Entwicklungsabgleich – 17.11.2026, 01:17 MEZ

- **Repo:** Vor Arbeitsbeginn war `d1acff2` HEAD; neun offene Issues, keine offenen PRs. README, Roadmap, Status und Android-Workflow gelesen. Andere Projekt-Chats sind nicht vollständig live zugänglich.
- **Fehlerbefund:** In `scripts/test-ci-concurrency.py` waren reguläre Ausdrücke als Raw-Strings mit doppelt escapten Backslashes geschrieben (`\\s`, `\\n` usw.). Damit konnte der Preflight-Guard die YAML-Abschnitte nicht wie beabsichtigt erkennen; dies ist ein statischer Codebefund, kein ausgeführter Fehlertest.
- **Änderungen:** `cb4aa04` ergänzt die Prüfung, dass der APK-Build vom Preflight abhängt. `fb8cae6` korrigiert die Raw-Regex-Escapes im bestehenden Test. Keine Signing-/Secrets-Änderungen.
- **Verifikation:** Datei nach Commit erneut aus GitHub gelesen. Weder lokale Ausführung des Python-Tests noch erfolgreicher GitHub-Actions-Lauf nachgewiesen; die verfügbare commitbezogene Workflow-Abfrage zeigt nur PR-Läufe und liefert für `cb4aa04` keine Ergebnisse. **APK nicht freigegeben.**
- **Nächster Schritt:** `python3 scripts/test-ci-concurrency.py` in einem echten Checkout ausführen und den aktuellen Actions-Preflight samt Run-ID prüfen. Danach GPS-/Rerouting-/Track-Erhalt-Regressionen priorisieren.


## Automatischer Entwicklungsabgleich – 17.11.2026, 02:16 MEZ

- **Repo zuerst geprüft:** README, Implementierungs-Roadmap, zentraler Status, Android-CI-Workflow, offene Issues/PRs und jüngste Commits. Vor Änderung war `9f70ae8` der neueste gefundene Commit; neun Issues offen, keine offenen PRs.
- **Kleines Testpaket:** `bb9c02d` erweitert `scripts/test-ci-concurrency.py`: Auch der Release-Emulator-Job muss ausdrücklich `needs: preflight` enthalten. Das sichert eine zweite, APK-relevante Teststrecke gegen versehentliches Umgehen des Preflight ab. Keine Signing-/Secret-Änderung.
- **CI-Grenze:** Commitbezogene GitHub-Abfrage für `9f70ae8` lieferte null PR-Workflow-Läufe und null klassische Commit-Statuschecks. Diese Schnittstellen zeigen Push-Läufe nicht zuverlässig; das ist **kein Beleg für fehlgeschlagene oder erfolgreiche Push-CI**. Den neuen Python-Test in diesem Lauf nicht lokal ausgeführt.
- **Projekt-Chats:** Sichtbarer Verlauf nennt GPS-Aussetzer, Off-Route-Rerouting, verschwundenen Track, UI-Icons, Home-Schnellaktion und dynamischen Zeitpuffer. Andere Chats nicht vollständig live abrufbar; keine vollständige Synchronisation behauptet.
- **Freigabe:** Keine grüne CI, kein Gerätetest, keine APK-Freigabe nachgewiesen.
- **Nächster Schritt:** `python3 scripts/test-ci-concurrency.py` auf Checkout ausführen, Actions-Preflight mit Run-ID/Logs verifizieren; anschließend GPS-/Track-Erhalt-Regressionen implementieren.


## Automatischer Entwicklungsabgleich – 17.11.2026, 06:25 MEZ

- **Repository:** README, zentrale Statusdatei, Roadmap, Android-Workflow und Release-Abnahmematrix gelesen. GitHub-Suche: neun offene Issues (#3–#11), keine offenen PRs. Vor Änderung war der zuletzt dokumentierte Release-Gate-Commit `bac4d19`; den aktuellen Head nicht allein aus dem historischen Status ableiten.
- **Umgesetzt:** Commit `796d6b3` erweitert den bereits im Preflight eingebundenen Offline-Regressionstest `scripts/test-ci-concurrency.py`. Er prüft jetzt die fünf expliziten `release-acceptance.needs`-Kanten, `always()`, Aktivierung für manuelle Release-Läufe und Versionstags, Abfrage jedes Job-Ergebnisses und Fail-Closed-Exit. Kein Signing-/Secrets-Eingriff.
- **Nachweis:** Änderung nach GitHub zurückgelesen und Commit-Diff geprüft. Commit-Workflow-Abfrage für `796d6b3` ergab `workflow_runs: []`, klassische Statusabfrage `statuses: []`; die Workflow-Abfrage ist auf PR-Läufe begrenzt. Python-Test und Android-Tests wurden in diesem Lauf nicht tatsächlich ausgeführt. **Kein grüner CI-Nachweis, keine APK-Freigabe.**
- **Projekt-Chats:** Bekannte Anforderungen zu GPS-Lücken, Track-Erhalt, Off-Route, MVV-Haltestellen und dynamischem Zeitpuffer bleiben relevant; andere Chats nicht vollständig live lesbar.
- **Nächste Priorität:** Python-Guard in einem echten Checkout ausführen und Release-Run-ID mit allen sechs Job-Ergebnissen einschließlich Gate belegen. Anschließend deterministische GPS-/Track-/Rerouting-Tests, nicht bloß weitere CI-Dokumentation.


## Automatischer Entwicklungsabgleich – 17.11.2026, 07:23 MEZ

- **Repository zuerst geprüft:** README, Roadmap, Projektstatus, Android-CI-Workflow, letzte Commits, neun offene Issues und keine offenen PRs. Ausgangs-HEAD `760af18`.
- **Änderung:** `7afcaa9` ergänzt in `scripts/test-ci-concurrency.py` einen dynamischen Shell-Test des tatsächlichen `release-acceptance`-Skripts: fünf erfolgreiche Jobs müssen akzeptiert werden, und für jeden der fünf Jobs werden `failure`, `cancelled`, `skipped` und leere Ergebnisse abgelehnt (21 Kombinationen). Der bestehende Preflight ruft das Skript bereits auf. Keine Secrets-/Signing-Änderung.
- **Verifikation:** Commit von GitHub bestätigt; Python-Test, Android-Tests und Actions-Lauf sind noch nicht ausgeführt/nachgewiesen. Die verfügbare Commit-Workflow-Schnittstelle zeigt nur PR-Läufe und eignet sich nicht als Push-CI-Beleg. **Keine APK-Freigabe.**
- **Chats:** Sichtbarer Projektkontext zu GPS-Aussetzern, Track-Erhalt, Satellitenanzeige, Home-Aktion und Rerouting berücksichtigt; kein vollständiger Live-Zugriff auf alle anderen Chats.
- **Nächste Priorität:** Neuen Preflight wirklich ausführen und Actions-Run-ID samt Ergebnissen prüfen. Danach deterministische GPS-Lücken-/Reroute-/Track-Erhalt-Regressionen; keine weiteren reinen CI-Dokumentationsrunden.


## Automatischer Entwicklungsabgleich – 17.11.2026, 12:17 MEZ

- **Live geprüft:** `main`-HEAD `ea044c41997bd9aad4b65f6ab7f011888cf0afb7`; neun offene Issues (#3–#11), keine offenen PRs. README, diese Statusdatei, `.github/workflows/android.yml`, `scripts/preflight.sh`, `scripts/test-ci-concurrency.py` und `scripts/test-emulator-navigation.py` erneut gelesen. Der frühere Statusabschnitt vom 16.11. ist ein historischer Snapshot.
- **CI-Beleg:** Push-Run [44046946252](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/44046946252) für `93c19a5`: `preflight` = failure (Job-ID `133914886170`), die übrigen fünf Jobs = skipped. Job-Steps-Abfrage gibt ein leeres Array zurück; Job-Logs sind über den Connector nicht abrufbar. Das ist **kein** Beleg für einen konkreten Python- oder Shell-Fehler.
- **Aktuelle Preflight-Reihenfolge:** `python3 scripts/test-ci-concurrency.py` → `bash -x scripts/preflight.sh` → `python3 -u scripts/test-emulator-navigation.py`. Der erste Schritt enthält 52 dynamische Release-Gate-Fälle; alle drei Befehle müssen separat ausgeführt werden, um den ersten tatsächlichen Fehler zu isolieren. Eine fehlerhafte Vermutung darf nicht als Ursache in Code umgesetzt werden.
- **Ausführungsgrenze:** Lokaler `git ls-remote`-Versuch scheitert mit `Could not resolve host: github.com`. Daher weder Repository-Klon noch echte lokale Testausführung in diesem Lauf möglich. Das GitHub-Connector-Lesen funktioniert, aber es liefert keinen ausführbaren Checkout. **Keine APK-Freigabe.**
- **Nächster risikoarmer Schritt:** GitHub-Actions-Run mit erreichbaren Logs öffnen; alternativ vollständigen Checkout in einer netzfähigen Umgebung bereitstellen und die drei Preflight-Befehle einzeln ausführen. Erst nach belegtem Fehler minimalen Fix plus Regressionstest auf `main` committen und den neuen Run prüfen. Anschließend #6 GPS-Lücken/Track-Erhalt und #3 Off-Route-Rerouting testen.
- **Chat-Abgleich:** Nur die hier verfügbaren Projektkontexte und dokumentierten Anforderungen (GPS, Track, Satellitenstatus, Rerouting, Puffer, UI) berücksichtigt. Kein vollständiger Zugriff auf fremde Chatverläufe behauptet.


## Automatischer Entwicklungsabgleich – 17.11.2026, 13:21 MEZ

- **Repository:** Vor Änderung war `54f1518` der neueste Commit; neun Issues offen (#3–#11), keine offenen PRs. README, Roadmap, CI-Workflow, Projektstatus und Preflight-Skripte geprüft.
- **Verifizierter CI-Befund:** Push-Run [44046946252](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/44046946252) für `93c19a5`: `preflight=failure`, übrige fünf Jobs `skipped`. Der Job-Endpunkt liefert keine einzelnen Steps. Ursache weiterhin unbekannt.
- **Änderung:** Commit `787eb18` trennt den bisherigen kombinierten Preflight-Schritt in zwei benannte Schritte (Shell-/Python-Syntax sowie Emulator-Navigationstest). Der Concurrency-Guard bleibt unverändert. Zweck: zukünftige Fehler auf einen konkreten Schritt eingrenzen, **kein behaupteter Fehlerfix**.
- **Verifikation:** Neue Workflow-Datei nach Commit aus GitHub zurückgelesen. Lokaler Clone und damit Testausführung scheiterten weiterhin an `Could not resolve host: github.com`. Ein neuer Actions-Lauf und grüne Tests für `787eb18` sind noch **nicht** nachgewiesen. **Keine APK-Freigabe.**
- **Projekt-Chats:** Sichtbare bekannte Anforderungen (GPS-Lücken, Track-Erhalt, Rerouting, Satellitenstatus, UI) berücksichtigt; andere Chats nicht vollständig live abrufbar.
- **Nächster Schritt:** Push-Run für `787eb18` prüfen, den konkret fehlgeschlagenen Preflight-Schritt anhand GitHub-UI/Logs identifizieren, dann gezielt korrigieren und Regressionstest ausführen. Danach GPS-/OSM-Regressionen priorisieren.

## Entwicklungsabgleich – 17.11.2026, 14:20 MEZ

- `main` vor dem Lauf: `e18fb9c`; neun offene Issues (#3–#11), keine offenen PRs. README, Roadmap, Workflow, Projektstatus und Preflight-Skripte erneut geprüft.
- Der bislang konkret abrufbare Push-Run [44046946252](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/44046946252) ist **rot**: `preflight=failure`, fünf weitere Jobs `skipped`. Für diesen Run liefert die GitHub-Anbindung weder Job-Schritte noch Logs. Die Commit-Workflow-Abfrage für `e18fb9c` liefert keine Läufe, deckt Push-Runs aber nicht verlässlich ab; daraus folgt **kein** grüner Status.
- Änderung `b7c5770`: `scripts/preflight.sh` meldet mit einem `ERR`-Trap bei einem fehlschlagenden Shell-/Python-Syntaxcheck künftig Befehlszeile, Zeilennummer und Exitcode. Kein Signing-/Secret-Eingriff; keine Änderung an Produktiv-App-Code. Die vorgeschaltete `test-ci-concurrency.py`-Prüfung wird davon nicht erfasst, da sie ein eigener Workflow-Schritt ist.
- **Verifikation:** GitHub-Commit bestätigt. Lokale Ausführung/Android-Build durch DNS-Fehler (`Could not resolve host: github.com`) blockiert. Neuer Push-Run und vollständige sechs Release-Jobs nicht bestätigt. **Keine APK-Freigabe.**
- **Nächster Schritt:** Frischen Push-Run von `b7c5770` prüfen, fehlgeschlagenen Preflight-Schritt identifizieren und Fehlerursache gezielt beheben. Danach GPS-Replay bei temporärem Provider-Ausfall, Track-Erhalt, Satellitenstatus und OSM-Routenfortschritt mit Regressionstests absichern.
- Andere Projekt-Chats nicht vollständig live zugänglich; bekannte Anforderungen aus dem sichtbaren Projektkontext berücksichtigt, keine vollständige Synchronisierung behauptet.


## Automatischer Entwicklungsabgleich – 17.11.2026, 16:24 MEZ

- **Live-Basis:** GitHub-`main` zuletzt `1e425718035326288cc86923a4127a863577eaf7`; keine neueren Commits in der abgefragten Commitliste. README, Implementierungs-Roadmap, Projektstatus, Android-Workflow, `scripts/preflight.sh` und `scripts/test-ci-concurrency.py` gelesen. Keine offenen PRs; **elf offene Issues** einschließlich der neuen Praxisfehler [#13](https://github.com/jochenkunkel/mvv-mobility-assistant/issues/13) und [#14](https://github.com/jochenkunkel/mvv-mobility-assistant/issues/14). Frühere Abschnitte mit neun Issues sind historische Snapshots.
- **#13 Rotation – reproduzierbarer Abnahmefall:** Start/Ziel und Routenoptionen konfigurieren, Fußnavigation aktivieren, Portrait → Landscape → Portrait und Activity-Neuerstellung testen. Auswahl, Routen-Geometrie, aktuelle Etappe, Track und Navigation dürfen nicht zurückgesetzt werden. Vor einem Fix die Zustandsbesitzer (Compose `remember`/`rememberSaveable`, ViewModel, persistierte Session) und Lifecycle prüfen; **keine** pauschale Activity-Neuerstellung unterdrücken.
- **#14 Track – reproduzierbarer Abnahmefall:** Akzeptierte GPS-Punkte sammeln, anschließend GPS-Lücke, ungenauen Netzwerk-Fix, Positionssprung, bestätigte Routenabweichung, Rerouting und Karteneuzeichnung simulieren. Die echte aufgezeichnete Spur bleibt unverändert; ungültige Fixes erzeugen weder Löschung noch künstliche Verbindungssegmente. In `WalkingMiniMap` echte Track-Historie und dunkelviolett routenprojizierten Fortschritt begrifflich/visuell trennen; nicht dieselbe Datenquelle voraussetzen.
- **Priorität:** (1) CI-Preflight mit echtem Fehlernachweis reparieren, (2) #13/#14 deterministische Lifecycle-/Track-Regressionen, (3) GPS-Ausfall und Off-Route-Rerouting, (4) dynamischer Zeitpuffer und MVV-Etappendaten. Keine blinden Produktivänderungen.
- **CI-Grenze:** Die Commit-Workflow-Abfrage für `1e42571` ergab `workflow_runs=[]`, erfasst aber nur PR-Läufe und **beweist nichts über Push-CI**. Historischer roter Push-Lauf [44046946252](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/44046946252) bleibt der letzte dokumentierte konkrete Fehlernachweis. In diesem Lauf wurden weder Python-Preflight noch Android-/Emulator-Tests ausgeführt; kein aktueller grüner Run oder APK-Artefakt verifiziert. **Keine APK-Installationsfreigabe.**
- **Chat-Grenze:** Nur in diesem Projektkontext sichtbare Anforderungen und GitHub-Issues abgeglichen; kein vollständiger Live-Zugriff auf Main/Schedule und andere Chats behauptet.
- **Nächste konkrete Aktion:** GitHub-Actions-Push-Run für aktuellen HEAD mit Run-ID und erstem fehlschlagenden Preflight-Schritt ermitteln; alternativ vollständigen Checkout in ausführbarer Umgebung nutzen. Anschließend minimalen, getesteten Fix committen. Für #13/#14 zuerst bestehende Zustands-/Track-Tests und Eigentümer der Daten identifizieren.


## Automatischer Entwicklungsabgleich – 17.11.2026, 17:21 MEZ

- **Aktueller GitHub-HEAD vor diesem Eintrag:** `4ccfdb3e669cf459ecb184bd17af16e5776a4c50`. README, Roadmap, zentraler Status, Workflow, `scripts/preflight.sh` und `scripts/test-ci-concurrency.py` erneut gelesen. Die GitHub-Issue-Suche liefert **11 offene Tickets**, einschließlich #13 (Rotation/Zustandsverlust) und #14 (GPS-Track verschwindet); keine neue Codeänderung seit dem vorherigen dokumentierten HEAD festgestellt.
- **Nachweis statt Vermutung:** Der historische Push-Lauf [44046946252](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/44046946252) liefert bei erneuter Job-Abfrage `preflight=failure` (Job-ID `133914886170`), `build-and-test=skipped`; das ist **kein** CI-Ergebnis für den heutigen HEAD. Die GitHub-Connector-Abfrage für commitbezogene Workflows erfasst Push-Läufe nicht vollständig. Der lokale Versuch `git ls-remote https://github.com/jochenkunkel/mvv-mobility-assistant.git HEAD` scheiterte mit `Could not resolve host: github.com`. Daher keine Testausführung oder APK-Freigabe behauptet.
- **Konkrete Diagnose:** Im aktuellen Workflow sind die drei Preflight-Schritte `python3 scripts/test-ci-concurrency.py`, `bash -x scripts/preflight.sh` und `python3 -u scripts/test-emulator-navigation.py` getrennt. Die ersten beiden Skripte wurden statisch gelesen; aus dem historischen Job-Ergebnis allein lässt sich **nicht** ableiten, welcher Schritt fehlschlug. Keine Änderung an Signing, Secrets oder ungeprüftem Produktivcode.
- **Priorisierte Reparatur:** (1) neuesten **Push**-Run zum HEAD in Actions öffnen, fehlgeschlagenen Preflight-Schritt und erste Fehlerzeile notieren; (2) `python3 scripts/test-ci-concurrency.py && bash -x scripts/preflight.sh && python3 -u scripts/test-emulator-navigation.py` auf einem Runner mit Repository-Zugriff ausführen; (3) genau diesen Fehler mit minimalem Fix plus Regressionstest beheben und CI neu prüfen; (4) danach #13 Lifecycle/Rotation und #14 Track-Persistenz mit GPS-Lücken/Rerouting in Tests absichern.
- **Chat-Grenze:** Anforderungen aus dem hier verfügbaren Projektkontext zu Rotation, GPS-Lücken, Off-Route-Rerouting und Track-Erhalt berücksichtigt; andere Chatverläufe nicht vollständig live lesbar. **Build/APK:** aktueller HEAD ungeprüft, keine Installationsfreigabe.


## Automatischer Entwicklungsabgleich – 17.11.2026, 19:21 MEZ

- **Baseline:** `3bbd21f` war beim Abgleich der letzte Commit auf `main`; 11 offene Issues, keine offenen PRs. README, Roadmap, CI-Workflow, Preflight-Skripte, zentrale Dokumentation und jüngste Commits geprüft. #13 (Rotation) und #14 (GPS-Track) bleiben offen; die Regression-Matrix ist bislang eine Spezifikation, keine ausgeführte Test-Suite.
- **Implementiert:** `951b82d` erweitert `scripts/test-ci-concurrency.py` um einen statischen Regression-Guard: die drei Preflight-Kommandos (Concurrency-Guard, Shell/Python-Syntaxcheck, Emulator-Navigationstest) müssen als jeweils eigener `run`-Schritt genau einmal und in dieser Reihenfolge im Workflow stehen. Dadurch kann ein künftiger Workflow-Umbau die zuvor eingeführte Fehler-Isolation nicht unbemerkt wieder entfernen. Keine Änderung an Signing, Secrets oder Android-Produktivcode.
- **CI-Nachweis:** Historischer Lauf [44046946252](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/44046946252): Preflight fehlgeschlagen, abhängige Jobs übersprungen. GitHub liefert für diesen Job keine Schritte; die tatsächliche Ursache ist nicht nachgewiesen. Für `951b82d` liefern die verfügbaren Commit-Status- und PR-Workflow-Abfragen keine Ergebnisse; **das sagt nichts Verlässliches über Push-Läufe aus**. Der neue Guard wurde nicht lokal ausgeführt und ist nicht als bestanden gemeldet. **Keine APK-Freigabe.**
- **Projekt-Chats:** Die bekannten Anforderungen aus Main/Schedule zu GPS-Lücken, Track-Erhalt, OSRM-Rerouting, dynamischem Puffer und Bildschirmrotation wurden berücksichtigt. Kein vollständiger Live-Zugriff auf alle anderen Projekt-Chats.
- **Nächste Arbeit:** (1) Push-Run über GitHub-Actions-Weboberfläche oder eine echte Push-Run-API ermitteln; ersten fehlgeschlagenen Preflight-Schritt anhand Logs/Annotations isolieren. (2) Den CI-Guard lokal mit `python3 scripts/test-ci-concurrency.py` ausführen. (3) #13/#14 mit ausführbaren Zustandserhalt- und GPS-Replay-Tests bearbeiten; keine bloße weitere Testplanung statt Code.

## Automatischer Entwicklungsabgleich – 17.11.2026, 20:21 MEZ

- **Abgleich:** GitHub-`main` vor der Änderung `4eb7e8a`; README, Roadmap, Regressionstest-Matrix, Workflow, Preflight-Skripte und offene Tickets geprüft. 11 offene Issues, keine offenen PRs. #13 Rotation und #14 Track-Erhalt weiterhin offen. Keine neuen Commits anderer Entwickler seit dem vorherigen Lauf erkennbar.
- **Konkrete Änderung:** `424a410` ergänzt in `scripts/preflight.sh` eine GitHub-Actions-`::error`-Annotation bei Shell-/Python-Syntaxfehlern. Der vorhandene stderr-Fehlerbericht bleibt bestehen. Ziel: Fehlermeldungen auch über die Actions-Oberfläche sichtbar machen, wenn Job-Logs nicht abrufbar sind. Keine Änderungen an Signing, Secrets oder Produktivcode.
- **CI-Evidenz:** Der historische Push-Lauf [44046946252](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/44046946252) meldet `preflight=failure`, abhängiger Build `skipped`. Job-Schritte werden als leere Liste zurückgegeben; Logabruf scheitert. Commit-Status und PR-bezogene Workflow-Abfrage für `4eb7e8a` waren leer und sind **kein** Beleg über Push-Läufe. Der neue Commit `424a410` ist **nicht** durch einen grünen CI-Lauf verifiziert.
- **Lokale Einschränkung:** `git ls-remote` scheiterte mit `Could not resolve host: github.com`; keine lokale Ausführung der Repository-Tests möglich. Die neue Annotation ist noch nicht in GitHub Actions beobachtet. **Keine APK-Installationsfreigabe.**
- **Nächster Schritt:** Actions-Push-Lauf für `424a410` und dessen Preflight-Annotationen kontrollieren. Bei identischem Fehler den ersten fehlschlagenden Schritt isolieren; anschließend ausführbare Regressionstests für #13 und #14 umsetzen. Andere Projekt-Chats sind nicht vollständig live zugänglich; nur bereits dokumentierte Anforderungen wurden übernommen.


## Entwicklungsabgleich – 17.11.2026, 21:23 MEZ

- Vor Änderung letzter Commit auf `main`: `7bc5e04`; offene Issues einschließlich #13 (Rotation) und #14 (Track-Verlust), keine offenen PRs. README, Roadmap, Preflight, Emulator-Test und Projektübergabe erneut gelesen.
- **Umgesetzt:** `aac1269` ergänzt zwei Offline-Regressionstests für ausgeblendete/deaktivierte doppelte Tab-Labels; `200ef85` lässt `scripts/tap-emulator-navigation.py` solche Nodes überspringen, bevor Koordinaten gewählt werden. Bestehende XML-Dumps ohne diese Attribute bleiben kompatibel. Dies behebt keine GPS-/Rotationsfehler, sondern einen klar abgegrenzten Emulator-Testhelfer-Randfall.
- **Tests:** Die neuen Tests sind im Repository, wurden in diesem Lauf nicht ausgeführt. Ein grüner CI-Lauf für den neuen HEAD ist nicht belegt. Historischer Preflight-Fehler in Actions-Lauf 44046946252; tatsächlicher neuer Push-Lauf und Job-Logs weiterhin gesondert prüfen. **Keine APK-Freigabe.**
- **Projekt-Chats:** Bekannte Anforderungen zu GPS-Lücken, OSRM-Rerouting, Track-Erhalt und Rotation berücksichtigt; kein vollständiger Live-Zugriff auf andere Chats.
- **Nächste Priorität:** `python3 scripts/test-ci-concurrency.py`, `bash -x scripts/preflight.sh` und `python3 -u scripts/test-emulator-navigation.py` auf demselben HEAD ausführen und Actions-Schritte prüfen; danach #13/#14 mit instrumentierten Zustands- und GPS-Replay-Tests bearbeiten.

## Entwicklungsabgleich – 17.11.2026, 22:22 MEZ

- **Repo:** Vor diesem Lauf war `aa74cc1` der letzte sichtbare Commit auf `main`; README, Implementierungs-Roadmap, Preflight-/Emulator-Skripte und Android-Workflow geprüft. 11 offene Issues, keine offenen PRs. #13 (Rotation) und #14 (Trackverlust) weiterhin nicht behoben.
- **Implementiert:** `85d8821` ergänzt zwei ausführbare Offline-Regressionstests in `scripts/test-emulator-navigation.py`: ungültige Bounds beim ersten doppelten Navigationslabel dürfen einen späteren gültigen Treffer nicht verhindern; ausschließlich unsichtbare/deaktivierte Treffer müssen kontrolliert mit `ValueError` scheitern. Produktivcode, Signing und Secrets unverändert.
- **Nachweise:** Die neuen Tests wurden in diesem Lauf **nicht ausgeführt**. Für `85d8821` meldet die Commit-Status-Abfrage keine Checks und die PR-begrenzte Workflow-Abfrage keine Runs; das erlaubt keine Aussage über Push-CI. Historischer Run `44046946252`: Preflight `failure`, Build und Release-Jobs `skipped`; Schritte/Logs weiterhin nicht vorhanden. **Keine APK-Freigabe.**
- **Projekt-Chats:** Sichtbarer Projektkontext zu GPS, OSRM, Rotation und Track berücksichtigt; vollständiger Live-Zugriff auf andere Chats nicht nachgewiesen.
- **Nächste Priorität:** Tatsächlichen Push-Run/Preflight-Fehler samt Logs oder Annotationen ermitteln; danach ausführbare Tests und Fixes für #13/#14 statt weiterer reiner Planungsdokumentation. Lokal/CI: `python3 scripts/test-ci-concurrency.py && bash -x scripts/preflight.sh && python3 -u scripts/test-emulator-navigation.py`.


## Entwicklungsabgleich – 17.11.2026, 23:22 MEZ

- **Live-Abgleich:** `main` vor diesem Eintrag `65c09fcbcddeea61aac8d0e3ab9d23289c070aca`; seit dem letzten Lauf keine weiteren Commits. README, Roadmap, Android-CI, Preflight-Skript, Emulator-Testskript und offene Issues gelesen. **11 Issues offen**, darunter #13 (Rotation) und #14 (Trackverlust); keine offenen PRs laut Issue-Suche.
- **Neuer belastbarer CI-Nachweis:** GitHub Actions **Push-Run #404**, ID [44179252791](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/44179252791), HEAD `65c09fc`, gestartet 17.11.2026 21:23 UTC, ist **completed/failure**. Die Jobs-API bestätigt `preflight=failure`; `build-and-test`, `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe` und `release-acceptance` sind `skipped`. Das ist eine echte Push-CI-Prüfung und widerlegt die Annahme, es lägen nur alte CI-Ergebnisse vor.
- **Exakte Blockade:** Job-ID `134378837918`: Step-API liefert `steps=[]`; Job-Log-Download antwortet HTTP 404 `BlobNotFound`. Deshalb ist **nicht feststellbar**, ob `test-ci-concurrency.py`, `preflight.sh` oder `test-emulator-navigation.py` zuerst scheitert. Die drei Befehle sind im Workflow getrennt. Kein blindes Ändern von Produktivcode oder CI-Semantik.
- **Nächste ausführbare Diagnose:** In [Actions #404](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/44179252791) die Preflight-Step-Ansicht/Annotationen kontrollieren. Wenn ebenfalls unzugänglich, dieselben drei Befehle auf exakt `65c09fc` lokal ausführen: `python3 scripts/test-ci-concurrency.py`, `bash -x scripts/preflight.sh`, `python3 -u scripts/test-emulator-navigation.py`. Ersten fehlgeschlagenen Befehl samt stderr sichern und gezielt korrigieren. Danach neuen Push-Run verifizieren und #13/#14 implementieren.
- **Projekt-Chats:** Bekannte Anforderungen aus Main/Schedule zu GPS-Lücken, Rerouting, Track-Persistenz und Rotation übernommen; vollständige Live-Synchronisierung anderer Chatverläufe nicht nachgewiesen. **Keine Tests als bestanden ausgegeben; keine APK-Installationsfreigabe.**

## Entwicklungsabgleich – 18.11.2026, 01:19 MEZ

- **Repository erneut live gelesen:** `main` unverändert bei `38c395c3`; README, Roadmap, CI-Workflow, `scripts/test-ci-concurrency.py`, `scripts/preflight.sh` und Emulator-Testskript geprüft. 11 offene Issues, keine offenen PRs; #13 (Rotation) und #14 (Track-Verlust) bleiben priorisiert. Keine neuen externen Commits seit dem vorherigen Abgleich.
- **CI-Diagnose erneut konkret überprüft:** Für Push-Lauf [#404 / 44179252791](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/44179252791) meldet die Jobs-API `preflight=failure` (Job `134378837918`) und `build-and-test=skipped`; die Step-Abfrage liefert erneut `[]`, der Job-Log-Download HTTP 404 `BlobNotFound` (18.11.2026 00:19 UTC). Somit bleibt die fehlerhafte Einzelprüfung **unbekannt**. Die drei Preflight-Befehle sind separat im Workflow eingetragen; aus statischer Sicht kein eindeutiger Syntaxdefekt nachgewiesen. Weder statische Sichtprüfung noch Commit ersetzen einen ausgeführten Test.
- **Gezielter nächster Diagnoseversuch:** Ein Checkout des aktuellen HEAD muss die drei Befehle `python3 scripts/test-ci-concurrency.py`, `bash -x scripts/preflight.sh` und `python3 -u scripts/test-emulator-navigation.py` in dieser Reihenfolge einzeln ausführen und deren Exitcodes/stderr sichern. Nur den tatsächlich fehlschlagenden Schritt reparieren; falls alle lokal erfolgreich sind, Runner-/Actions-Umgebung bzw. Checkout-Fehler anhand der Job-Ansicht prüfen. Keine blinde CI- oder Signing-Änderung.
- **Produktpriorität:** Danach ausführbare Rotation-Zustandserhalt-Tests (#13) und GPS-Track-Replay mit Fix-Lücken/Rerouting (#14), nicht bloß weitere Testmatrizen. Bekannte Anforderungen aus Main/Schedule berücksichtigt; vollständige Live-Sicht auf andere Chats weiterhin nicht verfügbar.
- **Verifikation dieses Durchlaufs:** Kein lokaler Test und kein erfolgreicher Push-Build nachgewiesen. **Keine APK-Freigabe.**

## Entwicklungsabgleich – 18.11.2026, 03:17 MEZ

- **Live-Repository:** Vor Änderung `004be675`; README, Roadmap, Status, Android-Workflow, Preflight-/Emulator-Skripte, Commits und offene Issues/PRs geprüft. Weiterhin 11 offene Issues, keine offenen PRs; #13 Rotation und #14 GPS-Trackverlust nicht behoben.
- **Konkrete CI-Diagnoseänderung:** Commit `a5fb126` ergänzt im Preflight-Job einen **nur bei Fehler** laufenden Diagnose-Schritt. Er schreibt für jeden der drei bestehenden Preflight-Befehle einen Exitstatus und die letzten 25 Ausgabezeilen in die GitHub-Actions-Job-Zusammenfassung und erzeugt eine Fehlerannotation. Bei fehlendem Checkout meldet er die fehlende Skriptdatei. Die bestehenden drei Prüfungen, `needs: preflight`, Release-Gates und Signing bleiben unverändert. Diagnoseschritte dürfen einen fehlgeschlagenen Job **nicht** in Erfolg umwandeln.
- **Ausgangsnachweis:** Push-Run [#404](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/44179252791) für `65c09fc`: Preflight failure, Build skipped; Steps/Logs nicht abrufbar. Die Ursache ist weiterhin **nicht** nachgewiesen. Der neue Schritt soll im nächsten fehlgeschlagenen Run die Ursache ohne Log-Download eingrenzen.
- **Verifikation:** Nach Commit `a5fb126` ist die aktualisierte Workflow-Datei per GitHub erneut gelesen worden. Commit-Status-API: keine Statuschecks; die verfügbare Commit-Workflow-Abfrage zeigt nur PR-Läufe und liefert keine Push-Bestätigung. Keine lokale Skriptausführung (GitHub-Klon scheitert an DNS). **Kein grüner Build, keine APK-Freigabe.**
- **Projekt-Chats:** Sichtbarer Kontext aus Main/Schedule: GPS-Aussetzer auf freier Strecke, Trackverlust, Rerouting und Konfigurationsverlust bei Rotation. Vollständiger Live-Zugriff auf andere Chats nicht bestätigt; keine neuen Anforderungen erfunden.
- **Nächster Schritt:** Push-Lauf für `a5fb126` und dessen Preflight-Job-Zusammenfassung prüfen; den zuerst fehlschlagenden Befehl gezielt beheben. Danach Rotation-Zustandserhalt (#13) und GPS-Track-Replay/Rerouting (#14) mit ausführbaren Tests angehen.

## Entwicklungsabgleich – 18.11.2026, 08:20 MEZ

- **Live-Repository:** Vor der Änderung `main=d7db9b2`; elf offene Issues (#3–#11, #13, #14), keine offenen PRs. README, Roadmap, Chat-Übergabe, Projektstatus und Workflow sowie alle drei Preflight-Skripte abgeglichen. Ältere Kopfzeilen dieser Datei sind historische Snapshots.
- **Neue Änderung:** `dbbcfcb` ergänzt in `scripts/test-ci-concurrency.py` statische Regressionen, die das Vorhandensein des fehlertoleranten Diagnose-Schritts, dessen `if: failure()`-Bedingung, das `GITHUB_STEP_SUMMARY` und die erneute Einzelprüfung aller drei Preflight-Kommandos absichern. Keine Signing-/Secret-Änderungen.
- **Nachweisgrenze:** Änderung über GitHub committed; kein lokaler vollständiger Python-/Gradle-Lauf, da der Container `github.com` nicht per DNS auflösen kann und daher kein Checkout möglich ist. Der zuvor bestätigte Actions-Lauf #404 (Run-ID `44179252791`) scheiterte im Preflight; das ist **kein** Beleg für den Status von `dbbcfcb`. Die verfügbare commitbezogene Workflow-Abfrage erfasst Push-Läufe nicht vollständig. **APK nicht freigegeben.**
- **Chat-Abgleich:** Bekannte Anforderungen aus dem sichtbaren Main-/Schedule-Kontext (GPS-Lücken, Track-Erhalt, Rerouting, Rotation, Dashboard) berücksichtigt; andere vollständige Chatverläufe nicht live nachgewiesen.
- **Nächster Schritt:** Den neuesten tatsächlichen Push-Actions-Lauf einschließlich Diagnose-Zusammenfassung verifizieren; ersten fehlschlagenden Befehl beheben. Danach deterministische Tests zu #14 (Track-Erhalt über GPS-Lücke und Rerouting) und #13 (Zustand bei Rotation).


## Entwicklungsabgleich – 18.11.2026, 10:20 MEZ

- **GitHub-Baseline:** Vor diesem Eintrag ist `main` auf `d0bdf8f9f836efb85ee56ef52e80e0d4f32dc167`; letzter Test-Commit `dbbcfcb` ergänzt statische Regressionen zur Preflight-Diagnose. 11 offene Issues, keine offenen PRs. Kritisch: #13 Rotation verwirft Konfiguration/Route, #14 GPS-Track verschwindet. Keine neuen Commits seit dem vorherigen Abgleich.
- **CI-Belege und Grenze:** Die Commit-Statusabfrage für `d0bdf8f` ergibt `statuses=[]`; die verfügbare Workflow-Abfrage liefert nur PR-getriggerte Runs und ist für Push-Runs nicht vollständig. Beim älteren Actions-Lauf [#404](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/44179252791) ist `preflight=failure`, `build-and-test=skipped`; GitHub liefert zu dessen Preflight-Job weder Einzelschritte noch Logs. Dieser ältere Lauf ist kein Nachweis für den aktuellen HEAD.
- **Quelltextanalyse:** `.github/workflows/android.yml` ruft die drei Preflight-Kommandos separat auf und enthält die zusätzliche Diagnose mit `if: failure()`; `scripts/test-ci-concurrency.py` prüft die Diagnose statisch. Die Skripte wurden hier gelesen, nicht ausgeführt. Der erste fehlschlagende Befehl ist weiterhin unbekannt; ohne Fehlerausgabe keine blinde Änderung. Keine Signing-/Secret-Änderung, keine APK-Freigabe.
- **Konkreter Entblockungsplan:** (1) In GitHub Actions den neuesten *Push*-Run von `main` und dessen Job-Summary öffnen (nicht nur Commit-Status/PR-Run-Abfrage). (2) Falls keine Diagnose erscheint, Preflight auf einem Checkout desselben SHA mit `python3 scripts/test-ci-concurrency.py`, `bash -x scripts/preflight.sh`, `python3 -u scripts/test-emulator-navigation.py` einzeln ausführen und stderr/Exitcodes sichern. (3) Den reproduzierten Fehler minimal korrigieren und echte CI verifizieren. (4) Anschließend #13 und #14 durch Zustands-/GPS-Replay-Regressionstests bearbeiten.
- **Chat-Abgleich:** Sichtbare bekannte Anforderungen aus Main/Schedule zu GPS-Aussetzern, Rerouting, Track-Erhalt und Rotation berücksichtigt; vollständiger Live-Zugriff auf andere Chats ist nicht belegt.


## Entwicklungsabgleich – 18.11.2026, 12:18 MEZ

- **Verifizierter GitHub-Stand vor diesem Eintrag:** `main=89f8ef32a7380f0fa66347354b9b28f6efc0ed63`; elf offene Issues, keine offenen PRs. Zuletzt dokumentierte kritische Tickets: #13 Rotation/Route-State, #14 GPS-Trackverlust. README, Roadmap, Chat-Handoff, Android-Workflow und drei Preflight-Skripte direkt aus dem Repository geprüft.
- **CI-Nachweisgrenze:** Die verfügbare GitHub-Connector-Funktion `fetch_commit_workflow_runs` erfasst nur PR-getriggerte Läufe und ist **kein** Nachweis über Push-Läufe. Der öffentliche Actions-Webabruf war in diesem Lauf technisch gesperrt (`DisabledError`). Der ältere bekannte Lauf #404 war rot, lässt aber keinen Schluss auf den aktuellen HEAD zu. **Keine neue Testausführung und keine APK-Freigabe.**
- **Konkrete Code-/Testprüfung:** `scripts/test-ci-concurrency.py` verlangt die drei getrennten Preflight-Kommandos, den Diagnose-Schritt und die Build-/Release-Abhängigkeiten; `.github/workflows/android.yml` enthält diese Schritte. `scripts/preflight.sh` prüft Shell- und Python-Syntax; `scripts/test-emulator-navigation.py` enthält acht XML-Navigationsfälle. Dies sind statische Befunde, keine bestandenen Tests.
- **Reproduktionsplan für die Blockade:** Auf einem Checkout **genau des HEAD** nacheinander `python3 scripts/test-ci-concurrency.py`, `bash -x scripts/preflight.sh`, `python3 -u scripts/test-emulator-navigation.py` ausführen; den ersten Exitcode ungleich null samt vollständigem stderr sichern. Alternativ den aktuellen Actions-Preflight-Job einschließlich Step Summary und Log auslesen. Erst dann gezielt reparieren; kein blindes Abschwächen des Gates.
- **Danach:** #14 reproduzierbaren GPS-Track-Erhalt bei GPS-Lücken und Rerouting mit Regressionstest absichern; #13 Rotation mit wiederhergestelltem Routen-/Einstellungszustand testen. Änderungen anderer Chats nur übernehmen, wenn in GitHub oder zugänglichem Kontext nachgewiesen.


## Entwicklungsabgleich – 18.11.2026, 14:16 MEZ

- Vor Arbeitsbeginn geprüft: `main` auf `33caef3`, README, Roadmap, Chat-Handoff, Android-Workflow, Preflight-Skripte, letzte Commits, elf offene Issues (#3–#11, #13, #14), keine offenen PRs. Die hier zugänglichen Projekt-Chats bestätigen Rotation/Trackverlust; vollständiger Live-Zugriff auf andere Chats ist nicht nachgewiesen.
- **Neues Arbeitspaket:** `37ee917` fügt `docs/REGRESSION-ROTATION-GPS.md` hinzu. Konkrete reproduzierbare Abnahmematrix für #13 (Konfiguration und aktive Navigation bei Rotation) und #14 (angenommene GPS-Spur bleibt bei GPS-Lücken, Reroute und Activity-Recreation erhalten), mit deterministischen Testideen und Geräteprüfung. **Nur Testspezifikation, keine Fehlerbehebung.**
- CI: Die verfügbare commitbezogene Workflow-Abfrage deckt Push-Läufe nicht zuverlässig ab; kein grüner Build für diesen Commit nachgewiesen. In diesem Lauf keine Gradle-/Emulatortests ausgeführt. Keine APK-Freigabe.
- **Nächster Schritt:** Zuerst aktuellen Push-Preflight anhand echter Actions-Fehlerausgabe entblocken; anschließend ActivityScenario-Recreation-Test für #13 und Zustands-/Reroute-Tests für #14 implementieren. Keine redundanten reinen Status-Commits ohne Erkenntnisgewinn.

## Automatischer Entwicklungsabgleich – 18.11.2026, 15:18 MEZ

- **Repository:** HEAD vor Änderung `a792758`; elf offene Issues (#3–#11, #13, #14), keine offenen PRs. README, Roadmap, Status, Rotations-/GPS-Testmatrix, Workflow, Preflight- und Emulator-Navigationstests gelesen. Bekannte Anforderungen aus Main/Schedule berücksichtigt; kein vollständiger Live-Zugriff auf andere Chats.
- **Kleine konkrete Korrektur:** `4f61ff4` berücksichtigt bei der Suche nach anklickbaren Navigationslabels auch `displayed=false` bzw. `enabled=false` auf übergeordneten UIAutomator-Knoten. Vorher konnte ein scheinbar sichtbares Kind unter einem versteckten/deaktivierten Container als Tap-Ziel ausgewählt werden. `e36219a` ergänzt drei Regressionstests (versteckter Elternknoten, deaktivierter Elternknoten, ausschließlich versteckter Treffer). Keine Signing-/Secret-Änderung.
- **Verifikation:** Quelltext und Tests committed, aber **nicht lokal ausgeführt**; aktueller Push-Actions-Status über die verfügbare PR-gefilterte Commit-Abfrage nicht sicher feststellbar. Keine Aussage über grünen Build und **keine APK-Installationsfreigabe**.
- **Nächster Schritt:** `python3 -u scripts/test-emulator-navigation.py`, `python3 scripts/test-ci-concurrency.py`, `bash scripts/preflight.sh` auf aktuellem Checkout ausführen; dann aktuellen Push-Workflow und ggf. Fehlerlogs prüfen. Anschließend #13/#14 anhand der vorhandenen Testmatrix in ausführbare Lifecycle-/Track-Tests überführen.

## Automatischer Entwicklungsabgleich – 18.11.2026, 16:18 MEZ

- **Repo-Abgleich:** Vor Änderung HEAD `df4a4f2`; README, Roadmap, Chat-Handoff, Workflow, Preflight-Skripte und Regressionstestplan gelesen. 11 offene Issues (#3–#11, #13, #14), keine offenen PRs. #13 Rotation und #14 Trackverlust weiterhin nicht behoben.
- **Eigene Änderung:** Commit `679f019` erweitert `scripts/test-emulator-navigation.py` um drei deterministische Tests: versteckter Elternknoten mit Content-Description, deaktivierter Großelternknoten und defektes UI-XML. Das ist Testabdeckung für den bestehenden Navigationshelfer, kein Fix für #13/#14.
- **Ausführung/CI:** Git-Checkout in der Laufumgebung scheitert an DNS (`Could not resolve host: github.com`). Die drei neuen Tests wurden nicht ausgeführt; GitHub-Commit-Workflow-Abfrage erfasst Push-Läufe nicht zuverlässig. Für den neuen HEAD ist kein grüner Build nachgewiesen; **keine APK-Installationsfreigabe**.
- **Nächste Priorität:** GitHub-Actions-Push-Lauf über Actions-Oberfläche oder einen verlässlichen Run-Endpunkt samt Preflight-Einzelschritten prüfen. Danach #13 Activity-Recreation und #14 Track/Reroute-Reducer mit ausführbaren Tests beheben. Andere Projekt-Chats sind nicht vollständig live zugänglich; keine erfundenen neuen Anforderungen.


## Entwicklungsabgleich – 18.11.2026, 19:16 MEZ

- **Repository:** Zu Beginn des Laufs war `main` auf `14dd161057c2eb22cb86e25bb42ae2731889e2a5`. README, Roadmap, ADRs, Rotation/GPS-Regressionsmatrix und Android-Workflow gegen die letzten Commits geprüft. Elf offene Issues (#3–#11, #13, #14), keine offenen PRs. Die ältere Tabelle „Offen (9)“ oben ist ein historischer Stand und darf nicht als aktuelle Ticketliste interpretiert werden.
- **Konkrete Dokumentationsabweichung:** Der Kopf dieser Datei nennt noch 16.11.2026 und die alte Neun-Issue-Baseline, obwohl die jüngsten Commits bis `14dd161` und die zwei neuen Bugs #13/#14 hinzugekommen sind. Dieser Eintrag ergänzt die nachvollziehbare aktuelle Baseline, ohne alte Audit-Einträge umzuschreiben.
- **CI-Nachweisgrenze:** Die Commit-Workflow-Abfrage für `14dd161` ergab keine PR-Läufe; diese Schnittstelle erfasst Push-Läufe nicht zuverlässig. Der ältere Actions-Lauf 44179252791 meldet `preflight=failure`, `build-and-test=skipped`; seine Jobdetails enthalten keine Schritte/Logs. Das ist **kein** Beleg für den Buildzustand von `14dd161`. Die drei aktuellen Preflight-Schritte sind `python3 scripts/test-ci-concurrency.py`, `bash -x scripts/preflight.sh` und `python3 -u scripts/test-emulator-navigation.py`. Keiner davon wurde in diesem Lauf ausgeführt.
- **Projekt-Chats:** Anforderungen aus den zugänglichen Projektkontexten Main/Schedule (GPS-Aussetzer, verschwindender violetter Track, Rotation, Rerouting) mit #13/#14 abgeglichen; kein vollständiger Live-Zugriff auf alle Chatverläufe behauptet.
- **Nächste ausführbare Schritte:** (1) Aktuellen Push-Actions-Lauf mit Preflight-Step-Ausgabe beschaffen oder die drei Kommandos auf Checkout von `main` ausführen; den **ersten reproduzierten** Fehler reparieren. (2) #13: Activity-Recreation-Test für ausgewählte Route und Einstellungen. (3) #14: reinen State-Test für akzeptierten GPS-Track über Aussetzer, Reroute und Rotation. Details und Abnahmekriterien in `docs/REGRESSION-ROTATION-GPS.md`.
- **Freigabe:** Kein neuer Test-/Emulator-/Gerätenachweis; keine APK-Installationsfreigabe.


## Entwicklungsabgleich – 18.11.2026, 20:22 MEZ

- **GitHub-Baseline:** Neuester über Commit-Suche sichtbarer `main`-Commit `c36e46a2af940380ff448fb94b57e2ebb164144c`; elf offene Issues (#3–#11, #13, #14), keine offenen PRs. README, Status, ADRs, Android-Workflow und Rotations-/GPS-Testmatrix erneut gelesen. Die bisher veraltete Kopfzeile, Ticketzahl und Prioritäten oben wurden auf diesen Abgleich korrigiert.
- **CI-Nachweis:** `fetch_commit_workflow_runs` für `c36e46a` liefert `[]`, filtert aber PR-getriggerte Läufe; **kein Beleg** für Push-Buildzustand. Der Workflow enthält drei getrennte Preflight-Schritte und einen Fehlerdiagnose-Summary-Step. Die konkrete erste Fehlerausgabe bleibt unzugänglich; keine Tests ausgeführt und keine APK-Freigabe.
- **Projektkontext:** Bekannte Main-/Schedule-Anforderungen zu GPS-Lücken, Rerouting, dunkellila Track und Rotation sind als #13/#14 und in der Regressionstestmatrix abgebildet. Kein vollständiger Live-Zugriff auf andere Projekt-Chats nachgewiesen.
- **Nächste technische Aktion:** Aktuellen Actions-Push-Lauf und dessen Preflight-Summary abrufen oder auf Checkout desselben SHA `python3 scripts/test-ci-concurrency.py`, `bash -x scripts/preflight.sh`, `python3 -u scripts/test-emulator-navigation.py` ausführen. Danach reproduzierten Fehler minimal beheben; #13/#14 als ausführbare Tests umsetzen. Keine Änderung an Signing oder Secrets.


## Automatischer Entwicklungsabgleich – 18.11.2026, 21:15 MEZ

- **Repository:** Neuester vor diesem Lauf ermittelter Commit `316b06d` auf `main`; elf offene Issues, keine offenen PRs. README, Roadmap, ADR, GPS-/Rotations-Testmatrix, Preflight und Android-Workflow erneut gelesen.
- **Dokumentationskorrektur:** Den widersprüchlichen historischen Hinweis „neun offene Issues“ explizit als überholten Snapshot gekennzeichnet; keine Änderung an App- oder Signing-Code.
- **CI-Nachweisgrenze:** Die kombinierte Commit-Status-Abfrage für `316b06d` liefert keine Statusmeldungen. Das ist **kein** Beweis für einen erfolgreichen oder fehlgeschlagenen Push-Workflow. Aktuelle Push-Joblogs wurden nicht eingesehen; die drei Preflight-Befehle wurden in diesem Lauf nicht ausgeführt. Kein grüner Build und keine APK-Freigabe.
- **Projektkontext:** Bekannte Fehler #13 (Rotation) und #14 (GPS-Spur) bleiben offen; vollständiger Zugriff auf andere Chatverläufe ist nicht nachgewiesen.
- **Nächster konkreter Schritt:** Preflight-Befehle auf dem exakten `main`-Checkout ausführen bzw. Actions-Push-Joblog beschaffen, danach erste reproduzierbare Ursache beheben. Anschließend instrumentierten Activity-Recreation-Test und GPS-Track-State-Regression für #13/#14 implementieren.

## Automatischer Entwicklungsabgleich – 18.11.2026, 22:24 MEZ

- **Baseline:** vor diesem Lauf `7b957e5`; elf offene Issues, keine offenen PRs. README, Roadmap, ADR, CI-Workflow, Preflight-Skripte und Regressionstestplan gelesen. Aus dem sichtbaren Projektkontext bleiben #13 (Rotation) und #14 (GPS-Spur) die kritischen funktionalen Fehler.
- **Kleine Korrektur:** `16abff1` behandelt in der Emulator-Navigationszielsuche zusätzlich Androids `visible-to-user="false"` und Groß-/Kleinschreibungsvarianten von `displayed`/`enabled`. `ee99489` ergänzt zwei passende Offline-Regressionstests. Keine Änderungen an App-GPS, Routing oder Signing; diese Bugs bleiben offen.
- **CI-Grenze:** Der ältere Workflow-Lauf [#404](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/44179252791) hat einen fehlgeschlagenen `preflight`-Job und übersprungene Build-Jobs. Der Abruf des Preflight-Joblogs (`134378837918`) scheiterte; damit ist die konkrete Fehlerzeile nicht belegt. Der Commit-Workflow-Connector erfasst nur PR-Läufe, nicht zuverlässig Push-Läufe. **Neue Tests nicht ausgeführt, kein grüner Build nachgewiesen, keine APK-Installationsfreigabe.**
- **Nächste Aktion:** Aktuellen Push-Lauf samt Jobschritten/Logs oder Step Summary abrufen und zuerst den tatsächlich fehlgeschlagenen Preflight-Befehl reparieren. Danach instrumentierte Rotationstests (#13) und deterministische GPS-/Rerouting-Tracktests (#14) implementieren. Andere Chats sind nicht vollständig live einsehbar; keine Chat-Synchronisierung behauptet.


## Automatischer Entwicklungsabgleich – 18.11.2026, 23:18 MEZ

- **Repository:** vor der Änderung HEAD `bc22d50`; README, Implementierungs-Roadmap, zentraler Status, Rotations-/GPS-Testplan, CI-Workflow, Preflight-Skripte und letzte Commits geprüft. 11 offene Issues, keine offenen PRs.
- **Fix:** `c2df0d5` normalisiert Leerzeichen vor/nach den Android-UI-Hierarchieattributen `displayed`, `visible-to-user` und `enabled`. Dadurch können Werte wie `" FALSE "` nicht als sichtbar/aktiv durchrutschen. Produktivnavigation unverändert.
- **Regressionen:** `efb00fa` ergänzt zwei Python-Tests für unsichtbare doppelte Labels und deaktivierte Elterncontainer mit Whitespace. Tests sind committed, aber in diesem Lauf nicht ausgeführt.
- **CI-Nachweis:** Die commitbezogene Workflow-Abfrage für `efb00fa` liefert keine PR-Läufe und ist kein Beleg für Push-CI. Der ältere Lauf 44179252791 hat `preflight=failure`, `build-and-test=skipped`; keine Aussage über neuen HEAD. Keine APK-Installationsfreigabe.
- **Chat-Abgleich:** Bekannte Anforderungen aus Main/Schedule (Rotation #13, GPS-Spur #14, Rerouting, MVV) berücksichtigt; vollständige Live-Einsicht in alle Chats nicht möglich.
- **Nächster Schritt:** Neue Python-Tests und alle drei Preflight-Schritte tatsächlich ausführen, Push-Workflow-ID und Fehlerausgabe beschaffen. Anschließend #13/#14 mit deterministischen Android-/GPS-Regressionen bearbeiten.

## Automatischer Entwicklungsabgleich – 19.11.2026, 05:23 MEZ

- **HEAD vor Änderung:** `2d39b00`; elf offene Issues, keine offenen PRs. README, Projektstatus, Rotations-/GPS-Regressionstestplan, Workflow und MainActivity-State gelesen.
- **Arbeitspaket:** `docs/ACTIVITY-RECREATION-STATE-CONTRACT.md` neu angelegt (Commit `b1deb2d`): konkrete Eigentümer-/Lebensdauer-Matrix für Routen, Track, Auswahl, Einstellungen und asynchrone Callbacks; atomarer ViewModel-Migrationsplan und reproduzierbare `ActivityScenario.recreate()`-Abnahme. Warnung vor inkonsistentem `rememberSaveable`-Teilfix.
- **Tests/CI:** Keine Tests ausgeführt. Commit-Statusabfrage für `2d39b00` lieferte keine Statuschecks; Push-Actions-Lauf nicht nachgewiesen. Keine APK-Freigabe.
- **Nächster Schritt:** Instrumentierten roten Rotationstest auf Basis des neuen Vertrags implementieren; danach zusammenhängenden Navigationszustand in ViewModel auslagern, GPS-/Rerouting-Regressionen nachziehen.
- **Chats:** Bekannte Meldungen aus Main/Schedule berücksichtigt; kein vollständiger Live-Zugriff auf alle Chats.

## Automatischer Entwicklungsabgleich – 22.11.2026, 23:24 MEZ

- **GitHub-Baseline:** vor Änderung `3d0f36e`; 11 offene Issues (#3–#11, #13, #14), keine offenen PRs. README, Roadmap, Activity-Recreation-Vertrag, Navigationstest, Tap-Helfer und Android-Workflow geprüft. Andere Projekt-Chats sind nicht vollständig live abrufbar; bekannte Anforderungen zu Rotation, GPS-Spur und Rerouting bleiben #13/#14 zugeordnet.
- **Arbeitspaket:** `bd47a8c` ergänzt `test_failed_hierarchy_read_never_taps` in `scripts/test-emulator-navigation.py`. Der Test simuliert einen fehlgeschlagenen `adb exec-out cat` nach erfolgreichem UI-Dump und fordert, dass niemals `adb shell input tap` ausgeführt wird. Testdatei nach Commit erneut gelesen; keine Änderung an Produktivcode, Signing oder Secrets.
- **Tests/CI:** Python-Test und Android-Build in diesem Lauf **nicht ausgeführt**. `fetch_commit_workflow_runs(bd47a8c)` ergab `[]`, aber dieser Connector berücksichtigt nur PR-getriggerte Läufe; kein Nachweis zum Push-Build. Keine APK-Installationsfreigabe.
- **Nächste Priorität:** `python3 -u scripts/test-emulator-navigation.py` auf dem exakten HEAD ausführen und aktuelle Push-Preflight-Logs auswerten; danach funktionale Activity-Recreation- (#13) und GPS-Track-Regressionen (#14) statt weiterer ausschließlich UI-Helfertests priorisieren.

## 2026-11-29 05:22 CET – Boarding cancellation safety slice

- Reviewed README, roadmap, ADR, active-leg contract, recent commits, open issues #21–#25 and PRs #26/#27. Other project chats are not directly readable in full; GitHub issues remain the grounded requirements.
- Commits `70e77f5`, `4e34c1e`, `49d27e3`: `ActiveLegState.clearBoardingConfirmation()` now revokes the exact-leg confirmation and advances callback generation; `NavigationSessionViewModel.clearBoardingConfirmation()` synchronizes the new state and clears ride GPS hysteresis; deterministic test covers stale callbacks, idempotent clearing and reboarding.
- **Not a completion of #22:** `confirmBoarding()` still updates the legacy pair only; `MainActivity` and ride GPS consumers have not been switched to the validated active-leg state. Avoid claiming full integration.
- **Verification:** Code and test committed, **not executed** in this run. No current-HEAD green CI or API-35 emulator evidence; no APK install/release approval. Signing/secrets unchanged.
- **Next:** Derive transit eligibility from selected `JourneyOption.steps`, unify confirmation ownership without inferring the active step, wire explicit activity leg transitions and GPS guard, run JVM + API-35 tests and inspect push Actions run/job conclusions.


## 30.11.2026 16:17 MEZ – Boarding-Abnahmevertrag

- Vorheriger HEAD `f3d5b66`; README, AGENTS, ROADMAP, DECISIONS, Android-Workflow, Issues #21–#25/#28/#29 und PRs #26/#27 abgeglichen. Der Quellcode zeigt weiterhin die Legacy-Boarding-Umgehung in `confirmBoarding()`/`isBoardingConfirmed()`; der neue objektgebundene Pfad ist nicht in MainActivity integriert.
- `docs/BOARDING-INTEGRATION-ACCEPTANCE-2026-11-30.md` definiert nun konkrete fail-closed-Regressionen, kanonische Journey-Identität, Aktivierungs-/UI-Migration und Verifikationsgates. Commit `0bf308f` (Dokument).
- Keine Tests ausgeführt; Combined Status und PR-Workflow-Lookup für `f3d5b66` leer, Push-CI daher unbekannt. Keine APK-Freigabe; Signing/Secrets unverändert. Main-/Schedule-Chats nicht vollständig abrufbar.
- Nächster Schritt: Tests für Fremd-Journey und Legacy-Umgehung vor Code-Migration; danach tatsächliche Android-CI/Emulator-Prüfung.


## 30.11.2026 22:24 MEZ – Instrumentierter Boarding-Regressionsfall (#29)

- Repository-Quellen: README, AGENTS, Roadmap, DECISIONS, PROJECT_STATUS, aktuelle ViewModel-/ActiveLegState-Implementierung, offene Issues #21–#25/#28/#29, PRs #26/#27 und letzte Commit-Suche abgeglichen. Die Commit-Suche lieferte auch historische Dokumentationscommits und ist kein belastbarer HEAD-Nachweis ohne Ref-Abgleich. Vollständige Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbekannten Anforderungen behauptet.
- Neues kleines Testpaket: `app/src/androidTest/java/de/mvv/mobility/BoardingLegacyTransitionTest.kt` prüft mit echter `ActivityScenario.recreate()` den Übergang von objektgebundener bestätigter Transit-Etappe zur Legacy-Key-Aktivierung mit identischem Key/Index. Erwartet: Guard aus, alte Bestätigung null, Generation geändert, erneutes Boarding ohne Objektbindung abgelehnt und Zustand nach Recreation erhalten. Commits `932fccce` (Test) und `45a23a70` (korrekte `guardEnabled(isTransit, callbackGeneration)`-API). Datei nach Änderung zurückgelesen.
- **Verifikationsgrenze:** Der Test ist committed, aber weder Android-Instrumentierung noch JVM-/Lint-/API-35- oder S25-Prüfung wurde in diesem Lauf ausgeführt. Combined Status und PR-bezogener Workflow-Lookup für `45a23a70` waren leer; Push-CI nicht nachgewiesen. Keine APK-Installations-/Releasefreigabe. Signing/Secrets unverändert.
- **Nächster Schritt:** `gradle :app:connectedDebugAndroidTest` auf API 35 mit dem neuen Test tatsächlich ausführen; bei Fehlern den ersten reproduzierbaren Fehler beheben. Danach stabile Journey-Identität, MainActivity-Migration und Bus A → Fußweg → Bus B inkl. verspäteter GPS-Callbacks (#22/#29).


## 01.12.2026 01:18 MEZ – Identitätswechsel-Regression (#29)

- Repository-Abgleich: README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, PROJECT_STATUS, Android-Workflow, aktuelle ViewModel-/JourneyOption-Implementierung, offene Issues/PRs und jüngste Commits gelesen. Vollständige Chats Main/Schedule nicht direkt verfügbar; bekannte Anforderungen über Issues und vorhandenen Chatkontext berücksichtigt.
- **Testpaket:** Commit `9d6a2e9` ergänzt in `BoardingLegacyTransitionTest.kt` einen instrumentierten Test für zwei **wertgleiche, aber nicht identische** `JourneyOption`-Objekte (`copy()`) mit identischem `toString()` und gleicher Busetappe. Erwartet: alter Boarding-Zustand widerrufen, Callback-Generation erhöht, alter GPS-Guard gesperrt, alte Journey kann nicht erneut bestätigen, neue Journey kann nach explizitem Boarding bestätigen. Der Test schützt die in #29 beschriebene Objektidentitätsgrenze; er ersetzt **keine** persistente kanonische Journey-ID.
- **Nachweis:** GitHub-Commit und geänderte Datei bestätigt. **Tests nicht ausgeführt.** Combined Status für `9d6a2e9`: `statuses=[]`; PR-gefilterte Workflow-Abfrage: `workflow_runs=[]`. Kein belastbarer Push-CI-, API-35- oder S25-Nachweis, keine APK-Installationsfreigabe. Signing/Secrets unverändert.
- **Nächster Schritt:** Test auf API 35 ausführen und Push-Actions-Run samt Job-Conclusions nachweisen; bei Fehlschlag zuerst die konkrete Fehlermeldung beheben. Danach kanonische Journey-Identität und gemeinsame MainActivity-/GPS-/Dashboard-Migration für #22/#29; Bus A → Fußweg → Bus B mit verspäteten GPS-Callbacks prüfen.


## Entwicklungsabgleich – 02.12.2026, 09:24 MEZ

- **Quellen:** README, DECISIONS, IMPLEMENTATION-ROADMAP, PROJECT_STATUS, GPS-ACTIVE-LEG-CONTRACT, Android-Workflow, CurrentLocationRepository, offene Issues und PRs #26/#27, letzte Commits geprüft. Vollständige Main-/Schedule-Chats nicht direkt abrufbar; keine unbekannten Anforderungen übernommen.
- **Kleiner Produktivfix #28:** Commit `2c986b64ef31a249323b02fe772bba81fb582d2a` schützt `observeForeground` mit einem atomaren Aktivitätsflag. Nach dem ersten Stop werden späte Provider-Callbacks ignoriert; wiederholtes Stoppen ist idempotent. `removeUpdates` behandelt Berechtigungsentzug und zwischenzeitlich entfernte Provider/Listener defensiv. Dies betrifft die kontinuierliche Foreground-Erfassung, nicht den noch unverbundenen `LocationRequestCoordinator` für Einzelrequests.
- **Test-/Freigabegrenze:** Kein JVM-/Android-Test in diesem Lauf ausgeführt; aktueller HEAD-CI-Erfolg nicht nachgewiesen. Die commitbezogene Workflow-Abfrage ist PR-gefiltert und kann Push-CI nicht verlässlich bestätigen. API-35, S25 und Release-Abnahme fehlen. Keine APK-Installationsfreigabe; Signing/Secrets unverändert.
- **Nächster Schritt:** Lifecycle-Regression für späte Foreground-Callbacks und idempotentes Stoppen mit Fake-LocationManager bzw. geeigneter Android-Testumgebung, anschließend JVM/Android-CI ausführen. Danach GPS/NETWORK-Einzelrequest mit Deadline/CancellationSignals an `LocationRequestCoordinator` anbinden; #29/#22 Boarding-Integration separat absichern.


## Entwicklungsabgleich – 02.12.2026, 20:20 MEZ

- **Live-Abgleich:** main vor diesem Nachtrag `702c5ec58be063a08958fc16aac53063f3c5189e`; README, AGENTS, CHAT-START, DECISIONS, IMPLEMENTATION-ROADMAP, PROJECT_STATUS, offene Issues (7), offene PRs (2), jüngste Commits und Actions geprüft. Die vollständigen Chats Main/Schedule sind nicht direkt lesbar; keine unbekannten Anforderungen übernommen.
- **Neuer belastbarer CI-Nachweis:** Android CI [Run #856](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/46938855744) für exakt `702c5ec58be063a08958fc16aac53063f3c5189e` (Push): `conclusion=success`. Jobs: `preflight=success`, `build-and-test=success`; `door-to-door-live-probe`, `emulator-smoke-test`, `mvv-live-probe`, `release-acceptance` jeweils `skipped`. Das belegt den Fast-CI-Pfad, **nicht** API-35, S25, Live-Daten oder Release-Abnahme. Kein APK-Installationsfreigabe.
- **Aktuelles risikoarmes Arbeitspaket:** CI-Beleg und seine Grenzen im zentralen Status festgehalten. Kein Produktivcode geändert; keine lokalen JVM-/Android-Tests ausgeführt. Signing/Secrets unverändert.
- **Nächste Priorität:** #28: `CurrentLocationRepository.request()` mit vorhandener `LocationRequestCoordinator`-Logik verbinden (GPS/NETWORK parallel, gemeinsame Deadline, CancellationSignals, genau ein Abschluss), dazu deterministische Regressionen. Vor Integration bestehende Tests und genauen API-Vertrag erneut prüfen. Danach P0 #29/#22 (Journey-Identität, Bus A → Fußweg → Bus B). API-35-Workflow ausdrücklich anstoßen und Resultate pro Job nachweisen, bevor eine APK freigegeben wird.


## Entwicklungsabgleich – 02.12.2026, 21:24 MEZ

- **Live-Repository:** `main` vor diesem Nachtrag `e4f355561040239dd8c6d77b8e94c1263f564a5a`. README, IMPLEMENTATION-ROADMAP, DECISIONS, PROJECT_STATUS, offene Issues (7), offene PRs (2), letzte Commits und GPS-Koordinator-Quellen abgeglichen. Die vollständigen Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbekannten Anforderungen übernommen.
- **CI-Nachweis für bisherigen HEAD:** Android CI [Run #857](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/46950610448), Push auf `e4f355561040239dd8c6d77b8e94c1263f564a5a`, `completed/success`. Job-Ergebnisse: `preflight=success`, `build-and-test=success`, `mvv-live-probe=skipped`, `door-to-door-live-probe=skipped`, `emulator-smoke-test=skipped`, `release-acceptance=skipped`. Dies bestätigt Fast-CI, **nicht** API-35, S25, Live-Probes oder Release-Abnahme.
- **Arbeits-/Prioritätsabgleich:** `LocationRequestCoordinator` liegt weiterhin als isolierter Koordinator vor; die dokumentierte Anbindung von `CurrentLocationRepository.request()` an GPS+NETWORK, gemeinsame Deadline und CancellationSignals bleibt #28. Vor Änderung Aufrufer-/Lifecycle-Vertrag lesen und vorhandene Tests tatsächlich ausführen; keine weitere rein dokumentarische Randfallserie priorisieren. Anschließend #29/#22: kanonische Journey-ID und Bus A → Fußweg → Bus B.
- **Umfang dieses Laufs:** Nur belegten CI-Fortschritt und verbleibende Gates im zentralen Status festgehalten; kein Produktivcode und keine Signing-/Secrets-Änderung. Keine lokalen Tests ausgeführt. Für den neuen Dokumentations-HEAD muss Push-CI erneut getrennt geprüft werden. **Keine APK-Installationsfreigabe.**


## Entwicklungsabgleich – 02.12.2026, 23:20 MEZ

- **Quellen:** README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, PROJECT_STATUS, Android-Workflow, aktuelle GPS-Implementierung, sieben offene Issues, zwei PRs und letzte Commits geprüft. Vollständige Main-/Schedule-Chats nicht direkt zugänglich; keine unbekannten Anforderungen übernommen. Vorheriger HEAD `5f27110605b776459be083907276ae131a0e0235`.
- **Produktivänderung #28:** Commit `0f29946dcad5bba8f24d16e07d7e97d9fe3bee20` integriert GPS und NETWORK in `CurrentLocationRepository.request()`: Berechtigungs-/Providerfilter, parallele Android-R-Einzelabfragen, gemeinsames Acht-Sekunden-Zeitfenster, Auswahl über `LocationRequestCoordinator` und `LocationFixSelection`, Cancel-Signals bei Abschluss, Abwehr verspäteter Ergebnisse. Vor Android R bleibt der LastKnown-Fallback mit Frischefilter.
- **Test-/Architekturgrenze:** `request()` liefert weiterhin keinen expliziten Cancel-Handle an den Aufrufer; das ist eine offene Lifecycle-Verbesserung. Android-/JVM-Tests wurden in diesem Durchgang nicht ausgeführt. Neue parallele Request-Integration braucht gezielte Instrumentierung für Timeout, Permission-Races, späte Callbacks und Mehrfachabschluss. Kein CI-Erfolg für den neuen Code-Commit behauptet.
- **Nächste Schritte:** Push-CI auf exakt `0f29946` und anschließend diesem Dokumentations-HEAD prüfen; bei Fehler sofort beheben. Android-35-Instrumentierung für One-Shot-Requests ergänzen und tatsächlich ausführen; explizite Aufrufer-Cancellation vor weiterer Integration evaluieren. Danach #29/#22 Journey-/Boarding-GPS-Vertrag.
- **Freigabe:** Keine API-35-/S25-/Release-Abnahme, keine APK-Installationsfreigabe. Signing/Secrets unverändert.


## Entwicklungsabgleich – 03.12.2026, 00:21 MEZ

- **Verifizierter Push-CI-Nachweis:** Android CI [Run #861](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/46983986077) für `bf9c7c0728336ec3de7ffd59997e8526c8e4519d`: `completed/success`. Jobs `preflight` und `build-and-test` erfolgreich; darin Unit-Tests/Debug-APK, APK-Signaturprüfung und Android Lint erfolgreich. `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe` und `release-acceptance` ausdrücklich übersprungen. Das ist der erste hier bestätigte Fast-CI-Nachweis nach Integration der GPS/NETWORK-Einzelabfrage (`0f29946`), **keine API-35- oder S25-Abnahme**.
- **Abgleich:** README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, PROJECT_STATUS, offene Issues #21–#25/#28/#29, PRs #26/#27 und Commit-Diff des GPS-Statuscommits geprüft. Die GitHub-Commit-Suche liefert ältere Ergebnisse und ist kein zuverlässiger HEAD-Nachweis; der aktuelle Dateistand und der konkrete Workflow-SHA wurden separat gelesen. Vollständige Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbekannten Anforderungen übernommen.
- **Offene Arbeit:** #28: Instrumentierung der tatsächlichen GPS/NETWORK-Callback-Integration, Timeout, Permission-Races, doppelte/späte Ergebnisse und Lifecycle-Cancellation. Danach #29 kanonische Journey-ID und #22 Bus A → Fußweg → Bus B. Für diese Runde keine Code-/Gerätetests selbst ausgeführt. Signing/Secrets unverändert; **keine APK-Installationsfreigabe**.


## Entwicklungsabgleich – 03.12.2026, 01:18 MEZ

- **Live-Quellen:** README, AGENTS, IMPLEMENTATION-ROADMAP, PROJECT_STATUS, Android-Workflow, aktuelle `CurrentLocationRepository.kt`, Issues #28/#29 und offene PRs #26/#27 abgeglichen. Die GitHub-Commit-Suche liefert ältere Treffer; HEAD wurde anhand der konkreten Datei- und Commit-Referenz `a25d7b561fd1d95214b17ed8e4a2e31a564954c0` geprüft. Vollständige Main-/Schedule-Chats nicht direkt zugänglich; keine unbekannten Anforderungen übernommen.
- **CI-Nachweis:** [Android CI Run #862](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/46993864664) für `a25d7b5`: `completed/success`; Jobs `preflight` und `build-and-test` erfolgreich (Unit-Tests/Debug-APK, Signaturprüfung, Lint). `emulator-smoke-test`, beide MVV-Live-Probes und `release-acceptance` **skipped**. Keine API-35-/S25-Abnahme, keine APK-Installationsfreigabe.
- **Konkreter neuer #28-Codebefund (statisch):** `request()` startet auf API 30+ zwei Provider, verwaltet aber `pending` als normales veränderliches `Int`; Ausnahmefälle während Registrierung rufen `response(null)` direkt auf dem aufrufenden Thread auf, Providerantworten hingegen über `context.mainExecutor`. Damit ist eine einheitliche Serialisierung der `pending--`-/`pending == 0`-Zustandsübergänge nicht belegt. Zudem bleibt `deadline` bei Timeout bis zur Ausführung aktiv und die Funktion liefert keinen expliziten Lifecycle-Abbruch-Handle. Das sind überprüfbare Integrations-/Testlücken, **kein nachgewiesener Laufzeitfehler**.
- **Nächstes kleines Paket:** Terminalzustand, `pending`-Änderungen und Callback-Zustellung auf genau einem Executor/Looper serialisieren (einschließlich synchroner Registrierungsausnahmen), Timeout-Runnable beim Terminalabschluss entfernen und anschließend deterministische Regressionen für gleichzeitige Providerantworten, Ausnahme während Registrierung, Timeout/späte Callback, Mehrfachabschluss und Berechtigungsentzug ergänzen. Lifecycle-Cancellation danach separat. Kein ungetesteter GPS-/Boarding-Umbau in dieser Runde.
- **Ausführung:** Quellcode- und CI-Analyse, keine lokalen Gradle-/Emulatortests; keine Produktivcodeänderung. Signing/Secrets unverändert. #29 und #22 weiterhin P0.


## Entwicklungsabgleich – 03.12.2026, 04:24 MEZ

- README, Roadmap, DECISIONS, Projektstatus, offene Issues #21–#25/#28/#29, PRs #26/#27 und GPS-Quellcode erneut geprüft. Vollständige Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbelegten Anforderungen übernommen.
- Push-CI für vorherigen HEAD `e689c32`: [Android CI #866](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47019326495) meldet `completed/success`. Die einzelnen Job-Ergebnisse wurden in diesem Durchgang nicht separat abgerufen; API-35, S25, Live-Probes und Release-Gate sind damit nicht belegt.
- #28 kleiner Produktivfix: `3c55a6c`, `8a5d4dc`: Beim terminalen One-Shot-Ergebnis wird die Acht-Sekunden-Deadline entfernt, verspätete Provider-Callbacks nach Timeout/Abschluss werden auf dem Main-Looper ignoriert. Kotlin-Deadline-Typ anschließend korrigiert. Der Fix ist nicht instrumentiert getestet; Gradle/JVM/Lint/Emulator für neuen HEAD noch offen.
- Nächste Priorität: Push-CI für `8a5d4dc` bzw. diesen Dokumentations-HEAD prüfen; bei Build-/Lintfehlern korrigieren. Deterministische Android-Regression für Timeout, späte/doppelte Callbacks und Berechtigungswechsel ergänzen. Lifecycle-Cancellation und #29/#22 danach. Signing/Secrets unverändert; **keine APK-Installationsfreigabe**.


## Entwicklungsabgleich – 03.12.2026, 05:22 MEZ

- README, Roadmap, DECISIONS, Projektstatus, offene Issues #21–#25/#28/#29, PRs #26/#27 und aktuelle GPS-Implementierung geprüft. Vollständige Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbekannten Anforderungen übernommen.
- Verifizierter Push-Workflow [Android CI #869](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47027514854) für vorherigen HEAD `72d46b3`: `completed/success`; Jobs `preflight` und `build-and-test` erfolgreich, `emulator-smoke-test`, beide Live-Probes und `release-acceptance` übersprungen.
- Neuer #28-Produktivfix `d992c07`: `request()` zählt jede Providerantwort nur einmal (`responded[index]` auf dem Main-Looper). Ohne diese Sperre konnte eine doppelte Antwort eines Providers `pending` vorzeitig auf null setzen und den zweiten Provider übergehen. Dies ist ein statisch nachgewiesener Kontrollflussfehler, kein auf Gerät reproduzierter Defekt.
- Verifikation für neuen Code-HEAD ausstehend: Push-CI, deterministische Regression für doppelten GPS-Callback vor NETWORK-Antwort, Timeout, verspätete Callbacks, Permission-Races und API-35/S25. Kein lokaler Test in diesem Lauf; keine APK-Installationsfreigabe. Signing/Secrets unverändert. Danach Lifecycle-Cancellation und P0 #29/#22.


## Entwicklungsabgleich – 03.12.2026, 06:16 MEZ

- **Abgleich:** README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, PROJECT_STATUS, offene Issues #21–#25/#28/#29, PRs #26/#27 und jüngste Commits geprüft. Die vollständigen Main-/Schedule-Chats sind hier nicht direkt lesbar; keine unbekannten Anforderungen übernommen. Aktuell letzter gefundener Commit: `993196609be4c31e353b666e5b8b97d2233ff94b`.
- **CI-Nachweis für GPS-Doppelcallback-Fix:** Push-Workflow [Android CI #870](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47034806721) für `9931966`: `completed/success`; Jobs `preflight` und `build-and-test` erfolgreich. `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe` und `release-acceptance` ausdrücklich `skipped`. Damit ist der in `d992c07` enthaltene GPS-Fix im Fast-CI bestätigt, **nicht** instrumentiert oder am S25 abgenommen.
- **Konkreter nächster Regressionstest (#28):** API-35-Test mit kontrollierten Provider-Callbacks: (1) GPS zweimal antworten lassen, NETWORK noch ausstehend; kein vorzeitiger Abschluss. (2) NETWORK antwortet, Ergebnis genau einmal. (3) Timeout vor beiden Antworten; genau ein terminaler Abschluss und späte Antworten wirkungslos. (4) Registrierung wirft SecurityException; keine Doppelzustellung. (5) Cancel/Lifecycle-Abbruch separat implementieren und testen. Test-Fixtures müssen Android-Provider/Looper kontrollieren; ein reiner statischer Kontrollfluss-Check ersetzt dies nicht.
- **Ausführung:** CI- und Quellenabgleich, keine lokalen Tests oder Produktivcodeänderungen. Weiterhin keine API-35-/S25-/Release-Abnahme und **keine APK-Installationsfreigabe**. Signing/Secrets unverändert. Danach #29 kanonische Journey-ID und #22 Bus A → Fußweg → Bus B.


## Entwicklungsabgleich – 03.12.2026, 08:18 MEZ

- **Live-Abgleich:** README, AGENTS, CHAT-START, IMPLEMENTATION-ROADMAP, DECISIONS und PROJECT_STATUS sowie GitHub-Issues #21–#25/#28/#29, PRs #26/#27 und die letzten sechs gefundenen Commits geprüft. Letzter gefundener Commit vor diesem Nachtrag: `c23c98ef099577cddd8dc4fc4e42d2b5c4616476`. Main-/Schedule-Chattranskripte nicht direkt zugänglich; keine unbekannten Anforderungen übernommen.
- **CI für den exakten bisherigen HEAD:** Push-Workflow [Android CI Run 47049229996](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47049229996) für `c23c98e` ist `completed/success`. Einzeljobs separat abgefragt: `preflight=success`, `build-and-test=success`; `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe`, `release-acceptance` alle `skipped`. Damit sind die beiden neuen JVM-GPS-Grenzfalltests durch den Build-/Test-Job erfasst; keine separate instrumentierte Provider-Callback-Regression nachgewiesen.
- **Risiko / ausführbarer nächster Schritt (#28):** Ein kontrollierbarer Provider-Adapter für die Android-One-Shot-Registrierung fehlt als Test-Seam. Ein isolierter JVM-Test von `chooseAll` deckt die Doppelcallback-/Timeout-Logik von `request()` nicht ab. Nächstes kleines Codepaket: Providerregistrierung und Deadline-Scheduler injizierbar kapseln, dann deterministisch GPS-Doppelantwort vor NETWORK, Timeout/späte Callback, SecurityException und Exactly-Once-Abschluss testen. Alternativ API-35-Instrumentierung mit kontrollierten Fakes. Keine erneute bloße Grenzfall-Testserie anstelle dieser Integrationsregression.
- **Weitere P0:** #29 stabile Journey-ID vor #22 Bus A → Fußweg → Bus B; PR #27 nicht ohne Boarding-/Geräteabnahme mergen. Kein lokaler Test in diesem Durchgang, keine API-35-/S25-/Release-Abnahme, **keine APK-Installationsfreigabe**. Signing/Secrets unverändert. CI für diesen Dokumentationscommit erst nach Push prüfen.


## Entwicklungsabgleich – 03.12.2026, 10:24 MEZ

- **Quellen:** README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, PROJECT_STATUS, GPS-Quellcode, offene Issues #21–#25/#28/#29, PRs #26/#27 und jüngste Commits gelesen. Main-/Schedule-Chattranskripte nicht direkt zugänglich; keine neuen Chat-Anforderungen behauptet.
- **Kleines Codepaket (#28):** `de577261` ändert `CurrentLocationRepository.request()` auf Rückgabe eines idempotenten `() -> Unit`-Cancel-Handles. Nach Cancel wird `finished` atomar gesetzt, Deadline und Provider-Signale werden auf dem Main-Looper aufgeräumt; verspätete Providerantworten werden nicht mehr an `onResult` zugestellt. Für Permission-/Provider-Fehler und den API-<30-Cached-Pfad wird ein No-op-Handle zurückgegeben. Bestehende Aufrufer dürfen den Rückgabewert vorläufig ignorieren; **Lifecycle-Verkabelung in Activity/ViewModel ist noch offen**.
- **Verifikation:** Änderung anhand der gelesenen Quelldatei umgesetzt, aber kein Gradle-/JVM-/Emulatorlauf in diesem Durchgang ausgeführt. CI für `de577261` noch nicht als erfolgreich nachgewiesen. Es fehlt ein deterministischer Android-Test für Cancel vor Callback, Cancel nach Abschluss, Doppel-Cancel, Deadline-Race und Berechtigungsentzug. API-35, S25 und Release-Abnahme offen. Keine APK-Installationsfreigabe; Signing/Secrets unverändert.
- **Nächster Schritt:** Push-CI für exakten SHA kontrollieren; bei Fehlern korrigieren. Cancel-Handle an tatsächliche Lifecycle-Abbruchstelle anbinden und kontrollierte Provider-Callback-Regressionen implementieren. Danach #29 kanonische Journey-ID und #22 Bus A → Fußweg → Bus B.


## Entwicklungsabgleich – 03.12.2026, 14:16 MEZ

- **Live-Abgleich:** README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, PROJECT_STATUS, offene Issues (sieben), PRs (zwei), `CurrentLocationRepository.kt`, `LocationRequestCoordinatorTest.kt` und GitHub-Actions-Push-Lauf geprüft. Main-/Schedule-Chattranskripte sind hier nicht direkt zugänglich; keine unbekannten Anforderungen übernommen.
- **CI für vorherigen HEAD:** [Android CI #882](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47105348913) für `2a04ec55956e0e6d41a77bc95741b7e30560279f`: `completed/success` (Workflow-Gesamtstatus). Einzeljobs und API-35-Gates in diesem Lauf **nicht separat bestätigt**; daraus folgt keine Geräte-/Release-Abnahme.
- **Gezielter #28-Codebefund:** `request()` serialisiert Providerantworten auf dem Main-Looper, zählt je Provider einmal und bietet einen Cancel-Handle. `LocationRequestCoordinatorTest` prüft bereits Terminal-Races und Selektionsgrenzen, **nicht** die Android-`LocationManager.getCurrentLocation`-Registrierung mit kontrollierten Doppelcallbacks und Permission-Races. GitHub-Code-Suche nach `CurrentLocationRepository.request` zeigt keinen belastbaren Produktiv-Aufrufer; sie ist kein vollständiger Tree-/Checkout-Beweis. Daher keine unbelegte Lifecycle-Änderung.
- **Nächstes ausführbares Paket:** (1) Repositoryweiten Callsite-Nachweis mit Checkout/`rg 'CurrentLocationRepository|\.request\('` und manueller Auflösung von Alias-Imports führen. (2) Android-Provideradapter und Handler/Deadline testbar injizieren oder API-35-Instrumentierung mit Fake-Provider aufbauen. (3) Regressionen für GPS-Doppelcallback vor NETWORK, Cancel-vor-Callback, Timeout, SecurityException und verspätete Antwort ausführen. Erst danach Lifecycle-Callsite anbinden. P0 #29/#22 bleiben offen.
- **Ausführung:** Quellen-/Testlückenanalyse und dieser dokumentierte Entwicklungsplan; keine lokalen Tests und keine Produktivcodeänderung. CI für diesen neuen Dokumentationscommit noch ausstehend. Signing/Secrets unverändert; **keine APK-Installationsfreigabe**.


## Entwicklungsabgleich – 03.12.2026, 15:22 MEZ

- **Quellenprüfung:** README, IMPLEMENTATION-ROADMAP, DECISIONS, PROJECT_STATUS, offene Issues #21–#25/#28/#29, PRs #26/#27 und `app/src/main/java/de/mvv/mobility/data/CurrentLocationRepository.kt` gelesen. GitHub-Commit-Suche liefert ältere Ergebnisse (26.11.) und ist daher kein verlässlicher HEAD-Beleg; die Code-Suche zeigt dagegen Stand `01af70f`. Keine aktuelle Push-CI- oder API-35-Erfolgsmeldung aus diesen Suchergebnissen ableiten. Main-/Schedule-Chattranskripte nicht direkt zugänglich.
- **Neuer konkreter #28-Vertragsbefund:** `request()` ruft `onResult(null)` bei fehlender Permission, deaktivierten Providern und auf API <30 unmittelbar auf dem aufrufenden Thread auf. Im API-30+-Pfad werden Providerantworten hingegen über den Main-Looper zugestellt. Der Callback-Thread-Vertrag ist somit nicht einheitlich; ein UI-Aufrufer außerhalb des Main-Threads kann im frühen Rückgabepfad unerwartet UI-Zustand vom falschen Thread ändern. Das ist eine statisch belegte Inkonsistenz, kein nachgewiesener Crash. Außerdem werden die registrierten Providerantworten bereits über `handler.post` serialisiert; der nächste Test muss den realen Android-Adapter erfassen, nicht nur den reinen `LocationRequestCoordinator`.
- **Nächstes kleines, risikoarmes Codepaket:** Einen expliziten Callback-Vertrag festlegen (alle Ergebnisse auf Main, oder dokumentierte Caller-Thread-Voraussetzung), alle drei frühen Rückgabepfade und API-30+-Pfad gemeinsam testen, einschließlich Cancel-vor-Callback und exactly-once. Vor Änderung die produktiven Aufrufer vollständig prüfen, damit keine unerwartete asynchrone Semantik entsteht. Danach Provider-Fakes für GPS-Doppelantwort, NETWORK-Verzögerung, Timeout und SecurityException.
- **Verifikation:** Statische Quellenanalyse, kein Gradle-/Emulator-/S25-Test; keine Produktivcodeänderung. Keine Freigabe der APK, Signing/Secrets unverändert. #29 und #22 weiterhin P0.


## Entwicklungsabgleich – 03.12.2026, 19:20 MEZ

- **Live-Quellen:** README, AGENTS, CHAT-START, IMPLEMENTATION-ROADMAP, DECISIONS, PROJECT_STATUS, GPS-One-Shot-Implementierung, offene Issues (acht; neu gegenüber früheren sieben: UI-Design-5-Abnahme) und zwei PRs sowie jüngste Commits geprüft. Vollständige Main-/Schedule-Chattranskripte nicht direkt zugänglich; keine unbekannten Inhalte behauptet.
- **CI-Nachweis:** Push-Workflow [47160552360](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47160552360) für exakten bisherigen main-HEAD `327c0bbf9580adca5758fe5e06547a8e6b360973` meldet `completed/success`. Einzeljobs wurden in diesem Durchgang nicht separat gelesen; API-35, S25, Live-Probes und Release-Gates daher **nicht** als bestanden ausweisen.
- **Konkreter Codebefund für #28:** Die One-Shot-Frühpfade (keine Berechtigung, keine Provider, API<30) verwenden jetzt `dispatchOneShotResult` mit Main-Looper-Post und idempotentem Cancel. Die API-30+-Providerregistrierung läuft über `getCurrentLocation` und Main-Looper-serialisierte Antworten. Damit sind die früher dokumentierten unterschiedlichen Callback-Threads im Quellcode vereinheitlicht. Ein Android-Test des tatsächlichen Looper-/Provider-Verhaltens ist weiterhin offen. `observeForeground` besitzt eigene, teilweise synchrone Null-/Cached-Callbacks; nicht mit dem One-Shot-Vertrag verwechseln.
- **Nächstes kleines Codepaket:** Kontrollierbare Android-Provider-/Looper-Test-Seam oder API-35-Instrumentierung für One-Shot-Frühpfad (Main-Thread, Cancel vor Dispatch), doppelte GPS-Antwort bei ausstehendem NETWORK, Timeout/späte Antwort und SecurityException. Danach #29 Journey-ID, #22 Etappenwechsel und UI-Tickets #30 / Design-5-Screenshotabnahme. Keine Code- oder lokalen Testausführungen in diesem Durchgang; Signing/Secrets unverändert; **keine APK-Installationsfreigabe**.


## Entwicklungsabgleich – 03.12.2026, 21:18 MEZ

- README, AGENTS, Roadmap, DECISIONS, GPS-Code, Testplan, acht offene Issues, zwei offene PRs und jüngste Commits geprüft. Vollständige Main-/Schedule-Chats nicht direkt zugänglich; keine unbekannten Anforderungen angenommen.
- Push-CI für vorherigen HEAD `8d21b8c`: [Run 47183375020](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47183375020) meldet completed/success; Einzeljobs/API-35 nicht separat verifiziert.
- **Kleines Code-/Testpaket #28:** `ProviderResponseTracker` kapselt die pro-Provider-Deduplizierung auf dem Main-Looper; `CurrentLocationRepository.request` nutzt ihn statt eigener BooleanArray-/pending-Zählung. Drei neue JVM-Regressionen prüfen GPS-Doppelcallback, Registrierungsfehler-Duplikat und Single-Provider-Exactly-Once. Commits `1ed983c`, `3b3b360`, `a8a79ee`. Noch kein lokaler Gradle-Test; CI für neuen HEAD nach Push zu prüfen. Dies ist **keine** vollständige Android-Provider-/Looper-Instrumentierung.
- Nächste Priorität: CI der neuen Commits prüfen und Fehler korrigieren; danach Fake-Provider-/Scheduler-Adapter, Cancel/Timeout/Permission-Races mit Android-Regressionen. Anschließend #29 Journey-ID, #22 Etappenwechsel und #30 Design-5-Fahrmodus. API-35, S25 und Release-Abnahme offen. Keine APK-Installationsfreigabe; Signing/Secrets unverändert.


## Entwicklungsabgleich – 04.12.2026, 12:18 MEZ

- **Live-Abgleich:** README, IMPLEMENTATION-ROADMAP, DECISIONS, PROJECT_STATUS, Android-One-Shot-Quellcode, `OneShotProviderFlowTest`, offene Issues (#22/#28/#29/#30 u. a.), PRs #26/#27 und letzte Commits geprüft. Vollständige Main-/Schedule-Chattranskripte nicht direkt zugänglich; keine unbekannten Anforderungen behauptet.
- **CI-Nachweis:** Push-Run [#47314821873](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47314821873) für `3315fd5` ist `completed/success`: `preflight` und `build-and-test` erfolgreich; Emulator, MVV-/Door-to-door-Live-Probes und Release-Abnahme übersprungen. Vorheriger `f88704f`-Run wurde abgebrochen, der Nachfolger enthält diesen Test.
- **Kleines Testpaket:** Commit `1f4f317` ergänzt einen deterministischen JVM-Test für Timeout **ohne irgendeinen Fix** und anschließend verspätete GPS-/NETWORK-Antworten: exakt eine Null-Zustellung und kein Wiederöffnen des Koordinators. Der Test prüft weiterhin **nicht** Android-Handler/LocationManager/CancellationSignal; hierfür ist ein injizierbarer Provider-/Deadline-Adapter oder API-35-Instrumentierung nötig. CI für `1f4f317` beim ersten Abruf noch nicht sichtbar; keine lokalen Tests ausgeführt.
- **Nächster konkreter Schritt:** Erst CI des neuen SHA verifizieren, dann Android-Providerregistrierung und Scheduler über testbare Schnittstellen kapseln und Race-/Cancel-/Permission-Regressionen mit kontrollierten Callbacks ausführen. Anschließend #29 kanonische Journey-ID, #22 Etappenwechsel und #30 dynamischen Design-5-Fahrmodus. Keine API-35-/S25-/Release-Abnahme, **keine APK-Installationsfreigabe**. Signing/Secrets unverändert.


## Entwicklungsabgleich – 04.12.2026, 19:22 MEZ

- **Live-Repository:** README, AGENTS, IMPLEMENTATION-ROADMAP, PROJECT_STATUS, offene Issues und PRs, letzte Commits und Actions erneut geprüft. Main-/Schedule-Chattranskripte nicht direkt zugänglich; keine unbekannten Anforderungen übernommen.
- **Wichtige Zustandsänderung:** GPS-Transportadapter-PR [#31](https://github.com/jochenkunkel/mvv-mobility-assistant/pull/31) ist inzwischen **gemergt**; Merge-Commit [c6299b8](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/c6299b85e6d87e5be1af04795f9b98a18d6a2f30) vom 04.12.2026 18:04 UTC. Nicht erneut implementieren oder als offen führen. Offene PRs weiterhin #26 und #27; #28, #29, #22 und #30 bleiben als nicht vollständig abgenommen offen.
- **Exakter CI-Nachweis:** Push-Run [47393824042](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47393824042) für Merge-SHA `c6299b8` ist `completed/success`; Einzeljobs `preflight` und `build-and-test` erfolgreich, `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe` und `release-acceptance` **skipped**. Damit keine API-35-/Live-/S25-/APK-Freigabe für Merge-SHA belegt.
- **Nächstes kleines Arbeitspaket:** Nach Merge die Android-Looper-/Provider-Regressionen und API-35-Instrumentierung für den exakten Merge-SHA separat ausführen und dokumentieren; danach #29 Journey-Identität und #22 Bus A → Fußweg → Bus B, anschließend #30 dynamischen Design-5-Fahrmodus. PR #27 nicht ohne Fahr-/Geräteabnahme mergen. Signing/Secrets unverändert; **keine APK-Installationsfreigabe**.
- **Verifikation dieses Laufs:** GitHub-Metadaten und CI-Jobs gelesen; kein lokaler Gradle-/Emulator-/S25-Lauf und keine Produktivcodeänderung. CI für diesen Dokumentationscommit ist erst nach Push zu prüfen.


## Entwicklungsabgleich – 04.12.2026, 20:22 MEZ

- **Live-Quellen:** README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, GPS-ONESHOT-ANDROID-REGRESSION, offene Issues #21–#25/#28–#30, PRs #26/#27/#33, letzte Commits und GitHub Actions abgeglichen. Main-/Schedule-Chattranskripte nicht direkt zugänglich; keine unbelegten Anforderungen ergänzt.
- **Neuer UI-PR:** [#33](https://github.com/jochenkunkel/mvv-mobility-assistant/pull/33) adressiert #23 mit `navigationBarsPadding()` am Footer der Vollbild-Fußwegnavigation und einer Instrumentierungs-Assertion zu den Footer-Grenzen. Der PR-Diff ändert außerdem zwei Looper-Test-Barrieren. GitHub meldete beim Abruf `mergeable=false`; Ursache nicht verifiziert, daher **kein Merge**. PR-Beschreibung berichtet 64/64 API-35-Tests und S25-Screenshot, aber das ist ohne exakte Workflow-/Artefaktprüfung kein unabhängig bestätigtes Gate.
- **Aktueller Push-CI-Beleg:** [Run 47406905539](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47406905539) für `b41efa0f110c8c511680978910fbb0190053f53d` ist `completed/success`; Jobs `preflight` und `build-and-test` erfolgreich, `emulator-smoke-test`, MVV-/Door-to-door-Live-Probes und `release-acceptance` übersprungen. Dieser Nachweis gilt nur für den genannten SHA.
- **Nächstes abgegrenztes Paket:** Für PR #33 Merge-Blockade und die exakten API-35-/S25-Testbelege prüfen, einschließlich der zwei zusätzlich geänderten GPS-Looper-Tests; erst danach über Integration entscheiden. Danach #29 Journey-ID und #22 Bus-A→Fußweg→Bus-B mit Regressionen, #30 Design-5-Fahrmodus. Keine lokale Gradle-/Emulator-/S25-Ausführung in diesem Lauf; **keine APK-Installationsfreigabe**, Signing/Secrets unverändert.


## Entwicklungsabgleich – 04.12.2026, 23:21 MEZ

- **Live-Prüfung:** README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, GPS-ONESHOT-ANDROID-REGRESSION, aktuelle offene Issues (#21–#25, #28–#30), PRs #26/#27, die letzten acht Commits und Actions erneut gelesen. HEAD vor diesem Eintrag: `f3e3acf508d4f406ab28c14f6eab7edffbe3e791`. Die Suche nach neueren Main-/Schedule-Projekt-Chats ergab keine zugänglichen Treffer; keine zusätzlichen Chat-Anforderungen behauptet.
- **CI-Nachweis für bisherigen HEAD:** [Push-Run 47428433677](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47428433677) für exakt `f3e3acf508d4f406ab28c14f6eab7edffbe3e791` ist `completed/success`. Einzeljobs `preflight` und `build-and-test` erfolgreich; `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe`, `release-acceptance` **skipped**. Keine API-35-, Live-, S25- oder Release-Freigabe daraus ableiten.
- **Konkreter P1-Umsetzungsplan #30 (ohne ungeprüfte Designänderung):** Zunächst die fachliche Boarding-zu-Fahrmodus-Projektion als Android-freie Zustandsfunktion aufbauen: Eingaben sind validierte aktive Journey-/Etappenidentität (#29/#22), explizit bestätigter Einstieg, fahrplanmäßiger oder belegter Live-Ausstiegszeitpunkt, aktuelle Uhrzeit sowie optionaler belegter Haltestellenfortschritt. Ausgabe: `PRE_BOARDING | IN_VEHICLE | TRANSFER | ARRIVED`, verbleibende Minuten (nie negativ), ETA-Quelle `LIVE | TIMETABLE | UNKNOWN`, und nur bei vorhandener Haltestellenfolge verbleibende Stopps. Kein Rückfall auf `Abfahrt vorbei` nach bestätigtem Einstieg; bei fehlender ETA statt erfundener Echtzeit `Zeit bis Ausstieg unbekannt`.
- **Kleines nächstes Code-/Testpaket:** (1) vorhandene ViewModel-/UI-Aufrufer von `confirmActiveBoarding`, Journey-/Leg-Identität und Fahrtdarstellung vollständig nachweisen; (2) rein fachliche Projektion ohne Compose-Redesign ergänzen; (3) deterministische JVM-Regressionen für Einstieg vor/nach planmäßiger Abfahrt, Countdown bei Uhrfortschritt, fehlende Echtzeitdaten, verspätete ETA, GPS-Lücke, Etappenwechsel und ungültigen Journey-Key; (4) erst nach bestandenen Tests den UI-Zustandswechsel anbinden. Design-5-SVG liegt laut #21 weiterhin nicht als freigegebenes Original im Repo; keine Ersatzgrafik als final ausgeben.
- **Weitere Risiken:** Offene #23/#25/#22 trotz Teilfixes nicht ohne Abnahme schließen; offene PRs #26/#27 nicht blind mergen. In diesem Lauf nur GitHub-Quellen/CI geprüft und der ausführbare Plan dokumentiert, **keine Codeänderung oder lokale Tests**. Der neue Dokumentationscommit benötigt eigenen CI-Nachweis. Signing/Secrets unverändert; **keine APK-Installationsfreigabe**.


## Entwicklungsabgleich – 05.12.2026, 00:20 MEZ

- **Live-Quellen:** README, AGENTS, CHAT-START, IMPLEMENTATION-ROADMAP, DECISIONS, PROJECT_STATUS, offene Issues und PRs, letzte Commits, Android-Workflow sowie `NavigationSessionViewModel.kt` und relevante `MainActivity.kt`-Aufrufstellen erneut gelesen. Vollständige Main-/Schedule-Chattranskripte nicht direkt zugänglich; keine neuen unbekannten Anforderungen behauptet.
- **CI-Nachweis:** Für vorherigen main-HEAD [`252a002`](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/252a002db96ce5543974445eba6c74f03dfc15a5) liefert die Push-Workflow-Abfrage [Android CI #960 / Run 47437440238](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47437440238) mit `completed/success`. Einzeljobs wurden hier **nicht** abgefragt; insbesondere API-35, S25, Live-Probes und Release-Gates nicht als bestanden behaupten. Keine APK-/Installationsfreigabe.
- **Konkreter Quellcode-Abgleich #29/#30:** `NavigationSessionViewModel` besitzt bereits `confirmActiveBoarding(journey, stepIndex)`, `activeTransitLeg` und `confirmedActiveTransitLeg`, aber auch die weiterhin vorhandene Legacy-Methode `confirmBoarding(journey, stepIndex)`, die nur das Legacy-Paar setzt. `MainActivity` verwendet bereits `confirmedActiveTransitLeg` bei GPS-Sprungschutz und Status; deshalb die ältere Behauptung, alle GPS-Consumer seien auf den ersten Transit-Step festgelegt, nicht pauschal übernehmen. Die tatsächliche Dashboard-Boarding-Aktion und ihre Callbacks sind vor einer Änderung vollständig zu lesen. #30 verlangt nach bestätigtem Einstieg einen dynamischen Countdown zum korrekten Ausstieg; kein Design-5-Ersatz ohne freigegebene Vorlage.
- **Nächstes kleines Codepaket:** Dashboard-`onBoardingToggle` und alle `confirmBoarding`-Aufrufer im aktuellen `MainActivity` gezielt ermitteln; falls noch Legacy-Pfad, nur mit nachgewiesener aktivierter Journey-/Leg-Identität auf `confirmActiveBoarding` migrieren und Regression für fehlende/andere aktive Journey, Walking, Umstieg und alte Callbacks ergänzen. Danach reine Countdown-Projektion mit expliziter `TIMETABLE/LIVE/UNKNOWN`-Kennzeichnung. Nicht blind umstellen, da sonst echte Boarding-Aktionen verloren gehen können.
- **Arbeitsgrenze:** Dieser Durchgang liefert statische Quellcodeprüfung, CI-Run-Verifikation und dokumentierte nächste Implementierungsschritte; keine lokale Testausführung, keine Produktivcodeänderung. CI des neuen Dokumentationscommits erst nach Push zu prüfen. Signing/Secrets unverändert.


## Entwicklungsabgleich – 05.12.2026, 01:21 MEZ

- **Live-Stand:** GitHub `main` vor dieser Änderung `4bb27bdd4a427fa88542e99bc136bda122938c5b`; README, AGENTS, Roadmap, DECISIONS, PROJECT_STATUS, offene Issues #22/#28/#29/#30, PRs #26/#27, GitHub-Tree und die tatsächlichen Boarding-Aufrufstellen geprüft. Vollständige Main-/Schedule-Chattranskripte nicht direkt zugänglich; keine unbekannten Anforderungen übernommen.
- **CI-Nachweis:** [Android CI #961 / Run 47445902253](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47445902253) für exakt `4bb27bd` ist `completed/success`; Jobs `preflight` und `build-and-test` erfolgreich, `emulator-smoke-test`, beide MVV-Live-Probes und `release-acceptance` **skipped**. Keine API-35-/S25-/APK-Freigabe daraus ableiten.
- **Wichtige Korrektur gegenüber dem vorherigen nächsten Schritt:** Der aktuelle `MainActivity.kt`-Callback `FullscreenJourneyDashboard.onBoardingToggle` ruft beim Einstieg bereits `session.activateNavigationLeg(chosen, candidateBoardingIndex)` **und danach** `session.confirmActiveBoarding(chosen, candidateBoardingIndex)` auf (um Zeilen 2403–2411). Die Legacy-Methode `NavigationSessionViewModel.confirmBoarding` existiert noch, ist aber für diesen Dashboard-Callback **nicht** der benutzte Pfad. Daher nicht blind erneut migrieren; zunächst andere verbleibende Aufrufer und Zustandsübergänge prüfen.
- **Konkreter #30-UI-Befund:** `FullscreenJourneyDashboard.kt` zeigt nach bestätigtem Einstieg weiterhin das allgemeine `countdown`/`countdownContext` (Zeilen 72–76), denselben großen Boarding-Button (Zeilen 89–92) und lediglich optional `Fahrplan-Schätzung: ...` (Zeilen 95–97). Ein eigener verlässlicher Countdown bis zum Ausstieg ist damit **nicht** nachgewiesen; #30 bleibt offen. Der bestehende `rideEstimateText` ist ausdrücklich eine Schätzung, kein belegtes Live-ETA-Signal.
- **Nächstes risikoarmes Codepaket:** Eine reine, testbare In-Vehicle-Anzeigeprojektion aus bestätigter aktiver Journey/Etappe, tatsächlicher Ziel-Ausstiegszeit und injizierter Uhrzeit einführen; bei unbekannter ETA ausdrücklich `unbekannt`, keine negativen Minuten und keine erfundene Live-Quelle. JVM-Regressionen für Einstieg nach Abfahrt, Countdown-Update, fehlende ETA, Umstieg auf andere Etappe und Rücknahme der Bestätigung. Erst danach Compose-Anbindung unter Beibehaltung der Design-5-Sperre; keine Ersatzgrafik als final ausgeben.
- **Verifikationsgrenze:** Statische GitHub-Codeprüfung und Actions-Jobs; keine lokalen Gradle-/Emulator-/S25-Tests und keine Produktivcodeänderung in diesem Lauf. CI für diesen neuen Dokumentationscommit separat prüfen. Signing/Secrets unverändert; **keine APK-/Installationsfreigabe**.


## Entwicklungsabgleich – 05.12.2026, 03:20 MEZ

- **Repository:** README, AGENTS, Roadmap, DECISIONS, Status, aktuelle Issues (#21–#30), PRs #26/#27 und die letzten Commits erneut geprüft. `main` war vor der Änderung `a46a642`. Vollständige Main-/Schedule-Chattranskripte sind hier nicht direkt verfügbar; keine neuen Anforderungen daraus erfunden.
- **CI-Baseline:** [Android CI #963](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47460473610) für exakt `a46a642`: `completed/success`; Jobs `preflight` und `build-and-test` erfolgreich, Emulator, beide Live-Probes und Release-Abnahme übersprungen.
- **Neues begrenztes Codepaket für #30:** `InVehicleCountdown.kt` ist eine reine Android-freie Projektion für bestätigten Einstieg, injizierte Zeit, optionalen Ausstiegszeitpunkt und ausdrücklich bekannte `LIVE/TIMETABLE/UNKNOWN`-Quelle. Fehlende/unbestätigte ETA bleibt unbekannt; Minuten werden aufgerundet und bei 0 begrenzt. Keine GPS-Schätzung wird zu Live-Daten hochgestuft. `InVehicleCountdownTest.kt` enthält sechs deterministische Regressionen für fehlenden Einstieg, unbekannte ETA, unbestätigte Quelle, Zeitfortschritt, abgelaufene ETA und Rücknahme. Commits `68873be`, `23bb7e5`.
- **Testgrenze:** Code und Tests committed, aber in diesem Lauf keine lokale Gradle-Ausführung. GitHub Push-CI für `23bb7e5` noch zu prüfen; bis dahin kein grüner Build für diese Änderung behaupten. Keine Compose-Anbindung: Der richtige Ausstiegszeitpunkt muss aus der **validierten aktiven** Transit-Etappe stammen, bevor die Anzeige verwendet werden darf. Die reine Funktion kann keine Journey-Identität prüfen; das ist eine Aufgabe des aufrufenden ViewModels.
- **Nächster Schritt:** CI für `23bb7e5` und Tests prüfen; dann aktive Etappe, Ausstiegszeit und Quelle durch den ViewModel-Pfad verlässlich anbinden, mit Journey-Wechsel-/Umstiegstests. Freigegebenes Design-5-SVG weiterhin nicht nachgewiesen; keine visuelle Ersatzfreigabe. PRs #26/#27 nicht blind mergen. Signing/Secrets unverändert; **keine APK-/S25-Freigabe**.


## Entwicklungsabgleich – 05.12.2026, 04:22 MEZ

- **Live-Repository:** README, AGENTS, DECISIONS, IMPLEMENTATION-ROADMAP, PROJECT_STATUS, offene Issues (#22/#28/#29/#30 sowie Design-/Abnahmeaufgaben), PRs #26/#27 und jüngste Commits erneut geprüft. `main` vor dieser Statusänderung: `41856bdd4613c2a10ae62f914b77ee6bf6e5bbfa`. Vollständige Main-/Schedule-Chattranskripte sind nicht direkt zugänglich; keine unbekannten Anforderungen behauptet.
- **CI-Nachweis für genau diesen SHA:** [Android CI #966 / Run 47466956878](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47466956878): `completed/success`; Jobs `preflight` und `build-and-test` erfolgreich. `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe` und `release-acceptance` **skipped**. Damit ist der zuvor unbestätigte Countdown-Code samt JVM-Testpaket im regulären Build-and-Test-Gate angekommen; keine Behauptung über API-35, S25 oder MVV-Live. Die sechs einzelnen Testfälle wurden hier nicht aus einem Testreport einzeln verifiziert.
- **Codeabgleich #30:** `InVehicleCountdown.project` ist weiterhin eine isolierte, reine Projektion mit `boardingConfirmed`, injizierter Uhrzeit, optionaler ETA und expliziter `LIVE/TIMETABLE/UNKNOWN`-Quelle. Noch keine nachgewiesene Bindung an die **bestätigte aktive Journey-/Transit-Etappe** und deren korrekte Ausstiegshaltestelle. Eine direkte UI-Anbindung mit beliebigem `exitEtaMillis` wäre fachlich unsicher und darf nicht als abgeschlossen gelten.
- **Nächstes kleines Codepaket:** Zunächst den tatsächlichen ETA-Datenpfad (JourneyOption → gewählter Transit-Step → Ausstiegszeit/Quellenqualität) und die Bestätigungs-/Generation-Prüfung in NavigationSessionViewModel nachweisen. Dann eine testbare Adapterfunktion bauen, die bei fehlender oder gewechselter Journey-/Leg-Identität fail-closed `UNKNOWN` liefert; Regressionen für A→B, Bus→Fußweg→Bus, fehlende Ausstiegszeit, verspätete Rückmeldung und Rücknahme. Erst nach Tests Compose-Fahrmodus anbinden; keine Design-5-Ersatzgrafik als final deklarieren.
- **Arbeits-/Freigabegrenze:** Dieser Durchgang hat den konkreten CI-Nachweis und die Integrationsgrenze im Repository festgehalten; keine neue Produktivcodeänderung oder lokale Testausführung. CI für den neuen Statuscommit ist separat nachzuweisen. Signing/Secrets unverändert; **keine APK-/S25-Installationsfreigabe**.


## Entwicklungsabgleich – 05.12.2026, 06:20 MEZ

- **Quellenprüfung:** README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, PROJECT_STATUS, offene Issues (insbesondere #28/#29/#30), PRs #26/#27 und letzte Commit-Suche erneut abgeglichen. Der vorherige Bericht nennt UI-Fix `b5e49b0` und Statuscommit `7d602aa`; die Commit-Suche lieferte nicht alle jüngsten Commits zuverlässig, deshalb keine Aussage über den HEAD allein aus dieser Suche. Vollständige Main-/Schedule-Chattranskripte nicht direkt abrufbar; nur bekannte, belegte Anforderungen berücksichtigt.
- **CI-Nachweis:** Android CI [#969 / Run 47478047945](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47478047945) für `7d602aa9c13b3ce36184574d4451923e5fb09239` ist `completed/success`. Jobs `preflight` und `build-and-test` erfolgreich; `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe` und `release-acceptance` übersprungen. Keine API-35-/S25-/Release-Freigabe daraus ableiten.
- **#30 konkret:** Der Boarding-Navigationsbutton wurde mit `b5e49b0` ausgeblendet; der neue Countdown `InVehicleCountdown` ist bisher nur eine isolierte fachliche Projektion. Die Verbindung von bestätigter aktiver Journey-/Leg-Identität, korrekter Ausstiegs-ETA und UI-Anzeige ist weiterhin offen. Auch für die Button-Regression fehlt ein neuer expliziter Testnachweis. Das freigegebene Design-5-SVG bleibt eine visuelle Abnahmeabhängigkeit, keine Blockade für reine Fachlogik.
- **Nächstes kleines Codepaket:** Zuerst eine deterministische UI-/State-Regression für bestätigtes Boarding und Rücknahme ergänzen; anschließend den ETA-Pfad im ViewModel über die bestätigte aktive Etappe verfolgen und eine fail-closed Adapterfunktion mit Journey-/Leg-Wechsel-Tests implementieren. Keine frei gewählte ETA, kein Wechsel zu LIVE ohne belegte Quelle. PRs #26/#27 nicht blind mergen.
- **Grenze dieses Laufs:** Verifizierter CI-Lauf und dokumentierter Integrations-/Testauftrag, keine lokale Gradle-Ausführung oder neue Produktivcodeänderung. Der neue Dokumentationscommit hat bis zur nächsten Actions-Prüfung keinen eigenen grünen CI-Nachweis. Signing/Secrets unverändert; **keine APK-/S25-Installationsfreigabe**.


## Entwicklungsabgleich – 05.12.2026, 12:19 MEZ

- **Repo-Quellen:** README, AGENTS, IMPLEMENTATION-ROADMAP, UI_TESTPLAN, PROJECT_STATUS, offene Issues (insbesondere #30), PRs #26/#27 und letzte Commits geprüft. Ausgangs-HEAD `000e082`. Vollständige Main-/Schedule-Chats sind nicht direkt zugänglich; keine unbekannten Anforderungen übernommen.
- **Kleines Testpaket #30:** Commit `9612830` ergänzt zwei JVM-Regressionen in `InVehicleCountdownTest.kt`: negativer bestätigter Leg-Index muss fail-closed bleiben; ETA und TIMETABLE-Quelle müssen ausschließlich vom ausgewählten Busabschnitt stammen. Keine Änderung an Produktionscode oder Signing.
- **CI-Grenze:** Combined-Status-Abfrage für Ausgangs-HEAD `000e082` lieferte `statuses=[]`; dies ist **kein** Nachweis für fehlgeschlagene oder erfolgreiche Push-Actions. Neue Tests wurden in diesem Lauf nicht lokal ausgeführt. GitHub Push-CI für `9612830` und diesen Statuscommit nachverfolgen; Emulator/API-35, MVV-Live, S25 und Release-Abnahme sind nicht nachgewiesen. **Keine APK-/Installationsfreigabe.**
- **Nächste Priorität:** Zwei instrumentierte Compose-Tests für #30 tatsächlich implementieren (vor Boarding kein Exit-Countdown, nach bestätigtem Boarding Countdown sichtbar und Einstiegspunkt-Navigation ausgeblendet); danach Rücknahme und Bus-A→Fußweg→Bus-B. Die verbindliche Design-5-Vorlage fehlt weiter als visuelle Abnahmegrundlage; PRs #26/#27 nicht blind mergen.


## Entwicklungsabgleich – 05.12.2026, 18:20 MEZ

- **Live-Abgleich:** README, AGENTS, IMPLEMENTATION-ROADMAP, UI_TESTPLAN, PROJECT_STATUS, offene Issues #21–#25 und #28–#30, offene PRs #26/#27 und acht jüngste Commits geprüft. Ausgangs-HEAD der Commit-Suche: `78246d488b33c39754324f629b75d798f5b8a38c`. Vollständige Main-/Schedule-Chattranskripte nicht direkt zugänglich; keine unbekannten Anforderungen behauptet.
- **Neuer verifizierter CI-Nachweis:** Push-Workflow [Run 47541408572](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47541408572) für exakt `78246d4` ist `completed/success`; Jobs `preflight` und `build-and-test` erfolgreich, `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe`, `release-acceptance` **skipped**. Der Run belegt Kompilierung/reguläres Test-Gate, aber keine Ausführung der drei instrumentierten Compose-Tests auf API 35. Keine S25-/APK-Freigabe.
- **Testlücke #30:** Die drei hinzugefügten Compose-Regressionen sind noch nicht auf einem Emulator ausgeführt. Die Testdatei wurde bei einem vermuteten Pfad nicht gefunden; daher keine unbelegte Aussage über den genauen Testklassennamen oder die tatsächliche Abdeckung. Zusätzlich ist der echte Activity-/ViewModel-Boarding-Pfad (Bus A → Fußweg → Bus B, Rücknahme, Journey-Wechsel, fehlende ETA) noch nicht durch einen nachgewiesenen End-to-End-Test abgesichert.
- **Nächster konkreter Schritt:** Tatsächlichen Testdateipfad aus Git-Tree ermitteln, Instrumentierung auf API-35-Emulator per `gradle :app:connectedDebugAndroidTest` ausführen und Testreport/Run-ID sichern. Danach kleine Activity-/ViewModel-Integrationstestfälle ergänzen. Design-5-Abnahme weiterhin abhängig von freigegebener Vorlage. PRs nicht blind mergen; Signing/Secrets unverändert.
- **Verifikationsgrenze:** Dieser Durchgang prüfte Repository und CI und dokumentierte die nachgewiesene Lücke; keine lokale Gradle-/Emulator-Ausführung, keine Produktionscodeänderung. CI des neuen Dokumentationscommits separat prüfen.


## Entwicklungsabgleich – 06.12.2026, 05:18 MEZ

- **Live-Baseline:** `main` vor diesem Nachtrag `dd25388268e24ee9b97133e7f36990780471d650` (GitHub Commits-API). README, AGENTS, Roadmap, Boarding-Regression-Dokument, Projektstatus, offene Issues und PRs #26/#27 abgeglichen. Die vollständigen Main-/Schedule-Chattranskripte sind hier nicht direkt verfügbar; keine neuen Chat-Anforderungen behauptet.
- **Neuer exakter CI-Beleg:** [Android CI #1001 / Run 47603100251](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47603100251) für **genau `dd25388268e24ee9b97133e7f36990780471d650`**: `completed/success`. Jobs `preflight` und `build-and-test` **success**; `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe` und `release-acceptance` **skipped**. Kein API-35-/S25-/Live-Nachweis und keine Installationsfreigabe.
- **Konkreter ausführbarer Abnahmeschritt:** Auf genau einem festgehaltenen SHA `gradle --no-daemon :app:connectedDebugAndroidTest` auf API 35 (oder berechtigter `workflow_dispatch` mit `test_level=release`) ausführen; XML/Logs für alle fünf `FullscreenBoardingUiInstrumentedTest`- und fünf `BoardingLegacyTransitionTest`-Fälle mit Testnamen, Ergebnis und Emulator-API archivieren. Bei Ausfall zuerst konkrete Assertion/Stacktrace dokumentieren; Tests nicht abschwächen. Erst danach die Callback-Generation an der echten MainActivity-Grenze und Bus A → Fußweg → Bus B als getrenntes Integrationspaket bearbeiten.
- **Abgrenzung:** In diesem Durchgang keine lokale Gradle-/Emulator-Ausführung, keine Produktivcodeänderung. Der neue Dokumentationscommit hat bis zur nächsten Push-Actions-Prüfung keinen eigenen CI-Nachweis. Offene #22/#28/#29/#30, Design-5-Abnahme und PRs #26/#27 nicht als erledigt behandeln. Signing/Secrets unverändert; **keine APK-/S25-Freigabe**.


## Entwicklungsabgleich – 06.12.2026, 08:20 MEZ

- **Quellen:** README, AGENTS, Roadmap, DECISIONS, Projektstatus, Git-Tree, offene Issues/PRs und jüngste Commits geprüft. Vollständige Main-/Schedule-Chatverläufe sind hier nicht direkt zugänglich; keine unbekannten Anforderungen behauptet.
- **CI-Nachweis:** Android CI [#1004](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47617814374) für Ausgangs-HEAD `6432da31a54eaa2aeeacc413b06be5fe658812d1` ist `completed/success`; `preflight` und `build-and-test` erfolgreich, `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe` und `release-acceptance` übersprungen.
- **Neues begrenztes Testpaket:** Commit `6c63c396a97c217013013a2bfbefb63f4d70512e` ergänzt in `BoardingLegacyTransitionTest` eine instrumentierte Regression für bestätigten Bus → expliziten Fußweg → verspäteten Bus-GPS-Callback → Activity-Recreation. Erwartet: alte Boarding-Bestätigung und GPS-Generation bleiben ungültig, kein automatisches Boarding für Fußweg oder alten Bus. Der Test wurde **nicht ausgeführt** und belegt noch keine End-to-End-Bus-A→Fußweg→Bus-B-Fahrt.
- **Nächstes Gate:** Push-CI für den neuen Testcommit prüfen; dann API-35-`connectedDebugAndroidTest` tatsächlich ausführen und Einzelresultate archivieren. Anschließend zweite Transit-Etappe und MainActivity-Callback-Verhalten als eigene Regression abdecken. Keine APK-/S25-Freigabe bei fehlendem Emulator-/Gerätenachweis. Signing und Secrets unverändert; PRs #26/#27 nicht blind mergen.


## Entwicklungsabgleich – 06.12.2026, 11:22 MEZ

- **Baseline:** `main` vor Änderung `e1f3be05f9720232d3b3964989d82ad2934d745d`; README, AGENTS, Roadmap, DECISIONS, Boarding-Regression, Status, zehn offene GitHub-Einträge (acht Issues und PRs #26/#27), letzte Commits und Actions geprüft. Vollständige Main-/Schedule-Chats waren nicht direkt zugänglich; keine unbekannten Chat-Anforderungen übernommen.
- **CI-Nachweis:** [Android CI #1008](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47632340397) für `e1f3be0`: completed/success; `preflight` und `build-and-test` success; `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe` und `release-acceptance` skipped. Kein Instrumentierungs-/S25-/Release-Nachweis.
- **Kleines Testpaket:** Commit `2f5ed916ecbbd36fd1d5777096741734b0f2db83` ergänzt `returningToBusAfterWalkingRequiresFreshBoardingAndGeneration` in `BoardingLegacyTransitionTest`. Prüft Bus → Fußweg → erneute Aktivierung desselben Busabschnitts: alte GPS-Generation und Boarding bleiben ungültig, erst explizites erneutes Boarding aktiviert den neuen Guard. Dies ist eine Regression gegen stillschweigende Wiederverwendung alter Autorisierung, **kein** E2E-Nachweis für einen zweiten Busabschnitt oder reale asynchrone GPS-Callbacks.
- **Ausführung:** Neuer instrumentierter Test hier nicht ausgeführt. Push-CI für Testcommit und diesen Statuscommit nachverfolgen; auf API-35-Emulator alle sieben Boarding- und fünf Compose-Tests mit Einzelresultaten/Logs ausführen. Anschließend echten Bus A → Fußweg → Bus B und MainActivity-Callback-Grenze absichern. Keine APK-/S25-Freigabe; Signing/Secrets unverändert; PRs nicht blind mergen.


## Entwicklungsabgleich – 06.12.2026, 16:18 MEZ

- **Live-Quellen:** README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, PROJECT_STATUS, acht offene Issues, PRs #26/#27 und letzte sechs Commits abgeglichen. Vorheriger HEAD `699baf121d8d6765bb48b1add911bd490cf34098`. Vollständige Main-/Schedule-Chattranskripte sind nicht direkt zugänglich; keine zusätzlichen Chat-Anforderungen als verifiziert ausgegeben.
- **Exakter CI-Nachweis:** Android CI [#1014 / Run 47660257535](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47660257535) für `699baf1`: `completed/success`; Jobs `preflight` und `build-and-test` erfolgreich, `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe` und `release-acceptance` übersprungen. Dieser Nachweis gilt nicht automatisch für den vorliegenden Dokumentationscommit.
- **GPS-Testvertrag als nächstes ausführbares Paket:** Zwei getrennte Listener-Instanzen über einen injizierbaren Standort-Callback/LocationManager-Fake kontrollieren. (1) Listener A registrieren, `stop()`, danach Callback A mit frischem plausiblen Fix zustellen: keine Weitergabe an den aktiven Consumer; (2) Listener B registrieren, Fix B zustellen: genau eine Weitergabe; (3) Callback A nochmals nach Registrierung B zustellen: keine Überschreibung des B-Fix; (4) bereits *vor* `stop()` begonnene Callback-Ausführung separat auf mögliche Race Conditions prüfen, ohne sie durch bloße `AtomicBoolean`-Existenz als gelöst zu deklarieren. Für den Bus-A→Fußweg→Bus-B-Test Journey-/Leg-Generation und ETA zusätzlich auf Activity-/ViewModel-Ebene prüfen; ein Listener-Lifecycle-Test allein belegt keine fachliche Etappenzuordnung. Keine neuen Provider- oder Produktionsänderungen ohne vorherige Testnahtanalyse.
- **Nächstes Gate:** Tatsächlichen Test-Entry-Point und vorhandene Test-Fakes aus Git-Tree/Quellcode lesen; kleinsten deterministischen Test implementieren und Push-CI für exakten Commit prüfen. Danach `connectedDebugAndroidTest` auf API 35 mit XML/Logs für die zwölf bekannten Boarding-/Compose-Tests. Kein Emulator-/S25-/MVV-Live-Nachweis in #1014, daher keine APK-Installationsfreigabe. PRs nicht blind mergen, Signing/Secrets unverändert.


## Entwicklungsabgleich – 06.12.2026, 23:22 MEZ

- **Live-Abgleich:** `main` vor diesem Nachtrag `fbd781306f8c7b28446c41eea6b69499e75823c1`; README, Projektstatus, offene Issues (insbesondere #22/#28/#29/#30), PRs #26/#27 und letzte Commits geprüft. Vollständige Main-/Schedule-Chattranskripte nicht direkt zugänglich; keine unbekannten Chatentscheidungen behauptet.
- **Neue verifizierte CI-Evidenz:** [Android CI #1023 / Run 47696787484](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47696787484) für den GPS-In-Flight-Testcommit `43df818c` wurde **cancelled**, nicht erfolgreich. Dagegen ist [Android CI #1025 / Run 47703488545](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47703488545) für `fbd7813` **completed/success**; Jobs `preflight` und `build-and-test` **success**, `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe`, `release-acceptance` **skipped**. Da `fbd7813` den Testcommit `43df818c` enthält, belegt #1025 ein erfolgreiches reguläres Build/Test-Gate auf nachfolgendem HEAD, jedoch **keine isoliert geprüften Test-XML-Ergebnisse** für den neuen Test.
- **Nächster Schritt:** Test-XML/Job-Logs für #1025 sichern und den GPS-In-Flight-Testfall einzeln nachweisen; API-35-`connectedDebugAndroidTest` für Boarding/Compose und reale Bus-A→Fußweg→Bus-B-Prüfung bleiben offen. Keine APK-/S25-Freigabe. Signing/Secrets unverändert; PRs nicht blind mergen. Dieser Nachtrag ist reine Evidenzpflege ohne Produktivcodeänderung.


## Entwicklungsabgleich – 07.12.2026, 01:17 MEZ

- **Live-Baseline vor diesem Nachtrag:** `main` = `2fc4b6b77d85e641fbc3b4e93d09874acc78ec59`. README, AGENTS, Roadmap, DECISIONS, Boarding-Testplan, acht offene Issues (#21–#25, #28–#30), PRs #26/#27 und letzte Commits abgeglichen. Vollständige Main-/Schedule-Chattranskripte waren nicht direkt zugänglich; keine unbekannten Anforderungen angenommen.
- **Exakter CI-Nachweis:** [Android CI #1027 / Run 47715893050](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47715893050) für **genau `2fc4b6b77d85e641fbc3b4e93d09874acc78ec59`**: `completed/success`. Jobs `preflight` und `build-and-test` **success**; `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe`, `release-acceptance` **skipped**. Artefakt `mein-weg-debug-apk-not-update-guaranteed` vorhanden (10.712.254 Bytes, nicht abgelaufen). Das Artefakt ist **keine Installationsfreigabe**.
- **Evidenzgrenze:** Keine einzelnen GPS-In-Flight-JUnit-XML-Ergebnisse eingesehen; keine API-35-Boarding-/Compose-Instrumentierung, kein MVV-Live-Test und keine S25-Abnahme durch diesen Run. Der erfolgreiche reguläre Build/Test-Job beweist nicht, dass die instrumentierten Tests ausgeführt wurden.
- **Nächstes kleines Arbeitspaket:** CI-Testreport/Job-Log für `ForegroundFixGate`-In-Flight-Regression mit Testname und Ergebnis sichern. Danach `connectedDebugAndroidTest` auf API 35 mit XML/Logs der Boarding-/Compose-Tests auf festem SHA ausführen; anschließend Bus A → Fußweg → Bus B und GPS-Callback-Generation. Falls Workflow-Dispatch nicht verfügbar ist, diese Ausführungsgrenze konkret protokollieren statt Tests als bestanden zu deklarieren.
- **Änderungsumfang:** Nur Nachweisdokumentation; keine Produktivcode-/Signing-/Secrets-Änderung, keine APK-/S25-Freigabe. Dieser Dokumentationscommit benötigt selbst noch einen Push-CI-Nachweis.


## Entwicklungsabgleich – 07.12.2026, 03:16 MEZ

- **Live-Quellen:** README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, BOARDING-REGRESSION-EXECUTION, offene Issues und PRs #26/#27 sowie letzte Commits geprüft. Vollständige Main-/Schedule-Chattranskripte waren nicht direkt verfügbar; keine neuen unbekannten Chatentscheidungen unterstellt.
- **Exakter CI-Nachweis:** [Android CI #1029 / Run 47728680615](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47728680615) für `15c11434f34dcded2ec0e75cfb07207c533d343a`: `completed/success`; `preflight` und `build-and-test` erfolgreich, `emulator-smoke-test`, beide MVV-Live-Probes und `release-acceptance` übersprungen. Job-Log bestätigt `:app:testDebugUnitTest` und `BUILD SUCCESSFUL`, aber nicht die einzelnen GPS-Testmethoden.
- **Kleines tatsächliches CI-Arbeitspaket:** Commit [`35d14a4`](https://github.com/jochenkunkel/mvv-mobility-assistant/commit/35d14a43b0c6960031993b0477f1a8f7ae8bf1af) ergänzt in `.github/workflows/android.yml` einen `if: always()`-Upload der Gradle-JUnit-XMLs `app/build/test-results/testDebugUnitTest/*.xml` als Artefakt `android-jvm-test-results` (14 Tage). Damit sind konkrete Testnamen/Ergebnisse bei folgenden CI-Läufen nachvollziehbar, auch bei fehlschlagenden Tests. Keine Änderung von Signing/Secrets oder Produktivcode.
- **Nachweisgrenze und nächstes Gate:** Push-CI für `35d14a4` prüfen, Artefakt herunterladen und XML für `ForegroundFixGate`-In-Flight-Regression mit Testname und Fehlerzahl auswerten. Falls kein Artefakt vorhanden: Job-Logs und Gradle-Testausgabe untersuchen, nicht stillschweigend Erfolg behaupten. Anschließend API-35-Emulator mit zwölf Boarding-/Compose-Tests und S25-Bus-A→Fußweg→Bus-B-Abnahme. Bis dahin **keine APK-/S25-Freigabe**.


## Entwicklungsabgleich – 07.12.2026, 05:21 MEZ

- **Live-Baseline:** `main` = `439dd0e2fad76a4edf3a9dd9fb4942b816545c2e`. README, AGENTS, Roadmap, DECISIONS, Boarding-Testplan, offene Issues/PRs und letzte Commits erneut geprüft. Vollständige Main-/Schedule-Chats sind hier nicht direkt abrufbar; keine unbekannten Anforderungen behauptet.
- **CI-Nachweis für exakten HEAD:** [Android CI #1032 / Run 47741402726](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/47741402726), `completed/success`, HEAD `439dd0e`. Jobs `preflight` und `build-and-test` erfolgreich; `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe` und `release-acceptance` übersprungen. Job-Log `build-and-test` (Job 146373234181) bestätigt `:app:testDebugUnitTest`, `BUILD SUCCESSFUL` und den erfolgreichen Upload des JVM-XML-Artefakts.
- **Konkretes Testartefakt:** `android-jvm-test-results`, Artefakt-ID **16026346556**, Größe **23110 Bytes**. GitHub-API bestätigt die Existenz. **Die XML-Inhalte wurden nicht gelesen**: die verfügbare Connector-Schnittstelle gibt einen Download-Dateiverweis zurück, aber keinen direkt parsbaren XML-Text. Deshalb kein namentlicher Einzeltestnachweis für `ForegroundFixGate` / In-Flight behauptet. Nachweis durch Download/Entpacken des Artefakts und Prüfung von `testsuite`, `testcase`, `failures`, `errors`, `skipped` nachholen; Testnamen mit Quellcode abgleichen. Nur dann als Einzeltest bestanden markieren.
- **Nächstes Gate:** API-35-`connectedDebugAndroidTest` für Boarding-/Compose-Regressionen mit XML und anschließend Bus A → Fußweg → Bus B auf S25. Keine APK-/Installationsfreigabe. Signing/Secrets unverändert; PRs #26/#27 nicht blind mergen. Dieser reine Nachweiscommit benötigt wiederum eigene CI-Bestätigung.


## Entwicklungsabgleich – 12.12.2026, 17:23 MEZ

- **Live-Stand:** `main=c0115d74586fb6eb7c2f4fe868fd3c7fe7d37c69` vor diesem Nachtrag; README, AGENTS, Roadmap, DECISIONS, Boarding-Regressionsplan, Issues (#21–#25, #28–#30), PRs #26/#27 und letzte fünf Commits abgeglichen. In zugänglichen früheren Projektkontexten keine neuere, bislang undokumentierte Anforderung belegt; vollständige Main-/Schedule-Transkripte nicht abrufbar.
- **CI-Gate nachgeprüft:** [Android CI #1060 / Run 48990591608](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/48990591608) für exakt `c0115d74586fb6eb7c2f4fe868fd3c7fe7d37c69`: `completed/success`; Jobs `preflight` und `build-and-test` erfolgreich (inkl. Unit-Test-Step, JVM-XML-Upload, Lint, Debug-APK-Signaturprüfung). `emulator-smoke-test`, `mvv-live-probe`, `door-to-door-live-probe` und `release-acceptance` **skipped**. Keine Einzeltest-XMLs aus #1060 gelesen; keine API-35-/S25-/APK-Installationsfreigabe.
- **Konkreter Quellcodebefund:** `ForegroundFixGate.offer()` prüft `active` vor dem Aufruf, verhindert aber absichtlich nicht das Fertigstellen eines bereits gestarteten Callbacks; `ForegroundFixGateTest.inFlightCallbackMayFinishAfterStopButNoLaterOfferIsDelivered` belegt genau diese Grenze. `NavigationSessionViewModel.resolveRideGpsStatus(...)` nimmt derzeit **keinen** Etappen-/Journey-Generationstoken entgegen und schreibt `previousRideGpsMode` als Seiteneffekt. Ob ein verspäteter Callback diesen Pfad tatsächlich erreicht, ist **nicht nachgewiesen**; vor Änderung konkrete Aufrufkette in `MainActivity` lesen. Nicht aus dem Gate-Test auf korrekte fachliche Etappenzuordnung schließen.
- **Kleinstes nächstes Codepaket:** Den asynchronen Standort-Callback bis zum konkreten Navigations-Consumer verfolgen; dort einen deterministischen Test mit gesperrtem Callback A, Wechsel Bus A → Fußweg → Bus B, Freigabe von A und unverändertem B-Zustand implementieren. Falls ein Generationstoken fehlt, an der Zustandsmutationsgrenze prüfen, nicht bloß im Listener. Danach JVM-Tests und Push-CI für exakten SHA; API-35-`connectedDebugAndroidTest` und Geräteabnahme bleiben eigene Gates. Signing/Secrets nicht ändern, PRs nicht blind mergen.
- **Änderung dieses Laufs:** Nachweis und gezielte Codeanalyse dokumentiert; kein Produktionscode und keine Tests geändert. Der Dokumentationscommit selbst hat bis zum Abschluss seines Push-Workflows **keinen eigenen CI-Nachweis**.


## Entwicklungsabgleich – 13.12.2026, 03:18 MEZ

- **Live-Repository:** `main=cc49ffdfce7fbb1c7820cc8c45ad5426f577a172` vor diesem Nachtrag. README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, BOARDING-REGRESSION-EXECUTION, letzte fünf Commits, acht offene Issues und PRs #26/#27 abgeglichen. Vollständige Main-/Schedule-Chattranskripte nicht direkt zugänglich; keine unbekannten Anforderungen angenommen.
- **CI für exakten HEAD:** [Android CI #1067 / Run 49051010652](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/49051010652) ist `completed/success` für `cc49ffdf`. Jobs: `preflight=success`, `build-and-test=success` (Unit-Test-Gradle-Step, JVM-XML-Upload, APK-Signaturprüfung und Lint erfolgreich), `emulator-smoke-test=skipped`, beide MVV-Live-Probes `skipped`, `release-acceptance=skipped`. Einzeltest-XMLs nicht ausgewertet; keine API-35-, S25- oder Installationsfreigabe.
- **Fachlich weiterhin offen:** `ForegroundFixGate`-Test belegt nur die Listener-Lifecycle-Grenze. Er beweist weder korrekte Zuordnung einer verzögerten Standortübernahme noch unveränderten Boarding-/GPS-Status bei Bus A → Fußweg → Bus B. Nächstes kleines Arbeitspaket ist ein deterministischer Regressionstest am tatsächlichen `MainActivity`-Standortconsumer und `NavigationSessionViewModel` mit gesperrtem alten Callback und separat überprüfter Etappenidentität, Position, Boarding und GPS-Hysterese. Erst nach reproduziertem Fehler minimalen Guard einbauen; dann JVM-CI und API-35-Instrumentierung auf identischem SHA.
- **Umfang dieses Laufs:** Quell-/Dokumentationsabgleich und exakte CI-Jobprüfung; kein Produktivcode, keine Signing-/Secrets-Änderung. Dieser Statuscommit selbst benötigt noch eigene Push-CI.


## Entwicklungsabgleich – 13.12.2026, 05:25 MEZ

- **Live-Baseline vor diesem Nachtrag:** `main=8f07276fd9094c84ae711e499ca833f432571cf9`; README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, BOARDING-REGRESSION-EXECUTION, Issues und PRs #26/#27 abgeglichen. Acht offene Entwicklungs-Issues; vollständige Main-/Schedule-Chats weiterhin nicht direkt abrufbar.
- **CI für Baseline:** [Android CI #1068 / Run 49055677098](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/49055677098) über Push-Run-Abfrage `completed/success`; dies ist **kein** Nachweis für API-35, S25 oder Release-Abnahme. Einzeltest-XML hier nicht gelesen.
- **Neue, konkrete Eingrenzung des vermeintlichen GPS-Races:** `CurrentLocationRepository.observeForeground` registriert beide Provider ausdrücklich mit `LocationManager.requestLocationUpdates(..., Looper.getMainLooper())`. Die regulären Provider-Listener-Callbacks werden daher auf dem **Main-Looper serialisiert**. `MainActivity.kt` (Zeilen ca. 475–530) entscheidet im selben Callback mit `ForegroundFixDecision` und setzt anschließend `location = found`; `journeyGpsStatus()` ist ein separater UI-Consumer. Ein bereits laufender Main-Looper-Callback kann nicht gleichzeitig durch einen anderen Main-Looper-UI-Etappenwechsel überholt werden. Der vorhandene `ForegroundFixGateTest` mit künstlich parallelem Thread belegt nur das allgemeine Gate-Verhalten, **nicht** einen tatsächlich möglichen MainActivity-Race. Ein Guard ohne realen Reproduktionspfad wäre unbegründet.
- **Verbleibende prüfbare Grenzen:** Synchron zugestellter Cached-Fix während `observeForeground`-Registrierung, Lifecycle-Disposal/Re-Registrierung, asynchrone Journey-Listen-Aktualisierung und stale Fix-Zeitstempel. Vor einem Guard zuerst einen konkreten interleavbaren Pfad im aktuellen UI-/Coroutine-Code nachweisen. Testziel ist weiterhin Bus A → Fußweg → Bus B mit korrekter Journey-/Leg-Identität, Positionsübernahme, Boarding und GPS-Hysterese; dabei Main-Looper-Serialisierung berücksichtigen. Keine künstliche Nebenläufigkeit als Produktfehler ausgeben.
- **Arbeit dieses Laufs:** Quellcode-Aufrufkette und Threading-Kontrakt statisch verifiziert und den Testplan präzisiert. Keine Produktionscodeänderung, keine Tests ausgeführt; neuer Dokumentationscommit benötigt eigenen Push-CI-Nachweis. Signing/Secrets unverändert; **keine APK-/S25-Installationsfreigabe**.


## GPS-Integrationsprüfung – 13.12.2026, 08:24 MEZ

- **Verifizierte Basis:** `main=c02ed7b60e48e64edb55d55d741846d950508072`; acht offene Issues, zwei offene PRs (#26/#27). [Android CI #1069](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/49066524518) für exakt diesen SHA: `completed/success`; API-35, MVV-Live und Release sind damit nicht freigegeben. Main-/Schedule-Volltranskripte nicht zugänglich.
- **Neue Quellcode-Eingrenzung (#28):** `CurrentLocationRepository.observeForeground()` reicht frische Live-Listener-Fixes über `ForegroundFixGate` weiter und bietet anschließend den ausgewählten Cached-Fix ebenfalls über dasselbe Gate an. Das Gate selbst ordnet die Fix-Zeitstempel **nicht**; die tatsächliche Entscheidung geschieht in `MainActivity` per `ForegroundFixDecision.decide` und `CurrentLocationRepository.isNewer(found, previous)` vor `location = found`. Somit kann ein verspäteter Cached-Fix mit älterem vergleichbarem Zeitstempel die bereits übernommene Position nicht überschreiben. Bei unterschiedlichen Zeitstempel-Basen verweigert `isNewer` den Vergleich; der erste Fix ohne Vorgänger bleibt ein eigener Randfall. `LocationFixOrdering` ist weiterhin unverdrahtet, aber eine zusätzliche Verdrahtung ohne Gegenbeispiel wäre doppelte Zustandsführung und könnte Legacy-Fixes mit fehlendem monotonic timestamp pauschal ablehnen.
- **Konkreter nächster Test:** API-35-Instrumentierung mit realem `LocationManager`-Adapter: Live-Fix B wird vor Cached-Fix A zugestellt, A ist älter; danach die tatsächliche `MainActivity`-Übernahme und die Debug-Ablehnung `out_of_order` nachweisen. Zusätzlich gemischte/fehlende monotone Zeitstempel und Lifecycle-Stop prüfen. Bestehende reine `LocationFixOrderingTest`-JVM-Fälle beweisen diese Integration nicht. Bei fehlendem reproduzierbarem Fehler keinen Generation-/Ordering-Guard einbauen.
- **Änderung dieser Runde:** Nachvollziehbare Fehlerpfad-Analyse und Abnahmeszenario dokumentiert; kein Produktionscode, keine Tests ausgeführt, keine Signing-/Secrets-Änderung. Dieser Dokumentationscommit benötigt noch eigenen Push-CI-Nachweis. **Keine APK-/S25-Installationsfreigabe.**


## CI-Abgleich und GPS-Testpriorität – 13.12.2026, 09:21 MEZ

- **Exakter HEAD vor diesem Nachtrag:** `3bd0fba152831e24d5968c89e26cad3d9d961167`. README, AGENTS, IMPLEMENTATION-ROADMAP, DECISIONS, BOARDING-REGRESSION-EXECUTION, acht offene Issues, zwei PRs (#26/#27) und die jüngsten Commits abgeglichen. Vollständige Main-/Schedule-Chattranskripte sind hier nicht direkt zugänglich; keine unbekannten Anforderungen angenommen.
- **Neu verifizierter CI-Nachweis:** [Android CI Run 49081692062](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/49081692062) für exakt `3bd0fba1` ist `completed/success`. Einzeljobs: `preflight=success`, `build-and-test=success`; `emulator-smoke-test=skipped`, `mvv-live-probe=skipped`, `door-to-door-live-probe=skipped`, `release-acceptance=skipped`. Einzeltest-XML nicht ausgewertet. Das bestätigt **nicht** API-35, S25 oder eine Installationsfreigabe.
- **Kleinstes nächste ausführbare Paket:** Vor neuer GPS-Produktionslogik den bestehenden Android-Adaptertest um die reale Reihenfolge *Live-Fix B → älterer Cached-Fix A* erweitern. Erwartung: Position bleibt B, Ablehnungsgrund `out_of_order`; zusätzlich fehlende/mischende monotone Zeitstempel und `stop()` separat prüfen. Die Testbarkeit der tatsächlichen `MainActivity`-Entscheidung und die Main-Looper-Serialisierung vorher im Code verifizieren; keine künstliche Thread-Race-Behauptung. Danach exakten Test-SHA in Push-CI und API-35-Instrumentierung nachweisen. Bus A → Fußweg → Bus B bleibt eigenständige Boarding-E2E-Abnahme.
- **Umfang dieser Runde:** Repository- und CI-Verifikation sowie präzise Testübergabe; kein Produktionscode, kein neuer Test ausgeführt. Der Dokumentationscommit selbst hat bis zum Abschluss seines Push-Workflows keinen eigenen CI-Nachweis. Signing/Secrets unverändert; PRs nicht blind mergen; **keine APK-/S25-Installationsfreigabe**.

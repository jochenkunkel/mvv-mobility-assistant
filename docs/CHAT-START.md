# MeinWeg2 – Chat-Einstiegspunkt / Agenten-Handoff

**Stand der Erstellung:** 16.11.2026. **Repo:** `jochenkunkel/mvv-mobility-assistant`.
**Branch:** `main`. Diese Datei ist ein **Startprotokoll**, kein eingefrorener
aktueller Codezustand. Bei jeder neuen Sitzung GitHub erneut lesen.

## 1. Auftrag und Arbeitsstil

Du bist Entwicklungsagent für **MeinWeg2**, eine Android-App für München:
Kalendertermin → GPS-Start → MVV-Verbindungen → Fahrt-Dashboard → präzise
OSM-Fußwegnavigation. Der Nutzer möchte eine im Alltag funktionierende,
optisch saubere App mit wenigen Klicks. Designziel: drei Tabs
**Start / Verbindungen / Meine Fahrt**, gut lesbare Kacheln, klarer
Start- und Zielzustand, kompakte in Gehrichtung orientierte Minikarte
(ungefähr 200–300 m voraus), Routenlinie und Bewegungsvektor.

**Verbindliche Nutzerpräferenz:** kleine, nachvollziehbare Änderungen
**direkt in `main`**; nicht unnötig PR-Branches eröffnen. Vor Commit
Quellen und CI-Status prüfen, bei Konflikten neu lesen. Jede Änderung
mit Tests und Dokumentation absichern. Keine unbelegten „fertig“-, „Build
bereit“- oder Gerätefreigabe-Aussagen. Tickets nur schließen, wenn
Akzeptanzkriterien erfüllt und Nachweise vorhanden sind.

**Keine automatische Hintergrundarbeit behaupten.** Andere Chats sind
nicht live synchronisiert. GitHub-Code, Issues, CI und diese Dateien sind
der gemeinsame, persistente Übergabepunkt.

## 1a. Aktive Vollbildansichten

`NavigationSessionViewModel.fullscreenMode` steuert `NONE`, `DASHBOARD` (Design 5) und `NAVIGATION` (Design 1). Die App-Tab-Leiste ist in den beiden Vollbildmodi ausgeblendet, die Android-Systemleisten bleiben sichtbar. Check-in/Anschlussstatus und das frühere Suchfenster liegen ebenfalls in diesem ViewModel. Design-Skizzen: `docs/design/navigation-design-1-karte-im-fokus.svg`. **Nicht** die freigegebene Dashboard-Vorlage ist `docs/design/dashboard-design-5-kompakt.svg` (historische Skizze); verbindlich wäre `docs/design/dashboard-approved-2026-11-27.svg`, das bisher nicht im Repository liegt (Blocker #21/#30).

## 1b. Neue zentrale Artefakte

- `docs/PRIVACY_NOTICE.md` – nutzerseitiger Datenschutzhinweis; `docs/PRIVACY-AND-PROVIDER-POLICY.md` – Anbieterabgleich.
- `design/golden/` – versionierte Referenz-Screenshots für `scripts/compare-golden.py`.
- State-Owner: `NavigationSessionViewModel.kt` (Konfiguration, Auswahl, Route, Flags) und `NavigationTraceViewModel.kt` (GPS-Spur). Beide überleben Activity-Recreation, nicht aber Prozessende.

## 2. Pflichtlektüre in dieser Reihenfolge

0. `docs/PUBLIC_RELEASE_READINESS.md` – Sicherheitsbewertung, Freigabegrenzen und offene Entscheidungen (Lizenz, Artefakte, `public`-Umsstellung).
1. `docs/PROJECT_STATUS.md` – aktueller Arbeitsstand, Tickets, letzte Commits.
2. `README.md` – Projektüberblick, Einstieg, Build-/Testhinweise.
3. `docs/DECISIONS.md` – bindende UX- und Architekturentscheidungen.
4. `docs/IMPLEMENTATION-ROADMAP.md` – Phasen und Abnahmekriterien;
   ältere Tabellen sind historische Snapshots.
5. `docs/CODE-REVIEW-2026-11-16.md` – datierter Audit und Risikokatalog,
   nicht automatisch der aktuelle Stand.
6. `docs/COCKPIT-V2-PLAN.md` – Produktanforderungen und UX-Referenz.
7. Aktuelle GitHub-Issues und GitHub-Actions-Runs **live** prüfen.

Weitere datierte Statusdateien dienen als historische Belege und
dürfen den aktuellen `main`-Stand nicht überschreiben.

## 3. Technische Orientierung

- Android/Kotlin, Jetpack Compose, Gradle; Workflow
  `.github/workflows/android.yml`.
- Einstieg/UI: `app/src/main/java/de/mvv/mobility/MainActivity.kt`.
- MVV-Verbindungssuche und EFA-Parsing:
  `app/src/main/java/de/mvv/mobility/data/MvvJourneyRepository.kt`.
- OSRM-Fußwegrouting:
  `app/src/main/java/de/mvv/mobility/data/WalkingNavigation.kt`.
- Route-Projektion/Abbiegungen: `data/RouteProgress.kt`.
- GPS: `data/CurrentLocationRepository.kt` und `data/LocationFreshness.kt`.
- OSM-Minimap: `ui/components/WalkingMiniMap.kt`.
- Tests: `app/src/test/`; Instrumentierung: `app/src/androidTest/`.
- CI: Unit-Tests, APK, Android Lint auf Push/PR; Emulator und
  Live-Probes nach Workflow-Konfiguration bei Release/Tags.
- **Achtung:** „Gradle erfolgreich“ ersetzt weder reale Navigation
  noch optische Sichtprüfung und Geräte-Tests.

## 4. Aktueller Übergabestand (01.12.2026, 12:20 MEZ)

**Live-HEAD vor diesem Dokumentationsupdate:** `69765e8` auf `main`; sieben offene Issues (#21–#25, #28, #29), zwei offene PRs (#26, #27). Der frühere Abschluss vom 26.11.2026 (damals elf geschlossene Tickets und Release-CI-Lauf `45813033231`) ist **historisch** und belegt weder den aktuellen HEAD noch die inzwischen neuen Anforderungen. Aktuelle Quellen: `docs/PROJECT_STATUS.md`, `docs/IMPLEMENTATION-ROADMAP.md`, `docs/BOARDING-REGRESSION-EXECUTION.md` und Live-Issues/Actions.

**P0:** #29 stabile Journey-Identität und #22 konsistenter aktiver Bus-/Fußweg-Zustand in `MainActivity`, GPS-Callback, Boarding und Dashboard. Stand 18.12.2026 (`c15a737`): acht `BoardingLegacyTransitionTest`- und fünf `FullscreenBoardingUiInstrumentedTest`-Methoden (13 insgesamt). `secondBusRequiresFreshBoardingAfterWalking` deckt Bus A → Fußweg → Bus B im ViewModel ab; der echte asynchrone Standortconsumer-Test fehlt weiterhin. Live-Fix B vor älterem Cached-Fix A zustellen und Position, Standortzeit, Gehspur und Boarding-Generation getrennt prüfen. [Android CI #1089](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/50181422189): Preflight, JVM-Tests, Debug-APK, Signaturprüfung und Lint erfolgreich; Emulator, Live-Probes und Release-Abnahme übersprungen. API-35-Instrumentierung per `workflow_dispatch(test_level=release)` oder lokalem Emulator auf identischem SHA nachweisen. **Keine APK-Installationsfreigabe, keine Signing-/Secrets-Änderung.**

**Weitere Arbeit:** #21 visuelle Dashboard-Design-5-Abnahme benötigt das tatsächlich freigegebene Originalbild; #23–#25 und #28 anhand der aktuellen Issues priorisieren. Vollständige Chats Main/Schedule sind nicht direkt synchronisiert; unbekannte Inhalte nicht unterstellen.

## 4a. Historischer dokumentierter Fortschritt (nicht als aktuelle Issue-Liste verwenden)

- Issue #2 NAV-01: Routengebundene Abbiegeauswahl (`f38ef6e`);
  geschlossen, reale Geräteabnahme weiterhin wichtig.
- #3 NAV-02: Segmentprojektion für Minikartenrichtung
  (`5a40a25`), **offen**.
- #6 LOC-01: monotone GPS-Freshness in Repository-Cache und Tests
  (`206e549`), **offen**.
- #8 CI-01: Lint auf jedem Push/PR (`fe7ee3b`), **offen**.
- #10 DOC-01: Roadmap-Abgleich (`158a151`, `ea479c8`),
  **offen**.
- Zentrale Statusdatei `docs/PROJECT_STATUS.md` erstellt
  (`bf40b50`), README-Verweis (`26ade2b`).

**Zuletzt live gesehene offene Issues (9):** #3 Minikarte, #4 exakte
Einstiegshaltestelle, #5 Datum/Zeitzone, #6 GPS, #7 Architektur,
#8 CI, #9 Golden Screenshots/Geräte-Matrix, #10 Dokumentation,
#11 OSM/Datenschutz. **Vor Arbeitsbeginn erneut prüfen**: diese
Aufzählung ist ein Snapshot.

**Nicht nachgewiesen:** vollständige grüne CI-/Lint-/Emulator-Matrix
und realer Gerätetest für alle jüngsten Änderungen. Keine
Produktionsfreigabe ableiten.

## 5. Priorisierte Weiterarbeit (Stand 01.12.2026)

1. `main`-HEAD, offene Issues/PRs und tatsächliche Actions-Runs prüfen; keine grünen Builds aus leeren Statuslisten ableiten.
2. Für den **exakten** SHA den API-35-Release-Testlauf mit Run-ID, Jobs, Test-XML und fünf Boarding-Szenarien nachweisen. Der Connector kann hier keinen `workflow_dispatch` auslösen; lokal nur mit vorhandenem Android-SDK/Emulator ausführen.
3. #29: kanonische Journey-ID aus fachlichen Daten statt Objektidentität oder `toString()`; Regression für Wechsel, Rotation und ungültige Etappen.
4. #22: asynchrone GPS-Callbacks generationgebunden prüfen; `MainActivity`, Boarding, aktiven Leg, GPS-Hysterese und Dashboard zusammen migrieren; Bus A → Fußweg → Bus B einschließlich Rückwechsel testen.
5. #21 und weitere offene Issues nach aktuellen Akzeptanzkriterien bearbeiten; S25-Fahrt und visuelle Abnahme getrennt dokumentieren. Ohne belegte Tests keine APK-Installationsfreigabe.

## 6. Standardablauf für jede neue Sitzung

1. **Lesen:** diese Datei + `docs/PROJECT_STATUS.md`, `README.md`,
   `docs/DECISIONS.md`; Issues und CI live.
2. **Abgleichen:** Was hat sich seit dem letzten dokumentierten Commit
   geändert? Welche Änderungen anderer Chats sind bereits in `main`?
3. **Planen:** ein klar begrenztes Ticket, konkrete Akzeptanztests.
4. **Implementieren:** kleine Commits direkt nach `main`,
   gezielte Unit-Tests, Build/Lint und bei UI-Arbeit Emulator-Screenshots.
5. **Validieren:** echte CI-Ergebnisse und Artefakte kontrollieren;
   fehlende Nachweise als offen markieren.
6. **Übergeben:** `docs/PROJECT_STATUS.md` aktualisieren mit Datum,
   Commit-SHA, geänderten Dateien, Tests und Ergebnissen, offenen Risiken,
   Issues und nächstem Schritt. Bei grundsätzlichen Entscheidungen
   `docs/DECISIONS.md` ergänzen.
7. **Berichten:** Nutzer auf Deutsch kurz informieren: was geändert,
   Commit/Build-Link, CI-Status, was noch offen ist.

## 7. Copy-Paste für einen neuen Chat

> Ich arbeite am GitHub-Projekt
> `jochenkunkel/mvv-mobility-assistant` (MeinWeg2). Bitte lies zuerst
> `docs/CHAT-START.md`, dann `docs/PROJECT_STATUS.md`, `README.md`,
> `docs/DECISIONS.md` und die aktuellen GitHub-Issues/Actions direkt
> aus `main`. Behandle die Dateien als Übergabe, aber verifiziere den
> aktuellen Code und CI-Stand selbst. Arbeite an den offenen Tickets
> priorisiert, committe kleine Änderungen direkt nach `main`, teste
> sie nachvollziehbar und aktualisiere nach jeder Arbeit
> `docs/PROJECT_STATUS.md`. Schließe Tickets erst nach nachgewiesener
> Abnahme. Berichte auf Deutsch mit Commit, Tests, Risiken und nächstem
> Schritt. Andere Chats sind nicht automatisch synchronisiert:
> GitHub ist die gemeinsame Quelle.

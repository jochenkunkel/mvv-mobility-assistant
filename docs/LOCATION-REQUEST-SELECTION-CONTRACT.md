# Standort-Einzelabfrage: deterministischer Auswahl- und Callback-Vertrag (#28)

## Code-Audit – 01.12.2026, 22:16 MEZ: Android-Adapter und Cache-Startfix

Direkt im aktuellen `app/src/main/java/de/mvv/mobility/data/CurrentLocationRepository.kt` geprüft:

- `request()` erstellt für API 30+ ein neues `CancellationSignal()`, gibt es aber nicht an den Aufrufer zurück. Der Aufrufer kann die Anfrage beim Verlassen des Screens nicht abbrechen. Die Funktion fragt nur **einen** Provider ab; der zweite wird auch nach `null` oder Fehler nicht versucht. Es gibt keine eigene Timeout-Koordination.
- `observeForeground()` registriert beide Provider, sofern zulässig, und besitzt einen `stop`-Callback. Der initiale Cache-Fix wird allerdings mit `minByOrNull(ageMillis)` ausschließlich nach Alter ausgewählt. Der Kommentar „sufficiently accurate“ ist dafür sachlich zu stark. `LocationFixSelection.selectBest()` ist weiterhin nicht angeschlossen.
- **Integrationsrisiko:** `ageMillis()` kann je nach `Location`-Metadaten monotone oder Wall-Clock-Alter liefern. Diese Werte dürfen nicht ungeprüft als eine gemeinsame Zeitbasis an `selectBest()` übergeben werden. Vor Anbindung entweder einheitliche monotone Zeitbasis erzwingen oder inkonsistente Kandidaten explizit ausschließen; keinen synthetischen Accuracy-Wert erzeugen.
- **Kleines nächstes Implementierungspaket:** einen rückgabefähigen, idempotenten Cancel-Handle für die Einzelabfrage und einen separaten, JVM-testbaren Request-Koordinator einführen. Danach Provider-Adapter für GPS/NETWORK, zeitlich begrenztes Qualitätsfenster, genau einen Terminal-Callback und Regressionen für Permission-Entzug, späte/doppelte Antworten, Cancel und gemischte Zeitbasis. Erst nach Tests den Cache-Startfix umstellen.
- **Nachweisgrenze:** Statischer Quellcode-Audit, keine Tests in diesem Durchgang ausgeführt. Fast-CI #812 für `5c6dec7` erfolgreich; API-35, S25 und Release-Abnahme weiterhin nicht nachgewiesen. Keine APK-Installationsfreigabe. Signing/Secrets unverändert.

---



## Verifizierter Integrationsstand – 01.12.2026, 21:20 MEZ

- **Implementiert, aber noch isoliert:** `LocationFixSelection.selectBest()` wählt aus einer vollständigen Kandidatenmenge deterministisch. Das 5.000-ms-Fenster ist global an den jüngsten Fix gebunden; innerhalb entscheiden gültige gemeldete Genauigkeit, Alter und Providername. `prefers()` bleibt für paarweise Vergleiche erhalten und darf **nicht** als transitiver Comparator für Batch-Reduktion eingesetzt werden. Siehe Commits `b4a3b37`, `1595b7f` und die 15 JVM-Testmethoden in `LocationFixSelectionTest`.
- **Nachweis:** [Android CI Run #812](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/46713818846) für `5c6dec7`: Fast-Push-CI mit JVM-Tests, Debug-Build, APK-Signaturprüfung und Lint erfolgreich (01.12.2026, 19:24 MEZ). Einzelne Testmethoden wurden nicht aus XML nachgezählt. API-35-Emulator, MVV-Live-Probes und Release-Abnahme waren **skipped**. Dieser Nachweis gilt nicht automatisch für spätere Dokumentationscommits.
- **Noch offen in #28:** `CurrentLocationRepository.request()` verwendet den Batch-Selektor nicht. Vor produktiver Anbindung braucht es eine begrenzte Wartezeit für GPS/NETWORK, korrekte Berechtigungs-/Provider-Auswahl, frische monotone Zeitstempel, `CancellationSignal`-Abbruch, Lifecycle-Schutz und höchstens einen Ergebnis-Callback. Ein Providerfehler darf den anderen nicht verhindern. Rohfix-Auswahl darf weder Boarding bestätigen noch den Navigations-Sprungschutz umgehen.
- **Kleinstes nächstes Arbeitspaket:** Eine separat testbare Request-Koordination mit Zustandsübergängen `pending → completed/cancelled` und Fake-Provider-Regressionen für NETWORK-vor-GPS, Timeout, doppelte Antworten, SecurityException und Cancel. Erst danach Android-Adapter integrieren und API-35-/S25-Gates ausführen. **Keine APK-Installationsfreigabe.** Signing/Secrets unverändert.

---


Stand: 30.11.2026. Grundlage: `CurrentLocationRepository.kt` auf `main` bei `b799332`. **Teilimplementierung seit 01.12.2026:** reiner, noch nicht in `request()` eingebundener `LocationFixSelection`-Vergleich mit 5-s-Qualitätsfenster und vier neuen JVM-Tests (`9b204ba`, `1231a81`). Tests nicht ausgeführt; Provider-Koordination, Timeout, Abbruch und Android-/API-35-Abnahme fehlen.

## Beobachteter Ist-Zustand
- `request()` wählt genau einen Provider: GPS bei Fine-Permission und aktivem GPS, andernfalls NETWORK. Ab Android 11 ruft es `getCurrentLocation()` einmal auf; ältere Geräte verwenden `getLastKnownLocation()`.
- `observeForeground()` registriert GPS und NETWORK parallel, wählt für einen Cache-Startfix jedoch ausschließlich das kleinste Alter. Gemeldete Genauigkeit entscheidet dabei nicht.
- Beide Pfade prüfen Frische; die tatsächliche Navigation filtert eingehende Positionen zusätzlich. **Rohfix-Auswahl darf diesen Navigationsfilter nicht ersetzen.**

## Vorgeschlagener Vertrag (vor Implementierung als Tests fixieren)
1. Nur Provider mit Berechtigung und aktiviertem Zustand abfragen; GPS ausschließlich mit Fine, NETWORK auch mit Coarse. Keine zusätzliche Hintergrundberechtigung.
2. Beide verfügbaren Provider in einer Einzelabfrage berücksichtigen. Jedes Ergebnis separat auf Frische prüfen. `null`, fehlender Zeitstempel und veraltete Fixes sind keine navigationsfähigen Ergebnisse.
3. Unter frischen Ergebnissen wird ein Fix mit tatsächlich gemeldeter horizontaler Genauigkeit gegenüber einem ohne Genauigkeitsangabe bevorzugt; bei zwei bekannten Genauigkeiten gewinnt die kleinere Meterzahl, **sofern** die Altersdifferenz innerhalb einer explizit dokumentierten Toleranz liegt. Außerhalb dieser Toleranz hat Frische Vorrang. Gleichstände deterministisch auflösen. Keine erfundene Accuracy.
4. Eine Einzelabfrage ruft `onResult` **höchstens einmal** auf; ein schneller NETWORK-Fix darf nicht durch unbegrenztes Warten auf GPS blockiert werden. Für einen Qualitätsvergleich ist eine klar begrenzte Wartezeit festzulegen. Nach Timeout/Abbruch/Lifecycle-Ende keine späten UI-Callbacks; `CancellationSignal` der laufenden Requests abbrechen.
5. Bei Permission-Entzug, Provider-Ausfall oder `SecurityException` die anderen zulässigen Provider weiterverwenden. Bei keinem verwertbaren Fix genau einmal `null` zurückgeben.
6. Monotone Zeitbasis bevorzugen; Wall- und Elapsed-Zeitstempel nicht ungeprüft gegeneinander sortieren. Den vorhandenen `LocationFreshness`-Vertrag wiederverwenden.
7. Debug-Rohfixe getrennt von den für Boarding, GPS-Sprungschutz und Routenfortschritt akzeptierten Fixen behandeln; weder Fused-Provider noch WLAN/Mobilfunk als konkrete Quelle behaupten, wenn Android das nicht meldet.

## Reproduzierbare Regressionen vor Freigabe

| Fall | Erwartung |
| --- | --- |
| GPS und NETWORK vorhanden, GPS liefert spät, NETWORK früh | Netzwerkfix rechtzeitig oder innerhalb begrenzter Vergleichsfrist; ein Callback |
| GPS ungenau, NETWORK genauer, beide gleich frisch | Genauere gemeldete Position gewinnt |
| Genauester Fix ist alt | Alter Fix wird nicht als aktuelle Position ausgegeben |
| Nur Coarse-Permission | Kein GPS-Aufruf, NETWORK möglich |
| Keine Permission oder kein aktiver Provider | Einmal `null` |
| Provider wirft SecurityException | Zweiten Provider prüfen; kein Crash |
| Zwei Ergebnisse / Timeout / Abbruch | Kein doppelter oder verspäteter Callback |
| Keine Accuracy oder inkompatible Zeitbasis | Keine fingierte Präzision; deterministisches Verhalten |
| Bus A → Fußweg → Bus B, Rotation | Rohfix-Auswahl aktiviert keinen Transit-Guard und bestätigt kein Boarding |

## Reihenfolge / Gates
Zuerst einen kleinen reinen Auswahlhelfer und JVM-Tests, dann Provider-Koordination mit Android-/Robolectric- oder Instrumentierungstests; anschließend API-35 und S25. Abhängigkeit zu #22 beachten. **Kein APK-/Release-Gate durch diese Spezifikation erfüllt.**

## Entscheidungsblocker vor Multi-Provider-Integration (01.12.2026, 18:21 MEZ)

**Nachvollziehbarer Gegenbeweis gegen eine iterative `prefers()`-Reduktion:** Drei frische Fixes mit identischer Zeitbasis: A (Alter 0 ms, Accuracy 100 m), B (Alter 4.000 ms, Accuracy 50 m), C (Alter 8.000 ms, Accuracy 1 m). Bei maximal 5.000 ms Altersdifferenz gewinnt B gegen A wegen Accuracy; C gegen B wegen Accuracy; A gegen C wegen Frische (8.000 ms Differenz). Das ist ein Zyklus, keine transitive Ordnung. Eine paarweise Schleife kann je nach Reihenfolge einen anderen Gewinner liefern. Dies ist ein **Spezifikations-/Integrationsrisiko**, kein Nachweis eines Fehlers in der noch nicht integrierten Provider-Abfrage.

**Abnahmekriterien für das nächste kleine Codepaket:** (1) Eine explizite Batch-Auswahlfunktion für alle gültigen Kandidaten, die unabhängig von Eingabereihenfolge und Callback-Reihenfolge ist; (2) ein dokumentierter globaler Vorrang für Frische/Accuracy bei mehr als zwei Kandidaten, statt `prefers()` stillschweigend als Comparator zu verwenden; (3) Permutationstests für A/B/C sowie Gleichstände und ungültige Accuracy; (4) erst nach nachgewiesenen JVM-Tests die Android-Providerkoordination mit Timeout/Cancel/einmaligem Callback anbinden. Für zwei Kandidaten bleibt der bisherige Vergleichsvertrag zunächst unverändert. Kein API-35-, S25- oder APK-Freigabenachweis durch diese Dokumentation.

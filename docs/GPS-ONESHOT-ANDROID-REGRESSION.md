# GPS One-Shot: deterministische Android-Regression (#28)

Stand: 04.12.2026. Der Android-freie Transport-Seam und die JVM-Regressionen sind implementiert; die echte Android-Looper-Instrumentierung und die Geräteabnahme bleiben offen. Dieser Text ist keine Freigabe.

## Ist-Vertrag (CurrentLocationRepository.request)

- Rückgabe: idempotentes `() -> Unit` zum Abbrechen; nach Cancel keine Zustellung.
- Frühe Rückgaben (fehlende Permission, keine Provider, API < 30): `dispatchOneShotResult` postet auf den Main-Looper und lässt Cancel vor Dispatch zu.
- API >= 30: GPS und NETWORK (soweit verfügbar), gemeinsame Deadline 8000 ms, pro Provider maximal eine berücksichtigte Antwort, genau ein terminaler Callback.
- `observeForeground` ist **ein anderer Vertrag** und darf in diesen Tests nicht mit `request` verwechselt werden.

## Minimaler Test-Seam (vor Implementierung überprüfen)

1. Android-Abhängigkeiten für One-Shot in eine kleine interne Schnittstelle auslagern: `availableProviders`, `requestCurrentLocation(provider, callback): Cancel`, `postMain`, `postDelayed`, `removeScheduled`. Produktionsadapter bleibt bei LocationManager/Handler; keine neue Berechtigung und kein Hintergrundtracking.
2. In Tests Fake-Provider und manuell voranschreitende Scheduler-Uhr verwenden. Keine Sleeps oder echte Satellitenfixes; alle Callback-Reihenfolgen explizit steuerbar.
3. Genau einmal zählen: `resultCount`, `resultValue`, `cancelCount` je Provider und noch ausstehende Tasks. Android-Looper-Vertrag separat auf einem instrumentierten Gerät prüfen.

## Verbindliche Regressionen

| Fall | Ereignisfolge | Erwartung |
| --- | --- | --- |
| GPS doppelt | GPS(gut), GPS(schlecht), NETWORK(gut) | Genau ein Ergebnis; zweiter GPS-Callback zählt nicht als NETWORK |
| NETWORK wartet | GPS(gut), Zeit < 8 s | Noch kein terminaler Callback |
| Timeout | GPS(gut), Uhr + 8 s, NETWORK(spät) | Genau eine Zustellung; verspätete Antwort ignoriert |
| Cancel vor Ergebnis | request, cancel, GPS, NETWORK, Deadline | Keine Zustellung, Cleanup genau einmal |
| Cancel vor Early-Dispatch | keine Permission, request, cancel, Main-Queue leeren | Keine Zustellung |
| Early-Dispatch | keine Permission, request von Hintergrundthread, Main-Queue leeren | Genau ein `null`-Callback auf Main |
| Permission-Race | GPS-Registrierung wirft SecurityException, NETWORK antwortet | Kein Crash; genau ein terminaler Callback |
| Provider-Race | Provider deaktiviert zwischen Abfrage und Registrierung | Kein Crash, kein Doppelcallback |
| Lifecycle | Activity STOP/dispose nach Start | Cancel-Handle ausgeführt; keine UI-Änderung nach STOP |

## Ausführungs- und Freigabegates

- JVM-Tests und Android-Instrumentierung für die Adaptergrenze; API-35-Emulator mit exaktem Commit-SHA.
- Fast-CI (Unit, Debug-Build, Lint) ist **nicht** Ersatz für Instrumentierung.
- Vor APK-Installation: reale S25-Abnahme, Journey-Wechsel Bus A → Fußweg → Bus B, GPS-Lücke, Rotation, Berechtigungsentzug; dokumentierte Run-ID/Testergebnisse.
- Keine Änderung von Signing/Secrets. #29 (kanonische Journey-ID) vor vollständiger #22-Integration.

## Offene Integrationsfrage

`MainActivity` verwendet nach bisherigem Audit `observeForeground`; ein produktiver Aufrufer von `request()` wurde dort nicht belegt. Vor Lifecycle-Verkabelung den vollständigen Quellbaum nach Aufrufen prüfen. Keine künstliche Integration ohne realen Consumer.

## Implementierungsnotiz – 04.12.2026, 03:17 MEZ (Codeabgleich)

Der aktuelle `CurrentLocationRepository.request()`-Pfad registriert `LocationManager.getCurrentLocation(provider, signal, context.mainExecutor)` direkt und erzeugt `Handler(Looper.getMainLooper())`, `CancellationSignal` sowie den 8-s-Deadline-Task innerhalb der Methode. Die sechs vorhandenen `ProviderResponseTrackerTest`-Methoden prüfen ausschließlich das Zählen eindeutiger Providerantworten; sie beweisen **nicht** das terminale `onResult`-/Cancel-/Timeout-Verhalten des Android-Adapters.

**Nächstes kleines Codepaket, in dieser Reihenfolge:**

1. Einen paketinternen One-Shot-Adapter definieren, der `getCurrentLocation`-Registrierung mit Abbruchsignal und `post/postDelayed/removeCallbacks` kapselt. Produktion verwendet unverändert `LocationManager` und Main-`Handler`; der Test-Fake speichert Registrierungen und Runnable-Queues. Keine neue Berechtigung und keine Änderung an `observeForeground`.
2. Zuerst eine Ende-zu-Ende-JVM-Regression durch die tatsächlich von `request` verwendete Koordination: GPS liefert zweimal, NETWORK antwortet nicht, manuelle Uhr erreicht 8000 ms, NETWORK antwortet danach. Erwartung: vor Deadline null Zustellungen, danach genau eine, verspätete Antwort ignoriert, Signale abgebrochen. Ohne injizierbaren Android-Kontext ggf. den One-Shot-Koordinator als Android-freie Klasse extrahieren und dessen Integration separat instrumentieren.
3. Anschließend Cancel-vor-Dispatch, doppelte Cancel-Aufrufe und SecurityException bei Providerregistrierung prüfen. Für Main-Looper-Thread-Zusage zusätzlich `connectedDebugAndroidTest` auf API 35 ausführen.

**CI-Grenze:** Der GitHub-Commit-Status-Endpunkt meldete für `43d7446` keine klassischen Status-Einträge (`statuses=[]`). Das ist **kein** Nachweis für fehlgeschlagene oder erfolgreiche GitHub-Actions-Checks. Push-Workflow/Job-Gates und exakter SHA müssen gesondert geprüft werden; keine APK-Freigabe.

## Codebefund – 04.12.2026, 09:18 MEZ (neuer Prüfschwerpunkt)

Direkt in `app/src/main/java/de/mvv/mobility/data/CurrentLocationRepository.kt` bei `5a32b4f` nachvollzogen: `request()` erstellt die `CancellationSignal`-Instanzen und registriert anschließend jeden Provider synchron in einer `forEachIndexed`-Schleife. Der Rückgabe-Cancel setzt `finished` sofort, verschiebt aber `coordinator.cancel()`, Deadline-Entfernung und Signal-Abbruch per `handler.post` auf den Main-Looper. Provider-Callbacks werden ebenfalls nochmals auf diesen Handler gepostet, obwohl `context.mainExecutor` verwendet wird. Die bisherigen JVM-Tests prüfen die Zustandsklassen, nicht diese tatsächliche Queue-Reihenfolge. Das ist eine **ungetestete Race-Konstellation**, kein nachgewiesener Produktivfehler.

**Konkrete Reihenfolgen für den injizierbaren Adapter:** (a) Registrierung GPS/NETWORK, Cancel vom Hintergrundthread, bereits eingereihte Providerantwort, danach Cleanup; (b) Timeout bereits eingereiht, Cancel unmittelbar davor/danach; (c) GPS-Registrierung wirft synchron `SecurityException`, NETWORK antwortet vor Verarbeitung des Fehler-Runnables; (d) doppelte Providerantwort während Cleanup. Für alle: kein Callback nach Cancel, höchstens eine Zustellung sonst, Deadline und Signale am Ende entfernt. Test-Fake muss getrennte Executor- und Handler-Queues kontrollieren; nur eine einzige gemeinsame Fake-Queue würde den echten Ablauf nicht ausreichend modellieren.

**Umsetzungsgate:** Erst einen schmalen, injizierbaren One-Shot-Transport (Providerregistrierung, Main-Queue, Deadline und Cancel) extrahieren, ohne `observeForeground` anzufassen. Die vorhandenen `LocationRequestCoordinator`-/`ProviderResponseTracker`-Tests beibehalten; zusätzlich Queue-Interleavings mit Fake-Transport und danach API-35-Instrumentierung. Kein Umbau allein aufgrund dieses statischen Befunds und keine APK-Freigabe ohne CI-/Gerätenachweis.

## Implementierungsstand – 04.12.2026, Code-Commit `5d49381`

- `OneShotLocationTransport<T>` trennt Provider-Callback-Queue und Main-Queue; `AndroidOneShotLocationTransport` verwendet weiterhin `LocationManager.getCurrentLocation`, `CancellationSignal`, `context.mainExecutor` und einen Main-`Handler`. `OneShotRequestFlow` ist Android-frei und besitzt die Deadline-, Duplikat- und Cancel-Logik. `CurrentLocationRepository.request()` delegiert ab API 30 dorthin; `observeForeground` ist unverändert.
- `OneShotRequestFlowTest` deckt neun Fälle mit zwei getrennt steuerbaren Fake-Queues ab. Lokal: **223 Unit-Tests, 0 Fehler**, Lint, Debug-APK und Android-Test-APK erfolgreich. API-35-Emulator `meinweg-qa-api35`: **53/53 Instrumentierungstests** bestanden (mit Fenster; `-no-window` verhindert `PixelCopy`).
- **Offen:** die echte Android-Looper-Regression über den Produktionsadapter ist weiterhin nicht als eigenes Instrumentierungstestpaket vorhanden; die JVM-Fakes belegen nur den Android-freien Vertrag. S25 (API 37): 29/53 Instrumentierungstests bestanden, 24 UI-Tests scheitern an `InputManager.getInstance` in Espresso. Keine GPS-Busfahrt, keine Design-5-Abnahme, keine Freigabe.

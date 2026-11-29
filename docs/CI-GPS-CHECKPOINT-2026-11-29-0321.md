# CI- und GPS-Integrationscheckpoint – 29.11.2026, 03:21 MEZ

## Verifizierte GitHub-Baseline
- `main` HEAD vor diesem Checkpoint: `4fb07a4854cac029bd5c78d654d967336c8a1fbc` (GPS-Reboarding-Regressionen und Roadmap).
- Android CI Push-Run [#715](https://github.com/jochenkunkel/mvv-mobility-assistant/actions/runs/46210874389), Commit `4fb07a4`, Status `completed`, Conclusion `success` (GitHub Actions API am 29.11.2026 geprüft).
- Jobs: `preflight=success`, `build-and-test=success`; `emulator-smoke-test=skipped`, `mvv-live-probe=skipped`, `door-to-door-live-probe=skipped`, `release-acceptance=skipped`.
- Der Build-Job meldet erfolgreiche Unit-Tests, Debug-APK, Signatur-/Paketprüfung und Lint. Keine genaue Testanzahl aus diesem Job ermittelt; kein API-35- oder S25-Nachweis für diesen HEAD. **Keine Installations- oder Releasefreigabe.**

## Integrationslücke #22 (weiter offen)
`ActiveLegState` ist vorhanden, aber `MainActivity`, GPS-Sprungschutz und Vollbild-Dashboard verwenden laut dokumentiertem Audit teilweise weiterhin die erste Fahrzeug-Etappe. Das separate Boarding-Flag in `NavigationSessionViewModel` darf keine zweite Wahrheit bleiben. Der Vertrag [GPS-ACTIVE-LEG-CONTRACT.md](GPS-ACTIVE-LEG-CONTRACT.md) ist maßgeblich; dessen ältere Schritt-2-Markierung ist durch die spätere ViewModel-Integration teilweise überholt, nicht aber die Activity-Anbindung.

## Nächstes kleines Codepaket
1. Vor Änderung die aktuellen `MainActivity`-Aufrufstellen für `journeyGpsStatus`, `isConfirmedTransitRide`, Dashboard-Index und Boarding sowie das ViewModel direkt lesen.
2. Aktive Etappe anhand der validierten Journey-Schritte auflösen; niemals den ersten Transit-Index als Ersatz nehmen. Boarding nur für genau diese Etappe anerkennen.
3. Bei Wechsel A → Fußweg → B Transitfilter und Hysterese zurücksetzen, verspätete Callbacks über Generation verwerfen.
4. Deterministische Regression für A bestätigt → Fußweg → B unbestätigt → B bestätigt sowie ungültigen Index und verspäteten Callback. Danach JVM, Lint, API-35 und S25-Busfahrt nachweisen; kein Merge/Release allein auf Basis des Fast-CI.

## Kontextgrenze
Andere Projekt-Chats Main/Schedule sind nicht vollständig direkt lesbar; keine neuen Chat-Fakten angenommen. Bekannte Anforderungen zu Rotation, GPS-Spur, Fahrtauswahl und Etappen-Fußweg bleiben in bestehenden Issues dokumentiert. Signing/Secrets unverändert.

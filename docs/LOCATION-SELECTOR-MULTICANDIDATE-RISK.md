# Standortselektor: Mehrkandidaten-Reihenfolge und Freigabegrenze (#28)

Stand: 30.11.2026, 06:20 MEZ. Grundlage: `LocationCandidateSelector.choose(a,b)` auf `main` bei `c128ab5`.

## Reproduzierbarer Befund (Quellcodeanalyse; nicht ausgeführter Test)

Die binäre Auswahlregel ist **nicht transitiv**. Mit den drei bereits validierten Kandidaten (Alter in ms, Genauigkeit in m):

- A: 0 ms, 100 m, Provider A
- B: 1.500 ms, 10 m, Provider B
- C: 3.000 ms, 1 m, Provider C

folgt nach der implementierten 2.000-ms-Toleranz:

- `choose(A, B) == B` (innerhalb Toleranz, B genauer)
- `choose(B, C) == C` (innerhalb Toleranz, C genauer)
- `choose(A, C) == A` (außerhalb Toleranz, A frischer)

Eine iterative Reduktion über drei oder mehr Provider kann daher von der Reihenfolge eintreffender Ergebnisse abhängen. Beispiel: `choose(choose(A,B),C) == C`, aber `choose(A,choose(B,C)) == A`. Die vorhandenen paarweisen Tests decken diesen Fall nicht ab. Das ist **kein Beleg eines aktuellen Produktionsfehlers**, weil der Selektor noch nicht mit Android-Providern verbunden ist.

## Verbindlicher nächster Schritt vor Provider-Anbindung

1. Für Mehrkandidaten eine explizite, reihenfolgeunabhängige Auswahlpolitik festlegen (z. B. zuerst den frischesten Kandidaten bestimmen, dann nur Kandidaten innerhalb seiner 2.000-ms-Grenze nach Genauigkeit und stabilen Gleichstandsregeln bewerten). Diese Alternative ist eine **Entscheidungsvorlage**, keine freigegebene Änderung.
2. Reine JVM-Tests mit A/B/C in allen sechs Eingangsreihenfolgen und Grenzwerten 2.000/2.001 ms ergänzen; auch `Long.MAX_VALUE`, ungültige Accuracy und identische Provider prüfen.
3. Erst danach Android-Provider-Koordination, begrenzte Wartezeit, Callback-Exactly-Once, Permission-/Lifecycle-Abbruch und Integrationstests umsetzen. Navigation-GPS-Sprungschutz und aktive Etappe aus #22 bleiben getrennt.
4. Testausführung, Push-CI und API-35-Gates tatsächlich nachweisen. Keine APK-/S25-Freigabe bei unbekanntem Status.

## Prüfung und Grenzen

Die Quellcodeanalyse wurde über die GitHub-Datei-API durchgeführt. Es wurden **keine JVM-, Gradle-, Emulator- oder Gerätetests ausgeführt**. Vollständige Projekt-Chats Main und Schedule sind nicht direkt lesbar; es wurden keine Inhalte daraus abgeleitet. Signing und Secrets unangetastet.

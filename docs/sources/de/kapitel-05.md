# Kapitel 5: Berichte lesen

Quellen und Prüfstatus zu Kapitel 5 des Buchs „Mutation Testing in der Praxis. Testqualität messen mit Java und PIT“. Das Buch nennt am Ende des Kapitels die wichtigsten Belege, hier steht die vollständige Tabelle.

## Quellen und Prüfstatus

Fünf Aussagen sind belegt, fünf gemessen, eine ist durch Messung widerlegt, eine vom Bericht abgelesen. Die zwei Abbildungen sind aus den Berichten eines Laufs in GitHub Actions gerendert. Zwei Parameter stammen aus der Dokumentation und sind nicht ausgeführt.

| Aussage im Kapitel | Status | Quelle |
| --- | --- | --- |
| Im ersten Lauf überlebt der Grenzwert-Mutant | Gemessen | Lauf vom 28.11.2026 mit PIT 1.30.2; wiederholt in Lauf 46920016722 vom 02.12.2026, Job `o01-first-run`, Tag `chapter-01-start` des Begleitprojekts |
| Die Dokumentation beschreibt STRONGER als Standardgruppe plus Switch-Operator und eine Remove-Conditionals-Variante. PIT 1.30.2 aktiviert laut Bericht alle vier Varianten und lässt Negate Conditionals weg | Belegt | [PIT: Mutators](https://pitest.org/quickstart/mutators) |
| `REMOVE_CONDITIONALS_ORDER_IF` betrifft Größenvergleiche und erzwingt den If-Zweig | Belegt, als verfügbarer Operator auch im Log des Laufs gelistet | [PIT: Mutators](https://pitest.org/quickstart/mutators) |
| Bedeutung der vier Farben im Bericht | Belegt | [PIT: Startseite](https://pitest.org/) |
| Format der Einträge, etwa „changed conditional boundary → SURVIVED“ | Belegt über einen Bericht im Nutzerforum | [PIT-Nutzerforum](https://groups.google.com/g/pitusers/c/JaWYKJP_2Eo) |
| Beschreibung „removed conditional - replaced comparison check with true“ | Belegt über einen veröffentlichten Bericht | [MethodAtlas-Bericht](https://accenture.github.io/MethodAtlas/pitest/org.egothor.methodatlas.emit/GitHubAnnotationsEmitter.java.html) |
| Mit STRONGER kommt im Beispiel kein Mutant hinzu | Durch Messung widerlegt: mit STRONGER 5 Mutanten statt 4 | Läufe vom 29.11.2026 |
| Gruppe und Einzeloperator lassen sich in `mutators` kombinieren | Gemessen: Die Kombination wird angenommen, ORDER\_IF ist aktiv. Mit der benannten Gruppe DEFAULTS fehlt aber Negate Conditionals, dafür sind zwei ELSE-Varianten von Remove Conditionals aktiv. Die Gegenprobe mit DEFAULTS allein bestätigt: Die benannte Gruppe enthält kein Negate Conditionals | Lauf und Bildschirmfotos vom 29.11.2026, Gegenprobe vom selben Tag |
| Die zwei Einträge im HTML-Bericht des Beispiels | Vom Bericht abgelesen | Bildschirmfotos vom 29.11.2026 |
| Die beiden Abbildungen der Klassenansicht, vor und nach der Korrektur | Aus den HTML-Berichten des Laufs gerendert, in doppelter Auflösung für den Druck, und zugeschnitten. Sie zeigen dasselbe wie die Bildschirmfotos vom 29.11.2026: dieselben fünf Mutanten mit demselben Status und dieselben 15 aktiven Operatoren | Lauf 47060798677 vom 03.12.2026, Jobs `o17-stronger-before-correction` (Tag `chapter-01-start`) und `o18-stronger-after-correction` (Tag `chapter-01-corrected`) des Begleitprojekts |
| Der Test wird gegen das Original rot, nach der Korrektur stirbt der Mutant | Gemessen: Gegen das Original schlägt einer von sechs Tests fehl, der Aufruf für 100 („expected: <0> but was: <1>“). Nach der Korrektur sind alle sechs grün und 4 von 4 Mutanten getötet | Lauf 46920016722, Jobs `o03-boundary-test-on-faulty-code` (Tag `chapter-01-boundary-test`) und `o04-boundary-test-on-corrected-code` (Tag `chapter-01-corrected`) |
| `excludedMethods` mit `toString` und `hashCode` nimmt deren Mutanten aus dem Lauf | Gemessen an einer Beispielklasse: 8 Mutanten, 4 getötet, 4 ohne Abdeckung; mit dem Ausschluss 4 Mutanten, 4 getötet | Lauf 46920016722, Jobs `o10-excluded-methods-off` und `o11-excluded-methods-on`, Tag `open-points-round-1` |
| Aufbau der Datei `mutations.csv` | Gemessen: vier Zeilen für vier Mutanten, sieben Felder je Zeile | Lauf 46920016722, Job `o09-csv`, Tag `chapter-01-start` |
| `excludedClasses` und `avoidCallsTo` | Aus der Dokumentation, nicht ausgeführt | [PIT: Maven Quick Start](https://pitest.org/quickstart/maven) |

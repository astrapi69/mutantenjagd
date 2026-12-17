# Kapitel 5: Berichte lesen

Quellen und Prüfstatus zu Kapitel 5 des Buchs „Mutation Testing in der Praxis. Testqualität messen mit Java und PIT“. Das Buch nennt am Ende des Kapitels die wichtigsten Belege, hier steht die vollständige Tabelle.

## Quellen und Prüfstatus

Drei Aussagen sind belegt, neun gemessen, eine ist durch Messung widerlegt, eine vom Bericht abgelesen. Die zwei Abbildungen sind aus den Berichten eines Laufs in GitHub Actions gerendert. Zwei Parameter stammen aus der Dokumentation und sind nicht ausgeführt.

| Aussage im Kapitel | Status | Quelle |
| --- | --- | --- |
| Im ersten Lauf überlebt der Grenzwert-Mutant | Gemessen | Lauf vom 28.11.2026 mit PIT 1.30.2; wiederholt in Lauf 46920016722 vom 02.12.2026, Job `o01-first-run`, Tag `chapter-01-start` des Begleitprojekts |
| Bedeutung der vier Farben im Bericht | Belegt | [PIT: Startseite](https://pitest.org/) |
| Format der Einträge, etwa „changed conditional boundary → SURVIVED“ | Belegt über einen Bericht im Nutzerforum | [PIT-Nutzerforum](https://groups.google.com/g/pitusers/c/JaWYKJP_2Eo) |
| Beschreibung „removed conditional - replaced comparison check with true“ | Belegt am Quellcode und gemessen: Der Bericht des Beispiels mit STRONGER führt den Eintrag in Zeile 11 | Quellcode von PIT 1.30.2, [`RemoveConditionalMutator.java`](https://github.com/hcoles/pitest/blob/1.30.2/pitest/src/main/java/org/pitest/mutationtest/engine/gregor/mutators/RemoveConditionalMutator.java), Zeilen 22, 58 und 59; Lauf 47060798677, Job `o17-stronger-before-correction`, Tag `chapter-01-start` |
| Mit STRONGER kommt im Beispiel kein Mutant hinzu | Durch Messung widerlegt: mit STRONGER 5 Mutanten statt 4 | Läufe vom 29.11.2026 |
| Die fünf Einträge im HTML-Bericht des Beispiels mit STRONGER | Vom Bericht abgelesen | Bildschirmfotos vom 29.11.2026; dieselben fünf Einträge in Lauf 47060798677, Job `o17-stronger-before-correction` |
| Die beiden Abbildungen der Klassenansicht, vor und nach der Korrektur | Aus den HTML-Berichten des Laufs gerendert, in doppelter Auflösung für den Druck, und zugeschnitten. Sie zeigen dasselbe wie die Bildschirmfotos vom 29.11.2026: dieselben fünf Mutanten mit demselben Status und dieselben 15 aktiven Operatoren | Lauf 47060798677 vom 03.12.2026, Jobs `o17-stronger-before-correction` (Tag `chapter-01-start`) und `o18-stronger-after-correction` (Tag `chapter-01-corrected`) des Begleitprojekts |
| Übersicht mit STRONGER: Line Coverage 6/6, Mutation Coverage und Test Strength 4/5 vor und 5/5 nach der Korrektur | Gemessen | Lauf 47060798677 vom 03.12.2026, Jobs `o17-stronger-before-correction` und `o18-stronger-after-correction` |
| Der Test wird gegen das Original rot, nach der Korrektur stirbt der Mutant | Gemessen: Gegen das Original schlägt einer von sechs Tests fehl, der Aufruf für 100 („expected: <0> but was: <1>“). Nach der Korrektur sind alle sechs grün und 4 von 4 Mutanten getötet | Lauf 46920016722, Jobs `o03-boundary-test-on-faulty-code` (Tag `chapter-01-boundary-test`) und `o04-boundary-test-on-corrected-code` (Tag `chapter-01-corrected`) |
| Die Konsole meldet „2 tests examined“, der Bericht listet sechs Tests; im erweiterten Begleitprojekt „10 tests examined“ bei 11 und bei 15 Tests von Surefire. Die Zahl zählt die nicht abstrakten Klassen, die PIT nach Tests durchsucht | Gemessen; die Deutung ist am Quellcode von PIT 1.30.2 belegt (`DefaultCodeSource.java`, Zeilen 46 bis 51; `DefaultCoverageGenerator.java`, Zeilen 91 bis 100; `MutationCoverage.java`, Zeile 330) | Lauf 46920016722, Job `o04-boundary-test-on-corrected-code`, Tag `chapter-01-corrected`; Lauf 46259533926, Tag `kapitel-06-start`, und Lauf 46260979093, Tag `chapter-06-strengthened`, jeweils Job `pit` |
| Auf der Seite von `DiscountCalculator` stehen im erweiterten Begleitprojekt sieben Tests, darunter `checkoutSubtractsDiscount` aus `OrderServiceTest` | Gemessen | Lauf 46259533926, Job `pit`, HTML-Bericht im Artefakt `pit-report` |
| `excludedMethods` mit `toString` und `hashCode` nimmt deren Mutanten aus dem Lauf | Gemessen an einer Beispielklasse: 8 Mutanten, 4 getötet, 4 ohne Abdeckung; mit dem Ausschluss 4 Mutanten, 4 getötet | Lauf 46920016722, Jobs `o10-excluded-methods-off` und `o11-excluded-methods-on`, Tag `open-points-round-1` |
| Aufbau der Datei `mutations.csv` | Gemessen: vier Zeilen für vier Mutanten, sieben Felder je Zeile | Lauf 46920016722, Job `o09-csv`, Tag `chapter-01-start` |
| `AgeCheck`: Der Grenzwert-Mutant überlebt mit den Tests für 30 und 10. `ShippingCalculator`: Der Mutant auf dem Zuschlag überlebt, obwohl ein Test die Zeile ausführt | Gemessen | Lauf 46259533926, Job `pit`, Tag `kapitel-06-start`, Datei `mutations.xml` im Artefakt `pit-report` |
| Der Eintrag aus `mutations.xml` | Gemessen: aus dem Bericht, gekürzt um `mutatedClass`, `methodDescription`, `indexes` und `blocks`; der Bericht hat 15 Einträge, je einen pro Zeile | Lauf 46259533926, Job `pit`, Datei `pit-reports/mutations.xml` im Artefakt `pit-report` |
| `excludedClasses` und `avoidCallsTo` | Aus der Dokumentation, nicht ausgeführt | [PIT: Maven Quick Start](https://pitest.org/quickstart/maven) |

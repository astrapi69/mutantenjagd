# Kapitel 4: PIT einrichten

Quellen und Prüfstatus zu Kapitel 4 des Buchs „Mutation Testing in der Praxis. Testqualität messen mit Java und PIT“. Das Buch nennt am Ende des Kapitels die wichtigsten Belege, hier steht die vollständige Tabelle.

## Quellen und Prüfstatus

Sieben Aussagen sind belegt, acht gemessen, eine Ausgabe ist wörtlich übernommen.

| Aussage im Kapitel | Status | Quelle |
| --- | --- | --- |
| Plugin-Koordinaten, Befehl und Berichtsort | Belegt | [PIT: Maven Quick Start](https://pitest.org/quickstart/maven) |
| Standardwerte von `threads`, `outputFormats`, `avoidCallsTo` und Verhalten von `targetClasses` | Belegt | [PIT: Maven Quick Start](https://pitest.org/quickstart/maven) |
| PIT wählt das Test-Plugin automatisch | Belegt | [PIT: Maven Quick Start](https://pitest.org/quickstart/maven) |
| pitest-junit5-plugin 1.2.3 ist die aktuelle Version | Belegt | [Maven Central](https://central.sonatype.com/artifact/org.pitest/pitest-junit5-plugin) |
| PIT 1.30.2 mit Plugin 1.2.3 führt JUnit-6-Tests aus | Gemessen mit JUnit Jupiter 6.1.3: Der Lauf führt die Tests aus und wertet sie aus | Lauf 46920016722 vom 02.12.2026, Job `o01-first-run`, Tag `chapter-01-start` des Begleitprojekts. Zuvor nur zwei Erfahrungsberichte: [GitHub-Issue vom November 2026](https://github.com/mihkels/open-messaging-benchmark/issues/177), [DevDojo](https://devdojo.academy/en/blog/java-mutation-testing-pitest-stronger-tests/) |
| JUnit 6.1.3 ist die aktuelle Version | Belegt | [JUnit-Dokumentation](https://docs.junit.org/6.1.0/writing-tests/parameterized-classes-and-tests.html) |
| Ohne das Zusatz-Plugin bricht der Lauf ab | Gemessen: Maven endet mit einem Fehler und der Meldung „Please check you have correctly installed the pitest plugin for your project's test library (JUnit 5, TestNG, JUnit 4 etc)“ | Lauf 46920016722, Job `o05-without-junit5-plugin`, Tag `chapter-01-start` mit einer `pom.xml` ohne das Plugin |
| STRONGER enthält in PIT 1.30.2 alle vier Varianten von Remove Conditionals (am 29.11.2026 gemessen), die Dokumentation nennt nur eine | Belegt | [PIT: Mutators](https://pitest.org/quickstart/mutators) |
| Timeouts hängen von gemessenen Laufzeiten ab, Abhilfe über `timeoutConstant` | Belegt | [PIT: FAQ](https://pitest.org/faq) |
| Gradle-Plugin `info.solidsoft.pitest` in Version 1.19.0, Konfiguration und Berichtsort | Gemessen im Begleitprojekt, Lauf 46272259458 auf dem Tag `chapter-04-gradle-build` mit Gradle 9.8.2 | Begleitprojekt, `build.gradle` |
| Maven und Gradle erzeugen dieselben 15 Mutanten mit demselben Status | Gemessen | Lauf 46272259458, Job `compare-builds` |
| Der Grenzwert-Mutant überlebt im Beispielprojekt | Gemessen: 4 Mutanten, 3 getötet, der Grenzwert-Mutant überlebt | Lauf 46920016722, Job `o01-first-run`, Tag `chapter-01-start` |
| Konsolenausgabe des ersten Laufs | Wörtlich aus dem Lauf vom 28.11.2026 mit PIT 1.30.2, gekürzt um die Zeilen der übrigen Zustände und den Block mit den Zeiten; der Lauf 46920016722 gibt die abgedruckten Zeilen ebenso aus | Lauf 46920016722, Job `o01-first-run` |
| Die Ausführung an der Phase `verify` startet den Lauf mit | Gemessen: `mvn verify` erzeugt 4 Mutanten, 3 getötet | Lauf 46920016722, Job `o06-bound-to-verify` |
| `-DtargetClasses` auf der Kommandozeile begrenzt den Lauf auf eine Klasse | Gemessen: 4 Mutanten statt 15 | Lauf 46920016722, Jobs `o08-target-classes-on-the-command-line` und `o08-control-whole-project`, Tag `kapitel-06-start` |
| Die Konfiguration der dritten Stufe | Gemessen am ersten Beispiel: 5 Mutanten, 4 getötet, Berichte in HTML und XML. Der Ausschluss trifft dort keine Klasse | Lauf 46920016722, Job `o07-stage-3` |

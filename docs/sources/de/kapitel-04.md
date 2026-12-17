# Kapitel 4: PIT einrichten

Quellen und Prüfstatus zu Kapitel 4 des Buchs „Mutation Testing in der Praxis. Testqualität messen mit Java und PIT“. Das Buch nennt am Ende des Kapitels die wichtigsten Belege, hier steht die vollständige Tabelle.

## Quellen und Prüfstatus

Neun Aussagen sind belegt, elf gemessen, eine Ausgabe ist wörtlich übernommen.

Die gemessenen Zeiten in dieser Tabelle stammen aus Lauf 50038574431 vom 17.12.2026 im Begleitprojekt, Branch `experiment/machine-pinned-times`, Tag `machine-pinned-times`: jeder Aufruf dreimal nach einem Aufwärmlauf, alle auf einer Maschine von GitHub Actions. Die Datei `machine.txt` im Artefakt des Laufs hält sie fest: AMD EPYC 9V74 80-Core, 2 Kerne mit je 2 Threads, 4 gemeldete Prozessoren, 16.366.632 kB Arbeitsspeicher, Ubuntu 26.04.1, Java 21.0.13.1 (Temurin), Maven 3.9.15.

| Aussage im Kapitel | Status | Quelle |
| --- | --- | --- |
| Plugin-Koordinaten, Befehl und Berichtsort | Belegt: Koordinaten von `pitest-maven` und Befehl. Gemessen: Berichtsort `target/pit-reports` und die Koordinaten des Zusatz-Plugins | [PIT: Maven Quick Start](https://pitest.org/quickstart/maven), das den Bericht in einem Ordner mit Zeitstempel nennt und das Zusatz-Plugin nicht; Lauf 46920016722, Job `o01-first-run`, Tag `chapter-01-start` |
| Standardwerte von `threads`, `outputFormats`, `avoidCallsTo` und Verhalten von `targetClasses` | Belegt | [PIT: Maven Quick Start](https://pitest.org/quickstart/maven) |
| PIT wählt das Test-Plugin automatisch | Belegt | [PIT: Maven Quick Start](https://pitest.org/quickstart/maven) |
| pitest-junit5-plugin 1.2.3 ist die aktuelle Version | Belegt | [Maven Central](https://central.sonatype.com/artifact/org.pitest/pitest-junit5-plugin) |
| PIT 1.30.2 mit Plugin 1.2.3 führt JUnit-6-Tests aus | Gemessen mit JUnit Jupiter 6.1.3: Der Lauf führt die Tests aus und wertet sie aus | Lauf 46920016722 vom 02.12.2026, Job `o01-first-run`, Tag `chapter-01-start` des Begleitprojekts. Zuvor nur zwei Erfahrungsberichte: [GitHub-Issue vom November 2026](https://github.com/mihkels/open-messaging-benchmark/issues/177), [DevDojo](https://devdojo.academy/en/blog/java-mutation-testing-pitest-stronger-tests/) |
| JUnit 6.1.3 ist die aktuelle Version | Belegt | [Maven Central](https://central.sonatype.com/artifact/org.junit.jupiter/junit-jupiter) |
| Ohne das Zusatz-Plugin bricht der Lauf ab | Gemessen: Maven endet mit einem Fehler und der Meldung „Please check you have correctly installed the pitest plugin for your project's test library (JUnit 5, TestNG, JUnit 4 etc)“ | Lauf 46920016722, Job `o05-without-junit5-plugin`, Tag `chapter-01-start` mit einer `pom.xml` ohne das Plugin |
| Das Ziel allein, ohne `test-compile`, läuft nur, wenn die Klassen schon übersetzt sind | Gemessen: Auf einem frischen Checkout endet Maven mit „No mutations found“; mit `test-compile` 4 Mutanten, 3 getötet; danach läuft auch das Ziel allein | Begleitprojekt, Branch `experiment/book-review-2026-12-17`: Lauf 50018516318, Job `m9-goal-without-test-compile`, Tag `book-review-2026-12-17-doubts`, auf dem Stand des Tags `chapter-01-start` |
| STRONGER enthält in PIT 1.30.2 alle vier Varianten von Remove Conditionals (am 29.11.2026 gemessen), die Dokumentation nennt nur eine | Belegt | [PIT: Mutators](https://pitest.org/quickstart/mutators); die Operatoren erneut gemessen in Lauf 50001500103, Job `m2-operator-settings` |
| Ohne Angabe, mit `DEFAULTS` und mit `STRONGER` führt der Bericht 11, 12 und 15 aktive Operatoren auf; am ersten Beispiel entstehen 4, 4 und 5 Mutanten, getötet werden 3, 3 und 4 | Gemessen | Lauf 50001500103, Job `m2-operator-settings`, Tag `chapter-01-start` |
| Gruppe und Einzeloperator lassen sich in `mutators` kombinieren: Mit `DEFAULTS,REMOVE_CONDITIONALS_ORDER_IF` führt der Bericht dreizehn Operatoren auf | Gemessen: 13 aktive Operatoren, 5 Mutanten, 4 getötet | Lauf 50001500103, Job `m2-operator-settings` |
| Warum sich `DEFAULTS` und der Lauf ohne Angabe unterscheiden: Ohne Angabe gilt eine Liste mit Negate Conditionals, die benannte Gruppe enthält stattdessen zwei ELSE-Varianten von Remove Conditionals | Belegt am Quellcode | Quellcode von PIT 1.30.2, `Mutator.java`, Zeilen 82 bis 98 (`newDefaults()`), und `StandardMutatorGroups.java`, Zeilen 12 bis 23 |
| Timeouts hängen von gemessenen Laufzeiten ab, Abhilfe über `timeoutConstant` | Belegt | [PIT: FAQ](https://pitest.org/faq) |
| Im Block `pitest` des Gradle-Plugins heißt `timeoutConstant` `timeoutConstInMillis` | Belegt am Quellcode | gradle-pitest-plugin 1.19.0, `PitestPluginExtension.groovy`, Zeile 124, und `PitestTask.groovy`, Zeile 378; PIT 1.30.2, `PitMojo.java`, Zeile 177 |
| Gradle-Plugin `info.solidsoft.pitest` in Version 1.19.0, Konfiguration und Berichtsort | Gemessen im Begleitprojekt, Lauf 46272259458 auf dem Tag `chapter-04-gradle-build` mit Gradle 9.8.2 | Begleitprojekt, `build.gradle` |
| Maven und Gradle erzeugen dieselben 15 Mutanten mit demselben Status | Gemessen | Lauf 46272259458, Job `compare-builds` |
| Der Grenzwert-Mutant überlebt im Beispielprojekt | Gemessen: 4 Mutanten, 3 getötet, der Grenzwert-Mutant überlebt. Die Mutationsanalyse dauerte in drei Runden auf einer Maschine jedes Mal unter einer Sekunde („run mutation analysis : < 1 second“) | Lauf 46920016722, Job `o01-first-run`, Tag `chapter-01-start`; die Zeit aus Lauf 50038574431 |
| Konsolenausgabe des ersten Laufs | Wörtlich aus dem Lauf vom 28.11.2026 mit PIT 1.30.2, gekürzt um die Zeilen der übrigen Zustände und den Block mit den Zeiten; die Läufe 46920016722 und 50038574431 geben die abgedruckten Zeilen ebenso aus. Die Zeit des langsamsten Tests stammt aus Lauf 50038574431: 15 Millisekunden in der ersten von drei Runden auf einer Maschine, 12 und 11 in den beiden anderen | Lauf 46920016722, Job `o01-first-run`; Lauf 50038574431, Tag `chapter-01-start` |
| Die Ausführung an der Phase `verify` startet den Lauf mit | Gemessen: `mvn verify` erzeugt 4 Mutanten, 3 getötet | Lauf 46920016722, Job `o06-bound-to-verify` |
| `-DtargetClasses` auf der Kommandozeile begrenzt den Lauf auf eine Klasse | Gemessen: 4 Mutanten statt 15 | Lauf 46920016722, Jobs `o08-target-classes-on-the-command-line` und `o08-control-whole-project`, Tag `kapitel-06-start` |
| Die Konfiguration der dritten Stufe | Gemessen am ersten Beispiel: 5 Mutanten, 4 getötet, Berichte in HTML und XML. Der Ausschluss trifft dort keine Klasse | Lauf 46920016722, Job `o07-stage-3` |

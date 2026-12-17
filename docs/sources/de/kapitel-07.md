# Kapitel 7: Performance

Quellen und Prüfstatus zu Kapitel 7 des Buchs „Mutation Testing in der Praxis. Testqualität messen mit Java und PIT“. Das Buch nennt am Ende des Kapitels die wichtigsten Belege, hier steht die vollständige Tabelle.

## Quellen und Prüfstatus

Wo die Tabelle nichts anderes nennt, stammen die Messwerte aus dem Repository `astrapi69/silly-collection`, Branch `experiment/pit-performance`, Tag `chapter-07-measurements`, mit PIT 1.30.2 auf Java 25.0.5.

| Aussage im Kapitel | Status | Quelle |
| --- | --- | --- |
| Der Test mit 3 und 4 tötet den Mutanten im Preisbeispiel | Gemessen | Begleitprojekt, Lauf 46260979093 |
| Projektgröße, Zahl der Mutanten und ihre Zustände | Gemessen. Die 28 Quelldateien und die 35 Klassen mit Mutanten sind aus dem Quellbaum und dem XML-Bericht gezählt | Lauf 46268468845, Job `threads`; XML-Bericht aus Lauf 46265924453 |
| Phasen des Laufs, Tests je Mutant, langsamster Test | Gemessen | Lauf 46268468845, Job `threads`, erste Runde mit vier Threads |
| Laufzeiten nach Zahl der Threads | Gemessen, drei Runden auf einer Maschine | Lauf 46268468845, Job `threads` |
| Laufzeiten nach Operatoren, Zahl der Überlebenden | Gemessen, drei Runden auf einer Maschine | Lauf 46268468845, Job `mutators` |
| Laufzeiten nach Umfang und mit voller Matrix | Gemessen, zwei Runden auf einer Maschine | Lauf 46268468845, Job `scope-and-matrix` |
| Gegenprobe der Überschlagsrechnung aus Kapitel 3: aus dem Paket `list` (10 Quelldateien, 582 Mutanten, 42 Sekunden Analyse) hochgerechnet 1.630 Mutanten und 118 Sekunden, gezählt 1.347 und 93 | Hergeleitet aus gemessenen Werten | Lauf 46268468845, Job `scope-and-matrix`, erste Runde |
| Die volle Matrix zeigt in der Prüfung von Kapitel 6, dass nur eine Datenzeile den Grenzwert-Mutanten tötet | Gemessen: ein tötender Test, sechs bestehen | Begleitprojekt, Lauf 46262358597, Job `h1-solution-matrix`, XML-Bericht |
| Dieselbe Einstellung braucht auf drei Maschinen 82 bis 101 Sekunden | Gemessen | Lauf 46268468845, alle drei Jobs |
| `withHistory` bricht ohne Plugin ab | Gemessen mit PIT 1.30.1, im Quellcode von 1.30.2 belegt | Lauf 46265924453, `ErroringHistoryFactory.java` |
| Die inkrementelle Analyse ist seit 1.23.0 ein eigenes Plugin | Belegt | Versionshinweise im Repository von PIT, Eintrag zu 1.23.0 |
| Das Plugin hat nur die Version 0.0.1 und ist gegen PIT 1.16.1 gebaut | Belegt | Maven Central, Metadaten und POM, gelesen am 29.11.2026 |
| Laufzeiten mit Historie; nach der Änderung 75 Mutanten neu, 1.274 übernommen, 1.349 insgesamt | Gemessen, je ein Lauf; die Zahlen aus dem Log („Incremental analysis reduced number of mutations by 1274“, „Generated 1349 mutations“) | Lauf 46268468923 |
| Dauer der Mutationsanalyse je Zahl der Threads | Gemessen, aus den Phasenzeilen im Log | Lauf 46268468845, Job `threads` |
| Der Runner hat zwei Kerne mit je zwei Threads | Gemessen mit `lscpu` auf zwei Runnern der Messung zur Einheitengröße, nicht auf dem Runner der Thread-Reihe | Läufe 46273794795 und 46274316595 |
| PIT bildet eine Einheit je Klasse, `mutationUnitSize` teilt sie | Belegt | Quellcode von PIT 1.30.2, `DefaultGrouper.java`, Zeilen 21 bis 45 |
| Laufzeiten nach Größe der Einheit | Gemessen, drei Runden auf einer Maschine | Lauf 46274316595 auf Tag `chapter-07-unit-size` |
| Für das ganze Projekt 69 bis 113 Sekunden in den beiden Thread-Reihen, je nach Maschine und Zahl der Threads | Aus den beiden Thread-Reihen: am schnellsten 69 (vier echte Kerne, vier Threads), am langsamsten 112 bis 113 (vier echte Kerne, ein Thread). Ausgenommen sind kleinere Arbeitseinheiten und die volle Matrix, die den Lauf absichtlich verlängern. Nicht eingerechnet ist die Messung zur Einheitengröße: Dort brauchte das ganze Projekt auf einer dritten Maschine mit einem Thread 119, 122 und 112 Sekunden | Läufe 46268468845, Job `threads`, und 46280809572; die Werte der dritten Maschine aus Lauf 46274316595 |
| Laufzeiten nach Zahl der Threads auf vier echten Kernen | Gemessen, drei Runden auf einer Maschine (ARM, Neoverse-N2, laut `lscpu` vier Kerne mit je einem Thread) | Repository `astrapi69/silly-collection`, Branch `experiment/pit-performance`, Tag `chapter-07-arm64`, Lauf 46280809572 |
| Auf einer anderen Art von Maschine verschieben sich auch die Verhältnisse | Hergeleitet aus den mittleren Werten der beiden Thread-Reihen: Der zweite Thread sparte 18 Prozent auf dem ersten Runner (99 und 81 Sekunden) und 34 Prozent auf dem ARM-Runner (112 und 74 Sekunden) | Läufe 46268468845, Job `threads`, und 46280809572 |
| Warum mehr als zwei Threads kaum etwas bringen | Eingegrenzt, nicht bewiesen | |
| Konfiguration der Historie in Maven | Gemessen im Begleitprojekt: 15 Mutanten, aus der Historie übernommen 0, 15 und 13 | Begleitprojekt, Branch `experiment/maven-history`, Tag `chapter-07-maven-history`, Lauf 46273925738 |
| Die Schwelle im Mutanten des Kapitels | Erfunden | Aufgabe, keine Tatsachenbehauptung |

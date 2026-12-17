# Kapitel 7: Performance

Quellen und Prüfstatus zu Kapitel 7 des Buchs „Mutation Testing in der Praxis. Testqualität messen mit Java und PIT“. Das Buch nennt am Ende des Kapitels die wichtigsten Belege, hier steht die vollständige Tabelle.

## Quellen und Prüfstatus

Wo die Tabelle nichts anderes nennt, stammen die Messwerte aus dem Repository `astrapi69/silly-collection`, Branch `experiment/pit-performance`, Tag `chapter-07-machines`, mit PIT 1.30.2 auf Java 25.0.5, gemessen am 17.12.2026. Jeder Job hält seine Maschine in der Datei `pit-machine.txt` seines Artefakts fest.

| Aussage im Kapitel | Status | Quelle |
| --- | --- | --- |
| Der Test mit 3 und 4 tötet den Mutanten im Preisbeispiel | Gemessen | Begleitprojekt, Lauf 46260979093 |
| Projektgröße, Zahl der Mutanten und ihre Zustände | Gemessen. Die 28 Quelldateien und die 35 Klassen mit Mutanten sind aus dem Quellbaum und dem XML-Bericht gezählt | Lauf 50035764777, Job `threads`; XML-Bericht aus Lauf 46265924453 |
| Phasen des Laufs, Tests je Mutant, langsamster Test | Gemessen | Lauf 50035764777, Job `threads`, erste Runde mit vier Threads |
| Laufzeiten nach Zahl der Threads | Gemessen, drei Runden auf einer Maschine | Lauf 50035764777, Job `threads` |
| Laufzeiten nach Operatoren, Zahl der Überlebenden | Gemessen, drei Runden auf einer Maschine | Lauf 50035764777, Job `mutators`. Testläufe der ersten Runde: 1.977, 2.396 und 3.513; in den beiden anderen Runden 1.966 und 1.959, 2.396 und 2.381, 3.526 und 3.582 |
| Laufzeiten nach Umfang und mit voller Matrix | Gemessen, zwei Runden auf einer Maschine | Lauf 50035764777, Job `scope-and-matrix`. Testläufe der ersten Runde: 3.549 im Standard und 38.688 mit voller Matrix; in der zweiten 3.527 und 38.688 |
| Gegenprobe der Überschlagsrechnung aus Kapitel 3: aus dem Paket `list` (10 Quelldateien, 582 Mutanten, 36 Sekunden Analyse) hochgerechnet 1.630 Mutanten und 101 Sekunden, gezählt 1.347 und 79 | Hergeleitet aus gemessenen Werten | Lauf 50035764777, Job `scope-and-matrix`, erste Runde |
| Die volle Matrix zeigt in der Prüfung von Kapitel 6, dass nur eine Datenzeile den Grenzwert-Mutanten tötet | Gemessen: ein tötender Test, sechs bestehen | Begleitprojekt, Lauf 46262358597, Job `h1-solution-matrix`, XML-Bericht |
| Dieselbe Einstellung braucht auf vier Maschinen 80 bis 121 Sekunden | Gemessen | Lauf 50035764777: Job `threads` 80 bis 90 Sekunden (AMD EPYC 9V45), Job `mutators` 81 bis 86 (Intel Xeon 6973P-C), Job `scope-and-matrix` 86 und 91 (AMD EPYC 9V45, ein anderer Runner). Lauf 50035773592: 116 bis 121 (AMD EPYC 7763) |
| Die Maschinen der Messreihen: Prozessor, Kerne und Threads, Arbeitsspeicher, Betriebssystem | Gemessen in jedem Job mit `lscpu`, aus `/proc/meminfo` und `/etc/os-release` | Datei `pit-machine.txt` im Artefakt jedes Jobs. Threads: AMD EPYC 9V45 96-Core, 2 Kerne mit je 2 Threads, 16.366.632 kB, Ubuntu 26.04.1 (Lauf 50035764777, Job `threads`). Operatoren: Intel Xeon 6973P-C, 2 Kerne mit je 2 Threads, 16.365.616 kB, Ubuntu 26.04.1 (Job `mutators`). Umfang und volle Matrix: AMD EPYC 9V45 96-Core, 2 Kerne mit je 2 Threads, 16.366.592 kB, Ubuntu 26.04.1 (Job `scope-and-matrix`). Arbeitseinheiten: AMD EPYC 7763 64-Core, 2 Kerne mit je 2 Threads, 16.366.632 kB, Ubuntu 26.04.1 (Lauf 50035773592). Historie: AMD EPYC 7763 64-Core, 2 Kerne mit je 2 Threads, 16.366.624 kB, Ubuntu 26.04.1 (Lauf 50035769046). Vier echte Kerne: ARM Neoverse-N2, 4 Kerne mit je 1 Thread, 16.324.080 kB, Ubuntu 24.04.5 (Lauf 50035753831). Jede meldet 4 Prozessoren und läuft mit Java 25.0.5 (Temurin) |
| `withHistory` bricht ohne Plugin ab | Gemessen mit PIT 1.30.1, im Quellcode von 1.30.2 belegt | Lauf 46265924453, `ErroringHistoryFactory.java` |
| Die inkrementelle Analyse ist seit 1.23.0 ein eigenes Plugin | Belegt | Versionshinweise im Repository von PIT, Eintrag zu 1.23.0 |
| Das Plugin hat nur die Version 0.0.1 und ist gegen PIT 1.16.1 gebaut | Belegt | Maven Central, Metadaten und POM, gelesen am 29.11.2026 |
| Laufzeiten mit Historie; nach der Änderung 75 Mutanten neu, 1.274 übernommen, 1.349 insgesamt | Gemessen, je ein Lauf; die Zahlen aus dem Log („Incremental analysis reduced number of mutations by 1274“, „Generated 1349 mutations“) | Lauf 50035769046, Job `history` |
| Dauer der Mutationsanalyse je Zahl der Threads | Gemessen, aus den Phasenzeilen im Log | Lauf 50035764777, Job `threads` |
| Der Runner der Thread-Reihe hat zwei Kerne mit je zwei Threads | Gemessen mit `lscpu` auf dem Runner der Thread-Reihe | Lauf 50035764777, Job `threads`, Datei `pit-machine.txt` |
| PIT bildet eine Einheit je Klasse, `mutationUnitSize` teilt sie | Belegt | Quellcode von PIT 1.30.2, `DefaultGrouper.java`, Zeilen 21 bis 45 |
| Laufzeiten nach Größe der Einheit | Gemessen, drei Runden auf einer Maschine | Lauf 50035773592, Job `unit-size` |
| Für das ganze Projekt 72 bis 146 Sekunden, je nach Maschine und Zahl der Threads | Aus den einzelnen Läufen mit der Einstellung des Projekts und einer Einheit je Klasse: am schnellsten 72 (vier echte Kerne, vier Threads), am langsamsten 146 (AMD EPYC 7763, ein Thread; dort 146, 141 und 144 Sekunden). Ausgenommen sind kleinere Arbeitseinheiten und die volle Matrix, die den Lauf absichtlich verlängern | Läufe 50035764777, Job `threads`, 50035753831 und 50035773592 |
| Laufzeiten nach Zahl der Threads auf vier echten Kernen | Gemessen, drei Runden auf einer Maschine (ARM, Neoverse-N2, laut `lscpu` vier Kerne mit je einem Thread) | Lauf 50035753831, Job `threads-arm64` |
| Auf einer anderen Art von Maschine verschieben sich auch die Verhältnisse | Hergeleitet aus den mittleren Werten der beiden Thread-Reihen: Der zweite Thread sparte 18 Prozent auf dem ersten Runner (100 und 82 Sekunden) und 33 Prozent auf dem ARM-Runner (116 und 78 Sekunden) | Läufe 50035764777, Job `threads`, und 50035753831 |
| Warum mehr als zwei Threads kaum etwas bringen | Eingegrenzt, nicht bewiesen | |
| Konfiguration der Historie in Maven | Gemessen im Begleitprojekt: 15 Mutanten, aus der Historie übernommen 0, 15 und 13 | Begleitprojekt, Branch `experiment/maven-history`, Tag `chapter-07-maven-history`, Lauf 46273925738 |
| Die Schwelle im Mutanten des Kapitels | Erfunden | Aufgabe, keine Tatsachenbehauptung |

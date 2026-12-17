# Kapitel 9: Legacy-Code

Quellen und Prüfstatus zu Kapitel 9 des Buchs „Mutation Testing in der Praxis. Testqualität messen mit Java und PIT“. Das Buch nennt am Ende des Kapitels die wichtigsten Belege, hier steht die vollständige Tabelle.

## Quellen und Prüfstatus

Wo die Tabelle nichts anderes nennt, stammen die Messwerte aus dem Begleitprojekt `astrapi69/mutantenjagd`, Branch `experiment/chapter-09`, Tag `chapter-09-legacy-introduction`, Lauf 46711195618, mit PIT 1.30.2, Maven 3.9.15 und Java 21, alle Läufe auf einer Maschine und mit `targetClasses` auf das Paket `legacy` beschränkt. Jeder Wert stammt aus einem Lauf.

| Aussage im Kapitel | Status | Quelle |
| --- | --- | --- |
| Erster Lauf: 12 Mutanten, 4 getötet, 5 ohne Abdeckung, Teststärke 57, Zeilen 6 von 11 | Gemessen | Szenario 01 |
| Verteilung der Mutanten auf die drei Klassen | Gemessen, aus dem XML-Bericht gezählt | Szenario 01 |
| Die Überlebenden von `LateFee`: Grenzwert, Division, Rückgabe 0 | Gemessen | Szenario 01, XML-Bericht |
| Was die Mutanten in Worten bedeuten (das Hundertfache, ein Tag früher, mit 100 multipliziert) | Hergeleitet aus dem Quellcode und den Testwerten | Paket `legacy` auf dem genannten Commit |
| `LateFee` hat volle Zeilenabdeckung | Hergeleitet: 6 von 6 Zeilen ohne `InvoiceNumber` | Szenario 08 |
| Tabelle der drei Regeln gegen „unverändert“, „Testklasse gelöscht“ und „Tausch“ | Gemessen, bis auf zwei Zellen der Schwelle 80, siehe nächste Zeile | Szenarien 01a bis 04a |
| Die Schwelle 80 ist in allen drei Spalten rot | Gemessen für den unveränderten Stand; für „Testklasse gelöscht“ und „Tausch“ hergeleitet aus den gemessenen Scores 8 und 33 | Szenarien 01a, 03 und 04 |
| Nach dem Tausch meldet PIT dieselben drei Zeilen | Gemessen | Szenarien 01 und 04 |
| Ausgabe der Sperrklinke für den Tausch | Gemessen | Szenario 04 |
| Zwei Mutanten mit derselben Zeile aus Klasse, Methode, Operator und Beschreibung zählt die Sperrklinke; stirbt einer neu und überlebt dafür der andere, meldet sie nichts. Im Paket `legacy` kommt keine Zeile doppelt vor | Gemessen mit dem Skript des Kapitels an zwei eigens geschriebenen Berichten: Exit-Code 0 nach dem Tausch, 1 in der Gegenprobe. Die Zeilen des Pakets sind aus den 14 XML-Berichten des Laufs gezählt | Begleitprojekt, Branch `experiment/book-review-2026-12-17`, Lauf 50001500103, Job `m4-ratchet-equal-lines`, Tag `book-review-2026-12-17-measurements`; Lauf 46711195618, Artefakt `chapter-09` |
| Mit mutation-ratchet 1.3.0 schreibt `mvn mutation-ratchet:update` die Datei an den Pfad aus `-DmutationRatchet.baseline` | Gemessen am 17.12.2026 im Begleitprojekt mit einem anderen Pfad, nicht mit `legacy-baseline.txt`; mit 1.1.0 ebenso am 11.12.2026 | Begleitprojekt, Branch `experiment/ratchet-plugin-1.3.0-deleted-test`, Tag `chapter-08-ratchet-plugin-1.3.0-deleted-test`, Lauf 49975404793; mit 1.1.0 Tag `chapter-08-ratchet-plugin-deleted-test`, Lauf 48816978259 |
| In großen Projekten ist der Tausch der Normalfall | Einschätzung, nicht gemessen | |
| Einfrieren: vier Zeilen, Prüfung grün bei 33 Prozent | Gemessen | Szenario 02 |
| Nach dem Nachziehen der Tests: 7 von 12, Teststärke 100, drei neue Zeilen im Diff | Gemessen | Szenario 05 |
| Neue Klasse mit schwachem Test: 4 von 14, Sperrklinke grün, Schwelle 80 auf den geänderten Klassen rot | Gemessen; die geänderten Klassen im Lauf gegen `HEAD` ermittelt statt gegen `origin/main`, die neuen Dateien dafür mit `git add -N` angemeldet | Szenarien 06 und 06a; mit der Abfrage vor dem Aufruf wiederholt in Lauf 50009202438 (0 von 2 erkannt, Schwelle 80 rot) |
| Neue Klasse mit gutem Test: Sperrklinke meldet zwei Zugänge, Schwelle 80 grün | Gemessen; die Prüfung nach dem Neuschreiben der Datei ist hier nicht gelaufen, dass sie grün ist, folgt aus Szenario 05 | Szenarien 07 und 07a; mit der Abfrage vor dem Aufruf wiederholt in Lauf 50009202438 (2 von 2 erkannt, grün) |
| Die Schwelle 80 für neuen Code | Erfahrungswert | |
| Wer nur Tests nachzieht, ändert keine Produktivklasse: Die Liste bleibt leer, und der Lauf auf den geänderten Klassen fällt aus | Gemessen, ein Lauf; die geänderten Klassen gegen `HEAD` ermittelt statt gegen `origin/main`. Ohne die Abfrage vor dem Aufruf mutiert PIT 1.30.2 mit der leeren Liste das ganze Projekt | Begleitprojekt, Branch `experiment/book-review-2026-12-17`: Lauf 50009202438, Tag `book-review-2026-12-17-guarded-listing`; ohne die Abfrage Lauf 50001500103, Job `m1-empty-target-classes`, Tag `book-review-2026-12-17-measurements` |
| Eine kleine Korrektur an einer großen, schlecht getesteten Klasse kann an der Schwelle scheitern | Hergeleitet aus dem Verhalten von `targetClasses`, nicht gemessen | |
| Die nachgezogenen Tests von `LateFee` als Code | Wörtlich aus dem Szenario | Szenario 05, `.github/scripts/chapter-09-scenario.py`, Funktion `touched_class_cleaned_up` |
| Ausschluss von `InvoiceNumber`: 7 Mutanten, 57 Prozent, Zeilen 6 von 6 | Gemessen | Szenario 08 |
| Mit vier Tests für `InvoiceNumber`: 12 Mutanten, 9 erkannt, 75 Prozent, Zeilen 11 von 11, alle fünf Mutanten der Klasse getötet | Gemessen, ein Lauf, auf dem Stand des Tags `chapter-10-score-as-target`, dessen Quellen und Tests unter `src` mit denen dieses Kapitels übereinstimmen | Begleitprojekt, Branch `experiment/right-versions`, Tag `chapters-03-11-right-versions`, Lauf 49579382563, Job `r03-invoice-number`, Zustand 3 |
| Die Zeit folgt der Zahl der Mutanten | Aus Kapitel 7 übernommen, dort am Vergleich von Projekt und Paket gemessen; für einen Lauf auf geänderten Klassen in einem großen Projekt hergeleitet | |
| Der dritte Thread brachte kaum noch etwas, kleinere Arbeitseinheiten verlangsamten den Lauf | Aus Kapitel 7 übernommen, dort gemessen | |
| Was die Historie übersieht | Aus Kapitel 8 übernommen | |
| Reihenfolge der Arbeit, Faustregel „erst die Überlebenden“, der Fahrplan, die Warnung vor einem Zieltermin | Einschätzung | |
| Das Projekt in der Auflösung und im Mutanten des Kapitels, die Zeilenzahlen 4.100 und 5.300 | Erfunden | Aufgabe, keine Tatsachenbehauptung |

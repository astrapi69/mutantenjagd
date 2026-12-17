# Kapitel 10: Einführung im Team

Quellen und Prüfstatus zu Kapitel 10 des Buchs „Mutation Testing in der Praxis. Testqualität messen mit Java und PIT“. Das Buch nennt am Ende des Kapitels die wichtigsten Belege, hier steht die vollständige Tabelle.

## Quellen und Prüfstatus

Wo die Tabelle nichts anderes nennt, stammen die Messwerte aus dem Begleitprojekt `astrapi69/mutantenjagd`, Branch `experiment/chapter-10`, Tag `chapter-10-score-as-target`, Lauf 46714556046, mit PIT 1.30.2, alle Läufe auf einer Maschine und auf das Paket `legacy` beschränkt. Jeder Wert stammt aus einem Lauf.

| Aussage im Kapitel | Status | Quelle |
| --- | --- | --- |
| Fünf Läufe mit denselben Tests: 33, 27, 57, 67 und 100 Prozent, erkannt 4, 4, 4, 2 und 3 | Gemessen | Szenarien 01 bis 05 |
| Tests einer Klasse nachgezogen: 7 von 12; dazu der Ausschluss: 7 von 7 | Gemessen | Szenarien 07 und 08 |
| Test ohne Assertion: 6 von 12, Zeilen 10 von 11, Teststärke 50 | Gemessen; dass daraus zwei Zeilen der Vergleichsdatei würden, ist hergeleitet, die Datei wurde in diesem Lauf nicht geschrieben | Szenario 06 |
| Die zwei getöteten Mutanten sitzen in `number < 1`, drei überleben | Gemessen, aus dem XML-Bericht | Szenario 06 |
| Warum sie sterben: Ausnahme für die Nummer 1 | Hergeleitet aus dem Quellcode | Paket `legacy` auf dem genannten Commit |
| Vier Tests, die das Ergebnis prüfen: 22 Tests grün, 9 von 12, Zeilen 11 von 11, Teststärke 75; alle fünf Mutanten von `InvoiceNumber` getötet, auch der leere Text | Gemessen, ein Lauf, auf dem Stand des Tags `chapter-10-score-as-target` | Begleitprojekt, Branch `experiment/right-versions`, Tag `chapters-03-11-right-versions`, Lauf 49579382563, Job `r03-invoice-number`, Zustand 3 |
| Ein Test ohne Assertion ist in zwei Minuten geschrieben; Tests, die prüfen, kosten kaum mehr Zeit | Einschätzung, nicht gemessen | |
| Die Teststärke fiel von 57 auf 50 Prozent, als einzige Zahl in der Zusammenfassung von PIT, die sich verschlechterte | Gemessen: Score, Abdeckung und Anzahl steigen, die Zahl ohne Abdeckung fällt von 5 auf 0, die Teststärke fällt; im XML-Bericht steigt die Zahl der Überlebenden von 3 auf 6 | Szenarien 01 und 06 |
| Die Teststärke fällt nur, solange die neuen Tests von den neu erreichten Mutanten einen kleineren Anteil töten als die alten von den ihren: hier zwei von fünf gegen vier von sieben | Hergeleitet aus den gemessenen Zahlen: vorher 4 von 7 Mutanten mit Abdeckung getötet, danach 6 von 12 | Szenarien 01 und 06 |
| Keine der vier Einstellungen erhöhte die Zahl der erkannten Mutanten | Gemessen | Szenarien 01 bis 05 |
| Alle vier Wege ändern Ausschlüsse, Zielklassen oder Operatoren | Gemessen: die Aufrufe der Läufe | Szenarien 02 bis 05 |
| Ausschluss und kleinerer Umfang können die Anzahl nicht erhöhen | Hergeleitet: Sie nehmen Mutanten weg; gemessen blieb sie beim Ausschluss gleich | Szenario 02 |
| Bei fester Konfiguration steigt die Anzahl nur, wenn Tests mehr erkennen | Hergeleitet; dass dafür ein geschärfter Test genügt, ist in Kapitel 9 gemessen | Kapitel 9 |
| Gleicher Umfang als Bedingung für einen Vergleich: Die Messung des Kapitels zeigt es | Hergeleitet aus Szenario 03; für die Operatoren ist es in Kapitel 2 gemessen, für die Ausschlüsse in Kapitel 9, beides von dort übernommen | Szenario 03, Kapitel 2, Kapitel 9 |
| Die Zahl steigt, ohne dass ein Test besser werden muss | Erwartung, gestützt auf die Läufe 01 bis 05 | |
| „27 bis 100“, „73 Punkte“, „42 Prozentpunkte“, „1.200 in einem halben Jahr“ | Gerechnet aus den gemessenen Werten und den Zahlen der Aufgabe | |
| Ein Wechsel der Operatoren oder ein Ausschluss steht im Diff; die Vergleichsdatei kann nicht schrumpfen, ohne dass es im Diff steht | Folgt daraus, dass Datei und Konfiguration im Repository liegen; nicht gemessen | Kapitel 8 |
| Wird eine Kennzahl zum Ziel, liegt der billigste Weg zu ihr nahe | Einschätzung, angelehnt an Goodharts Gesetz; Kapitel 1 belegt dessen Herkunft und Wortlaut | Kapitel 1 |
| Die Vergleichsdatei wächst nur, wenn ein Pull Request sie neu schreibt; sie heißt in Kapitel 8 `mutation-baseline.txt`, in Kapitel 9 `legacy-baseline.txt` | Aus Kapitel 8 und 9 übernommen | |
| Gezählt werden die Zeilen mit Mutanten, nicht die Kommentarzeilen, die mutation-ratchet 1.3.0 vor jede Klasse schreibt | Aus Kapitel 8 übernommen, dort gemessen | Kapitel 8 |
| Zwischen zwei Teams sind selten alle Bedingungen erfüllt; ein Team mit viel generiertem Code schließt mehr aus | Einschätzung | |
| Nach einer Zielvereinbarung wählt jedes Team die Einstellungen, die es oben stehen lassen | Erwartung, nicht gemessen | |
| Vergleichbar bei gleichem Werkzeug, gleicher Version, gleichen Operatoren, gleichen Ausschlüssen und gleichem Umfang | Aus Kapitel 2 übernommen | |
| Mit `STRONGER` töteten dieselben Tests vier statt drei Mutanten | Aus Kapitel 2 übernommen | |
| Ausschlüsse für generierten Code und reine Datenklassen | Aus Kapitel 5 übernommen | |
| „Hat keine Tests“ ist kein Grund für einen Ausschluss | Aus Kapitel 9 übernommen | |
| Eines von vier echten Projekten lässt zusätzlich `STRONGER` laufen, die Zeilen der Tabelle sind nicht vergleichbar | Aus Kapitel 8 übernommen | |
| Der Score als Schwelle knapp unter dem Stand | Aus Kapitel 8 übernommen | |
| 100 Prozent Zeilenabdeckung neben 75 Prozent getöteten Mutanten | Aus Kapitel 1 übernommen | |
| `LateFee`: volle Zeilenabdeckung, drei von vier Mutanten überleben; drei neue Zeilen nach der Verbesserung | Aus Kapitel 9 übernommen | |
| Die verschobene Grenze, die falsche Rechnung, die fehlende Gebühr | Hergeleitet aus den drei Mutanten von `LateFee` | Kapitel 9 |
| 1.347 Mutanten, ein bis zweieinhalb Minuten je nach Maschine und Zahl der Threads | Aus Kapitel 7 übernommen: einzelne Läufe von 72 bis 146 Sekunden | Kapitel 7 |
| Im Pull Request läuft nur das Geänderte; niemand wartet am Schreibtisch darauf | Der erste Teil aus Kapitel 8 und 9 übernommen; der zweite folgt daraus, dass der Lauf in der Pipeline liegt, und ist nicht gemessen | |
| Einfrieren bei 33 Prozent mit einem Aufruf und einer Datei; ein Aufräumprojekt vorab ist nicht nötig | Das Einfrieren aus Kapitel 9 übernommen, der zweite Teil folgt daraus | |
| Arbeitszeit ist der größere Teil der Rechnung; Einrichtung, erste Auswertung, laufender Betrieb | Erfahrungswert aus Kapitel 3, keine Messung | |
| Keinen fehlenden Code, keine falsch verstandene Anforderung; ein hoher Wert heißt nicht fehlerfrei | Aus Kapitel 3 übernommen | |
| Googles Auswertung über sechs Jahre und 15 Millionen Mutanten | Aus Kapitel 3 übernommen, dort belegt | |
| Der Fahrplan und die Absprache für alte Klassen | Aus Kapitel 9 übernommen | |
| Die vier Kennzahlen und ihre Einordnung, der Bericht je Team und Quartal | Empfehlung | |
| Die Sätze „So sagst du es“ und „Was du nicht sagst“, die eine Seite, die drei Schritte für das Team | Empfehlung | |
| „Das stärkste Argument“ | Einschätzung | |
| Das Gespräch mit den fünf Fragen, die 85 Prozent Abdeckung in der ersten Frage, das Projekt im Mutanten des Kapitels | Erfunden | Aufgabe, keine Tatsachenbehauptung |

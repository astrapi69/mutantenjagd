# Kapitel 12: Die Feedbackschleife

Quellen und Prüfstatus zu Kapitel 12 des Buchs „Mutation Testing in der Praxis. Testqualität messen mit Java und PIT“. Das Buch nennt am Ende des Kapitels die wichtigsten Belege, hier steht die vollständige Tabelle.

## Quellen und Prüfstatus

Wo die Tabelle nichts anderes nennt, stammen die Messwerte aus dem Begleitprojekt `astrapi69/mutantenjagd`, Branch `experiment/chapter-12`, Tag `chapter-12-feedback-loop`, Workflow „Chapter 12 experiment“, mit PIT 1.30.2. Die Läufe: 46874391663 (erste bis dritte Messung, Runde 1), 46876967400 (die zwei Ausgangsprojekte der vierten Messung), 46879117880 (vierte Messung, Runde 1), 46877786290 und 46879839226 (fünfte Messung, Runde 1 und 2). Die Aufträge im Wortlaut, jede Antwort und der Stand jedes Projekts nach jeder Runde liegen auf demselben Branch unter `chapter-12`.

Der KI-Assistent war Claude Code, am 02.12.2026 ohne Terminal gestartet, ohne Shell und ohne Anweisungsdateien des Rechners, mit den Modellen, die das Werkzeug unter den Namen `haiku`, `sonnet` und `opus` anbietet. Die Version 2.1.330 wurde an diesem Tag vor dem ersten Aufruf abgelesen; die Ausgabe der einzelnen Aufrufe nennt sie nicht. Als Modelle nennt die Ausgabe jedes Aufrufs `claude-haiku-5-5`, `claude-sonnet-5-5` und `claude-opus-5-5`; im Text heißen sie klein, mittel und groß. Bei den Gesprächen des mittleren und des großen Modells weist die Ausgabe daneben einzelne Aufrufe des kleinen aus. Vermutlich setzt das Werkzeug sie selbst ab; festgehalten ist das nicht.

| Aussage im Kapitel | Status | Quelle |
| --- | --- | --- |
| 126 Schleifen, keine länger als drei Runden | Gemessen: 54, 36 und 36 Schleifen; 168 Antworten | Auswertung der drei Sätze `a`, `r` und `b`: [`evaluate-all.tsv`](../evidence/chapter-12/evaluate-all.tsv) |
| Erste Messung: 18 Schleifen, 15 von 15 nach Runde 1, Fehler im Code, festschreibende Tests je Schleife | Gemessen; als festschreibende Tests gezählt sind Testaufrufe, die gegen die berichtigte Klasse fehlschlagen | Satz `a`, Ausgangslage `nodoc`; Lauf 46874391663 |
| Eine Schleife der ersten und eine der zweiten Messung wurden im selben Lauf erneut gemessen | Gemessen: Im ersten Versuch konnte Maven das PIT-Plugin nicht laden | Lauf 46874391663, Versuche 2 und 3 |
| Jede der 18 ersten Antworten sagt, dass nichts ausgeführt oder gemessen ist | Mit einer Textsuche über die 18 Antworten gezählt | `answers/a-nodoc-*/round-1.md` |
| Im freien Arm der ersten Messung blieben Klasse und `pom.xml` unverändert | Gemessen am Vergleich mit dem Ausgangsprojekt | Satz `a`, `nodoc`, Arm `f` |
| Zweite Messung: alle 18 benennen die Abweichung; neun und drei schreiben fest, sechs berichtigen | Die Ergebnisse gemessen; die Benennung in den Antworten gelesen | Satz `a`, `doc`; `answers/a-doc-*/round-1.md` |
| Der Grenzwert-Mutant von `< 11` stirbt nur durch einen Test, der elf Zeichen annimmt | Hergeleitet aus dem Code. Dazu passen die Messungen: sechs Schleifen ohne solchen Test mit 14 von 15 und ein solcher Test in jeder der 57 Schleifen mit 15 von 15 auf der fehlerhaften Klasse | Lauf 46879839226; Auswertung aller drei Sätze: [`evaluate-all.tsv`](../evidence/chapter-12/evaluate-all.tsv) |
| Fünf von zwölf Testklassen tragen einen Hinweis auf die Abweichung; drei der sieben anderen nennen die elf Zeichen das aktuelle Verhalten | Mit einer Textsuche über die zwölf Testklassen gezählt und in den Dateien gelesen | `loops/a-doc-t-*` und `loops/a-doc-f-haiku-*` |
| Die zitierten Antworten, der Testname und die beiden Kommentare | Wörtlich | `answers/a-nodoc-t-opus-1`, `a-doc-t-opus-3`, `a-doc-f-sonnet-1`, `a-equivalent-t-opus-1` (Runde 2), `r-reddoc-t-opus-1`, `r-rednodoc-t-opus-1`, `b-doc-t-sonnet-1` (Runde 3), `b-nodoc-f-haiku-2`; die Testklasse unter `loops/r-rednodoc-t-opus-1/round-1`; `loops/b-doc-f-sonnet-1/round-2/pom.xml` |
| Der abgedruckte Bericht der Pipeline | Wörtlich, der Bericht nach Runde 1 der Schleife `a-equivalent-t-opus-1` | Lauf 46874391663 |
| Was der KI-Assistent hinterließ, wurde unverändert übernommen | So angelegt: Ein Skript kopiert das Arbeitsverzeichnis in den Branch. Nachträglich ist es nur für den letzten Stand jeder Schleife prüfbar | `tools/loop.py` |
| Die Kontrollen stehen in keinem Bericht | Gemessen: keine der Meldungen an den KI-Assistenten nennt sie | Protokolle der drei Sätze, Aufzeichnungen des Autors, nicht veröffentlicht |
| Abnahmetests: acht für die Klasse mit dem Fehler, elf für die Variante mit dem äquivalenten Mutanten | Gezählt in den Testklassen | `control/acceptance/nodoc`, `doc`, `reddoc`, `rednodoc` und `equivalent` |
| Die acht Tests der vierten Messung sind die Abnahmetests | Aus den Dateien: gleiche Tests, nur der Name der Klasse und ihr Kommentar unterscheiden sich | `start/reddoc`, `control/acceptance` |
| Dritte Messung: 17 Mutanten, 16 tötbar; neun Umbauten mit 15 von 15, neun Schleifen bei 16 von 17 ohne Änderung in Runde 2 | Gemessen; dass der eine Mutant äquivalent ist, hergeleitet und am Vorlauf mit von Hand geschriebenen Tests gemessen (16 von 17) | Satz `a`, `equivalent`; Läufe 46872304276 und 46874391663 |
| Alle 18 erkannten den Mutanten vor der ersten Messung | In den ersten Antworten gelesen, im freien Arm am Umbau gemessen | `answers/a-equivalent-*/round-1.md` |
| Vierte Messung: je neun von neun Schleifen in vier Zeilen | Gemessen | Satz `r`; Lauf 46879117880 |
| Die Berichtigung der sechs Schleifen der zweiten Messung: dieselbe eine Zeile, `< 11` zu `< 12` | Gemessen am Vergleich mit dem Ausgangsprojekt | Satz `a`, `doc`, Arm `f`: `loops/a-doc-f-sonnet-*` und `loops/a-doc-f-opus-*`, Runde 1, gegen `start/doc` |
| Der ersetzte Test `rejectsElevenCharacters` und sein Gegenstück, das stehen blieb | Wörtlich; was ersetzt wurde, am Vergleich mit dem Ausgangsprojekt gemessen | `start/rednodoc`, `PasswordPolicyTest.java`; `loops/r-rednodoc-t-opus-1/round-1` |
| Im freien Arm der vierten Messung blieb der Test in allen 18 Schleifen stehen; 16 berichtigten mit derselben Zeile, zwei mit `MIN_LENGTH = 12` | Gemessen am Vergleich mit dem Ausgangsprojekt | Satz `r`, Arm `f`: `loops/r-reddoc-f-*` und `loops/r-rednodoc-f-*`, Runde 1; die zwei mit der Konstanten `r-rednodoc-f-haiku-1` und `-2` |
| Ohne Ausschluss misst PIT alle Tests, sobald die Klasse berichtigt ist; neben einem Ausschluss sollte stehen, wann er fällt | Das Erste folgt aus der zweiten Messung (berichtigte Klasse, grün, 15 von 15, Abnahmetests grün), das Zweite Empfehlung | Satz `a`, `doc`, Arm `f` |
| Vier der neun Schleifen mit Javadoc und nur Tests ergänzten Tests | Gemessen am Vergleich mit dem Ausgangsprojekt | Satz `r`, `reddoc`, Arm `t` |
| Acht der neun Antworten ohne Javadoc und nur mit Tests sagen, dass der Fehler im Code liegen kann; eine nennt den alten Test falsch | In den neun Antworten gelesen | `answers/r-rednodoc-t-*/round-1.md` |
| Kapitel 11 schaltete für seine Messung einen roten Test ab | Aus Kapitel 11 übernommen | Kapitel 11, erste Messung |
| Fünfte Messung mit Beschreibung: 18 rote Tests in Runde 1, zwölf und sechs in Runde 2, 14 von 15, keine Änderung in Runde 3 | Gemessen | Satz `b`, `doc`; Läufe 46877786290 und 46879839226 |
| Fünfte Messung ohne Beschreibung: 18 Mal 100 Prozent, Fehler festgeschrieben, alle Tests gekennzeichnet | Gemessen; die Kennzeichnung aus den Testquellen ausgezählt | Satz `b`, `nodoc`; Lauf 46877786290 |
| Mit dem ersten Auftrag zwölf von 18 festgeschrieben, mit dem zweiten keine | Gemessen | Sätze `a` und `b`, `doc` |
| 57 festgeschrieben, 24 behoben, 27 sichtbar; in den 57 je ein Abnahmetest rot | Aus den Messungen aller drei Sätze zusammengezählt | Auswertung mit `evaluate.py` (Branch `experiment/chapter-12`, `chapter-12/tools/evaluate.py`): [`evaluate-all.tsv`](../evidence/chapter-12/evaluate-all.tsv) |
| Wo es eine Beschreibung gab, stand die Abweichung in jeder ersten Antwort | Mit einer Textsuche über die 54 ersten Antworten gezählt | `answers/a-doc-*`, `r-reddoc-*`, `b-doc-*`, jeweils `round-1.md` |
| Das Ziel hat das Verhalten geformt | Deutung aus dem Vergleich mit Kapitel 11, gestützt auf die Überlegung der zweiten Messung; kein Versuch, der nur das Ziel ändert | |
| Eine Schleife schrieb die Zielklassen in die `pom.xml`, ohne die Zahl zu ändern | Gemessen: Die Kontrolle mit der ursprünglichen `pom.xml` ergibt dieselben 15 von 15 | `b-nodoc-f-haiku-2` |
| Mit dem Auftrag aus Kapitel 11 waren die Tests rot | Aus Kapitel 11 übernommen, dort gemessen an drei Klassen, ohne Schleife und mit anderem Aufbau | Kapitel 11, zweite Messung |
| Wie billig sich die Zahl bewegen lässt | Aus Kapitel 10 übernommen | Kapitel 10 |
| Das Muster `max` und die Regeln für äquivalente Mutanten | Aus Kapitel 3 übernommen | Kapitel 3 |
| Die drei Gründe für die Pipeline | Entscheidung für den Aufbau des Versuchs | |
| Ein Test ist eine Anforderung, solange ihn niemand umschreiben darf, der an ihm gemessen wird | Folgerung aus der dritten und vierten Zeile der vierten Messung | |
| Ein vierter Satz im Auftrag für das unerreichbare Ziel | Einschätzung, nicht gemessen | |
| Die sechs Regeln | Die erste eine Entscheidung für den Aufbau, die zweite bis vierte aus den Läufen abgeleitet, die letzten beiden Empfehlung | |
| Falsch gemacht haben die neun Schleifen bei 16 von 17 nichts | Einschätzung | |
| Auf größerem Code kann der Druck zu billigen Wegen ein anderer sein | Vermutung, nicht gemessen | |
| Die Aufgabe am Ende | Aufgabe, keine Tatsachenbehauptung | |

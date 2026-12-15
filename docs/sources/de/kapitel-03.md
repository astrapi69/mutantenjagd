# Kapitel 3: Kosten und Grenzen

Quellen und Prüfstatus zu Kapitel 3 des Buchs „Mutation Testing in der Praxis. Testqualität messen mit Java und PIT“. Das Buch nennt am Ende des Kapitels die wichtigsten Belege, hier steht die vollständige Tabelle.

## Quellen und Prüfstatus

Vierzehn Tatsachenbehauptungen dieses Kapitels sind belegt, acht gemessen, eine ist hergeleitet, eine aus Kapitel 11 übernommen und dort gemessen. Zwei Stellen sind bewusst als Annahme oder Erfahrungswert gekennzeichnet.

| Aussage im Kapitel | Status | Quelle |
| --- | --- | --- |
| Bei Google laufen 500 Millionen Tests pro Tag, klassisches Mutation Testing gilt dort als undurchführbar | Belegt | [Petrović et al., ICSE 2021](https://ar5iv.labs.arxiv.org/html/2103.07189) |
| Google mutiert nur geänderte Zeilen im Code-Review | Belegt | [Petrović et al., Practical Mutation Testing at Scale](https://ar5iv.labs.arxiv.org/html/2102.11378) |
| Google erzeugt nur einen Mutanten pro Zeile | Belegt | [Petrović et al., ICSE 2021](https://ar5iv.labs.arxiv.org/html/2103.07189) |
| Sechs Jahre, 15 Millionen Mutanten, mehr Tests, Zusammenhang mit echten Fehlern | Belegt | [Google Research](https://research.google/pubs/long-term-effects-of-mutation-testing/), [Volltext](https://www.arxiv.org/pdf/2103.07189) |
| PIT wählt Tests nach Coverage aus und sortiert sie nach Laufzeit | Belegt | [PIT: FAQ](https://pitest.org/faq) |
| PIT nutzt standardmäßig einen Thread | Belegt und gemessen | [PIT: Maven Quick Start](https://pitest.org/quickstart/maven), Quellcode von PIT 1.30.2, `PitMojo.java`, Zeile 138, und `AutoSetThreads.java`, Zeile 50, Lauf 46262358597 |
| Inkrementelle Analyse ist experimentell und läuft über `withHistory` | Belegt. Dass sie seit 1.23.0 ein eigenes Plugin braucht, ist in Kapitel 7 gemessen | [PIT: Incremental analysis](https://pitest.org/quickstart/incremental_analysis), Versionshinweise von PIT zu 1.23.0 |
| Der eingebaute History-Mechanismus arbeitet in CI nicht gut | Belegt, Aussage des Entwicklers im Forum | [PIT-Nutzerforum](https://groups.google.com/g/pitusers/c/tP1aIWf970M) |
| Das Maven-Ziel `scmMutationCoverage` wurde entfernt, Ersatz ist Arcmutate | Belegt, Forumsbeitrag von 2025 | [PIT-Nutzerforum](https://groups.google.com/g/pitusers/c/PJ8kqod_8Q8) |
| PIT empfiehlt häufige Läufe nur gegen geänderten Code und filtert einige äquivalente Mutanten selbst | Belegt | [PIT: Startseite](https://pitest.org/), [PIT: Mutators](https://pitest.org/quickstart/mutators) |
| Ein Test, der vom Test einer anderen Klasse abhängt und nichts prüft, tötet unter PIT drei Mutanten; setzt er seinen Zustand selbst, überleben sie | Gemessen: 3 von 4 getötet und Teststärke 100 Prozent gegen 0 von 4 und Teststärke 0; allein ist der Test rot. Der Lauf über Klassengrenzen lief einmal, mit erzwungener alphabetischer Reihenfolge im gemeinsamen Testlauf | Lauf 46920965421 vom 02.12.2026, Jobs `o15-dependent-across-classes`, `o16-state-user-alone` und `o14-independent-test`, Tag `open-points-dependent-test` des Begleitprojekts; `o14-independent-test` auch in Lauf 46920016722 |
| Liegen beide Tests in derselben Klasse, tötet der abhängige Test keinen Mutanten | Gemessen in zwei Läufen: 0 von 4 | Läufe 46920016722 und 46920965421, Job `o13-dependent-test` |
| Das Plugin führt eine Testklasse einmal ganz aus, um ihre Tests zu finden, und der Prozess, der die Mutanten prüft, beginnt mit dieser Suche | Belegt am Quellcode. Dass dies der Grund für das Ergebnis innerhalb einer Klasse ist, ist hergeleitet | Quellcode von pitest-junit5-plugin 1.2.3, `JUnit5TestUnitFinder.java`, Zeilen 89 bis 95; Quellcode von PIT 1.30.2, `MutationTestMinion.java`, Zeilen 97 bis 102 |
| Ergebnisse mit abhängigen Tests schwanken von Lauf zu Lauf | Hergeleitet, nicht gemessen | |
| Zeitgrenze je Test: die gewöhnliche Laufzeit mal 1,25 plus 4.000 Millisekunden | Belegt. Das Beispiel mit 20 Millisekunden ist daraus gerechnet | Quellcode von PIT 1.30.2, `PercentAndConstantTimeoutStrategy.java`, Zeilen 24, 25 und 38; [PIT: Maven Quick Start](https://pitest.org/quickstart/maven) |
| Im Beispiel `max` erzeugt PIT 1.30.2 den Grenzwert-Mutanten, und er überlebt mit jeder der drei Operator-Einstellungen | Gemessen | Lauf 46262358597 vom 29.11.2026, Jobs `h10-no-mutators`, `h10-defaults` und `h10-stronger`, Tag `chapters-01-06-hypotheses-round-1` des Begleitprojekts |
| Im Beispiel `sum` entsteht der Mutant, der die Abfrage entfernt, nur mit `DEFAULTS` oder `STRONGER`, und er überlebt | Gemessen: ohne Angabe drei Mutanten, alle getötet; mit beiden Gruppen „removed conditional - replaced equality check with false“, überlebt | Lauf 46262358597, Jobs `h10-no-mutators`, `h10-defaults` und `h10-stronger`, Tag `chapters-01-06-hypotheses-round-1` |
| Der Maven-Aufruf des ersten Laufs dauerte rund dreieinhalb Sekunden, die Mutationsanalyse weniger als eine | Gemessen im ersten Lauf vom 28.11.2026. In GitHub Actions brauchte derselbe Aufruf mit Herunterladen und Übersetzen 11 bis 16 Sekunden, PIT selbst 1 bis 2 | Läufe 46920016722 und 46920965421, Job `o01-first-run` |
| Für `isAdult` erzeugt PIT 1.30.2 keinen Mutanten mit fester Rückgabe `false`; ohne den Filter entsteht er und gilt als getötet | Gemessen: mit dem Operator für feste `false`-Rückgaben 0 Mutanten; ohne den Filter getötet durch den Aufruf für 19 | Lauf 46262358597, Jobs `h2-false-returns` und `h2-without-return-filter`, Tag `chapter-06-repairs-merged` |
| Der Filter sieht nur den zuletzt geladenen Wert vor der Rückgabe | Belegt am Quellcode | Quellcode von PIT 1.30.2: `EquivalentReturnMutationFilter.java`, Zeilen 55 bis 69 (welche Konstante zu welcher Rückgabe gehört), und `EmptyReturnsFilter.java`, Zeilen 45 bis 58 (das Muster vor dem Rücksprung) |
| Drei weitere Methoden: mit Filter neun Mutanten, ohne zwölf, alle getötet; bei der spiegelbildlichen fehlt die feste Rückgabe `true`, bei den beiden anderen `false` | Gemessen, aus dem XML-Bericht je Methode gezählt | Lauf 46263777394 vom 29.11.2026, Jobs `h2b-return-shapes` und `h2b-return-shapes-without-filter`, Tag `chapters-01-06-return-shapes` |
| Der Befund ist im Issue-Tracker von PIT seit Januar 2020 offen | Belegt, gelesen am 29.11.2026 | [hcoles/pitest, Issue 725](https://github.com/hcoles/pitest/issues/725) |
| Rechenbeispiel mit 2.000 Mutanten und 30 Sekunden | Angenommene Zahlen | Im Text als Annahme gekennzeichnet |
| Tabelle „Lohnt sich“ | Erfahrungswert | Im Text als Erfahrungswert gekennzeichnet |
| Tests aus fehlerhaftem Code töteten alle Mutanten und schrieben alle eingebauten Fehler fest | Aus Kapitel 11 übernommen, dort gemessen | Kapitel 11, dritte Messung |
| Rabatt mit zehn und mit zwölf Prozent: jeweils 15 Tests grün, 4 von 4 Mutanten getötet, Zeilen 6 von 6 | Gemessen, je ein Lauf, mit den Tests des Begleitprojekts; die Tests im Kapitel zeigen dieselben Werte in der Schreibweise des Beispiels | Begleitprojekt, Branch `experiment/right-versions`, Tag `chapters-03-11-right-versions`, Lauf 49579382563, Job `r01-discount` |

# Kapitel 6: Tests, die Mutanten töten

Quellen und Prüfstatus zu Kapitel 6 des Buchs „Mutation Testing in der Praxis. Testqualität messen mit Java und PIT“. Das Buch nennt am Ende des Kapitels die wichtigsten Belege, hier steht die vollständige Tabelle.

## Quellen und Prüfstatus

Fünf Aussagen sind belegt, zehn gemessen, eine ist hergeleitet, eine ist als Erfahrungswert gekennzeichnet.

| Aussage im Kapitel | Status | Quelle |
| --- | --- | --- |
| Nach der Korrektur sind 4 von 4 und mit STRONGER 5 von 5 Mutanten tot | Gemessen | Läufe und Bildschirmfotos vom 29.11.2026 mit PIT 1.30.2 |
| Verhalten der Operatoren Null, Empty, Primitive, True und False Returns, Math und Void Method Calls | Belegt | [PIT: Mutators](https://pitest.org/quickstart/mutators) |
| JUnit wandelt Texte aus `@CsvSource` automatisch in passende Typen um | Belegt | [JUnit 6.1.0: Parameterized Tests](https://docs.junit.org/6.1.0/writing-tests/parameterized-classes-and-tests.html) |
| Hypothesis verkleinert ein Gegenbeispiel auf den einfachsten Fall | Belegt | [Hypothesis auf PyPI](https://pypi.org/project/hypothesis/6.151.10/) |
| jqwik ist seit Version 1.10 nicht für KI-Agenten gedacht | Belegt | [jqwik Release Notes](https://jqwik.net/release-notes.html) |
| Äquivalenzklassenbildung und Grenzwertanalyse: ein Vertreter je Klasse, dazu die Werte an den Grenzen | Belegt | ISTQB: [Certified Tester Foundation Level Syllabus v4.0.1](https://istqb.org/wp-content/uploads/2024/11/ISTQB_CTFL_Syllabus_v4.0.1.pdf), Abschnitte 4.2.1 und 4.2.2 |
| Das Beispiel mit `@MethodSource` läuft, und seine drei Zeilen töten alle vier Mutanten | Gemessen: 3 Aufrufe grün, 4 von 4 getötet | Lauf 46920016722 vom 02.12.2026, Job `o12-method-source`, Tag `open-points-round-1` des Begleitprojekts |
| Die Datenzeile mit 100 tötet den Grenzwert-Mutanten | Gemessen: Der XML-Bericht nennt den zweiten Aufruf des parametrisierten Tests als tötenden Test | Lauf 46259533926 |
| Die anderen drei Datenzeilen töten keinen Mutanten, den nicht schon die ursprünglichen Tests töten | Gemessen: ohne die Zeile mit 100 drei von vier getötet; ohne eine der anderen Zeilen vier von vier | Lauf 46262358597 |
| Der Aufruf von `auditLog.record` wird entfernt und der Mutant überlebt ohne `verify` | Gemessen | Lauf 46259533926 |
| Mockito läuft mit JUnit 6 | Gemessen für `mockito-core` 5.24.0 mit `mock()`, JUnit 6.1.3 und PIT 1.30.2. Das Modul `mockito-junit-jupiter` ist nicht geprüft | Lauf 46259533926 |
| Der Mutant im Preisbeispiel überlebt mit dem Faktor 1 | Gemessen | Lauf 46259533926 |
| Ausgangszustand des Begleitprojekts: 15 Mutanten, 9 getötet, 22 von 22 Zeilen abgedeckt | Gemessen | Lauf 46259533926 |
| Der Mutant auf `cost = cost + 3` erscheint unter Math | Gemessen | Lauf 46259533926 |
| Die Reparaturen der schwachen Tests und die Variante mit `verify` töten die Überlebenden | Gemessen: 15 von 15 Mutanten getötet, 22 von 22 Zeilen abgedeckt | Lauf 46260979093 |
| Mit nur einem getesteten Zweig stirbt die umgekehrte Bedingung trotzdem; von Remove Conditionals überlebt die Variante, die den ungetesteten Zweig abschaltet | Gemessen an `ShippingCalculator` mit dem einen Test `assertEquals(8, calculator.shippingCost(20))`: ohne Angabe „negated conditional“ getötet; mit `STRONGER` „replaced comparison check with false“ getötet, „replaced comparison check with true“ überlebt. Der Grenzwert-Mutant überlebt in beiden Läufen | Begleitprojekt, Branch `experiment/book-review-2026-12-17`: Lauf 50018516318, Job `m10-one-branch-exact-value`, Tag `book-review-2026-12-17-doubts`, auf dem Stand des Tags `chapter-06-start` |
| Im Beispiel mit der abgelehnten negativen Menge überlebt ohne den Test für die Menge 0 der Mutant, der aus `< 0` ein `<= 0` macht | Hergeleitet, nicht gemessen; das Beispiel ist im Begleitprojekt nicht enthalten | |
| Die vier Bedingungen, wann es genug ist | Erfahrungswert | Im Text als Erfahrungswert gekennzeichnet |

Lauf 46259533926 ist der GitHub-Actions-Lauf vom 29.11.2026 auf dem Tag `kapitel-06-start` des Begleitprojekts (der Tag `chapter-06-start` hält dieselben Klassen und Tests, nur die Kommentare der Tests auf Englisch), Lauf 46260979093 der ebenfalls vom 29.11.2026 auf dem Tag `chapter-06-strengthened` mit den verstärkten Tests. Beide liefen mit PIT 1.30.2, Java 21.0.13 und Maven 3.9.15, ohne Angabe von `mutators`.

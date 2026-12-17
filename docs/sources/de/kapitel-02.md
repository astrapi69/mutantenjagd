# Kapitel 2: Was Mutation Testing ist

Quellen und Prüfstatus zu Kapitel 2 des Buchs „Mutation Testing in der Praxis. Testqualität messen mit Java und PIT“. Das Buch nennt am Ende des Kapitels die wichtigsten Belege, hier steht die vollständige Tabelle.

## Quellen und Prüfstatus

Neunzehn Aussagen dieses Kapitels sind belegt, vier gemessen, eine ist hergeleitet, eine ist eine Einschätzung. Wo der Text nach der Prüfung korrigiert wurde, steht es in der Zeile.

| Aussage im Kapitel | Status | Quelle |
| --- | --- | --- |
| Ein Mutant stirbt nur, wenn die Stelle erreicht wird, der Zustand abweicht und der Test das Ergebnis prüft | Belegt. Papadakis et al. (2019) nennen vier Bedingungen und trennen das Fortpflanzen bis zur Ausgabe vom Prüfen durch den Test; das Kapitel fasst beide in der dritten Regel zusammen | Papadakis et al.: Mutation Testing Advances: An Analysis and Survey, Advances in Computers, 2019, Abschnitt 4 der [Vorabfassung](https://mutationtesting.uni.lu/survey.pdf), [doi:10.1016/bs.adcom.2018.03.015](https://doi.org/10.1016/bs.adcom.2018.03.015) |
| PIT führt gegen einen Mutanten nur die Tests aus, die die veränderte Zeile abdecken | Belegt | [PIT: FAQ](https://pitest.org/faq) |
| Standard-Operatoren von PIT: Conditionals Boundary, Increments, Invert Negatives, Math, Negate Conditionals, Void Method Calls und die Return-Mutatoren | Belegt | [PIT: Mutators](https://pitest.org/quickstart/mutators) |
| Remove Conditionals ist in PIT nicht standardmäßig aktiv | Belegt, Text korrigiert | [PIT: Mutators](https://pitest.org/quickstart/mutators) |
| Der Increments-Operator gilt nur für lokale Variablen, der Math-Operator für Ganzzahl- und Gleitkomma-Arithmetik | Belegt | [PIT: Mutators](https://pitest.org/quickstart/mutators) |
| Zahlenkonstanten und Aufrufe von Methoden mit Rückgabewert bleiben in der Standardeinstellung unverändert | Belegt | Quellcode von PIT 1.30.2, `Mutator.java`, Zeilen 82 bis 98: Die Liste ohne Angabe enthält weder `INLINE_CONSTS` noch `NON_VOID_METHOD_CALLS` |
| Aufrufe der gängigen Logging-Bibliotheken spart PIT aus | Belegt | Quellcode von PIT 1.30.2, `LoggingCallsFilterFactory.java`, Zeilen 22 bis 24 (der Filter `FLOGCALL` ist ohne Angabe eingeschaltet), und `ReportOptions.java`, Zeilen 71 bis 78 (sechs Pakete) |
| Mutation Score ist die Zahl der getöteten Mutanten geteilt durch alle Mutanten | Belegt und gemessen: So rechnet PIT, 3 von 4 ergeben 75 Prozent. Ein Teil der Literatur teilt nur durch die nicht äquivalenten Mutanten | Papadakis et al. 2019, Abschnitt 2; Jia, Harman: An Analysis and Survey of the Development of Mutation Testing, IEEE Transactions on Software Engineering 37(5), 2011, Abschnitte I und II.B, [doi:10.1109/TSE.2010.62](https://doi.org/10.1109/TSE.2010.62); Lauf 46920016722 vom 02.12.2026, Job `o01-first-run` |
| Competent Programmer Hypothesis und Coupling Effect; beide gehen auf die Arbeit von 1978 zurück | Belegt | Jia, Harman 2011, Abschnitt II.A |
| Lipton 1971, DeMillo, Lipton und Sayward 1978 | Belegt. Der Aufsatz von 1978 ist über seinen bibliografischen Eintrag belegt, nicht im Volltext gelesen | Jia, Harman 2011, Abschnitt I; DeMillo, Lipton, Sayward: Hints on Test Data Selection, Computer 11(4), 1978, [doi:10.1109/C-M.1978.218136](https://doi.org/10.1109/C-M.1978.218136) |
| Äquivalente Mutanten sind ein Hindernis für die breite Anwendung, und alle automatisch zu erkennen ist unmöglich | Belegt | Jia, Harman 2011 |
| Starke und schwache Mutation; schwache spart Aufwand und sagt weniger aus | Belegt | Jia, Harman 2011; Papadakis et al. 2019 |
| In PIT gilt ein Mutant als getötet, wenn ein Test fehlschlägt | Belegt. Dass dies der starken Mutation am nächsten kommt, ist die Einordnung des Kapitels, nicht der Seite | [PIT: Startseite](https://pitest.org/) |
| Mutanten erster und höherer Ordnung; die meisten Werkzeuge arbeiten mit Mutanten erster Ordnung | Belegt. Für PIT aus dem Bericht abgelesen: Jeder Eintrag nennt einen Operator und eine Stelle | Jia, Harman 2011; Papadakis et al. 2019 |
| Die Zahl der Kombinationen wächst stark, die Zuordnung geht verloren, Mutanten erster Ordnung bleiben das Mittel der Wahl | Einschätzung. Die Literatur berichtet auch von Vorteilen höherer Ordnung | Papadakis et al. 2019 |
| Fuzzing arbeitet mit unerwarteten und verformten Eingaben und sucht Fehler und Sicherheitslücken | Belegt | [OWASP: Fuzzing](https://owasp.org/www-community/Fuzzing) |
| Chaos Engineering prüft, ob ein System Störungen im Betrieb standhält, etwa abstürzende Server und abgerissene Netzverbindungen | Belegt | [Principles of Chaos Engineering](https://principlesofchaos.org/) |
| Fuzzing, Fault Injection und Chaos Engineering prüfen nicht die Tests | Hergeleitet aus den Definitionen | |
| Am ersten Beispiel: vier Mutanten, drei getötet, fünf Testläufe | Gemessen | Lauf 46920016722 vom 02.12.2026, Job `o01-first-run`, Tag `chapter-01-start` des Begleitprojekts |
| Mit der Gruppe STRONGER: fünf Mutanten, vier getötet, 80 Prozent | Gemessen in der Konfiguration der dritten Stufe aus Kapitel 4, die außer STRONGER nur Umfang, Threads, Berichtsformate und einen Ausschluss festlegt, der hier keine Klasse trifft | Lauf 46920016722, Job `o07-stage-3`, Tag `chapter-01-start` |
| Der Technology Radar von Thoughtworks führt Mutation Testing seit November 2026 unter „Adopt“ und begründet das mit KI-generierten Tests | Belegt, gelesen am 02.12.2026 | [Thoughtworks Technology Radar](https://www.thoughtworks.com/de-de/radar/techniques/mutation-testing) |
| `AgeCheck` mit den Tests für 30 und 10: drei Mutanten, der Grenzwert-Mutant überlebt; den vierten entfernt der Filter `FRETEQUIV` | Gemessen | Lauf 46920016722, Job `o08-control-whole-project`, Tag `kapitel-06-start`; zum Filter Lauf 46262358597, Jobs `h2-false-returns` und `h2-without-return-filter`; mit denselben zwei Tests ohne den Filter (vier Mutanten, der vierte getötet) Lauf 50001500103, Job `m3-age-check-without-filter`, Tag `chapter-06-start` |
| Teststärke ist die Zahl der getöteten Mutanten geteilt durch die abgedeckten Mutanten | Belegt: erkannte Mutanten geteilt durch Mutanten mit Abdeckung | Quellcode von PIT 1.30.2, `MutationStatistics.java`, Zeilen 126 bis 128, und `ScorePrecursor.java`, Zeilen 34 bis 42 |
| Ein Timeout zählt als erkannter Mutant | Belegt, auch für PIT: `TIMED_OUT` zählt als erkannt und geht in die Zahl hinter „Killed“ ein | [Stryker: Mutant states](https://stryker-mutator.io/docs/mutation-testing-elements/mutant-states-and-metrics/), Quellcode von PIT 1.30.2, `DetectionStatus.java`, Zeile 37, und `MutationStatistics.java`, Zeilen 84 bis 106 |
| Die herunterzählende Schleife läuft mit dem Math-Mutanten in die Zeitgrenze; PIT führt ihn unter „Killed“ | Gemessen: fünf Mutanten, alle fünf unter „Killed“, davon einer `TIMED_OUT`; beim Math-Operator ein `KILLED` und ein `TIMED_OUT` | Lauf 46263777394 vom 29.11.2026, Job `h6-timeout`, Tag `chapters-01-06-return-shapes` des Begleitprojekts |

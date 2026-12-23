# Kapitel 11: Warum KI-Tests täuschen

Quellen und Prüfstatus zu Kapitel 11 des Buchs „Mutation Testing in der Praxis. Testqualität messen mit Java und PIT“. Das Buch nennt am Ende des Kapitels die wichtigsten Belege, hier steht die vollständige Tabelle.

## Quellen und Prüfstatus

Wo die Tabelle nichts anderes nennt, stammen die Messwerte aus dem Begleitprojekt `astrapi69/mutantenjagd`, Branch `experiment/chapter-11`, Tag `chapter-11-without-javadoc`, Lauf 46719819375, mit PIT 1.30.2, alle Teile auf einer Maschine. Die Tests und die Aufträge im Wortlaut liegen auf demselben Branch unter `ai-tests`, `ai-tests-bug` und `ai-tests-nodoc`. Geschrieben wurden die Tests am 01.12.2026 von drei Claude-Modellen, die das verwendete Werkzeug unter den Namen `haiku`, `sonnet` und `opus` anbietet; im Text heißen sie klein, mittel und groß. Welche Modellversionen an diesem Tag hinter den drei Namen standen, ist nicht festgehalten.

| Aussage im Kapitel | Status | Quelle |
| --- | --- | --- |
| Erste Messung: neun Sätze, Tests gelaufen und rot, Abdeckung, erkannte Mutanten | Gemessen, in drei Läufen mit gleichem Ergebnis | Teil 1; Läufe 46716966591, 46718553279 und 46719819375 |
| Kein Modell sollte die Tests ausführen, und keines tat es | Belegt am Wortlaut des Auftrags, den alle 18 Agenten bekamen: „Du kannst die Tests nicht ausführen und sollst nichts bauen oder starten“. Beobachtet in den neun Schlussnachrichten der ersten Messung, nicht Teil des Laufs: Acht sagen, dass die Tests nicht ausgeführt wurden, eine nennt sie „ungetestet“ | `ai-tests/README.md`, `ai-tests-bug/README.md` und `ai-tests-nodoc/README.md` auf dem Branch `experiment/chapter-11`; [Schlussnachrichten der Agenten](../evidence/chapter-11-agents-final-sentences.md), Teil 1 |
| Die drei roten Tests des mittleren Modells und ihre Ursache | Die roten Tests gemessen; die Ursache aus den Testdaten und dem Quellcode gelesen | Teil 1; `ai-tests/sonnet-*/PasswordPolicyTest.java` |
| Meldung von PIT bei rotem Test | Gemessen | Teil 1, Log des Laufs 46716966591, die drei Sätze `sonnet-*` des mittleren Modells |
| Nach dem Abschalten des roten Tests: 38, 42 und 42 von 42 | Gemessen, in zwei Läufen mit gleichem Ergebnis | Teil 2; Läufe 46718553279 und 46719819375 |
| Die Lücke von 38 stammt aus dem abgeschalteten Test | Aus dem XML-Bericht gelesen: Die zwei unerreichten Zeilen (11 und 25) haben keine Abdeckung, und die zwei Überlebenden (Zeilen 17 und 20) liegen in Code, den auch die übrigen sieben Testaufrufe erreichen. Aus dem Quellcode und den Testdaten hergeleitet: Nur die sechs Aufrufe der abgeschalteten Testmethode erreichten die Zeilen 11 und 25, und nur ihre Passwörter ohne Ziffer und ohne Großbuchstaben unterscheiden die zwei Überlebenden; dass sie alle vier getötet hätte, ist hergeleitet | Teil 2, `PasswordPolicy` und `ai-tests/sonnet-coverage/PasswordPolicyTest.java` |
| Mit berichtigten Testdaten statt abgeschaltetem Test: 39 Testaufrufe grün, 42 von 42, Zeilen 42 von 42 | Gemessen, ein Lauf; das falsche Beispiel aus der Liste genommen, sonst der Satz unverändert | Begleitprojekt, Branch `experiment/right-versions`, Tag `chapters-03-11-right-versions`, Lauf 49579382563, Job `r04-test-data`, auf dem Stand des Tags `chapter-11-without-javadoc` |
| Den übrigen drei Beispielen fehlt je genau eine Anforderung | Aus den Testdaten und dem Quellcode von `PasswordPolicy` gelesen | `ai-tests/sonnet-coverage/PasswordPolicyTest.java`, Paket `ai` |
| Zweite Messung: sechs Sätze, alle drei Fehler getroffen, grün gegen den berichtigten Code | Gemessen, in zwei Läufen mit gleichem Ergebnis | Teil 3 |
| Alle sechs Antworten benannten die drei Abweichungen von sich aus | Beobachtet in den Schlusssätzen der Antworten, nicht Teil des Laufs | [Schlussnachrichten der Agenten](../evidence/chapter-11-agents-final-sentences.md), Teil 3 |
| Die Modelle suchten Grenzen und verglichen genaue Werte, auch beim Abdeckungs-Auftrag | Aus den Testquellen gelesen und am Ergebnis gemessen (42 von 42) | `ai-tests`, Teil 1 |
| Etwa doppelt so viele Tests mit dem Hinweis auf Mutation Testing | Gemessen: 102, 96 und 97 gegen 51, 40 und 49 gelaufene Tests | Teil 1 |
| Der Zusatz im Auftrag war für das Finden der Fehler nicht nötig | Gemessen an den drei Sätzen mit neutralem Auftrag | Teil 3 |
| Die zitierten Testnamen und der zitierte Test | Wörtlich aus den Sätzen | `ai-tests-nodoc/sonnet-neutral`, `ai-tests-nodoc/opus-neutral` |
| Die fehlerhaften und die berichtigten Zeilen der drei Klassen | Wörtlich aus dem Quellcode | Paket `aibug` (fehlerhaft) und Paket `ai` (berichtigt); die Paare auch in `.github/scripts/chapter-11-helper.py`, Zeilen 23 bis 25 |
| Der Test `rejectsPasswordWithElevenCharacters` ist gegen den fehlerhaften Code rot und gegen den berichtigten grün | Gemessen, wörtlich zitiert | Teil 3; `ai-tests-bug/sonnet-docs/PasswordPolicyTest.java` |
| Dritte Messung: drei Sätze, grün, 42 von 42, gegen den berichtigten Code 3, 15 und 15 rot | Gemessen, ein Lauf | Teil 4 |
| Die elf Zeichen stecken in den Beispielpasswörtern anderer Tests; 15 rote Tests nach Berichtigung aller drei Fehler | Die Zahl gemessen (15 Testaufrufe aus sieben und sechs Testmethoden), die Ursache aus den Testdaten gelesen | Teil 4; `ai-tests-nodoc` |
| Der Unterschied zwischen zweiter und dritter Messung war je Klasse ein Kommentar von zwei Zeilen | Aus dem Quellcode: Das Javadoc jeder Klasse hat zwei Textzeilen; die Tests beider Messungen wurden getrennt erzeugt, je ein Satz | Pakete `aibug` und `ainodoc` |
| Die Tabelle „Was der KI-Assistent bekam“ und die drei Folgerungen darunter | Zusammenfassung der drei Messungen, gilt für diese Läufe | |
| Die wahrscheinlichste Herkunft der Erwartungen bei 40 ungetesteten Klassen ist der Code | Einschätzung | |
| Ein Review der Erwartungen kann die Täuschung sehen | Hergeleitet aus den Testnamen und Werten; kein Review gemessen | |
| KI-Assistenten wie Claude Code oder GitHub Copilot in seiner Cloud-Umgebung können ihre Tests selbst ausführen | Belegt aus der Dokumentation der beiden Anbieter, gelesen am 17.12.2026 | [Claude Code: Overview](https://code.claude.com/docs/en/overview), [GitHub Copilot on GitHub.com and GitHub Mobile](https://docs.github.com/en/copilot/concepts/copilot-surfaces/copilot-on-github) |
| Mutation Testing findet keine falsch verstandene Anforderung | Aus Kapitel 3 übernommen | |
| PIT verlangt eine grüne Testsuite | Aus Kapitel 8 übernommen, hier erneut gemessen | |
| Welche Reparatur ein KI-Assistent wählt, der Tests ausführen kann | In diesem Kapitel nicht gemessen; Kapitel 12 misst es an einem KI-Assistenten, der den Bericht einer Pipeline bekommt | Kapitel 12, vierte Messung |
| Die billigere Reparatur ist, die Erwartung anzupassen | Einschätzung | |
| Die fünf Regeln | Die ersten drei aus den Läufen abgeleitet, die letzten beiden Empfehlung | |
| Auf verwickelterem Code kann das Verhältnis anders ausfallen | Vermutung, nicht gemessen | |
| Der Satz aus Kapitel 1 über KI-Tests | Dort belegt als Beobachtung einer Quelle; durch diese Messung für die gemessenen Fälle nicht bestätigt | Kapitel 1 |
| Das Projekt in der Auflösung und im Mutanten des Kapitels | Erfunden | Aufgabe, keine Tatsachenbehauptung |

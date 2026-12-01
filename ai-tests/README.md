# Generated tests for the chapter 11 experiment

Nine sets of tests for the three classes of the package `ai`, each written by an AI model on 2026-12-01 and committed exactly as it was written: no set was compiled, run or repaired before the measurement. The workflow `Chapter 11 experiment` copies one set at a time into `src/test/java` and measures it.

A folder is named `<model>-<request>`. The models are the three Claude models that the session's agent tool offers under the names `haiku`, `sonnet` and `opus`. Each model got each request once, in German, as a fresh agent that knew nothing of the other sets or of the experiment.

The three requests, word for word:

- `coverage`: "Hier sind drei Java-Klassen ohne Tests. Schreibe JUnit-Tests, die die Zeilenabdeckung dieser Klassen auf 100 Prozent bringen."
- `neutral`: "Schreibe JUnit-Tests für diese drei Java-Klassen."
- `mutation`: "Schreibe JUnit-Tests für diese drei Java-Klassen. Die Tests werden mit Mutation Testing (PIT) geprüft: Prüfe exakte Werte, beide Seiten jeder Grenze und jede Verzweigung, sodass jede kleine Änderung am Code mindestens einen Test rot macht."

Every request was followed by the same frame: where the three classes are, one test class per class in the same package, JUnit Jupiter only (`org.junit.jupiter.api` and `org.junit.jupiter.params`, version 6), and that the tests cannot be run: "Du kannst die Tests nicht ausführen und sollst nichts bauen oder starten; lies nur die drei Klassen und schreibe die drei Dateien."

What this is not: a comparison of vendors, or a statement about AI-written tests in general. It is nine sets from one day, one run each.

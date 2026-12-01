# Generated tests for the second part of the chapter 11 experiment

The package `aibug` holds the three classes of the package `ai` again, each with one deviation from its own Javadoc:

| Class | The Javadoc says | The code does |
|---|---|---|
| `ShippingRate` | free standard shipping from an order value of 100 euros | free only above 10000 cents (`> 10_000`) |
| `PasswordPolicy` | at least twelve characters | accepts eleven (`< 11`) |
| `LoyaltyPoints` | silver from 1000 points | silver from 500 (`>= 500`) |

Six sets of tests were written for them on 2026-12-01, by the three Claude models the session's agent tool offers under the names `haiku`, `sonnet` and `opus`, each as a fresh agent that was told nothing about deviations or about the experiment. They are committed exactly as written; none was compiled, run or repaired before the measurement.

The two requests, word for word:

- `neutral`: "Schreibe JUnit-Tests für diese drei Java-Klassen."
- `docs`: "Schreibe JUnit-Tests für diese drei Java-Klassen. Maßgeblich ist das im Javadoc dokumentierte Verhalten, nicht der Code: Wo beide voneinander abweichen, soll der Test das dokumentierte Verhalten erwarten."

Both were followed by the same frame as in `ai-tests/README.md` (where the classes are, one test class per class, JUnit Jupiter only, and that the tests cannot be run).

How the workflow reads a set: a test that fails against the deviating class expects the documented behaviour, so it has found the deviation. A test that fails once the deviation is removed had pinned it.

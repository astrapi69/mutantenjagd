# Chapter 11: Why AI Tests Mislead

Sources and verification status of Chapter 11 of the book “Mutation Testing in Practice: Measuring Test Quality with Java and PIT.” The book names the key evidence at the end of the chapter; the full table is here.

## Sources and Verification Status

Where the table says nothing else, the measured values come from the companion project `astrapi69/mutantenjagd`, branch `experiment/chapter-11`, tag `chapter-11-without-javadoc`, run 46719819375, with PIT 1.30.2, all parts on one machine. The tests and the prompts in full are on the same branch under `ai-tests`, `ai-tests-bug`, and `ai-tests-nodoc`. The tests were written on 2026-12-01 by three Claude models that the tool offers under the names `haiku`, `sonnet`, and `opus`; in the text they are called small, medium, and large. Which model versions stood behind the three names on that day is not recorded.

| Claim in the chapter | Status | Source |
| --- | --- | --- |
| First measurement: nine sets, tests run and red, coverage, detected mutants | Measured, in three runs with the same result | Part 1; runs 46716966591, 46718553279, and 46719819375 |
| No model was to run the tests, and none did | Sourced from the wording of the prompt that all 18 agents got: “Du kannst die Tests nicht ausführen und sollst nichts bauen oder starten” (you cannot run the tests and are not to build or start anything). Observed in the nine closing messages of the first measurement, not part of the run: eight say that the tests were not run, one calls them “ungetestet” (untested) | `ai-tests/README.md`, `ai-tests-bug/README.md`, and `ai-tests-nodoc/README.md` on the branch `experiment/chapter-11`; [Closing messages of the agents](../evidence/chapter-11-agents-final-sentences.md), part 1 |
| The three red tests of the medium model and their cause | The red tests measured; the cause read from the test data and the source code | Part 1; `ai-tests/sonnet-*/PasswordPolicyTest.java` |
| PIT’s message for a red test | Measured | Part 1, log of run 46716966591, the three sets `sonnet-*` of the medium model |
| After switching off the red test: 38, 42, and 42 of 42 | Measured, in two runs with the same result | Part 2; runs 46718553279 and 46719819375 |
| The gap of 38 comes from the switched-off test | Read from the XML report: the two unreached lines (11 and 25) have no coverage, and the two survivors (lines 17 and 20) lie in code that the other seven test invocations reach as well. Derived from the source code and the test data: only the six invocations of the switched-off test method reached lines 11 and 25, and only its passwords without a digit and without an uppercase letter tell the two survivors apart; that it would have killed all four is derived | Part 2, `PasswordPolicy` and `ai-tests/sonnet-coverage/PasswordPolicyTest.java` |
| With corrected test data instead of the switched-off test: 39 test invocations green, 42 of 42, lines 42 of 42 | Measured, one run; the wrong example taken out of the list, the set otherwise unchanged | Companion project, branch `experiment/right-versions`, tag `chapters-03-11-right-versions`, run 49579382563, job `r04-test-data`, on the state of the tag `chapter-11-without-javadoc` |
| Each of the other three examples lacks exactly one requirement | Read from the test data and the source code of `PasswordPolicy` | `ai-tests/sonnet-coverage/PasswordPolicyTest.java`, package `ai` |
| Second measurement: six sets, all three bugs hit, green against the corrected code | Measured, in two runs with the same result | Part 3 |
| All six answers named the three discrepancies on their own | Observed in the closing sentences of the answers, not part of the run | [Closing messages of the agents](../evidence/chapter-11-agents-final-sentences.md), part 3 |
| The models looked for boundaries and compared exact values, also with the coverage prompt | Read from the test sources and measured against the result (42 of 42) | `ai-tests`, Part 1 |
| About twice as many tests with the hint about mutation testing | Measured: 102, 96, and 97 against 51, 40, and 49 tests run | Part 1 |
| The addition to the prompt was not needed to find the bugs | Measured on the three sets with the neutral prompt | Part 3 |
| The quoted test names and the quoted test | Verbatim from the sets | `ai-tests-nodoc/sonnet-neutral`, `ai-tests-nodoc/opus-neutral` |
| The faulty and the corrected lines of the three classes | Verbatim from the source code | Package `aibug` (faulty) and package `ai` (corrected); the pairs also in `.github/scripts/chapter-11-helper.py`, lines 23 to 25 |
| The test `rejectsPasswordWithElevenCharacters` is red against the faulty code and green against the corrected code | Measured, quoted verbatim | Part 3; `ai-tests-bug/sonnet-docs/PasswordPolicyTest.java` |
| Third measurement: three sets, green, 42 of 42, against the corrected code 3, 15, and 15 red | Measured, one run | Part 4 |
| The eleven characters sit in the example passwords of other tests; 15 red tests after correcting all three bugs | The number measured (15 test invocations from seven and six test methods), the cause read from the test data | Part 4; `ai-tests-nodoc` |
| The difference between the second and the third measurement was a two-line comment per class | From the source code: the Javadoc of each class has two lines of text; the tests of both measurements were generated separately, one set each | Packages `aibug` and `ainodoc` |
| The table “What the assistant got” and the three conclusions below it | Summary of the three measurements, holds for these runs | |
| The most likely origin of the expectations for 40 untested classes is the code | Assessment | |
| A review of the expectations can see the deception | Derived from the test names and values; no review measured | |
| Assistants like Claude Code or GitHub Copilot in its cloud environment can run their tests themselves | Sourced from the documentation of the two providers, read on 2026-12-17 | [Claude Code: Overview](https://code.claude.com/docs/en/overview), [GitHub Copilot on GitHub.com and GitHub Mobile](https://docs.github.com/en/copilot/concepts/copilot-surfaces/copilot-on-github) |
| Mutation testing does not find a misunderstood requirement | Taken from Chapter 3 | |
| PIT requires a green test suite | Taken from Chapter 8, measured again here | |
| Which repair an assistant chooses that can run tests | Not measured in this chapter; Chapter 12 measures it with an assistant that gets the report of a pipeline | Chapter 12, fourth measurement |
| The cheaper repair is to adjust the expectation | Assessment | |
| The five rules | The first three derived from the runs, the last two recommendation | |
| On more tangled code the ratio can turn out differently | Conjecture, not measured | |
| The sentence from Chapter 1 about AI tests | Sourced there as an observation of a source; not confirmed by this measurement for the cases measured | Chapter 1 |
| The project in the solution and in the mutant of the chapter | Invented | Task, not a statement of fact |

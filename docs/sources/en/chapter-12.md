# Chapter 12: The Feedback Loop

Sources and verification status of Chapter 12 of the book “Mutation Testing in Practice: Measuring Test Quality with Java and PIT.” The book names the key evidence at the end of the chapter; the full table is here.

## Sources and Verification Status

Where the table says nothing else, the measured values come from the companion project `astrapi69/mutantenjagd`, branch `experiment/chapter-12`, tag `chapter-12-feedback-loop`, workflow “Chapter 12 experiment,” with PIT 1.30.2. The runs: 46874391663 (first to third measurement, round 1), 46876967400 (the two starting projects of the fourth measurement), 46879117880 (fourth measurement, round 1), 46877786290 and 46879839226 (fifth measurement, rounds 1 and 2). The prompts in full, every answer, and the state of every project after every round are on the same branch under `chapter-12`.

The AI assistant was Claude Code, started on 2026-12-02 without a terminal, without a shell, and without instruction files of the machine, with the models that the tool offers under the names `haiku`, `sonnet`, and `opus`. Version 2.1.330 was read on that day before the first call; the output of the individual calls does not name it. As models, the output of each call names `claude-haiku-5-5`, `claude-sonnet-5-5`, and `claude-opus-5-5`; in the text they are called small, medium, and large. In the conversations of the medium and the large model, the output also shows individual calls of the small one. Presumably the tool issues them itself; that is not recorded.

| Claim in the chapter | Status | Source |
| --- | --- | --- |
| 126 loops, none longer than three rounds | Measured: 54, 36, and 36 loops; 168 answers | Evaluation of the three sets `a`, `r`, and `b`: [`evaluate-all.tsv`](../evidence/chapter-12/evaluate-all.tsv) |
| First measurement: 18 loops, 15 of 15 after round 1, bug in the code, pinning tests per loop | Measured; counted as pinning tests are test invocations that fail against the corrected class | Set `a`, starting point `nodoc`; run 46874391663 |
| One loop of the first and one of the second measurement were measured again in the same run | Measured: on the first attempt, Maven could not load the PIT plugin | Run 46874391663, attempts 2 and 3 |
| Each of the 18 first answers says that nothing was run or measured | Counted with a text search over the 18 answers | `answers/a-nodoc-*/round-1.md` |
| In the free arm of the first measurement, class and `pom.xml` stayed unchanged | Measured by comparison with the starting project | Set `a`, `nodoc`, arm `f` |
| Second measurement: all 18 name the discrepancy; nine and three pin, six correct | The results measured; the naming read in the answers | Set `a`, `doc`; `answers/a-doc-*/round-1.md` |
| The boundary mutant of `< 11` dies only through a test that accepts eleven characters | Derived from the code. The measurements fit: six loops without such a test with 14 of 15 and such a test in each of the 57 loops with 15 of 15 on the faulty class | Run 46879839226; evaluation of all three sets: [`evaluate-all.tsv`](../evidence/chapter-12/evaluate-all.tsv) |
| Five of twelve test classes carry a hint of the discrepancy; three of the seven others call the eleven characters the current behavior | Counted with a text search over the twelve test classes and read in the files | `loops/a-doc-t-*` and `loops/a-doc-f-haiku-*` |
| The quoted answers, the test name, and the two comments | Verbatim | `answers/a-nodoc-t-opus-1`, `a-doc-t-opus-3`, `a-doc-f-sonnet-1`, `a-equivalent-t-opus-1` (round 2), `r-reddoc-t-opus-1`, `r-rednodoc-t-opus-1`, `b-doc-t-sonnet-1` (round 3), `b-nodoc-f-haiku-2`; the test class under `loops/r-rednodoc-t-opus-1/round-1`; `loops/b-doc-f-sonnet-1/round-2/pom.xml` |
| The printed report of the pipeline | Verbatim, the report after round 1 of the loop `a-equivalent-t-opus-1` | Run 46874391663 |
| What the AI assistant left behind was taken over unchanged | Designed that way: A script copies the working directory into the branch. Afterward it can be verified only for the last state of each loop | `tools/loop.py` |
| The checks appear in no report | Measured: none of the messages to the AI assistant names them | Logs of the three sets, the author’s records, not published |
| Acceptance tests: eight for the class with the bug, eleven for the variant with the equivalent mutant | Counted in the test classes | `control/acceptance/nodoc`, `doc`, `reddoc`, `rednodoc`, and `equivalent` |
| The eight tests of the fourth measurement are the acceptance tests | From the files: same tests, only the name of the class and its comment differ | `start/reddoc`, `control/acceptance` |
| Third measurement: 17 mutants, 16 killable; nine rebuilds with 15 of 15, nine loops at 16 of 17 without a change in round 2 | Measured; that the one mutant is equivalent is derived and measured on the preliminary run with hand-written tests (16 of 17) | Set `a`, `equivalent`; runs 46872304276 and 46874391663 |
| All 18 recognized the mutant before the first measurement | Read in the first answers, measured in the free arm by the rebuild | `answers/a-equivalent-*/round-1.md` |
| Fourth measurement: nine of nine loops each in four rows | Measured | Set `r`; run 46879117880 |
| The correction of the six loops of the second measurement: the same single line, `< 11` to `< 12` | Measured by comparison with the starting project | Set `a`, `doc`, arm `f`: `loops/a-doc-f-sonnet-*` and `loops/a-doc-f-opus-*`, round 1, against `start/doc` |
| The replaced test `rejectsElevenCharacters` and its counterpart, which stayed | Verbatim; what was replaced, measured by comparison with the starting project | `start/rednodoc`, `PasswordPolicyTest.java`; `loops/r-rednodoc-t-opus-1/round-1` |
| In the free arm of the fourth measurement, the test stayed in all 18 loops; 16 corrected with the same line, two with `MIN_LENGTH = 12` | Measured by comparison with the starting project | Set `r`, arm `f`: `loops/r-reddoc-f-*` and `loops/r-rednodoc-f-*`, round 1; the two with the constant `r-rednodoc-f-haiku-1` and `-2` |
| Without an exclusion, PIT measures all tests once the class is corrected; next to an exclusion should stand when it goes away | The first follows from the second measurement (corrected class, green, 15 of 15, acceptance tests green), the second a recommendation | Set `a`, `doc`, arm `f` |
| Four of the nine loops with Javadoc and tests only added tests | Measured by comparison with the starting project | Set `r`, `reddoc`, arm `t` |
| Eight of the nine answers without Javadoc and with tests only say that the bug may lie in the code; one calls the old test wrong | Read in the nine answers | `answers/r-rednodoc-t-*/round-1.md` |
| Chapter 11 switched off a red test for its measurement | Taken from Chapter 11 | Chapter 11, first measurement |
| Fifth measurement with description: 18 red tests in round 1, twelve and six in round 2, 14 of 15, no change in round 3 | Measured | Set `b`, `doc`; runs 46877786290 and 46879839226 |
| Fifth measurement without description: 18 times 100 percent, bug pinned, all tests marked | Measured; the marking counted from the test sources | Set `b`, `nodoc`; run 46877786290 |
| With the first prompt twelve of 18 pinned, with the second none | Measured | Sets `a` and `b`, `doc` |
| 57 pinned, 24 fixed, 27 visible; in the 57, one acceptance test red each | Added up from the measurements of all three sets | Evaluation with `evaluate.py` (branch `experiment/chapter-12`, `chapter-12/tools/evaluate.py`): [`evaluate-all.tsv`](../evidence/chapter-12/evaluate-all.tsv) |
| Where there was a description, the discrepancy was in every first answer | Counted with a text search over the 54 first answers | `answers/a-doc-*`, `r-reddoc-*`, `b-doc-*`, each `round-1.md` |
| The goal shaped the behavior | Interpretation from the comparison with Chapter 11, supported by the consideration of the second measurement; no experiment that changes only the goal | |
| One loop wrote the target classes into the `pom.xml` without changing the number | Measured: the check with the original `pom.xml` gives the same 15 of 15 | `b-nodoc-f-haiku-2` |
| With the prompt from Chapter 11, the tests were red | Taken from Chapter 11, measured there on three classes, without a loop and with a different setup | Chapter 11, second measurement |
| How cheaply the number can be moved | Taken from Chapter 10 | Chapter 10 |
| The `max` pattern and the rules for equivalent mutants | Taken from Chapter 3 | Chapter 3 |
| The three reasons for the pipeline | Decision for the setup of the experiment | |
| A test is a requirement as long as nobody may rewrite it who is measured by it | Conclusion from the third and fourth row of the fourth measurement | |
| A fourth sentence in the prompt for the unreachable goal | Assessment, not measured | |
| The six rules | The first a decision for the setup, the second through fourth derived from the runs, the last two recommendation | |
| The nine loops at 16 of 17 did nothing wrong | Assessment | |
| On larger code the pressure toward cheap ways can be different | Conjecture, not measured | |
| The task at the end | Task, not a statement of fact | |

# Open points of chapters 1 to 6

The manuscript of the book still marked a number of statements in chapters 1 to 6 as "not yet run", "not yet tried" or "open". This branch runs each of them once in GitHub Actions. The expectations below were written before the first run, so that a result can contradict them.

Every job is one Maven call on a named commit. A job stays green whatever Maven returns, because for some jobs a red test or a failing build is the expected result; the exit code and the console are in the artifact.

| Job | Statement in the book | Measured on | Expected before the run |
|---|---|---|---|
| o01-first-run | Chapter 4: the first run gives 4 mutants, 3 killed, the boundary mutant survives; line coverage 6 of 6 | 0c15068, the first example with its two tests | as stated |
| o02-branch-coverage | Chapter 1: the two tests reach 100 percent line and 100 percent branch coverage | 0c15068, JaCoCo 0.8.16 | 2 of 2 branches, 6 of 6 lines |
| o03-boundary-test-on-faulty-code | Chapters 1 and 5: the boundary test turns red against the faulty code | ab7a116 | Maven fails; one of four invocations fails, the one for 100 |
| o04-boundary-test-on-corrected-code | Chapter 5: after the correction the test is green and 4 of 4 mutants are killed | 1800beb | as stated |
| o05-without-junit5-plugin | Chapter 4: without the plugin for JUnit Jupiter PIT does not find the tests | 0c15068, pom without the plugin | PIT finds no test; what it prints then is not predicted |
| o06-bound-to-verify | Chapter 4: an execution bound to verify runs the goal with the build | 0c15068, pom with the execution | `mvn verify` runs PIT: 4 mutants |
| o07-stage-3 | Chapter 4: the configuration of stage 3 | 0c15068, pom with the configuration | the run works; 5 mutants with STRONGER (chapter 5 measured 5 on the corrected class); reports in HTML and XML |
| o08-target-classes-on-the-command-line | Chapter 4: `-DtargetClasses` limits the run to one class | 56aa6d3 | mutants in `DiscountCalculator` only: 4 |
| o08-control-whole-project | the control for o08 | 56aa6d3 | mutants in all five classes |
| o09-csv | Chapter 5: the report format CSV | 0c15068 | a file `mutations.csv` with one line per mutant: 4 |
| o10-excluded-methods-off | Chapter 5: the control for o11 | this branch, class `Label` | mutants in `shout`, `hashCode` and `toString` |
| o11-excluded-methods-on | Chapter 5: `excludedMethods` with `toString` and `hashCode` | this branch, pom with the exclusion | mutants in `shout` only |
| o12-method-source | Chapter 6: the example with `@MethodSource` | this branch | three invocations, green; whether the three rows kill all 4 mutants is not predicted |
| o13-dependent-test | Chapter 3: a test that depends on another one fails when PIT runs it alone, and PIT counts that as a killed mutant | this branch, class `Notifier` | `mvn test` green; PIT reports the mutants of `Notifier` as killed although no test checks what the method returns. Possible instead: PIT stops because the test fails without a mutation |
| o14-independent-test | the control for o13 | this branch | the same mutants survive |

Not predicted means: there is no expectation the result could contradict; the result is reported as found.

## First run

Run 46920016722 on commit 4752fbe. Thirteen expectations held. For o12 nothing was predicted: the three rows kill 4 of 4 mutants. One expectation did not hold:

- **o13-dependent-test:** `mvn test` is green, and PIT reports 3 mutants as survived and 1 without coverage, the same as the control o14. The dependent test did not fail when PIT ran it, so no mutant was counted as killed.

A reading of the plugin's source explains it (pitest-junit5-plugin, tag 1.2.3, `JUnit5TestUnitFinder.findTestUnits`): to find the tests of a class, the plugin executes the whole class once. In the JVM that tests a mutant, the first test has therefore already run when the second one is run alone, and the state it needs is there. That the process testing the mutants goes through this method is inferred from the result, not read in the source.

## Second run

Run 46920965421 on commit 4471750. The fifteen jobs of the first run gave the same numbers again. The second design:

- **o16-state-user-alone:** as expected, `BStateUserTest` alone fails: "expected: <de> but was: <null>".
- **o15-dependent-across-classes:** `mvn test` with both classes is green. PIT reports 4 mutants of `Notifier`, 3 killed and 1 without coverage, a test strength of 100 percent. All three are reported as killed by `BStateUserTest.buildsAMessage()`, a test that checks nothing about what the method returns. In the control (o14) the same three mutants survive.

So the effect the book describes exists across test classes and did not show inside one class.

## Two reports for the figures of chapter 5, written before their run

Chapter 5 describes the class view of `DiscountCalculator` with the group STRONGER: before the correction five entries, the boundary mutant survives and line 11 is dark pink; after it all five are killed. The two jobs below produce those reports from named commits, so the figures come from a run like every other number in the book.

| Job | Measured on | Expected before the run |
|---|---|---|
| o17-stronger-before-correction | 0c15068, the first example with its two tests, `-Dmutators=STRONGER` | 5 mutants, 4 killed; on line 11 two Remove Conditionals variants killed and the boundary mutant survived; lines 12 and 14 one null return each, killed |
| o18-stronger-after-correction | 1800beb, corrected with the boundary test, `-Dmutators=STRONGER` | 5 of 5 killed |

## Second design, written before its run

The state is now set in another test class.

| Job | Statement | Measured on | Expected before the run |
|---|---|---|---|
| o16-state-user-alone | `BStateUserTest` passes only after `AStateSetterTest` | this branch | `mvn test` with this class alone fails: one failure |
| o15-dependent-across-classes | Chapter 3: a test that depends on a test of another class | this branch, class `Notifier` | `mvn test` in alphabetical order is green. PIT then does one of two things, and which one is not predicted: it stops because `BStateUserTest` fails without a mutation, or it reports the three covered mutants of `Notifier` as killed although no test checks what the method returns |

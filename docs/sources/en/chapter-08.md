# Chapter 8: CI Integration

Sources and verification status of Chapter 8 of the book “Mutation Testing in Practice: Measuring Test Quality with Java and PIT.” The book names the key evidence at the end of the chapter; the full table is here.

## Sources and Verification Status

Where the table says nothing else, the measured values come from the companion project `astrapi69/mutantenjagd`, branch `experiment/chapter-08`, tag `chapter-08-measurements`, run 46684596430, with PIT 1.30.2.

| Claim in the chapter | Status | Source |
| --- | --- | --- |
| After deleting a test class: 13 of 15 detected, test strength 100, lines 20 of 22 | Measured | Scenario 02 |
| Table of the four thresholds against two kinds of damage, with the error messages | Measured, one run each | Scenarios 02 to 08d |
| `maxSurviving` counts mutants without coverage | Measured and sourced in the source code | Scenario 06; PIT 1.30.2, `PitMojo.java`, lines 582 to 590 |
| The four thresholds of the Maven plugin | Sourced | PIT 1.30.2, `PitMojo.java`, lines 268 to 287 |
| PIT writes the report before it checks the threshold | Measured: the ratchet in scenario 09 reads the report of the red run from scenario 08 | Scenarios 08 and 09 |
| Outputs of the script for both kinds of damage and for new code, green after rewriting the file, length of the script | Measured, one run each | Companion project, branch `experiment/ratchet-baseline-file`, tag `chapter-08-ratchet-baseline-file`, run 46698587238 |
| After a failed check, the run prints the rewritten file and keeps it as an artifact | Measured on the deleted test class | Companion project, tag `chapter-08-ratchet-red`, run 46698472297 |
| A renamed method appears as gone and as an addition | Derived from the script; the case “gone from the report” is checked in its tests, a renaming is not measured | Companion project, `.github/scripts/tests/test_mutation_ratchet.py` |
| New code without a test goes unnoticed by the ratchet | Derived from the script: it compares only detected mutants | Companion project, `.github/scripts/mutation-ratchet.py` |
| File in the repository versus artifact, strict versus mild check | Assessment | |
| Five runs on one commit detect the same 1,315 of 1,347 mutants with the same three timeouts; no two reports are the same; the killing test differs from the first run for 73 to 135 mutants, for 21 to 46 with another test method, for 11 to 19 with another test class, among them `SortedListTest` versus `SortedUniqueListTest` | Measured, five runs, compared mutant by mutant | `astrapi69/silly-collection`, tag `chapter-08-determinism`, runs 48750158500, 48750162839, 48750978798, 48750983543, and 48751573743 of 2026-12-11, PIT 1.30.1 |
| PIT run 77 to 116 seconds | Read off the log | The same five runs |
| PIT orders the tests of a mutant mainly by their time in the coverage run and by default stops at the first that kills it | Sourced; that this explains the changing tests is derived | PIT 1.30.1, `DefaultTestPrioritiser.java`, line 48; `TestInfoPriorisationComparator.java`, lines 38 to 50; `CoverageData.java`, line 60; `MutationTestWorker.java`, lines 194 to 198; `MultipleTestGroup.java`, lines 37 to 41; `ExitingResultCollector.java`, lines 42 to 51; `ReportOptions.java`, line 124; `silly-collection` doesn't set `fullMutationMatrix` |
| Default time limit: per test, 1.25 times its time in the coverage run plus four seconds | Sourced | PIT 1.30.1, `PercentAndConstantTimeoutStrategy.java`, lines 24, 25, and 38; `ReportOptions.java`, lines 109 and 110; `TimeOutDecoratedTestSource.java`, lines 59 to 62; `silly-collection` sets neither value |
| A timeout can become a survivor on another runner | Derived from the time limit, not measured | |
| A timeout and a flaky test are among the first suspects when the ratchet turns red without a change to the code | Assessment | |
| Output of `mvn -B -ntp mutation-ratchet:check` with the test class `PriceCalculatorTest` missing: 13 of 15, two no longer detected | Measured on 2026-12-11 with mutation-ratchet 1.1.0, one run | Companion project, branch `experiment/ratchet-plugin-deleted-test`, tag `chapter-08-ratchet-plugin-deleted-test` (`main` without the test class), run 48816978259 |
| The main branch of the companion project runs the Maven plugin; output with 15 of 15 | Measured on 2026-12-11 with mutation-ratchet 1.1.0 | Companion project, `main`, run 48771071188 |
| The state of the pipeline with the script | Reachable through a tag | Companion project, tag `ratchet-script-pipeline` |
| The script stays on `main` with its tests, and its command line is the same as in Chapter 9 | Measured: the script's 18 tests are green (27 in the job `scripts`, with the tests of the two other pipeline scripts). Read off the diff: between the state of Chapter 9 and `main`, one line of the script changes, the error handling when reading the file. That the calls in Chapter 9 still work is derived | Companion project, `main`, run 48771071188, job `scripts`; tag `chapter-09-legacy-introduction` |
| mutation-ratchet 1.1.0 comes as a GitHub Action, as a Maven plugin on Maven Central, as a Gradle plugin on the Gradle Plugin Portal, and as a Java library | Looked up on 2026-12-11 | <https://github.com/astrapi69/mutation-ratchet> |
| The tool is by the author of this book | Disclosure | |
| `silly-collection` with the Gradle plugin 1.1.0: 1,315 mutants in the file, exactly the detected mutants of the five runs; green with the file in the repository | Measured on 2026-12-11, the lines compared sorted with all five reports | `astrapi69/silly-collection`, pull request 215, runs 48816441279 and 48817151753 |
| The Gradle plugin 1.1.0 and the script of the GitHub Action 1.1.0 decide alike in three cases, with the same lines of the comparison except for the hint on rewriting; the plugin's file is byte for byte the one in the repository | Measured on 2026-12-11, one run | `astrapi69/silly-collection`, branch `experiment/ratchet-plugin-vs-script`, tag `chapter-08-ratchet-plugin-vs-script`, run 48817368411; script `mutation-ratchet.py` from `astrapi69/mutation-ratchet`, tag `v1.1.0` |
| In `silly-collection`, the ratchet compares full runs only | Read off the workflow | `astrapi69/silly-collection`, pull requests 215 and 216, `.github/workflows/mutation-testing.yml` |
| Run on the changed classes: 5 instead of 18 mutants, 5 instead of 11 seconds | Measured, one run each | Scenarios 10 and 12 |
| The Maven goal for Git was removed with 1.18.0 | Sourced | Release notes in PIT's repository, entries for 1.17.1 and 1.18.0 |
| The Maven plugin knows four goals | Sourced | Source code of PIT 1.30.2, module `pitest-maven` |
| Arcmutate offers the integration with Git | Taken from Chapter 3, not rechecked here | |
| History in the cache: 80 seconds, then 8 | Measured | `astrapi69/silly-collection`, run 46271802338, both attempts |
| With the history, PIT took 12 seconds after one class had changed | Measured for Chapter 7, one run; PIT's `Total` line, the whole Gradle call took 14 seconds | `astrapi69/silly-collection`, tag `chapter-07-measurements`, run 46268468923 |
| Since pull request 216, `silly-collection` reads no history for pull requests either; the excerpt shows the state before | Read off the workflow | `astrapi69/silly-collection`, pull request 216; excerpt at commit bae66b9 |
| With the history, the ratchet would have skipped every later run of a pull request that took results from it | Read off the workflow, not measured | `astrapi69/silly-collection`, commit bae66b9, `.github/workflows/mutation-testing.yml` |
| Without the history, the ratchet compares in the pull request too, in its first and its second run: 1,315 of 1,347, equal to the file | Measured on 2026-12-11, two runs. Read off the workflow: it would have compared the first one with the history too. PIT's result came from Gradle's build cache both times (`:pitest FROM-CACHE`): the pull request changes no code, and the run on `develop` at bae66b9 had left the result in the cache | `astrapi69/silly-collection`, pull request 216, runs 48828865349 and 48831996840; run 48823549417 on `develop` |
| In `silly-collection`, only runs on `develop` fill Gradle's build cache | Measured: `cache-read-only: true` in both runs of pull request 216, all twelve `gradle-home` entries in the GitHub Actions cache come from `develop`. Read: the default of `setup-gradle` 5.0.2 | `astrapi69/silly-collection`, runs 48828865349 and 48831996840; `gradle/actions`, `setup-gradle/action.yml` at commit 0723195 |
| Table “What the History Overlooks”: eight scenarios, one full run and one with history each, compared mutant for mutant | Measured, two runs with the same result | Companion project, branch `experiment/history-blind-spots`, tags `chapter-08-history-blind-spots-round-1` and `chapter-08-history-blind-spots`, runs 46697007649 and 46698159152, PIT 1.30.2 with `pitest-history-plugin` 0.0.1 |
| `silly-collection`: 1,298 against 1,315 for the helper class without comparisons, one timeout taken over, match in the other scenarios | Measured; the helper class without comparisons in one run, the other scenarios in two runs with the same result | `astrapi69/silly-collection`, branch `experiment/history-blind-spots`, tags `chapter-08-history-blind-spots-round-1` and `chapter-08-history-blind-spots`, runs 46697381938 and 46699798345, PIT 1.30.1 with `pitest-history-plugin` 0.0.1 |
| PIT detects a change by the hash over class, superclass, and outer class | Sourced | PIT 1.30.2, `ClassInfo.java`, lines 65 to 76; `pitest-history-plugin` 0.0.1, `CodeHistory.java`, lines 33 to 42 |
| A `TIMED_OUT` is taken over without looking at the tests | Measured and sourced in the source code | Scenarios 06 and 07; `pitest-history-plugin` 0.0.1, `IncrementalAnalyser.java`, lines 78 to 80 |
| The documentation calls the analysis experimental and the assumption “currently unproven” | Sourced, read on 2026-12-01 and a second time on 2026-12-02 in the page source | [PIT: Incremental analysis](https://pitest.org/quickstart/incremental_analysis/) |
| Thresholds of the four projects | Read off `build.gradle` on the branch `develop`, on 2026-12-01 | |
| Level, timeouts, and PIT version of the four projects | Read off on 2026-12-01 from the log of the most recent run on `develop` in which PIT ran through; two independent readings agree | Runs 46662518837 (`silly-collection`), 46380025586 (`file-worker`), 45656237590 (`crypt-data`), 46379402303 (`mystic-crypt`); in each of the four repositories, the tag `chapter-08-real-pipelines` records the state read |
| `mystic-crypt`: 1,837 `KILLED`, 135 `TIMED_OUT`, 1,442 seconds | Read off the log; the 92.6 percent is calculated (1,837 divided by 1,984) | Run 46379402303 |
| `crypt-data`: `:pitest FROM-CACHE` | Read off the log | Run 46671535632 of 2026-12-01 |
| Whether Gradle's build cache knows all inputs of PIT | Not checked | |
| `silly-collection`: a report from the cache with the same detected mutants as the five runs on the same commit | Measured, one case | Run 46712229047 of 2026-12-01 on the tag `chapter-08-determinism`, `:pitest FROM-CACHE` in the log |
| Operators of the four projects | Read off `gradle/mutation-testing.gradle` on the commit of the respective run; two independent readings agree | The same four commits |
| Abort because of three failed tests in the coverage run | Sourced | `astrapi69/mystic-crypt`, issue 309 |
| A third run displaces the waiting one of a group | Sourced by the project, GitHub documentation not reread here | `astrapi69/silly-collection`, issue 103 |
| The reconstructed case: system property only in Surefire, `mvn test` green with 16 tests, PIT stops, the line with `SEVERE` names the test | Measured | Companion project, branch `experiment/right-versions`, tag `chapters-03-11-right-versions`, run 49579382563, job `r02-pit-environment`, state 1 |
| With `-Dverbose=true`, the line in the test is there as well | Measured: `TaxOfficeTest.java:12` | The same job, state 2 |
| Surefire's `systemPropertyVariables` don't reach PIT's processes | Measured: with the setting only in Surefire PIT stops, with the same setting in `jvmArgs` it runs | The same job, states 1 and 3 |
| PIT takes over other Surefire settings, such as `argLine` | Sourced from the source code | Source code of PIT 1.30.2, `SurefireConfigConverter.java`, lines 36 to 43 |
| With `jvmArgs`: 2 of 2 mutants killed, lines 3 of 4 | Measured; that the unreached line is the one with `return 0` is derived from the code and the one test | The same job, state 3 |
| With the country handed in: 17 tests green, 2 of 2 mutants killed, lines 6 of 6 | Measured | The same job, state 4 |
| The cause in `mystic-crypt` was a different one | Derived: there the repeat was green, and the project builds with Gradle, without Surefire; the reconstructed case fails in every PIT run | `astrapi69/mystic-crypt`, issue 309 and `build.gradle` |
| `silly-collection` forms the group from the commit | Sourced | `astrapi69/silly-collection`, tag `RELEASE-29.1`, `.github/workflows/mutation-testing.yml`, lines 25 to 27 |
| Formed from `github.ref`, it would be one group per branch | Sourced | [GitHub Docs: Contexts reference, `github.ref`](https://docs.github.com/en/actions/reference/workflows-and-actions/contexts#github-context) |
| Crash of the machine by simultaneous PIT runs | Sourced by the project | `astrapi69/silly-collection`, comment in the workflow `mutation-testing.yml` |
| The Jenkins pipeline: `SUCCESS` with 15 of 15, `FAILURE` at the threshold, report archived in both cases | Measured in Jenkins 2.580.3 with Maven 3.9.9 and Java 21, one run each | Companion project, branch `experiment/jenkins`, tag `chapter-08-jenkins`, run 46689085347 |
| The project in the mutant of the chapter | Invented | Exercise, not a statement of fact |

# Chapter 4: Setting Up PIT

Sources and verification status of Chapter 4 of the book “Mutation Testing in Practice: Measuring Test Quality with Java and PIT.” The book names the key evidence at the end of the chapter; the full table is here.

## Sources and Verification Status

Nine statements are sourced, eleven measured, one output is quoted verbatim.

The measured times in this table come from run 50038574431 of 2026-12-17 in the companion project, branch `experiment/machine-pinned-times`, tag `machine-pinned-times`: each call three times after a warm-up run, all on one GitHub Actions machine. The file `machine.txt` in the run's artifact records it: AMD EPYC 9V74 80-Core, 2 cores with 2 threads each, 4 reported processors, 16,366,632 kB of memory, Ubuntu 26.04.1, Java 21.0.13.1 (Temurin), Maven 3.9.15.

| Claim in the chapter | Status | Source |
| --- | --- | --- |
| Plugin coordinates, command, and report location | Sourced: coordinates of `pitest-maven` and command. Measured: report location `target/pit-reports` and the coordinates of the additional plugin | [PIT: Maven Quick Start](https://pitest.org/quickstart/maven), which gives the report in a folder with a time stamp and does not name the additional plugin; run 46920016722, job `o01-first-run`, tag `chapter-01-start` |
| Default values of `threads`, `outputFormats`, `avoidCallsTo`, and behavior of `targetClasses` | Sourced | [PIT: Maven Quick Start](https://pitest.org/quickstart/maven) |
| PIT picks the test plugin automatically | Sourced | [PIT: Maven Quick Start](https://pitest.org/quickstart/maven) |
| pitest-junit5-plugin 1.2.3 is the current version | Sourced | [Maven Central](https://central.sonatype.com/artifact/org.pitest/pitest-junit5-plugin) |
| PIT 1.30.2 with plugin 1.2.3 runs JUnit 6 tests | Measured with JUnit Jupiter 6.1.3: the run executes the tests and evaluates them | Run 46920016722 of 2026-12-02, job `o01-first-run`, tag `chapter-01-start` of the companion project. Before that only two field reports: [GitHub issue from November 2026](https://github.com/mihkels/open-messaging-benchmark/issues/177), [DevDojo](https://devdojo.academy/en/blog/java-mutation-testing-pitest-stronger-tests/) |
| JUnit 6.1.3 is the current version | Sourced | [Maven Central](https://central.sonatype.com/artifact/org.junit.jupiter/junit-jupiter) |
| Without the additional plugin, the run aborts | Measured: Maven ends with an error and the message “Please check you have correctly installed the pitest plugin for your project's test library (JUnit 5, TestNG, JUnit 4 etc)” | Run 46920016722, job `o05-without-junit5-plugin`, tag `chapter-01-start` with a `pom.xml` without the plugin |
| The goal alone, without `test-compile`, runs only if the classes are already compiled | Measured: on a clean checkout Maven ends with “No mutations found”; with `test-compile` 4 mutants, 3 killed; after that the goal alone runs as well | Companion project, branch `experiment/book-review-2026-12-17`: run 50018516318, job `m9-goal-without-test-compile`, tag `book-review-2026-12-17-doubts`, on the state of the tag `chapter-01-start` |
| STRONGER contains all four variants of Remove Conditionals in PIT 1.30.2 (measured on 2026-11-29); the documentation names only one | Sourced | [PIT: Mutators](https://pitest.org/quickstart/mutators); the operators measured again in run 50001500103, job `m2-operator-settings` |
| With no setting, with `DEFAULTS`, and with `STRONGER`, the report lists 11, 12, and 15 active operators; on the first example there are 4, 4, and 5 mutants, of which 3, 3, and 4 are killed | Measured | Run 50001500103, job `m2-operator-settings`, tag `chapter-01-start` |
| Group and single operator can be combined in `mutators`: with `DEFAULTS,REMOVE_CONDITIONALS_ORDER_IF` the report lists thirteen operators | Measured: 13 active operators, 5 mutants, 4 killed | Run 50001500103, job `m2-operator-settings` |
| Why `DEFAULTS` and the run with no setting differ: with no setting a list with Negate Conditionals applies, the named group holds two ELSE variants of Remove Conditionals instead | Sourced from the source code | Source code of PIT 1.30.2, `Mutator.java`, lines 82 to 98 (`newDefaults()`), and `StandardMutatorGroups.java`, lines 12 to 23 |
| Timeouts depend on measured run times, remedy via `timeoutConstant` | Sourced | [PIT: FAQ](https://pitest.org/faq) |
| In the `pitest` block of the Gradle plugin, `timeoutConstant` is called `timeoutConstInMillis` | Sourced from the source code | gradle-pitest-plugin 1.19.0, `PitestPluginExtension.groovy`, line 124, and `PitestTask.groovy`, line 378; PIT 1.30.2, `PitMojo.java`, line 177 |
| Gradle plugin `info.solidsoft.pitest` in version 1.19.0, configuration and report location | Measured in the companion project, run 46272259458 on the tag `chapter-04-gradle-build` with Gradle 9.8.2 | Companion project, `build.gradle` |
| Maven and Gradle generate the same 15 mutants with the same status | Measured | Run 46272259458, job `compare-builds` |
| The boundary mutant survives in the example project | Measured: 4 mutants, 3 killed, the boundary mutant survives. In three rounds on one machine, the mutation analysis took less than a second each time (“run mutation analysis : < 1 second”) | Run 46920016722, job `o01-first-run`, tag `chapter-01-start`; the time from run 50038574431 |
| Console output of the first run | Verbatim from the run of 2026-11-28 with PIT 1.30.2, shortened by the lines of the other states and the block with the times; runs 46920016722 and 50038574431 print the reproduced lines the same way. The time of the slowest test comes from run 50038574431: 15 milliseconds in the first of three rounds on one machine, 12 and 11 in the other two | Run 46920016722, job `o01-first-run`; run 50038574431, tag `chapter-01-start` |
| The execution at the phase `verify` starts the run | Measured: `mvn verify` generates 4 mutants, 3 killed | Run 46920016722, job `o06-bound-to-verify` |
| `-DtargetClasses` on the command line limits the run to one class | Measured: 4 mutants instead of 15 | Run 46920016722, jobs `o08-target-classes-on-the-command-line` and `o08-control-whole-project`, tag `kapitel-06-start` |
| The configuration of the third stage | Measured on the first example: 5 mutants, 4 killed, reports in HTML and XML. The exclusion matches no class there | Run 46920016722, job `o07-stage-3` |

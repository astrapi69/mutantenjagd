# Chapter 7: Performance

Sources and verification status of Chapter 7 of the book “Mutation Testing in Practice: Measuring Test Quality with Java and PIT.” The book names the key evidence at the end of the chapter; the full table is here.

## Sources and Verification Status

Where the table says nothing else, the measured values come from the repository `astrapi69/silly-collection`, branch `experiment/pit-performance`, tag `chapter-07-measurements`, with PIT 1.30.2 on Java 25.0.5.

| Claim in the chapter | Status | Source |
| --- | --- | --- |
| The test with 3 and 4 kills the mutant in the price example | Measured | Companion project, run 46260979093 |
| Project size, number of mutants, and their states | Measured. The 28 source files and the 35 classes with mutants are counted from the source tree and the XML report | Run 46268468845, job `threads`; XML report from run 46265924453 |
| Phases of the run, tests per mutant, slowest test | Measured | Run 46268468845, job `threads`, first round with four threads |
| Run times by number of threads | Measured, three rounds on one machine | Run 46268468845, job `threads` |
| Run times by operators, number of survivors | Measured, three rounds on one machine | Run 46268468845, job `mutators` |
| Run times by scope and with the full matrix | Measured, two rounds on one machine | Run 46268468845, job `scope-and-matrix` |
| Cross-check of the estimate from Chapter 3: extrapolated from the package `list` (10 source files, 582 mutants, 42 seconds of analysis) 1,630 mutants and 118 seconds, counted 1,347 and 93 | Derived from measured values | Run 46268468845, job `scope-and-matrix`, first round |
| In the check of Chapter 6, the full matrix shows that only one data row kills the boundary mutant | Measured: one killing test, six pass | Companion project, run 46262358597, job `h1-solution-matrix`, XML report |
| The same setting takes 82 to 101 seconds on three machines | Measured | Run 46268468845, all three jobs |
| `withHistory` aborts without the plugin | Measured with PIT 1.30.1, sourced in the source code of 1.30.2 | Run 46265924453, `ErroringHistoryFactory.java` |
| Incremental analysis has been a plugin of its own since 1.23.0 | Sourced | Release notes in PIT's repository, entry for 1.23.0 |
| The plugin has only version 0.0.1 and is built against PIT 1.16.1 | Sourced | Maven Central, metadata and POM, read on 2026-11-29 |
| Run times with history; after the change 75 mutants anew, 1,274 taken over, 1,349 in total | Measured, one run each; the numbers from the log (“Incremental analysis reduced number of mutations by 1274,” “Generated 1349 mutations”) | Run 46268468923 |
| Duration of the mutation analysis by number of threads | Measured, from the phase lines in the log | Run 46268468845, job `threads` |
| The runner has two cores with two threads each | Measured with `lscpu` on two runners of the unit-size measurement, not on the runner of the thread series | Runs 46273794795 and 46274316595 |
| PIT forms one unit per class, `mutationUnitSize` splits it | Sourced | Source code of PIT 1.30.2, `DefaultGrouper.java`, lines 21 to 45 |
| Run times by unit size | Measured, three rounds on one machine | Run 46274316595 on tag `chapter-07-unit-size` |
| For the whole project 69 to 113 seconds in the two thread series, depending on machine and number of threads | From the two thread series: fastest 69 (four real cores, four threads), slowest 112 to 113 (four real cores, one thread). Excluded are smaller work units and the full matrix, which lengthen the run on purpose. Not included is the measurement of the unit size: there the whole project took 119, 122, and 112 seconds on a third machine with one thread | Runs 46268468845, job `threads`, and 46280809572; the values of the third machine from run 46274316595 |
| Run times by number of threads on four real cores | Measured, three rounds on one machine (ARM, Neoverse-N2, four cores with one thread each according to `lscpu`) | Repository `astrapi69/silly-collection`, branch `experiment/pit-performance`, tag `chapter-07-arm64`, run 46280809572 |
| On another kind of machine the ratios shift as well | Derived from the middle values of the two thread series: the second thread saved 18 percent on the first runner (99 and 81 seconds) and 34 percent on the ARM runner (112 and 74 seconds) | Runs 46268468845, job `threads`, and 46280809572 |
| Why more than two threads bring hardly anything | Narrowed down, not proven | |
| Configuration of the history in Maven | Measured in the companion project: 15 mutants, taken from the history 0, 15, and 13 | Companion project, branch `experiment/maven-history`, tag `chapter-07-maven-history`, run 46273925738 |
| The threshold in the mutant of the chapter | Invented | Exercise, not a statement of fact |

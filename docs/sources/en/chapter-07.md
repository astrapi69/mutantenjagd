# Chapter 7: Performance

Sources and verification status of Chapter 7 of the book “Mutation Testing in Practice: Measuring Test Quality with Java and PIT.” The book names the key evidence at the end of the chapter; the full table is here.

## Sources and Verification Status

Where the table says nothing else, the measured values come from the repository `astrapi69/silly-collection`, branch `experiment/pit-performance`, tag `chapter-07-machines`, with PIT 1.30.2 on Java 25.0.5, measured on 2026-12-17. Every job records its machine in the file `pit-machine.txt` of its artifact.

| Claim in the chapter | Status | Source |
| --- | --- | --- |
| The test with 3 and 4 kills the mutant in the price example | Measured | Companion project, run 46260979093 |
| Project size, number of mutants, and their states | Measured. The 28 source files and the 35 classes with mutants are counted from the source tree and the XML report | Run 50035764777, job `threads`; XML report from run 46265924453 |
| Phases of the run, tests per mutant, slowest test | Measured | Run 50035764777, job `threads`, first round with four threads |
| Run times by number of threads | Measured, three rounds on one machine | Run 50035764777, job `threads` |
| Run times by operators, number of survivors | Measured, three rounds on one machine | Run 50035764777, job `mutators`. Test runs of the first round: 1,977, 2,396, and 3,513; in the other two rounds 1,966 and 1,959, 2,396 and 2,381, 3,526 and 3,582 |
| Run times by scope and with the full matrix | Measured, two rounds on one machine | Run 50035764777, job `scope-and-matrix`. Test runs of the first round: 3,549 by default and 38,688 with the full matrix; in the second 3,527 and 38,688 |
| Cross-check of the estimate from Chapter 3: extrapolated from the package `list` (10 source files, 582 mutants, 36 seconds of analysis) 1,630 mutants and 101 seconds, counted 1,347 and 79 | Derived from measured values | Run 50035764777, job `scope-and-matrix`, first round |
| In the check of Chapter 6, the full matrix shows that only one data row kills the boundary mutant | Measured: one killing test, six pass | Companion project, run 46262358597, job `h1-solution-matrix`, XML report |
| The same setting takes 80 to 121 seconds on four machines | Measured | Run 50035764777: job `threads` 80 to 90 seconds (AMD EPYC 9V45), job `mutators` 81 to 86 (Intel Xeon 6973P-C), job `scope-and-matrix` 86 and 91 (AMD EPYC 9V45, a different runner). Run 50035773592: 116 to 121 (AMD EPYC 7763) |
| The machines of the series: processor, cores and threads, memory, operating system | Measured in every job with `lscpu`, from `/proc/meminfo` and `/etc/os-release` | File `pit-machine.txt` in the artifact of every job. Threads: AMD EPYC 9V45 96-Core, 2 cores with 2 threads each, 16,366,632 kB, Ubuntu 26.04.1 (run 50035764777, job `threads`). Operators: Intel Xeon 6973P-C, 2 cores with 2 threads each, 16,365,616 kB, Ubuntu 26.04.1 (job `mutators`). Scope and full matrix: AMD EPYC 9V45 96-Core, 2 cores with 2 threads each, 16,366,592 kB, Ubuntu 26.04.1 (job `scope-and-matrix`). Work units: AMD EPYC 7763 64-Core, 2 cores with 2 threads each, 16,366,632 kB, Ubuntu 26.04.1 (run 50035773592). History: AMD EPYC 7763 64-Core, 2 cores with 2 threads each, 16,366,624 kB, Ubuntu 26.04.1 (run 50035769046). Four real cores: ARM Neoverse-N2, 4 cores with 1 thread each, 16,324,080 kB, Ubuntu 24.04.5 (run 50035753831). Each reports 4 processors and runs Java 25.0.5 (Temurin) |
| `withHistory` aborts without the plugin | Measured with PIT 1.30.1, sourced in the source code of 1.30.2 | Run 46265924453, `ErroringHistoryFactory.java` |
| Incremental analysis has been a plugin of its own since 1.23.0 | Sourced | Release notes in PIT's repository, entry for 1.23.0 |
| The plugin has only version 0.0.1 and is built against PIT 1.16.1 | Sourced | Maven Central, metadata and POM, read on 2026-11-29 |
| Run times with history; after the change 75 mutants anew, 1,274 taken over, 1,349 in total | Measured, one run each; the numbers from the log (“Incremental analysis reduced number of mutations by 1274,” “Generated 1349 mutations”) | Run 50035769046, job `history` |
| Duration of the mutation analysis by number of threads | Measured, from the phase lines in the log | Run 50035764777, job `threads` |
| The runner of the thread series has two cores with two threads each | Measured with `lscpu` on the runner of the thread series | Run 50035764777, job `threads`, file `pit-machine.txt` |
| PIT forms one unit per class, `mutationUnitSize` splits it | Sourced | Source code of PIT 1.30.2, `DefaultGrouper.java`, lines 21 to 45 |
| Run times by unit size | Measured, three rounds on one machine | Run 50035773592, job `unit-size` |
| For the whole project 72 to 146 seconds, depending on machine and number of threads | From the single runs with the project's setting and one unit per class: fastest 72 (four real cores, four threads), slowest 146 (AMD EPYC 7763, one thread; there 146, 141, and 144 seconds). Excluded are smaller work units and the full matrix, which lengthen the run on purpose | Runs 50035764777, job `threads`, 50035753831, and 50035773592 |
| Run times by number of threads on four real cores | Measured, three rounds on one machine (ARM, Neoverse-N2, four cores with one thread each according to `lscpu`) | Run 50035753831, job `threads-arm64` |
| On another kind of machine the ratios shift as well | Derived from the middle values of the two thread series: the second thread saved 18 percent on the first runner (100 and 82 seconds) and 33 percent on the ARM runner (116 and 78 seconds) | Runs 50035764777, job `threads`, and 50035753831 |
| Why more than two threads bring hardly anything | Narrowed down, not proven | |
| Configuration of the history in Maven | Measured in the companion project: 15 mutants, taken from the history 0, 15, and 13 | Companion project, branch `experiment/maven-history`, tag `chapter-07-maven-history`, run 46273925738 |
| The threshold in the mutant of the chapter | Invented | Exercise, not a statement of fact |

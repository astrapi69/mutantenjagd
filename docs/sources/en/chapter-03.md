# Chapter 3: Costs and Limits

Sources and verification status of Chapter 3 of the book “Mutation Testing in Practice: Measuring Test Quality with Java and PIT.” The book names the key evidence at the end of the chapter; the full table is here.

## Sources and Verification Status

Fourteen statements of fact in this chapter are sourced, eight measured, one is derived, and one is taken from Chapter 11 and measured there. Two places are deliberately marked as an assumption or a rule of thumb.

| Claim in the chapter | Status | Source |
| --- | --- | --- |
| At Google, 500 million tests run per day; classic mutation testing is considered infeasible there | Sourced | [Petrović et al., ICSE 2021](https://ar5iv.labs.arxiv.org/html/2103.07189) |
| Google mutates only changed lines in the code review | Sourced | [Petrović et al., Practical Mutation Testing at Scale](https://ar5iv.labs.arxiv.org/html/2102.11378) |
| Google generates only one mutant per line | Sourced | [Petrović et al., ICSE 2021](https://ar5iv.labs.arxiv.org/html/2103.07189) |
| Six years, 15 million mutants, more tests, correlation with real faults | Sourced | [Google Research](https://research.google/pubs/long-term-effects-of-mutation-testing/), [full text](https://www.arxiv.org/pdf/2103.07189) |
| PIT selects tests by coverage and sorts them by run time | Sourced | [PIT: FAQ](https://pitest.org/faq) |
| PIT uses one thread by default | Sourced and measured | [PIT: Maven Quick Start](https://pitest.org/quickstart/maven), source code of PIT 1.30.2, `PitMojo.java`, line 138, and `AutoSetThreads.java`, line 50, run 46262358597 |
| Incremental analysis is experimental and runs via `withHistory` | Sourced. That it has needed its own plugin since 1.23.0 is measured in Chapter 7 | [PIT: Incremental analysis](https://pitest.org/quickstart/incremental_analysis), PIT release notes for 1.23.0 |
| The built-in history mechanism does not work well in CI | Sourced, statement by the developer in the forum | [PIT users forum](https://groups.google.com/g/pitusers/c/tP1aIWf970M) |
| The Maven goal `scmMutationCoverage` was removed; the replacement is Arcmutate | Sourced, forum post of 2025 | [PIT users forum](https://groups.google.com/g/pitusers/c/PJ8kqod_8Q8) |
| PIT recommends frequent runs against changed code only and filters out some equivalent mutants itself | Sourced | [PIT: Home](https://pitest.org/), [PIT: Mutators](https://pitest.org/quickstart/mutators) |
| A test that depends on the test of another class and checks nothing kills three mutants under PIT; if it sets its state itself, they survive | Measured: 3 of 4 killed and test strength 100 percent versus 0 of 4 and test strength 0; on its own the test is red. The run across class boundaries ran once, with a forced alphabetical order in the shared test run | Run 46920965421 of 2026-12-02, jobs `o15-dependent-across-classes`, `o16-state-user-alone`, and `o14-independent-test`, tag `open-points-dependent-test` of the companion project; `o14-independent-test` also in run 46920016722 |
| If both tests are in the same class, the dependent test kills no mutant | Measured in two runs: 0 of 4 | Runs 46920016722 and 46920965421, job `o13-dependent-test` |
| The plugin runs a test class once in full to find its tests, and the process that checks the mutants begins with this search | Sourced from the source code. That this is the reason for the result within a class is derived | Source code of pitest-junit5-plugin 1.2.3, `JUnit5TestUnitFinder.java`, lines 89 to 95; source code of PIT 1.30.2, `MutationTestMinion.java`, lines 97 to 102 |
| Results with dependent tests fluctuate from run to run | Derived, not measured | |
| Time limit per test: the usual run time times 1.25 plus 4,000 milliseconds | Sourced. The example with 20 milliseconds is calculated from it | Source code of PIT 1.30.2, `PercentAndConstantTimeoutStrategy.java`, lines 24, 25, and 38; [PIT: Maven Quick Start](https://pitest.org/quickstart/maven) |
| In the `max` example, PIT 1.30.2 generates the boundary mutant, and it survives with each of the three operator settings | Measured | Run 46262358597 of 2026-11-29, jobs `h10-no-mutators`, `h10-defaults`, and `h10-stronger`, tag `chapters-01-06-hypotheses-round-1` of the companion project |
| In the `sum` example, the mutant that removes the check appears only with `DEFAULTS` or `STRONGER`, and it survives | Measured: with no setting three mutants, all killed; with both groups “removed conditional - replaced equality check with false,” survived | Run 46262358597, jobs `h10-no-mutators`, `h10-defaults`, and `h10-stronger`, tag `chapters-01-06-hypotheses-round-1` |
| The Maven call of the first run took about three and a half seconds, and the mutation analysis took less than one | Measured in the first run of 2026-11-28. In GitHub Actions, the same call with download and compile took 11 to 16 seconds, PIT itself 1 to 2 | Runs 46920016722 and 46920965421, job `o01-first-run` |
| For `isAdult`, PIT 1.30.2 generates no mutant with a fixed return of `false`; without the filter it appears and counts as killed | Measured: with the operator for fixed `false` returns 0 mutants; without the filter killed by the call for 19 | Run 46262358597, jobs `h2-false-returns` and `h2-without-return-filter`, tag `chapter-06-repairs-merged` |
| The filter sees only the value loaded last before the return | Sourced from the source code | Source code of PIT 1.30.2: `EquivalentReturnMutationFilter.java`, lines 55 to 69 (which constant belongs to which return), and `EmptyReturnsFilter.java`, lines 45 to 58 (the pattern before the jump back) |
| Three further methods: with the filter nine mutants, without twelve, all killed; in the mirror-image one the fixed return of `true` is missing, in the other two `false` | Measured, counted per method from the XML report | Run 46263777394 of 2026-11-29, jobs `h2b-return-shapes` and `h2b-return-shapes-without-filter`, tag `chapters-01-06-return-shapes` |
| The finding has been open in PIT's issue tracker since January 2020 | Sourced, read on 2026-11-29 | [hcoles/pitest, issue 725](https://github.com/hcoles/pitest/issues/725) |
| Example calculation with 2,000 mutants and 30 seconds | Assumed numbers | Marked as an assumption in the text |
| Table “Pays off” | Rule of thumb | Marked as a rule of thumb in the text |
| Tests from faulty code killed all mutants and pinned all built-in errors | Taken from Chapter 11, measured there | Chapter 11, third measurement |
| Discount at ten and at twelve percent: 15 tests green each, 4 of 4 mutants killed, lines 6 of 6 | Measured, one run each, with the companion project's tests; the tests in the chapter show the same values written as in the example | Companion project, branch `experiment/right-versions`, tag `chapters-03-11-right-versions`, run 49579382563, job `r01-discount` |

# Chapter 2: What Mutation Testing Is

Sources and verification status of Chapter 2 of the book “Mutation Testing in Practice: Measuring Test Quality with Java and PIT.” The book names the key evidence at the end of the chapter; the full table is here.

## Sources and Verification Status

Nineteen statements in this chapter are sourced, four measured, one is derived, one is an assessment. Where the text was corrected after the check, the row says so.

| Claim in the chapter | Status | Source |
| --- | --- | --- |
| A mutant dies only if the location is reached, the state differs, and the test checks the result | Sourced. Papadakis et al. (2019) name four conditions and separate propagation to the output from checking by the test; the chapter combines both in the third rule | Papadakis et al.: Mutation Testing Advances: An Analysis and Survey, Advances in Computers, 2019, Section 4 of the [preprint](https://mutationtesting.uni.lu/survey.pdf), [doi:10.1016/bs.adcom.2018.03.015](https://doi.org/10.1016/bs.adcom.2018.03.015) |
| Against a mutant, PIT executes only the tests that cover the changed line | Sourced | [PIT: FAQ](https://pitest.org/faq) |
| PIT's default operators: Conditionals Boundary, Increments, Invert Negatives, Math, Negate Conditionals, Void Method Calls, and the return mutators | Sourced | [PIT: Mutators](https://pitest.org/quickstart/mutators) |
| Remove Conditionals isn't active by default in PIT | Sourced, text corrected | [PIT: Mutators](https://pitest.org/quickstart/mutators) |
| The Increments operator applies only to local variables, the Math operator to integer and floating-point arithmetic | Sourced | [PIT: Mutators](https://pitest.org/quickstart/mutators) |
| Number constants and calls of methods with a return value stay unchanged in the default setting | Sourced | Source code of PIT 1.30.2, `Mutator.java`, lines 82 to 98: the list used when nothing is set holds neither `INLINE_CONSTS` nor `NON_VOID_METHOD_CALLS` |
| PIT leaves out calls of the common logging libraries | Sourced | Source code of PIT 1.30.2, `LoggingCallsFilterFactory.java`, lines 22 to 24 (the filter `FLOGCALL` is on when nothing is set), and `ReportOptions.java`, lines 71 to 78 (six packages) |
| Mutation score is the number of killed mutants divided by all mutants | Sourced and measured: That's how PIT calculates it: 3 of 4 gives 75 percent. Part of the literature divides only by the non-equivalent mutants | Papadakis et al. 2019, Section 2; Jia, Harman: An Analysis and Survey of the Development of Mutation Testing, IEEE Transactions on Software Engineering 37(5), 2011, Sections I and II.B, [doi:10.1109/TSE.2010.62](https://doi.org/10.1109/TSE.2010.62); Run 46920016722 of 2026-12-02, job `o01-first-run` |
| Competent programmer hypothesis and coupling effect; both go back to the 1978 paper | Sourced | Jia, Harman 2011, Section II.A |
| Lipton 1971, DeMillo, Lipton, and Sayward 1978 | Sourced. The 1978 paper is sourced through its bibliographic entry, not read in full | Jia, Harman 2011, Section I; DeMillo, Lipton, Sayward: Hints on Test Data Selection, Computer 11(4), 1978, [doi:10.1109/C-M.1978.218136](https://doi.org/10.1109/C-M.1978.218136) |
| Equivalent mutants are an obstacle to broad application, and detecting all of them automatically is impossible | Sourced | Jia, Harman 2011 |
| Strong and weak mutation; weak saves effort and says less | Sourced | Jia, Harman 2011; Papadakis et al. 2019 |
| In PIT, a mutant counts as killed when a test fails | Sourced. That this comes closest to strong mutation is the chapter's classification, not the page's | [PIT: Home](https://pitest.org/) |
| First-order and higher-order mutants; most tools work with first-order mutants | Sourced. For PIT read from the report: each entry names an operator and a location | Jia, Harman 2011; Papadakis et al. 2019 |
| The number of combinations grows sharply, the assignment is lost, first-order mutants remain the method of choice | Assessment. The literature also reports advantages of higher order | Papadakis et al. 2019 |
| Fuzzing works with unexpected and distorted inputs and looks for errors and security holes | Sourced | [OWASP: Fuzzing](https://owasp.org/www-community/Fuzzing) |
| Chaos engineering checks whether a system withstands disturbances in operation, such as crashing servers and dropped network connections | Sourced | [Principles of Chaos Engineering](https://principlesofchaos.org/) |
| Fuzzing, fault injection, and chaos engineering don't check the tests | Derived from the definitions | |
| In the first example: four mutants, three killed, five test runs | Measured | Run 46920016722 of 2026-12-02, job `o01-first-run`, tag `chapter-01-start` of the companion project |
| With the group STRONGER: five mutants, four killed, 80 percent | Measured in the configuration of the third stage from Chapter 4, which besides STRONGER sets only scope, threads, report formats, and an exclusion that matches no class here | Run 46920016722, job `o07-stage-3`, tag `chapter-01-start` |
| The Thoughtworks Technology Radar has listed mutation testing under “Adopt” since November 2026 and justifies it with AI-generated tests | Sourced, read on 2026-12-02 | [Thoughtworks Technology Radar](https://www.thoughtworks.com/de-de/radar/techniques/mutation-testing) |
| `AgeCheck` with the tests for 30 and 10: three mutants, the boundary mutant survives; the `FRETEQUIV` filter removes the fourth | Measured | Run 46920016722, job `o08-control-whole-project`, tag `kapitel-06-start`; for the filter, run 46262358597, jobs `h2-false-returns` and `h2-without-return-filter`; with the same two tests and without the filter (four mutants, the fourth killed), run 50001500103, job `m3-age-check-without-filter`, tag `chapter-06-start` |
| Test strength is the number of killed mutants divided by the covered mutants | Sourced: detected mutants divided by mutants with coverage | PIT 1.30.2 source code, `MutationStatistics.java`, lines 126 to 128, and `ScorePrecursor.java`, lines 34 to 42 |
| A timeout counts as a detected mutant | Sourced, for PIT as well: `TIMED_OUT` counts as detected and goes into the number behind “Killed” | [Stryker: Mutant states](https://stryker-mutator.io/docs/mutation-testing-elements/mutant-states-and-metrics/), PIT 1.30.2 source code, `DetectionStatus.java`, line 37, and `MutationStatistics.java`, lines 84 to 106 |
| The counting-down loop runs into the time limit with the Math mutant; PIT lists it under “Killed” | Measured: five mutants, all five under “Killed,” of which one `TIMED_OUT`; for the Math operator one `KILLED` and one `TIMED_OUT` | Run 46263777394 of 2026-11-29, job `h6-timeout`, tag `chapters-01-06-return-shapes` of the companion project |

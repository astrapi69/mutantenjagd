# Chapter 10: Rolling It Out to the Team

Sources and verification status of Chapter 10 of the book “Mutation Testing in Practice: Measuring Test Quality with Java and PIT.” The book names the key evidence at the end of the chapter; the full table is here.

## Sources and Verification Status

Where the table names nothing else, the measured values come from the companion project `astrapi69/mutantenjagd`, branch `experiment/chapter-10`, tag `chapter-10-score-as-target`, run 46714556046, with PIT 1.30.2, all runs on one machine and restricted to the package `legacy`. Every value comes from a single run.

| Claim in the chapter | Status | Source |
| --- | --- | --- |
| Five runs with the same tests: 33, 27, 57, 67, and 100 percent, detected 4, 4, 4, 2, and 3 | Measured | Scenarios 01 to 05 |
| Tests of one class brought up to date: 7 of 12; plus the exclusion: 7 of 7 | Measured | Scenarios 07 and 08 |
| Test without an assertion: 6 of 12, lines 10 of 11, test strength 50 | Measured; that this would become two lines of the baseline file is derived, the file was not written in this run | Scenario 06 |
| The two killed mutants sit in `number < 1`, three survive | Measured, from the XML report | Scenario 06 |
| Why they die: exception for the number 1 | Derived from the source code | Package `legacy` on the named commit |
| Four tests that check the result: 22 tests green, 9 of 12, lines 11 of 11, test strength 75; all five mutants of `InvoiceNumber` killed, the empty text included | Measured, one run, on the state of the tag `chapter-10-score-as-target` | Companion project, branch `experiment/right-versions`, tag `chapters-03-11-right-versions`, run 49579382563, job `r03-invoice-number`, state 3 |
| A test without an assertion is written in two minutes; tests that check take hardly more time | Assessment, not measured | |
| The test strength fell from 57 to 50 percent, as the only number in PIT's summary that got worse | Measured: score, coverage, and count rise, the number without coverage falls from 5 to 0, the test strength falls; in the XML report the number of survivors rises from 3 to 6 | Scenarios 01 and 06 |
| The test strength falls only as long as the new tests kill a smaller share of the newly reached mutants than the old tests do of theirs: here two of five against four of seven | Derived from the measured numbers: before, 4 of 7 mutants with coverage killed, after, 6 of 12 | Scenarios 01 and 06 |
| None of the four settings raised the number of detected mutants | Measured | Scenarios 01 to 05 |
| All four ways change exclusions, target classes, or operators | Measured: the calls of the runs | Scenarios 02 to 05 |
| Exclusion and smaller scope can't raise the count | Derived: they take mutants away; measured, it stayed the same with the exclusion | Scenario 02 |
| With a fixed configuration the count rises only when tests detect more | Derived; that a sharpened test suffices for it is measured in Chapter 9 | Chapter 9 |
| Same scope as a condition for a comparison: the chapter's measurement shows it | Derived from Scenario 03; for the operators it is measured in Chapter 2, for the exclusions in Chapter 9, both taken from there | Scenario 03, Chapter 2, Chapter 9 |
| The number rises without any test having to get better | Expectation, supported by runs 01 to 05 | |
| “27 to 100,” “73 points,” “42 percentage points,” “1,200 in half a year” | Calculated from the measured values and the numbers of the task | |
| A change of operators or an exclusion is in the diff; the baseline file can't shrink without it showing in the diff | Follows from the file and the configuration being in the repository; not measured | Chapter 8 |
| When a metric becomes a target, the cheapest way to it is close at hand | Assessment, based on Goodhart's law; Chapter 1 sources its origin and wording | Chapter 1 |
| The baseline file grows only when a pull request rewrites it; it is called `mutation-baseline.txt` in Chapter 8 and `legacy-baseline.txt` in Chapter 9 | Taken from Chapters 8 and 9 | |
| What counts is the lines with mutants, not the comment lines that mutation-ratchet 1.3.0 writes before each class | Taken from Chapter 8, measured there | Chapter 8 |
| Between two teams all conditions are rarely met; a team with a lot of generated code excludes more | Assessment | |
| After a performance target each team chooses the settings that keep it on top | Expectation, not measured | |
| Comparable with the same tool, same version, same operators, same exclusions, and same scope | Taken from Chapter 2 | |
| With `STRONGER` the same tests killed four instead of three mutants | Taken from Chapter 2 | |
| Exclusions for generated code and pure data classes | Taken from Chapter 5 | |
| “Has no tests” is no reason for an exclusion | Taken from Chapter 9 | |
| One of four real projects also runs `STRONGER`, the rows of the table are not comparable | Taken from Chapter 8 | |
| The score as a threshold just below the current state | Taken from Chapter 8 | |
| 100 percent line coverage next to 75 percent killed mutants | Taken from Chapter 1 | |
| `LateFee`: full line coverage, three of four mutants survive; three new lines after the improvement | Taken from Chapter 9 | |
| The shifted boundary, the wrong calculation, the missing fee | Derived from the three mutants of `LateFee` | Chapter 9 |
| 1,347 mutants, one to two and a half minutes depending on machine and number of threads | Taken from Chapter 7: single runs from 72 to 146 seconds | Chapter 7 |
| In the pull request only what changed runs; nobody waits for it at a desk | The first part taken from Chapters 8 and 9; the second follows from the run being in the pipeline and is not measured | |
| Freezing at 33 percent with one call and one file; a cleanup project up front is not necessary | The freezing taken from Chapter 9, the second part follows from it | |
| Working time is the larger part of the bill; setup, first evaluation, ongoing operation | Rule of thumb from Chapter 3, no measurement | |
| No missing code, no misunderstood requirement; a high value doesn't mean free of defects | Taken from Chapter 3 | |
| Google's evaluation over six years and 15 million mutants | Taken from Chapter 3, sourced there | |
| The road map and the agreement for old classes | Taken from Chapter 9 | |
| The four metrics and their classification, the report per team and quarter | Recommendation | |
| The sentences “This is how you say it” and “What you don't say,” the one page, the three steps for the team | Recommendation | |
| “The strongest argument” | Assessment | |
| The conversation with the five questions, the 85 percent coverage in the first question, the project in the mutant of the chapter | Invented | Task, not a statement of fact |

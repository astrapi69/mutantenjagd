# Chapter 9: Legacy Code

Sources and verification status of Chapter 9 of the book “Mutation Testing in Practice: Measuring Test Quality with Java and PIT.” The book names the key evidence at the end of the chapter; the full table is here.

## Sources and Verification Status

Where the table names nothing else, the measured values come from the companion project `astrapi69/mutantenjagd`, branch `experiment/chapter-09`, tag `chapter-09-legacy-introduction`, run 46711195618, with PIT 1.30.2, Maven 3.9.15, and Java 21, all runs on one machine and restricted to the package `legacy` with `targetClasses`. Every value comes from a single run.

| Claim in the chapter | Status | Source |
| --- | --- | --- |
| First run: 12 mutants, 4 killed, 5 without coverage, test strength 57, lines 6 of 11 | Measured | Scenario 01 |
| Distribution of the mutants over the three classes | Measured, counted from the XML report | Scenario 01 |
| The survivors of `LateFee`: boundary, division, return 0 | Measured | Scenario 01, XML report |
| What the mutants mean in words (a hundred times as large, one day earlier, multiplied by 100) | Derived from the source code and the test values | Package `legacy` on the named commit |
| `LateFee` has full line coverage | Derived: 6 of 6 lines without `InvoiceNumber` | Scenario 08 |
| Table of the three rules against “unchanged,” “test class deleted,” and “swap” | Measured, except for two cells of threshold 80, see next row | Scenarios 01a to 04a |
| Threshold 80 is red in all three columns | Measured for the unchanged state; for “test class deleted” and “swap” derived from the measured scores 8 and 33 | Scenarios 01a, 03, and 04 |
| After the swap PIT reports the same three lines | Measured | Scenarios 01 and 04 |
| Output of the ratchet for the swap | Measured | Scenario 04 |
| With mutation-ratchet 1.3.0, `mvn mutation-ratchet:update` writes the file to the path from `-DmutationRatchet.baseline` | Measured on 2026-12-17 in the companion project with a different path, not with `legacy-baseline.txt`; with 1.1.0 likewise on 2026-12-11 | Companion project, branch `experiment/ratchet-plugin-1.3.0-deleted-test`, tag `chapter-08-ratchet-plugin-1.3.0-deleted-test`, run 49975404793; with 1.1.0 tag `chapter-08-ratchet-plugin-deleted-test`, run 48816978259 |
| In large projects the swap is the normal case | Assessment, not measured | |
| Freezing: four lines, check green at 33 percent | Measured | Scenario 02 |
| After bringing the tests up to date: 7 of 12, test strength 100, three new lines in the diff | Measured | Scenario 05 |
| New class with a weak test: 4 of 14, ratchet green, threshold 80 on the changed classes red | Measured; the changed classes determined in the run against `HEAD` instead of against `origin/main`, the new files registered for that with `git add -N` | Scenarios 06 and 06a |
| New class with a good test: ratchet reports two additions, threshold 80 green | Measured; the check after rewriting the file did not run here, that it is green follows from Scenario 05 | Scenarios 07 and 07a |
| Threshold 80 for new code | Rule of thumb | |
| Anyone who only brings tests up to date gives the run on the changed classes nothing to do | Derived from the gap named in Chapter 8, not measured here | |
| A small fix to a large, poorly tested class can fail at the threshold | Derived from the behavior of `targetClasses`, not measured | |
| The updated tests of `LateFee` as code | Verbatim from the scenario | Scenario 05, `.github/scripts/chapter-09-scenario.py`, function `touched_class_cleaned_up` |
| Exclusion of `InvoiceNumber`: 7 mutants, 57 percent, lines 6 of 6 | Measured | Scenario 08 |
| With four tests for `InvoiceNumber`: 12 mutants, 9 detected, 75 percent, lines 11 of 11, all five mutants of the class killed | Measured, one run, on the state of the tag `chapter-10-score-as-target`, whose sources and tests under `src` match those of this chapter | Companion project, branch `experiment/right-versions`, tag `chapters-03-11-right-versions`, run 49579382563, job `r03-invoice-number`, state 3 |
| The time follows the number of mutants | Taken from Chapter 7, measured there by comparing project and package; derived for a run on changed classes in a large project | |
| What the history overlooks | Taken from Chapter 8 | |
| Order of the work, rule of thumb “survivors first,” the road map, the warning against a target date | Assessment | |
| The project in the solution and in the mutant of the chapter, the line counts 4,100 and 5,300 | Invented | Task, not a statement of fact |

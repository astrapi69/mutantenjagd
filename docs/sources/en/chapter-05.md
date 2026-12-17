# Chapter 5: Reading Reports

Sources and verification status of Chapter 5 of the book “Mutation Testing in Practice: Measuring Test Quality with Java and PIT.” The book names the key evidence at the end of the chapter; the full table is here.

## Sources and Verification Status

Three claims are sourced, nine measured, one is refuted by measurement, and one is read from the report. The two figures are rendered from the reports of a run in GitHub Actions. Two parameters come from the documentation and have not been executed.

| Claim in the chapter | Status | Source |
| --- | --- | --- |
| In the first run, the boundary mutant survives | Measured | Run of 2026-11-28 with PIT 1.30.2; repeated in run 46920016722 of 2026-12-02, job `o01-first-run`, tag `chapter-01-start` of the companion project |
| Meaning of the four colors in the report | Sourced | [PIT: Startseite](https://pitest.org/) |
| Format of the entries, for example “changed conditional boundary → SURVIVED” | Sourced via a report in the user forum | [PIT-Nutzerforum](https://groups.google.com/g/pitusers/c/JaWYKJP_2Eo) |
| Description “removed conditional - replaced comparison check with true” | Sourced from the source code and measured: the report of the example with STRONGER lists the entry in line 11 | Source code of PIT 1.30.2, [`RemoveConditionalMutator.java`](https://github.com/hcoles/pitest/blob/1.30.2/pitest/src/main/java/org/pitest/mutationtest/engine/gregor/mutators/RemoveConditionalMutator.java), lines 22, 58, and 59; run 47060798677, job `o17-stronger-before-correction`, tag `chapter-01-start` |
| With STRONGER, no mutant is added in the example | Refuted by measurement: with STRONGER 5 mutants instead of 4 | Runs of 2026-11-29 |
| The five entries in the HTML report of the example with STRONGER | Read from the report | Screenshots of 2026-11-29; the same five entries in run 47060798677, job `o17-stronger-before-correction` |
| The two figures of the class view, before and after the correction | Rendered from the HTML reports of the run, at double resolution for print, and cropped. They show the same as the screenshots of 2026-11-29: the same five mutants with the same status and the same 15 active operators | Run 47060798677 of 2026-12-03, jobs `o17-stronger-before-correction` (tag `chapter-01-start`) and `o18-stronger-after-correction` (tag `chapter-01-corrected`) of the companion project |
| Overview with STRONGER: Line Coverage 6/6, Mutation Coverage and Test Strength 4/5 before and 5/5 after the correction | Measured | Run 47060798677 of 2026-12-03, jobs `o17-stronger-before-correction` and `o18-stronger-after-correction` |
| The test turns red against the original, after the correction the mutant dies | Measured: Against the original, one of six tests fails, the call for 100 (“expected: <0> but was: <1>”). After the correction, all six are green and 4 of 4 mutants are killed | Run 46920016722, jobs `o03-boundary-test-on-faulty-code` (tag `chapter-01-boundary-test`) and `o04-boundary-test-on-corrected-code` (tag `chapter-01-corrected`) |
| The console reports “2 tests examined” while the report lists six tests; in the extended companion project “10 tests examined” with 11 and with 15 Surefire tests. The number counts the non-abstract classes that PIT searches for tests | Measured; the reading is sourced from the source code of PIT 1.30.2 (`DefaultCodeSource.java`, lines 46 to 51; `DefaultCoverageGenerator.java`, lines 91 to 100; `MutationCoverage.java`, line 330) | Run 46920016722, job `o04-boundary-test-on-corrected-code`, tag `chapter-01-corrected`; run 46259533926, tag `kapitel-06-start`, and run 46260979093, tag `chapter-06-strengthened`, job `pit` in each |
| In the extended companion project, the page of `DiscountCalculator` lists seven tests, among them `checkoutSubtractsDiscount` from `OrderServiceTest` | Measured | Run 46259533926, job `pit`, HTML report in the artifact `pit-report` |
| `excludedMethods` with `toString` and `hashCode` removes their mutants from the run | Measured on an example class: 8 mutants, 4 killed, 4 without coverage; with the exclusion 4 mutants, 4 killed | Run 46920016722, jobs `o10-excluded-methods-off` and `o11-excluded-methods-on`, tag `open-points-round-1` |
| Structure of the file `mutations.csv` | Measured: four lines for four mutants, seven fields per line | Run 46920016722, job `o09-csv`, tag `chapter-01-start` |
| `AgeCheck`: the boundary mutant survives with the tests for 30 and 10. `ShippingCalculator`: the mutant on the surcharge survives although a test executes the line | Measured | Run 46259533926, job `pit`, tag `kapitel-06-start`, file `mutations.xml` in the artifact `pit-report` |
| The entry from `mutations.xml` | Measured: from the report, shortened by `mutatedClass`, `methodDescription`, `indexes`, and `blocks`; the report has 15 entries, one per line | Run 46259533926, job `pit`, file `pit-reports/mutations.xml` in the artifact `pit-report` |
| `excludedClasses` and `avoidCallsTo` | From the documentation, not executed | [PIT: Maven Quick Start](https://pitest.org/quickstart/maven) |

# Chapter 5: Reading Reports

Sources and verification status of Chapter 5 of the book “Mutation Testing in Practice: Measuring Test Quality with Java and PIT.” The book names the key evidence at the end of the chapter; the full table is here.

## Sources and Verification Status

Five claims are sourced, five measured, one is refuted by measurement, and one is read from the report. The two figures are rendered from the reports of a run in GitHub Actions. Two parameters come from the documentation and have not been executed.

| Claim in the chapter | Status | Source |
| --- | --- | --- |
| In the first run, the boundary mutant survives | Measured | Run of 2026-11-28 with PIT 1.30.2; repeated in run 46920016722 of 2026-12-02, job `o01-first-run`, tag `chapter-01-start` of the companion project |
| The documentation describes STRONGER as the default group plus the switch operator and a Remove Conditionals variant. According to the report, PIT 1.30.2 activates all four variants and leaves out Negate Conditionals | Sourced | [PIT: Mutators](https://pitest.org/quickstart/mutators) |
| `REMOVE_CONDITIONALS_ORDER_IF` concerns magnitude comparisons and forces the if branch | Sourced, also listed as an available operator in the log of the run | [PIT: Mutators](https://pitest.org/quickstart/mutators) |
| Meaning of the four colors in the report | Sourced | [PIT: Startseite](https://pitest.org/) |
| Format of the entries, for example “changed conditional boundary → SURVIVED” | Sourced via a report in the user forum | [PIT-Nutzerforum](https://groups.google.com/g/pitusers/c/JaWYKJP_2Eo) |
| Description “removed conditional - replaced comparison check with true” | Sourced via a published report | [MethodAtlas-Bericht](https://accenture.github.io/MethodAtlas/pitest/org.egothor.methodatlas.emit/GitHubAnnotationsEmitter.java.html) |
| With STRONGER, no mutant is added in the example | Refuted by measurement: with STRONGER 5 mutants instead of 4 | Runs of 2026-11-29 |
| Group and single operator can be combined in `mutators` | Measured: The combination is accepted, ORDER\_IF is active. With the named group DEFAULTS, however, Negate Conditionals is missing, but two ELSE variants of Remove Conditionals are active. The cross-check with DEFAULTS alone confirms: the named group contains no Negate Conditionals | Run and screenshots of 2026-11-29, cross-check of the same day |
| The two entries in the HTML report of the example | Read from the report | Screenshots of 2026-11-29 |
| The two figures of the class view, before and after the correction | Rendered from the HTML reports of the run, at double resolution for print, and cropped. They show the same as the screenshots of 2026-11-29: the same five mutants with the same status and the same 15 active operators | Run 47060798677 of 2026-12-03, jobs `o17-stronger-before-correction` (tag `chapter-01-start`) and `o18-stronger-after-correction` (tag `chapter-01-corrected`) of the companion project |
| The test turns red against the original, after the correction the mutant dies | Measured: Against the original, one of six tests fails, the call for 100 (“expected: <0> but was: <1>”). After the correction, all six are green and 4 of 4 mutants are killed | Run 46920016722, jobs `o03-boundary-test-on-faulty-code` (tag `chapter-01-boundary-test`) and `o04-boundary-test-on-corrected-code` (tag `chapter-01-corrected`) |
| `excludedMethods` with `toString` and `hashCode` removes their mutants from the run | Measured on an example class: 8 mutants, 4 killed, 4 without coverage; with the exclusion 4 mutants, 4 killed | Run 46920016722, jobs `o10-excluded-methods-off` and `o11-excluded-methods-on`, tag `open-points-round-1` |
| Structure of the file `mutations.csv` | Measured: four lines for four mutants, seven fields per line | Run 46920016722, job `o09-csv`, tag `chapter-01-start` |
| `excludedClasses` and `avoidCallsTo` | From the documentation, not executed | [PIT: Maven Quick Start](https://pitest.org/quickstart/maven) |

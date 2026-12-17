# Chapter 6: Tests That Kill Mutants

Sources and verification status of Chapter 6 of the book “Mutation Testing in Practice: Measuring Test Quality with Java and PIT.” The book names the key evidence at the end of the chapter; the full table is here.

## Sources and Verification Status

Five claims are sourced, eleven measured, one is derived, one is marked as a rule of thumb.

| Claim in the chapter | Status | Source |
| --- | --- | --- |
| After the correction, 4 of 4 mutants are dead, and with STRONGER 5 of 5 | Measured | Runs and screenshots of 2026-11-29 with PIT 1.30.2 |
| Behavior of the operators Null, Empty, Primitive, True and False Returns, Math, and Void Method Calls | Sourced | [PIT: Mutators](https://pitest.org/quickstart/mutators) |
| JUnit automatically converts texts from `@CsvSource` into matching types | Sourced | [JUnit 6.1.0: Parameterized Tests](https://docs.junit.org/6.1.0/writing-tests/parameterized-classes-and-tests.html) |
| Hypothesis shrinks a counterexample to the simplest case | Sourced | [Hypothesis on PyPI](https://pypi.org/project/hypothesis/6.151.10/) |
| jqwik has not been intended for AI agents since version 1.10 | Sourced | [jqwik Release Notes](https://jqwik.net/release-notes.html) |
| Equivalence partitioning and boundary value analysis: one representative per class, plus the values at the boundaries | Sourced | ISTQB: [Certified Tester Foundation Level Syllabus v4.0.1](https://istqb.org/wp-content/uploads/2024/11/ISTQB_CTFL_Syllabus_v4.0.1.pdf), sections 4.2.1 and 4.2.2 |
| The example with `@MethodSource` runs, and its three rows kill all four mutants | Measured: 3 calls green, 4 of 4 killed | Run 46920016722 of 2026-12-02, job `o12-method-source`, tag `open-points-round-1` of the companion project |
| The data row with 100 kills the boundary mutant | Measured: the XML report names the second call of the parameterized test as the killing test | Run 46259533926 |
| The other three data rows kill no mutant that the original tests don't already kill | Measured: without the row with 100, three of four killed; without any one of the other rows, four of four | Run 46262358597 |
| The call of `auditLog.record` is removed and the mutant survives without `verify` | Measured | Run 46259533926 |
| Mockito runs with JUnit 6 | Measured for `mockito-core` 5.24.0 with `mock()`, JUnit 6.1.3, and PIT 1.30.2. The module `mockito-junit-jupiter` has not been checked | Run 46259533926 |
| The mutant in the price example survives with the factor 1 | Measured | Run 46259533926 |
| Starting state of the companion project: 15 mutants, 9 killed, 22 of 22 lines covered | Measured | Run 46259533926 |
| The mutant on `cost = cost + 3` appears under Math | Measured | Run 46259533926 |
| The repairs of the weak tests and the variant with `verify` kill the survivors | Measured: 15 of 15 mutants killed, 22 of 22 lines covered | Run 46260979093 |
| With only one branch tested, the negated condition still dies; of Remove Conditionals the variant that switches off the untested branch survives | Measured on `ShippingCalculator` with the one test `assertEquals(8, calculator.shippingCost(20))`: with no setting “negated conditional” killed; with `STRONGER` “replaced comparison check with false” killed, “replaced comparison check with true” survived. The boundary mutant survives in both runs | Companion project, branch `experiment/book-review-2026-12-17`: run 50018516318, job `m10-one-branch-exact-value`, tag `book-review-2026-12-17-doubts`, on the state of the tag `chapter-06-start` |
| In the example that rejects negative quantities, the mutant that turns `< 0` into `<= 0` survives without the test for the quantity 0 | Derived, not measured; the example is not included in the companion project | |
| The four conditions for when it is enough | Rule of thumb | Marked as a rule of thumb in the text |

Run 46259533926 is the GitHub Actions run of 2026-11-29 on the tag `kapitel-06-start` of the companion project (the tag `chapter-06-start` holds the same classes and tests, only with the comments of the tests in English), run 46260979093 the one, also of 2026-11-29, on the tag `chapter-06-strengthened` with the strengthened tests. Both ran with PIT 1.30.2, Java 21.0.13, and Maven 3.9.15, without any `mutators` specified.

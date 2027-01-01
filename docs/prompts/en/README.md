# Prompts for the AI Assistant

The seven prompts from appendix E of the book "Mutation Testing in Practice: Measuring Test Quality with Java and PIT" (editions after 1.1.1), one per file and in the wording of the book. The examples use classes from the book: put in your class, your concept, and your file names. Strictly speaking, that gives even a measured prompt a different wording than in the run.

| No. | Prompt | Status |
| --- | --- | --- |
| 1 | [The Description from the Concept](prompt-1-description.md) | Not measured |
| 2 | [The Acceptance Tests from the Description](prompt-2-acceptance-tests.md) | Not measured |
| 3 | [The Protection of the Acceptance Tests](prompt-3-protection.md) | Measured, nine loops |
| 4 | [The Goal, Preceded by Two Rules](prompt-4-goal.md) | Measured, 36 and nine loops |
| 5 | [The Sentence for the Goal That Can't Be Reached](prompt-5-unreachable-goal.md) | Not measured |
| 6 | [The Comparison at the End](prompt-6-comparison.md) | Not measured |
| 7 | [The Marking of Existing Tests](prompt-7-marking.md) | Not measured as a prompt of its own |

- **Measured** means: this wording ran in the chapter named, on a small class and with three models from one provider. It doesn't mean that it does the same for you. A loop is one conversation of at most four rounds; after every round with changes, the pipeline measures. The measured prompts ran in German and stand here in translation.
- **Not measured** means: the wording follows from what the chapters measured, but no run backs it. Take it as a suggestion and check the result.

## New Code

1. Prompt 1 writes the description from the concept.
2. **A person who knows the rules approves the description.** There is no prompt for this step.
3. Prompt 2 writes the acceptance tests from the description. They belong in the review too.
4. Prompts 3, 4, and 5 go into one message together. Only 3 and 4 were measured together.
5. Prompt 6 compares the description with the acceptance tests at the end.

## Existing Code

This order is a recommendation and not a measured result.

1. Prompt 7 marks the tests whose expectation is in no description.
2. The file of detected mutants goes into the repository, the ratchet into the full run. It takes no prompt.
3. Class by class, the riskiest first: prompt 1, a person's approval, prompt 2. If an acceptance test is red against the code, that is a find. Clarify who is right before anything is made green.
4. With every class, replace the marked tests or remove the mark where the description now carries the expectation, and bring the baseline file up to date.

## What a Pipeline Can Show

That there is a description, that the acceptance tests are green and untouched, that the score hasn't fallen, and that nothing was switched off. A mutation run doesn't measure whether code is clean, and whether the description is right is known only to somebody who knows the rules.

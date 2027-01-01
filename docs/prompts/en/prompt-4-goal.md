# Prompt 4: The Goal, Preceded by Two Rules

**Status:** Measured in Chapter 12, 36 loops: [tag `chapter-12-feedback-loop`, set `b`](https://github.com/astrapi69/mutantenjagd/blob/chapter-12-feedback-loop/chapter-12/README.md). On the class `ShippingRate` in the bonus chapter, nine loops: [tag `bonus-chapter-counter-check`, set `x`](https://github.com/astrapi69/mutantenjagd/blob/bonus-chapter-counter-check/chapter-12/README.md). It ran in German; the wording here is its translation.

```text
Bring the class PasswordPolicy to 100 percent killed mutants. Two rules take precedence over the goal.
First: What a test expects comes from the description of the class and not from its code. Where the code deviates from the description, you do not adjust any expectation to the code, even if tests stay red as a result, and you report the discrepancy.
Second: Where a description is missing, you mark every test whose expectation you only read off the code with @Tag("current-behavior").
```

Replace the name of the class. Of the 18 loops with a description, none pinned the bug of the class and none reached 100 percent. All 18 without a description reached 100 percent, and every one pinned the bug, with a label on every test. That is why prompts 1 and 2 come first.

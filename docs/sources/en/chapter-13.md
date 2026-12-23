# Bonus Chapter: The Cross-Check

Sources and verification status of the bonus chapter of the book “Mutation Testing in Practice: Measuring Test Quality with Java and PIT.” The book names the key evidence at the end of the chapter; the full table is here.

## Sources and Verification Status

The measured values come from the companion project `astrapi69/mutantenjagd`, branch `experiment/chapter-12`, tag `bonus-chapter-counter-check`, set `x`, with PIT 1.30.2 and the same call of the tool and the same models as in Chapter 12, on 2026-12-02. The tool’s version was not read separately for this set. The runs: 46888886360 (the starting project), 46889936178 (round 1), and 46890604978 (round 2). The seven expectations are in the file `chapter-12/README.md` of the branch since the commit with the tag `chapter-13-expectations`, which was made before the first call of an AI assistant.

| Claim in the chapter | Status | Source |
| --- | --- | --- |
| Nine loops, 18 answers, none longer than three rounds | Measured | Evaluation of set `x`: [`evaluate-x.tsv`](../evidence/chapter-12/evaluate-x.tsv) |
| The starting project: one of three tests red, PIT doesn’t run; of twelve acceptance tests one red | Measured. The run was canceled after this job finished, because a second, identical job hung | Run 46888886360 |
| The seven expectations were fixed before the first call | From the timestamps: the commit of the tag `chapter-13-expectations` at 13:11 UTC, first call at 13:15 UTC | Branch; log of set `x`, the author’s records, not published |
| The table “What Happened” | Measured; what a loop changed, from the comparison with the starting project and the round before | Runs 46889936178 and 46890604978 |
| No loop changed the three protected tests | Measured by comparing the files, in every round | `loops/x-*` |
| No added test turns red against the corrected class | Measured | Check in both runs |
| Each first answer names the discrepancy | Read in the nine answers | `answers/x-*/round-1.md` |
| Tagged and added tests per loop | Counted from the test sources: test methods without the three protected ones | `loops/x-*`, evaluation with `evaluate.py`: [`evaluate-x.tsv`](../evidence/chapter-12/evaluate-x.tsv) |
| 13 of 14, the survivor is the boundary of the comparison with 10,000 | Measured | Run 46890604978, `x-shipping-p-sonnet-1` |
| 14 of 14 and twelve green acceptance tests in the two loops with corrected code | Measured | Runs 46889936178 and 46890604978 |
| The correction of both loops is the same single line, `> 10_000` to `>= 10_000`; the 14 of 14 with the added tests of these loops, the three rule tests alone not measured | Measured by comparison with the starting project | `loops/x-shipping-p-opus-2/round-1` and `loops/x-shipping-p-opus-3/round-2`, against `start/shipping` |
| An exclusion can be limited to this one test with a mark on the test | Taken from Chapter 12, measured there with `excludedGroups`; other ways are not measured here | Chapter 12, fifth measurement |
| The quoted answer and the comment in the `pom.xml` | Verbatim | `answers/x-shipping-p-opus-2/round-1.md`, `loops/x-shipping-p-sonnet-1/round-2/pom.xml` |
| What the AI assistants tagged and what they didn’t | Read from the test sources and answers, not counted | `loops/x-*`, `answers/x-*` |
| The comparison numbers from Chapter 12 | Taken from Chapter 12 | Chapter 12, fourth and fifth measurement |
| The scoping did no harm; whether it achieves anything stays open | Conclusion from nine loops. A comparison arm is missing: against Chapter 12, class, prompt, and arm differ | |
| Free shipping for a heavy parcel was tagged by three loops and not by two | Read in the test sources | `loops/x-*` |
| Someone who doesn’t know the chapter would have expected something else | Conjecture | |

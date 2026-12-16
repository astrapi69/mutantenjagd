# Chapter 12 and the bonus chapter: the evaluation

The output of `chapter-12/tools/evaluate.py` on the branch `experiment/chapter-12`, one file per set of loops: `a`, `r` and `b` for chapter 12, `x` for the bonus chapter, and `all` for `a`, `r` and `b` together.

Each file holds two tab-separated tables, separated by an empty line: first one row per loop (`loop`, `set`, `scenario`, `arm`, `model`, `repetition`, `model_ids`, `rounds_asked`, `end` and the measured values of the loop, as the header names them), then one row per measured round. The script measures nothing; it reads the records of the rounds and the projects of the rounds on the branch, and every number comes from a job of the workflow "Chapter 12 experiment".

The records it reads, the state and the `facts.json` of every measured round, are the author's and are not published; the requests, the answers and the projects of every round are on the branch under `chapter-12`.

Counted from these files (2026-12-16): `all` 126 loops (`a` 54, `r` 36, `b` 36), none with more than three rounds, 168 answers; `x` 9 loops, none with more than three rounds, 18 answers.

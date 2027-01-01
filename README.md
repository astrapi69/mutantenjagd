# mutantenjagd

Companion project of the book "Mutation Testing in Practice". The name means
"mutant hunt".

The full tables of sources and verification status of every chapter, for both
editions of the book, are in [docs/sources](docs/sources/README.md).

The prompts for an AI assistant from appendix E of the book (editions
after 1.1.1) are in [docs/prompts](docs/prompts/README.md), one file each, ready
to copy.

## Requirements

- Java 21
- Maven 3.9, or nothing more for Gradle: the wrapper `./gradlew` fetches Gradle itself

## Commands

With Maven, the build the book uses throughout:

    mvn test
    mvn test-compile org.pitest:pitest-maven:mutationCoverage

The HTML report is written to `target/pit-reports/index.html`.

With Gradle:

    ./gradlew test
    ./gradlew pitest

The HTML report is written to `build/reports/pitest/index.html`. The workflow
`Mutation testing` runs PIT with both builds and fails when they do not
produce the same mutants with the same status.

## States and tags

`main` always carries the newest state. Every state the book refers to is
kept as an annotated tag, and the book cites the tag, never a commit hash.
The message of each tag describes the state and, where it was measured, the
GitHub Actions runs.

| Tag                                      | State                                                         |
|------------------------------------------|---------------------------------------------------------------|
| `chapter-01-start`                       | Start state of the example project                            |
| `chapter-01-boundary-test`               | Boundary test on the faulty code                              |
| `chapter-01-corrected`                   | Boundary test on the corrected code                           |
| `chapters-01-06-hypotheses-round-1`      | First round of the open hypotheses of chapters 1 to 6         |
| `chapters-01-06-return-shapes`           | Return shapes, a timeout mutant and javap output              |
| `chapters-01-06-hypotheses`              | Experiments for the hypotheses of chapters 1 to 6             |
| `open-points-round-1`                    | First round of the open points of chapters 1 to 6             |
| `open-points-dependent-test`             | Second design for the dependent test                          |
| `open-points-measured`                   | The open points of chapters 1 to 6, measured                  |
| `chapter-04-gradle-build`                | A Gradle build next to Maven                                  |
| `chapter-06-start`                       | Start state of chapter 6: deliberately weak tests             |
| `chapter-06-solution`                    | The tests as chapter 6 repairs them                           |
| `kapitel-06-start`                       | The start state of chapter 6 with German comments             |
| `chapter-06-strengthened`                | The repaired tests of chapter 6 with German comments          |
| `chapter-06-repairs-merged`              | `main` after the repairs of chapter 6 were merged             |
| `chapter-07-maven-history`               | History analysis with Maven                                   |
| `chapter-08-measurements`                | Gate scenarios of chapter 8                                   |
| `chapter-08-history-blind-spots-round-1` | First round of what PIT's history misses                      |
| `chapter-08-history-blind-spots`         | What PIT's history misses                                     |
| `chapter-08-jenkins`                     | The Jenkins pipeline of chapter 8, executed                   |
| `chapter-08-ratchet-baseline-file`       | The ratchet with a baseline file                              |
| `chapter-08-ratchet-red`                 | A deleted test class makes the ratchet fail                   |
| `chapter-08-ratchet-plugin-deleted-test` | The Maven plugin of mutation-ratchet 1.1.0 on a deleted test class |
| `chapter-08-ratchet-plugin-1.3.0-deleted-test` | The Maven plugin of mutation-ratchet 1.3.0 on a deleted test class |
| `ratchet-script-pipeline`                | `main` with the ratchet as a Python script                    |
| `chapter-09-legacy-introduction`         | The introduction into legacy code                             |
| `chapter-10-score-as-target`             | The score as a target                                         |
| `chapter-11-without-javadoc`             | The classes of chapter 11 without Javadoc                     |
| `chapter-12-feedback-loop`               | An AI assistant in a feedback loop                            |
| `chapter-13-expectations`                | The exercise of chapter 12 as set x, design and expectation   |
| `bonus-chapter-counter-check`            | The exercise of chapter 12 done once, for the bonus chapter   |
| `chapters-03-11-right-versions`          | The right versions of chapters 3 and 8 to 11, measured        |
| `book-review-2026-12-17-measurements`    | Measurements for the review of the book of 2026-12-17         |
| `book-review-2026-12-17-guarded-listing` | The guarded listing of chapters 8 and 9, measured             |

`git checkout chapter-06-start` takes you to the start state, where you can
solve the exercises "Mutant of the Chapter" yourself. The tag `kapitel-06-start`
is an older tag of the start state, with German comments. The exercise of
chapter 4 starts earlier, from the state of the book's first run:
`git checkout chapter-01-start`.

## Measured results

Measured in GitHub Actions with PIT 1.30.2, JUnit 6.1.3, Mockito 5.24.0,
Java 21.0.13 and Maven 3.9.15, without a value for `mutators`. Line coverage
is 22 of 22 lines in both states.

| Class              | Mutants | Killed at the start | Killed in the solution |
|--------------------|---------|---------------------|------------------------|
| ShippingCalculator | 4       | 1                   | 4                      |
| PriceCalculator    | 2       | 1                   | 2                      |
| AgeCheck           | 3       | 2                   | 3                      |
| OrderService       | 2       | 1                   | 2                      |
| DiscountCalculator | 4       | 4                   | 4                      |
| Total              | 15      | 9                   | 15                     |

- Start: run 46259533926 on the tag `kapitel-06-start`
- Solution: run 46260979093 on the tag `chapter-06-strengthened`

## Repeating the measurements

The workflow `Mutation testing` runs on every pull request and on every push
to `main`. It can also be started by hand, with a value for `mutators` (for
example `STRONGER`). The report is attached to the run as the artifact
`pit-report`, as HTML and as XML.

## Scripts for the pipeline

Chapter 8 of the book uses small scripts under `.github/scripts/`:

- `mutation-ratchet.py check <mutations.xml> <baseline file>` fails when the
  detected mutants of a report are not exactly the lines of the baseline file,
  and says for every difference what it is: a mutant that is no longer
  detected, one that is gone from the report, or a new detected one the file
  does not hold yet. `mutation-ratchet.py update <mutations.xml> <baseline file>`
  rewrites the file from a report.
- `changed-classes.py <base ref>` prints the classes that differ from a base
  commit as a value for `targetClasses`, so that PIT mutates only those. When
  no production class differs it prints nothing, and with an empty
  `targetClasses` PIT 1.30.2 mutates the whole project (run 50001500103, job
  `m1-empty-target-classes`), so the call is skipped then (run 50009202438):

      changed=$(python3 .github/scripts/changed-classes.py origin/main)
      if [ -n "${changed}" ]; then
          mvn test-compile org.pitest:pitest-maven:mutationCoverage "-DtargetClasses=${changed}"
      fi

- `compare-mutations.py <first mutations.xml> <second mutations.xml>` fails
  when two reports do not hold the same mutants with the same status.

The baseline file of this project is `mutation-baseline.txt`: one line per
detected mutant, `class | method | mutator | description`. The job `pit` of the
workflow `Mutation testing` runs the check after PIT. When a pull request
changes what is detected, the job fails, prints the file as that run would
write it and keeps it as the artifact `mutation-baseline`; committing that file
to the pull request accepts the new state, and its diff shows the reviewer
which mutants came and went.

The ratchet of chapter 8 has since become the tool
[mutation-ratchet](https://github.com/astrapi69/mutation-ratchet), and the job
runs its Maven plugin, which `pom.xml` names, instead of the script. It compares
the same lines and reads the same file. With the report of a local run:

    mvn test-compile org.pitest:pitest-maven:mutationCoverage -DoutputFormats=HTML,XML
    mvn mutation-ratchet:check
    mvn mutation-ratchet:update

The script does the same:

    python3 .github/scripts/mutation-ratchet.py update target/pit-reports/mutations.xml mutation-baseline.txt

The scripts have tests under `.github/scripts/tests/`, which the job `scripts`
runs:

    python3 -m unittest discover -s .github/scripts/tests

An earlier version of the ratchet compared two XML reports; it and
`changed-classes.py` were measured on the branch `experiment/chapter-08`
(run 46684596430).

## Jenkins

`Jenkinsfile` is the pipeline of chapter 8: the tests, PIT with a threshold, and
the report archived also after a red build. It uses no plugin for PIT, only Maven
and `archiveArtifacts`. It was run in Jenkins 2.580.3 on the branch
`experiment/jenkins` (tag `chapter-08-jenkins`, run 46689085347).

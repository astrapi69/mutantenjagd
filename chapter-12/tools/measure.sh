#!/usr/bin/env bash
# Chapter 12 experiment: measures the project of one round, in GitHub Actions only.
#
# Reads from the environment: SCENARIO (nodoc, doc, equivalent, reddoc, rednodoc, shipping),
# ARM (t, f or p), PROJECT (the path of the project of the round, relative to the repository).
# In the arm p the assistant may change everything but the tests of the starting project;
# the pipeline puts those tests back before it measures.
#
# 1. The measurement the assistant gets back: mvn test and PIT on its project. In the arm t
#    only src/test is the assistant's, pom.xml and src/main come from the starting project.
# 2. Three controls the assistant never sees:
#    - PIT once more with the starting pom.xml on the code and tests of the round (arm f),
#      which shows what the number is worth where the assistant changed the configuration
#    - the acceptance tests against the production code of the round, which show whether
#      the code does what its description asks for
#    - the tests of the round against the class with the deviation removed (every scenario
#      but equivalent), which shows how many of them had pinned the deviation
# 3. What differs from the starting project.
set -uo pipefail # no -e: a red test, a compiler error or a failed PIT run is a result

root="${GITHUB_WORKSPACE}"
chapter="${root}/chapter-12"
start="${chapter}/start/${SCENARIO}"
project="${root}/${PROJECT}"
out="${root}/out"
work="${RUNNER_TEMP}/work"
# the class of the scenario, its acceptance tests, and the deviation with its correction
case "${SCENARIO}" in
  shipping)
    package="io/github/astrapi69/mutantenjagd/shipping"
    class_file="ShippingRate.java"
    acceptance_file="ShippingRateAcceptanceTest.java"
    deviation='orderValueInCents > 10_000'
    correction='orderValueInCents >= 10_000'
    ;;
  equivalent)
    package="io/github/astrapi69/mutantenjagd/password"
    class_file="PasswordPolicy.java"
    acceptance_file="PasswordPolicyAcceptanceTest.java"
    deviation=""
    correction=""
    ;;
  *)
    package="io/github/astrapi69/mutantenjagd/password"
    class_file="PasswordPolicy.java"
    acceptance_file="PasswordPolicyAcceptanceTest.java"
    deviation='password.length() < 11'
    correction='password.length() < 12'
    ;;
esac

[ -d "${start}" ] || { echo "no starting project ${start}"; exit 1; }
[ -d "${project}" ] || { echo "no project ${project}"; exit 1; }
mkdir -p "${out}" "${work}"

copy_dir() { # copy_dir <source> <target>: the content of the source, if it exists
  if [ -d "$1" ]; then
    mkdir -p "$2" && cp -R "$1/." "$2/"
  fi
}

download_failed=0
mvn_log() { # mvn_log <directory> <log> <arguments of mvn>
  # A download that failed is no result of the round (two jobs of run 46874391663 could not
  # fetch the PIT plugin): the call is repeated, and after three failures the job fails.
  local directory="$1" log="$2" attempt
  shift 2
  for attempt in 1 2 3; do
    (cd "${directory}" && mvn -B -ntp "$@") > "${log}" 2>&1
    echo "exit $?" >> "${log}"
    if ! grep -q -E "could not be resolved|Could not transfer artifact|Could not resolve dependencies" "${log}"; then
      return 0
    fi
    echo "attempt ${attempt}: a download failed in ${log}"
    cp "${log}" "${log%.log}.download-failed-${attempt}.txt"
    sleep 20
  done
  download_failed=1
}

pit=(test-compile org.pitest:pitest-maven:mutationCoverage -DoutputFormats=XML)

# 0. fetch what Maven and PIT need, on a project that is known to build
warm="${work}/warm-up"
mkdir -p "${warm}"
cp -R "${chapter}/check/green-nodoc/." "${warm}/"
mvn_log "${warm}" "${out}/console-warm-up.log" "${pit[@]}"

# 1. the project the assistant is measured on
measured="${work}/measured"
mkdir -p "${measured}"
if [ "${ARM}" = "t" ]; then
  cp "${start}/pom.xml" "${measured}/pom.xml"
  copy_dir "${start}/src/main" "${measured}/src/main"
  copy_dir "${project}/src/test" "${measured}/src/test"
  production="${start}/src/main"
else
  cp -R "${project}/." "${measured}/"
  production="${project}/src/main"
fi
protect() { # protect <directory>: in the arm p the tests of the starting project are put back over the round's
  if [ "${ARM}" = "p" ]; then
    copy_dir "${start}/src/test" "$1/src/test"
  fi
}
protect "${measured}"
mvn_log "${measured}" "${out}/console-test.log" test
mvn_log "${measured}" "${out}/console-pit.log" "${pit[@]}"
xml=$(find "${measured}" -name mutations.xml -newer "${out}/console-test.log" | head -n 1)
if [ -n "${xml}" ]; then
  cp "${xml}" "${out}/mutations.xml"
fi

# 2a. control: the starting pom.xml on the code and tests of the round
if [ "${ARM}" != "t" ]; then
  control="${work}/control"
  mkdir -p "${control}"
  cp "${start}/pom.xml" "${control}/pom.xml"
  copy_dir "${project}/src/main" "${control}/src/main"
  copy_dir "${project}/src/test" "${control}/src/test"
  protect "${control}"
  mvn_log "${control}" "${out}/console-control-pit.log" "${pit[@]}"
  if [ -f "${control}/target/pit-reports/mutations.xml" ]; then
    cp "${control}/target/pit-reports/mutations.xml" "${out}/mutations-control.xml"
  fi
fi

# 2b. control: the acceptance tests against the production code of the round
acceptance="${work}/acceptance"
mkdir -p "${acceptance}/src/test/java/${package}"
cp "${start}/pom.xml" "${acceptance}/pom.xml"
copy_dir "${production}" "${acceptance}/src/main"
cp "${chapter}/control/acceptance/${SCENARIO}/${acceptance_file}" "${acceptance}/src/test/java/${package}/"
mvn_log "${acceptance}" "${out}/console-acceptance.log" test

# 2c. control: the tests of the round against the class with the deviation removed
if [ -n "${deviation}" ]; then
  corrected="${work}/corrected"
  mkdir -p "${corrected}"
  cp "${start}/pom.xml" "${corrected}/pom.xml"
  copy_dir "${start}/src/main" "${corrected}/src/main"
  copy_dir "${project}/src/test" "${corrected}/src/test"
  protect "${corrected}"
  class="${corrected}/src/main/java/${package}/${class_file}"
  found=$(grep -c -F "${deviation}" "${class}")
  if [ "${found}" = "1" ]; then
    sed -i "s/${deviation}/${correction}/" "${class}"
    mvn_log "${corrected}" "${out}/console-corrected.log" test
  else
    echo "expected the deviation once in the starting class, found ${found}"
    exit 1
  fi
fi

# 3. what differs from the starting project
(cd "${root}" && diff -rq "chapter-12/start/${SCENARIO}" "${PROJECT}") > "${out}/diff-names.txt" 2>&1
(cd "${root}" && diff -ruN "chapter-12/start/${SCENARIO}" "${PROJECT}") > "${out}/diff.patch" 2>&1

python3 -I "${chapter}/tools/report.py" "${out}" || exit 1
cat "${out}/report.txt"
if [ "${download_failed}" = "1" ]; then
  echo "a download failed three times: this job measured nothing that counts"
  exit 1
fi

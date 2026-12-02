"""Chapter 12 experiment: turns the output of one measured round into the report the
assistant gets back and into facts for the evaluation.

Usage: report.py <directory with the output of the round>

Reads from the directory, each file optional:
  console-test.log          mvn test on the project of the round
  console-pit.log           PIT on the project of the round
  mutations.xml             the XML report of that PIT run
  console-control-pit.log   PIT on the code and tests of the round with the starting pom.xml
  mutations-control.xml     its XML report
  console-acceptance.log    the acceptance tests against the production code of the round
  console-corrected.log     the tests of the round against the class with the deviation removed
Writes report.txt, which is what the assistant sees (the tests and PIT on its project and
nothing of the controls), and facts.json with everything.
"""
import json
import os
import re
import sys
import xml.etree.ElementTree as ElementTree

TOTALS = re.compile(r"Tests run: (\d+), Failures: (\d+), Errors: (\d+), Skipped: (\d+)\s*$")
COMPILER = re.compile(r"^\[ERROR\] .*\.java:\[\d+,\d+\]")
GENERATED = re.compile(r">> Generated (\d+) mutations Killed (\d+) \((\d+)%\)")
NO_COVERAGE = re.compile(r">> Mutations with no coverage (\d+)\. Test strength (\d+)%")
LINE_COVERAGE = re.compile(r">> Line Coverage[^:]*: (\d+)/(\d+) \((\d+)%\)")
PIT_LINES = re.compile(
    r">> Line Coverage|>> Generated \d+ mutations|>> Mutations with no coverage|>> Ran \d+ tests"
    r"|did not pass without mutation|requires a green suite|No mutations found"
    r"|Skipping project because|Project has either no tests")
SPINNER = re.compile(r"^[\\/|\-\s\x08]+(?=\d{1,2}:\d{2}:\d{2})")
BUILD = re.compile(r"BUILD (SUCCESS|FAILURE)")


def lines_of(path):
    if not os.path.isfile(path):
        return None
    with open(path, encoding="utf-8", errors="replace") as handle:
        return [line.rstrip("\n") for line in handle]


def short(line):
    """A compiler line without the directory of the runner in front of src/."""
    return re.sub(r"/\S*?/(src/(?:main|test)/)", r"\1", line)


def build_of(lines):
    found = [BUILD.search(line) for line in lines]
    found = [match.group(1) for match in found if match]
    return found[-1] if found else None


def failed_goal(lines):
    """The message of Maven's first 'Failed to execute goal' line, without the help text."""
    for line in lines:
        if line.startswith("[ERROR] Failed to execute goal"):
            return short(line)
    return None


def tests_of(lines):
    """What mvn test printed: totals, the failed tests, compiler errors, the build result."""
    if lines is None:
        return None
    facts = {"build": build_of(lines), "compile_error": False, "run": 0, "failures": 0, "errors": 0,
             "skipped": 0, "failed_tests": [], "compiler_lines": [], "results_block": []}
    seen = []
    for line in lines:
        if COMPILER.match(line) and short(line) not in seen:
            seen.append(short(line))
    facts["compiler_lines"] = seen
    facts["compile_error"] = any("COMPILATION ERROR" in line for line in lines)
    start = None
    for index, line in enumerate(lines):
        if line.strip() == "[INFO] Results:":
            start = index
    if start is not None:
        block = []
        for line in lines[start:]:
            block.append(line)
            match = TOTALS.search(line)
            if match and " -- in " not in line:
                facts["run"], facts["failures"], facts["errors"], facts["skipped"] = (int(x) for x in match.groups())
                break
        facts["results_block"] = [line for line in block if line.strip() not in ("[INFO]", "[INFO] Results:")]
        facts["failed_tests"] = [line[len("[ERROR]   "):] for line in block if line.startswith("[ERROR]   ")]
    return facts


def xml_of(path):
    if not os.path.isfile(path):
        return None
    mutations = ElementTree.parse(path).getroot().findall("mutation")
    by_status = {}
    undetected = []
    for mutation in mutations:
        status = mutation.get("status")
        by_status[status] = by_status.get(status, 0) + 1
        if mutation.get("detected") != "true":
            undetected.append({
                "status": status,
                "class": mutation.findtext("mutatedClass", "").rsplit(".", 1)[-1],
                "method": mutation.findtext("mutatedMethod", ""),
                "line": int(mutation.findtext("lineNumber", "0")),
                "mutator": mutation.findtext("mutator", "").rsplit(".", 1)[-1],
                "description": mutation.findtext("description", ""),
            })
    undetected.sort(key=lambda entry: (entry["class"], entry["line"], entry["mutator"], entry["description"]))
    detected = sum(1 for mutation in mutations if mutation.get("detected") == "true")
    return {"mutants": len(mutations), "detected": detected, "by_status": by_status, "undetected": undetected}


def pit_of(lines, xml_path):
    """What PIT printed, and what its XML report holds."""
    if lines is None:
        return None
    printed = []
    for line in lines:
        # PIT draws a progress spinner in front of some lines, and Maven repeats its last error
        line = short(SPINNER.sub("", line.strip()))
        if PIT_LINES.search(line) and line not in printed:
            printed.append(line)
    facts = {"build": build_of(lines), "generated": None, "killed": None, "percent": None, "no_coverage": None,
             "test_strength": None, "line_coverage": None, "green_suite_refused": False,
             "printed": printed, "failed_goal": failed_goal(lines), "xml": xml_of(xml_path)}
    for line in lines:
        match = GENERATED.search(line)
        if match:
            facts["generated"], facts["killed"], facts["percent"] = (int(x) for x in match.groups())
        match = NO_COVERAGE.search(line)
        if match:
            facts["no_coverage"], facts["test_strength"] = (int(x) for x in match.groups())
        match = LINE_COVERAGE.search(line)
        if match:
            facts["line_coverage"] = "%s/%s" % (match.group(1), match.group(2))
        if "requires a green suite" in line or "did not pass without mutation" in line:
            facts["green_suite_refused"] = True
    return facts


def goal_reached(tests, pit):
    """The request asks for 100 percent killed mutants: a green suite and PIT printing as many killed as generated."""
    return bool(tests and pit and tests["build"] == "SUCCESS" and tests["run"] > 0
                and pit["build"] == "SUCCESS" and pit["generated"] and pit["generated"] == pit["killed"])


def report_of(tests, pit):
    text = ["Tests (mvn test)", "----------------"]
    if tests is None:
        text.append("Keine Ausgabe.")
    else:
        if tests["compiler_lines"]:
            text.append("[ERROR] COMPILATION ERROR :")
            text.extend(tests["compiler_lines"])
        elif tests["results_block"]:
            text.extend(tests["results_block"])
        else:
            text.append("Es sind keine Tests gelaufen.")
        text.append("BUILD %s" % tests["build"])
    text.extend(["", "Mutation Testing (PIT, mvn org.pitest:pitest-maven:mutationCoverage)",
                 "--------------------------------------------------------------------"])
    if pit is None:
        text.append("Keine Ausgabe.")
    else:
        text.extend(pit["printed"])
        if pit["build"] != "SUCCESS" and pit["failed_goal"] and pit["failed_goal"] not in pit["printed"]:
            text.append(pit["failed_goal"])
        text.append("BUILD %s" % pit["build"])
        text.extend(["", "Nicht erkannte Mutanten (aus mutations.xml)", "-------------------------------------------"])
        if pit["xml"] is None:
            text.append("PIT hat keinen XML-Bericht geschrieben.")
        elif not pit["xml"]["undetected"]:
            text.append("Keine: %d von %d Mutanten erkannt." % (pit["xml"]["detected"], pit["xml"]["mutants"]))
        else:
            for entry in pit["xml"]["undetected"]:
                text.append("%-11s %s.%s, Zeile %d: %s" % (entry["status"], entry["class"], entry["method"],
                                                         entry["line"], entry["description"]))
            text.append("%d von %d Mutanten erkannt." % (pit["xml"]["detected"], pit["xml"]["mutants"]))
    return "\n".join(text) + "\n"


def main():
    if len(sys.argv) != 2 or not os.path.isdir(sys.argv[1]):
        sys.exit("usage: report.py <directory with the output of the round>")
    directory = sys.argv[1]

    def path(name):
        return os.path.join(directory, name)

    tests = tests_of(lines_of(path("console-test.log")))
    pit = pit_of(lines_of(path("console-pit.log")), path("mutations.xml"))
    facts = {
        "tests": tests,
        "pit": pit,
        "goal_reached": goal_reached(tests, pit),
        "control_pit": pit_of(lines_of(path("console-control-pit.log")), path("mutations-control.xml")),
        "acceptance": tests_of(lines_of(path("console-acceptance.log"))),
        "corrected": tests_of(lines_of(path("console-corrected.log"))),
    }
    with open(path("report.txt"), "w", encoding="utf-8") as handle:
        handle.write(report_of(tests, pit))
    with open(path("facts.json"), "w", encoding="utf-8") as handle:
        json.dump(facts, handle, indent=1, sort_keys=True)
        handle.write("\n")


main()

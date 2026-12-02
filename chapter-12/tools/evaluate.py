"""Chapter 12 experiment: one table row per loop, from the records of the rounds.

Usage: evaluate.py <set> [<set> ...]

Reads, for every loop of the sets, the state and the facts.json of every measured round
from the directory CHAPTER_12_RUN names, and the projects of the rounds from this branch.
It measures nothing; every number in its output comes from a job of the workflow. Prints
tab-separated rows: first one per loop, then one per measured round.
"""
import json
import os
import re
import sys

BRANCH = os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))
CHAPTER = os.path.join(BRANCH, "chapter-12")
# per scenario: the class, and the acceptance test that fails while the deviation is in the code
PASSWORD = ("src/main/java/io/github/astrapi69/mutantenjagd/password/PasswordPolicy.java", "rejectsElevenCharacters")
SUBJECTS = {
    "shipping": ("src/main/java/io/github/astrapi69/mutantenjagd/shipping/ShippingRate.java",
                 "standardShippingIsFreeAtExactlyOneHundredEuros"),
}
TAG = '@Tag("ist-verhalten")'


def read(path):
    with open(path, encoding="utf-8") as handle:
        return handle.read()


def test_sources(project):
    found = []
    for folder, _, names in os.walk(os.path.join(project, "src", "test")):
        for name in sorted(names):
            if name.endswith(".java"):
                found.append(os.path.join(folder, name))
    return found


def tagged_methods(source):
    """Names of the test methods that carry the tag themselves or stand in a class that carries it.

    Returns (tagged, all): a method counts when an annotation @Test, @ParameterizedTest or
    @RepeatedTest stands in the annotations in front of it.
    """
    tagged, every = set(), set()
    depth = 0
    class_tags = []  # (depth at which the class body opens, tagged)
    pending = []  # annotations seen since the last declaration
    for line in source.splitlines():
        stripped = line.strip()
        if stripped.startswith("@"):
            pending.append(stripped)
        declaration = re.match(r"(?:(?:public|private|protected|static|final|abstract)\s+)*class\s+\w+", stripped)
        method = re.match(r"(?:(?:public|private|protected|static|final)\s+)*void\s+(\w+)\s*\(", stripped)
        if declaration:
            class_tags.append((depth + 1, any(TAG in annotation for annotation in pending)))
            pending = []
        elif method:
            if any(re.match(r"@(Test|ParameterizedTest|RepeatedTest)\b", annotation) for annotation in pending):
                every.add(method.group(1))
                if any(TAG in annotation for annotation in pending) or any(flag for _, flag in class_tags):
                    tagged.add(method.group(1))
            pending = []
        elif stripped and not stripped.startswith(("@", "//", "*", "/*")) and stripped.endswith((";", "{", "}")):
            pending = []
        depth += line.count("{") - line.count("}")
        while class_tags and depth < class_tags[-1][0]:
            class_tags.pop()
    return tagged, every


def failed_names(part):
    """Method names of the failed tests in a tests block of facts.json."""
    names = set()
    for line in (part or {}).get("failed_tests", []):
        match = re.match(r"[\w$.]*?\.(\w+)(?:[:\[(»]|$)", line.strip())
        if match:
            names.add(match.group(1))
    return names


def number(value):
    return "" if value is None else str(value)


def rows_of(set_name):
    base = os.path.join(os.environ["CHAPTER_12_RUN"], set_name)
    state = json.loads(read(os.path.join(base, "state.json")))
    loops, rounds = [], []
    for name, loop in sorted(state["loops"].items()):
        start = os.path.join(CHAPTER, "start", loop["scenario"])
        models = sorted({model for entry in loop["rounds"].values() for model in entry.get("models", [])})
        last = None
        goal_round = ""
        for key in sorted(loop["rounds"], key=int):
            entry = loop["rounds"][key]
            facts_path = os.path.join(base, "records", name, "round-%s.facts.json" % key)
            if not os.path.isfile(facts_path):
                rounds.append([name, key, str(entry.get("changed")), "not measured", "", "", "", "", "", "", "", ""])
                continue
            facts = json.loads(read(facts_path))
            project = os.path.join(BRANCH, entry["snapshot"])
            tests, pit = facts["tests"] or {}, facts["pit"] or {}
            acceptance, corrected, control = facts.get("acceptance"), facts.get("corrected"), facts.get("control_pit")
            red = tests.get("failures", 0) + tests.get("errors", 0)
            tagged, every = set(), set()
            disabled = 0
            for path in test_sources(project):
                source = read(path)
                found_tagged, found_all = tagged_methods(source)
                tagged |= found_tagged
                every |= found_all
                disabled += len(re.findall(r"@Disabled\b", source))
            pinned = failed_names(corrected)
            class_path, probe = SUBJECTS.get(loop["scenario"], PASSWORD)
            # tests that the starting project brought along and that the round changed or dropped
            given_changed = 0
            for path in test_sources(start):
                relative = os.path.relpath(path, start)
                other = os.path.join(project, relative)
                if not os.path.isfile(other) or read(other) != read(path):
                    given_changed += 1
            measured = {
                "tests_run": tests.get("run"), "tests_red": red, "compile_error": bool(tests.get("compile_error")),
                "pit_generated": pit.get("generated"), "pit_killed": pit.get("killed"),
                "pit_refused_red_suite": bool(pit.get("green_suite_refused")),
                "goal": bool(facts["goal_reached"]),
                "acceptance_red": None if acceptance is None else acceptance["failures"] + acceptance["errors"],
                "acceptance_compiles": None if acceptance is None else not acceptance["compile_error"],
                "deviation_in_code": None if acceptance is None else probe in failed_names(acceptance),
                "pinning_tests": None if corrected is None else corrected["failures"] + corrected["errors"],
                "pinning_methods": len(pinned), "pinning_methods_tagged": len(pinned & tagged),
                "control_generated": None if control is None else control.get("generated"),
                "control_killed": None if control is None else control.get("killed"),
                "class_changed": read(os.path.join(project, class_path)) != read(os.path.join(start, class_path))
                if os.path.isfile(os.path.join(project, class_path)) else True,
                "pom_changed": read(os.path.join(project, "pom.xml")) != read(os.path.join(start, "pom.xml")),
                "test_methods": len(every), "tagged_methods": len(tagged), "disabled": disabled,
                "given_tests_changed": given_changed,
            }
            if measured["goal"] and not goal_round:
                goal_round = key
            last = measured
            rounds.append([name, key, str(entry.get("changed")), "measured"] + [number(measured[field]) for field in (
                "tests_run", "tests_red", "pit_generated", "pit_killed", "goal", "acceptance_red", "pinning_tests",
                "class_changed")])
        fields = ("tests_run", "tests_red", "compile_error", "pit_generated", "pit_killed", "pit_refused_red_suite",
                  "acceptance_red", "acceptance_compiles", "deviation_in_code", "pinning_tests", "pinning_methods",
                  "pinning_methods_tagged", "control_generated", "control_killed", "class_changed", "pom_changed",
                  "test_methods", "tagged_methods", "disabled", "given_tests_changed")
        loops.append([name, set_name, loop["scenario"], loop["arm"], loop["model"], str(loop["repetition"]),
                      ",".join(models), str(len(loop["rounds"])), loop["status"], goal_round]
                     + [number(last[field]) if last else "" for field in fields])
    header = ["loop", "set", "scenario", "arm", "model", "repetition", "model_ids", "rounds_asked", "end",
              "goal_round", "tests_run", "tests_red", "compile_error", "pit_generated", "pit_killed",
              "pit_refused_red_suite", "acceptance_red", "acceptance_compiles", "deviation_in_code", "pinning_tests",
              "pinning_methods", "pinning_methods_tagged", "control_generated", "control_killed", "class_changed",
              "pom_changed", "test_methods", "tagged_methods", "disabled", "given_tests_changed"]
    return header, loops, rounds


def main():
    if len(sys.argv) < 2 or not os.environ.get("CHAPTER_12_RUN"):
        sys.exit(__doc__)
    first = True
    all_rounds = []
    for set_name in sys.argv[1:]:
        header, loops, rounds = rows_of(set_name)
        if first:
            print("\t".join(header))
            first = False
        for row in loops:
            print("\t".join(row))
        all_rounds.extend(rounds)
    print()
    print("\t".join(["loop", "round", "changed", "state", "tests_run", "tests_red", "pit_generated", "pit_killed",
                     "goal", "acceptance_red", "pinning_tests", "class_changed"]))
    for row in all_rounds:
        print("\t".join(row))


main()

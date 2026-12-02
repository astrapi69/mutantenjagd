"""Chapter 12 experiment: turns measure.txt into the job matrix of the workflow.

Usage: plan.py <measure.txt>

Every line of the file names one project to measure: name, arm, scenario, path.
The arm is t (only src/test is taken from the project, the rest from the starting
project), f (the project is measured as it is) or p (as f, but the tests of the starting
project are put back first). Prints matrix=<JSON> for GITHUB_OUTPUT.
"""
import json
import re
import sys

SCENARIOS = ("nodoc", "doc", "equivalent", "reddoc", "rednodoc", "shipping")

if len(sys.argv) != 2:
    sys.exit("usage: plan.py <measure.txt>")

rows = []
with open(sys.argv[1], encoding="utf-8") as handle:
    for number, line in enumerate(handle, 1):
        line = line.strip()
        if not line or line.startswith("#"):
            continue
        parts = line.split()
        if len(parts) != 4:
            sys.exit("line %d: expected name, arm, scenario and path, found %d fields" % (number, len(parts)))
        name, arm, scenario, path = parts
        if not re.fullmatch(r"[a-z0-9][a-z0-9-]*", name):
            sys.exit("line %d: name %r" % (number, name))
        if arm not in ("t", "f", "p"):
            sys.exit("line %d: arm %r" % (number, arm))
        if scenario not in SCENARIOS:
            sys.exit("line %d: scenario %r" % (number, scenario))
        if not re.fullmatch(r"chapter-12/[A-Za-z0-9_-]+(/[A-Za-z0-9_-]+)*", path):
            sys.exit("line %d: path %r" % (number, path))
        rows.append({"name": name, "arm": arm, "scenario": scenario, "path": path})

if not rows:
    sys.exit("measure.txt names no project")
names = [row["name"] for row in rows]
if len(set(names)) != len(names):
    sys.exit("measure.txt names a project twice")
print("matrix=" + json.dumps(rows))

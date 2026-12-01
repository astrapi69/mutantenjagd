"""Turn the Java files that differ from a base commit into a value for PIT's targetClasses.

Usage: changed-classes.py <base ref>

Reads `git diff --name-only <base ref>` (committed and uncommitted changes), keeps the files
under src/main/java and prints their class names, comma-separated, each followed by `*` so
that nested classes are included. Prints nothing when no production class changed.
"""
import subprocess
import sys

PREFIX = "src/main/java/"
names = subprocess.run(["git", "diff", "--name-only", sys.argv[1]], check=True,
                       capture_output=True, text=True).stdout.split("\n")
classes = []
for name in names:
    if name.startswith(PREFIX) and name.endswith(".java"):
        base = name[len(PREFIX):-len(".java")]
        if base.rsplit("/", 1)[-1] not in ("package-info", "module-info"):
            classes.append(base.replace("/", ".") + "*")
print(",".join(sorted(classes)))

"""A ratchet for the mutation score: nothing that was detected before may go undetected now.

Usage: mutation-ratchet.py <baseline mutations.xml> <current mutations.xml>

A mutant is identified by class, method, mutator and description; the line number is left
out, so that code moving up or down does not look like a new mutant. Mutants that are new
in the current report are listed but do not fail the check, because new code is judged by
the threshold of the build. Exits with 1 when a mutant that the baseline detected is no
longer detected.
"""
import sys
import xml.etree.ElementTree as ET
from collections import Counter


def load(path):
    mutants = Counter()
    detected = Counter()
    for m in ET.parse(path).getroot().findall("mutation"):
        key = (m.findtext("mutatedClass"), m.findtext("mutatedMethod"),
               m.findtext("mutator").rsplit(".", 1)[-1], m.findtext("description"))
        mutants[key] += 1
        if m.get("detected") == "true":
            detected[key] += 1
    return mutants, detected


def score(mutants, detected):
    total = sum(mutants.values())
    return "%d of %d detected (%d%%)" % (sum(detected.values()), total,
                                         round(100 * sum(detected.values()) / total) if total else 0)


base_mutants, base_detected = load(sys.argv[1])
now_mutants, now_detected = load(sys.argv[2])
print("baseline: " + score(base_mutants, base_detected))
print("current:  " + score(now_mutants, now_detected))

lost = []
for key, count in sorted(base_detected.items()):
    missing = count - now_detected.get(key, 0)
    if key in now_mutants and missing > 0:
        lost.append((key, missing))
for key, missing in lost:
    print("no longer detected (%d): %s" % (missing, " | ".join(key)))
new = sorted(set(now_mutants) - set(base_mutants))
for key in new:
    state = "detected" if now_detected.get(key) else "NOT detected"
    print("new mutant, %s: %s" % (state, " | ".join(key)))

if lost:
    print("ratchet: %d mutant(s) that the baseline detected are no longer detected" % sum(n for _, n in lost))
    sys.exit(1)
print("ratchet: nothing that the baseline detected got lost")

"""Chapter 12 experiment: copies the downloaded artifacts and the records of the rounds
into a directory that is kept, as plain text files.

Usage: archive.py <directory of the downloaded artifacts> <directory of the records> <target directory>

The artifacts of a run lie in <artifacts>/run-<number>/measure-<job>/, the records of a
set in <records>/<set>/. Files that exist in the target with the same content are left
alone; a file that exists with other content stops the script, and only state.json, which
grows with every round, is replaced.
Console logs get the ending .txt, because the target repository ignores *.log.
"""
import filecmp
import os
import shutil
import sys


def copy(source, target, counts):
    if os.path.exists(target):
        if filecmp.cmp(source, target, shallow=False):
            counts["same"] += 1
            return
        # the state of a set grows with every round; every other file is written once
        if os.path.basename(target) != "state.json":
            sys.exit("exists with other content: " + target)
    os.makedirs(os.path.dirname(target), exist_ok=True)
    shutil.copyfile(source, target)
    counts["copied"] += 1


def main():
    if len(sys.argv) != 4:
        sys.exit(__doc__)
    artifacts, records, target = sys.argv[1:]
    counts = {"copied": 0, "same": 0}
    for run in sorted(os.listdir(artifacts)):
        for folder, _, names in os.walk(os.path.join(artifacts, run)):
            for name in sorted(names):
                relative = os.path.relpath(os.path.join(folder, name), artifacts)
                if relative.endswith(".log"):
                    relative = relative[:-len(".log")] + ".txt"
                copy(os.path.join(folder, name), os.path.join(target, "runs", relative), counts)
    for set_name in sorted(os.listdir(records)):
        base = os.path.join(records, set_name)
        if not os.path.isfile(os.path.join(base, "state.json")):
            continue
        for name in sorted(os.listdir(base)):
            if os.path.isfile(os.path.join(base, name)):
                relative = name[:-len(".log")] + ".txt" if name.endswith(".log") else name
                copy(os.path.join(base, name), os.path.join(target, "records", set_name, relative), counts)
        for folder in ("records", "starting-reports"):
            for path, _, names in os.walk(os.path.join(base, folder)):
                for name in sorted(names):
                    relative = os.path.relpath(os.path.join(path, name), base)
                    copy(os.path.join(path, name), os.path.join(target, "records", set_name, relative), counts)
    print("copied %d files, %d were there already" % (counts["copied"], counts["same"]))


main()

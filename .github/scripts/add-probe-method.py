"""Experiment helper: add one method to a Java class, before its last closing brace.

Used by the Maven history experiment to change the bytecode of exactly one class.
"""
import sys

path = sys.argv[1]
with open(path, encoding="utf-8") as handle:
    text = handle.read()
cut = text.rindex("}")
probe = (
    "\n    static int pitHistoryProbe(int value) {\n"
    "        return value + 1;\n"
    "    }\n"
)
with open(path, "w", encoding="utf-8") as handle:
    handle.write(text[:cut] + probe + text[cut:])
print("added pitHistoryProbe to", path)

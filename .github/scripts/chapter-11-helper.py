"""Chapter 11 experiment: two small changes the workflow makes between measurements.

Usage: chapter-11-helper.py disable-failing-sonnet-tests <directory of a sonnet set>
       chapter-11-helper.py remove-deviations

disable-failing-sonnet-tests puts @Disabled on the one test method of the set that failed
in run 46716966591, so that PIT, which demands a green suite, can measure the rest.

remove-deviations turns the three classes of the package aibug back into what their Javadoc
says: free shipping from 10000 cents, at least twelve characters, silver from 1000 points.
A generated test that fails after it had pinned the deviation.
"""
import os
import re
import sys

FAILING = {
    "sonnet-coverage": "rejectsPasswordsMissingARequirement",
    "sonnet-mutation": "emptyUserNameDoesNotBlockPassword",
    "sonnet-neutral": "rejectsPasswordContainingUserNameIgnoringCase",
}
DEVIATIONS = {
    "ShippingRate.java": ("if (orderValueInCents > 10_000) {", "if (orderValueInCents >= 10_000) {"),
    "PasswordPolicy.java": ("password.length() < 11", "password.length() < 12"),
    "LoyaltyPoints.java": ("if (points >= 500) {", "if (points >= 1_000) {"),
}
AIBUG = "src/main/java/io/github/astrapi69/mutantenjagd/aibug/"


def replace_once(path, old, new):
    with open(path, encoding="utf-8") as handle:
        text = handle.read()
    if text.count(old) != 1:
        sys.exit("%s: expected exactly one occurrence of %r, found %d" % (path, old, text.count(old)))
    with open(path, "w", encoding="utf-8") as handle:
        handle.write(text.replace(old, new))


if len(sys.argv) == 3 and sys.argv[1] == "disable-failing-sonnet-tests":
    directory = sys.argv[2].rstrip("/")
    method = FAILING[os.path.basename(directory)]
    path = os.path.join(directory, "PasswordPolicyTest.java")
    with open(path, encoding="utf-8") as handle:
        text = handle.read()
    found = re.findall(r"\n([ \t]*)void %s\(" % method, text)
    if len(found) != 1:
        sys.exit("%s: expected the method %s once, found %d" % (path, method, len(found)))
    indent = found[0]
    text = text.replace("\n%svoid %s(" % (indent, method),
                        "\n%s@org.junit.jupiter.api.Disabled(\"failed in the first run\")\n%svoid %s(" % (indent, indent, method))
    with open(path, "w", encoding="utf-8") as handle:
        handle.write(text)
    print("disabled", method, "in", path)
elif len(sys.argv) == 2 and sys.argv[1] == "remove-deviations":
    for name, (deviation, documented) in DEVIATIONS.items():
        replace_once(AIBUG + name, deviation, documented)
        print("removed the deviation in", AIBUG + name)
else:
    sys.exit("usage: chapter-11-helper.py disable-failing-sonnet-tests <directory> | remove-deviations")

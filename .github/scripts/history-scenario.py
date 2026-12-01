"""History experiment: make the one change of a scenario in the working tree.

Usage: history-scenario.py <scenario>
Every scenario starts from the restored sources and changes exactly one thing.
"""
import os
import sys

MAIN = "src/main/java/io/github/astrapi69/mutantenjagd/"
TEST = "src/test/java/io/github/astrapi69/mutantenjagd/"


def replace_once(path, old, new):
    with open(path, encoding="utf-8") as handle:
        text = handle.read()
    if text.count(old) != 1:
        sys.exit("%s: expected exactly one occurrence of %r, found %d" % (path, old, text.count(old)))
    with open(path, "w", encoding="utf-8") as handle:
        handle.write(text.replace(old, new))
    print("changed", path)


def remove_method(path, signature):
    with open(path, encoding="utf-8") as handle:
        text = handle.read()
    start = text.index("    @Test\n    void %s()" % signature)
    end = text.index("    }\n", start) + len("    }\n")
    with open(path, "w", encoding="utf-8") as handle:
        handle.write(text[:start].rstrip("\n") + "\n" + text[end:])
    print("removed", signature, "from", path)


def delete(path):
    os.remove(path)
    print("deleted", path)


def write(path, text):
    with open(path, "w", encoding="utf-8") as handle:
        handle.write(text)
    print("added", path)


def control():
    print("nothing changed")


def test_class_deleted():
    delete(TEST + "PriceCalculatorTest.java")


def test_weakened_directly():
    remove_method(TEST + "PriceCalculatorTest.java", "totalForSeveralItems")


def test_weakened_through_helper():
    # BasketTest stays byte-identical; its helper no longer compares the value
    replace_once(TEST + "experiment/BasketAssertions.java",
                 "        assertEquals(expected, actual);\n",
                 "        assertEquals(actual, actual);\n")


def production_dependency_moved():
    # Fee and FeeTest stay byte-identical; 100 is no longer the boundary
    replace_once(MAIN + "experiment/Thresholds.java", "return 100;", "return 150;")


def timeout_test_deleted():
    delete(TEST + "experiment/CountdownTest.java")


def timeout_test_weakened():
    # what stays is the test with 0, which never enters the loop
    remove_method(TEST + "experiment/CountdownTest.java", "countsThreeSteps")


def new_test_kills_survivor():
    write(TEST + "experiment/BulkBoundaryTest.java", (
        "package io.github.astrapi69.mutantenjagd.experiment;\n\n"
        "import static org.junit.jupiter.api.Assertions.assertEquals;\n\n"
        "import org.junit.jupiter.api.Test;\n\n"
        "/** History experiment: the boundary test, in a test class of its own. */\n"
        "class BulkBoundaryTest {\n\n"
        "    @Test\n"
        "    void noDiscountForTen() {\n"
        "        assertEquals(0, new Bulk().discountPercent(10));\n"
        "    }\n"
        "}\n"))


SCENARIOS = {
    "control": control,
    "test-class-deleted": test_class_deleted,
    "test-weakened-directly": test_weakened_directly,
    "test-weakened-through-helper": test_weakened_through_helper,
    "production-dependency-moved": production_dependency_moved,
    "timeout-test-deleted": timeout_test_deleted,
    "timeout-test-weakened": timeout_test_weakened,
    "new-test-kills-survivor": new_test_kills_survivor,
}

if len(sys.argv) != 2 or sys.argv[1] not in SCENARIOS:
    sys.exit("usage: history-scenario.py <%s>" % "|".join(SCENARIOS))
SCENARIOS[sys.argv[1]]()

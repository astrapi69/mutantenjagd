"""Chapter 9 experiment: make the change of a scenario in the legacy package.

Usage: chapter-09-scenario.py <scenario>
Every scenario starts from the restored sources.
"""
import os
import sys

MAIN = "src/main/java/io/github/astrapi69/mutantenjagd/legacy/"
TEST = "src/test/java/io/github/astrapi69/mutantenjagd/legacy/"
PACKAGE = "package io.github.astrapi69.mutantenjagd.legacy;\n\n"
WEAK_VAT = "        assertTrue(new Vat().vat(200) > 0);\n"
STRONG_VAT = "        assertEquals(38, new Vat().vat(200));\n"
WEAK_FEE = "        assertTrue(lateFee.fee(60, 100) >= 0);\n"


def replace_once(path, old, new):
    with open(path, encoding="utf-8") as handle:
        text = handle.read()
    if text.count(old) != 1:
        sys.exit("%s: expected exactly one occurrence of %r, found %d" % (path, old, text.count(old)))
    with open(path, "w", encoding="utf-8") as handle:
        handle.write(text.replace(old, new))
    print("changed", path)


def write(path, text):
    with open(path, "w", encoding="utf-8") as handle:
        handle.write(text)
    print("added", path)


def test_class_deleted():
    os.remove(TEST + "VatTest.java")
    print("deleted", TEST + "VatTest.java")


def one_better_one_worse():
    # LateFeeTest gets a little stronger, VatTest a little weaker
    replace_once(TEST + "LateFeeTest.java", WEAK_FEE, "        assertTrue(lateFee.fee(60, 100) > 0);\n")
    replace_once(TEST + "VatTest.java", STRONG_VAT, WEAK_VAT)
    replace_once(TEST + "VatTest.java", "import static org.junit.jupiter.api.Assertions.assertEquals;",
                 "import static org.junit.jupiter.api.Assertions.assertTrue;")


def touched_class_cleaned_up():
    # whoever touches LateFee leaves its tests pinned: the value and both sides of the boundary
    replace_once(TEST + "LateFeeTest.java", WEAK_FEE, (
        "        assertEquals(10, lateFee.fee(60, 100));\n"
        "    }\n\n"
        "    @Test\n"
        "    void thirtyDaysAreNotLate() {\n"
        "        assertEquals(0, lateFee.fee(30, 100));\n"
        "    }\n\n"
        "    @Test\n"
        "    void thirtyOneDaysAreLate() {\n"
        "        assertEquals(10, lateFee.fee(31, 100));\n"))


def reminder(assertion, static_import):
    write(MAIN + "Reminder.java", PACKAGE + (
        "/** Chapter 9 experiment: new code that arrives in the legacy package. */\n"
        "public class Reminder {\n\n"
        "    public int level(int daysLate) {\n"
        "        return daysLate / 14;\n"
        "    }\n"
        "}\n"))
    write(TEST + "ReminderTest.java", PACKAGE + (
        "import static org.junit.jupiter.api.Assertions.%s;\n\n"
        "import org.junit.jupiter.api.Test;\n\n"
        "/** Chapter 9 experiment: the test that comes with the new code. */\n"
        "class ReminderTest {\n\n"
        "    @Test\n"
        "    void levelAfterFourWeeks() {\n"
        "        %s\n"
        "    }\n"
        "}\n") % (static_import, assertion))


def new_code_weak_test():
    reminder("assertTrue(new Reminder().level(28) >= 0);", "assertTrue")


def new_code_good_test():
    reminder("assertEquals(2, new Reminder().level(28));", "assertEquals")


def test_without_assertion():
    # chapter 10: the cheapest way to "test" the untested class: call it and assert nothing
    write(TEST + "InvoiceNumberTest.java", PACKAGE + (
        "import org.junit.jupiter.api.Test;\n\n"
        "/** Chapter 10 experiment: a test that calls the code and asserts nothing. */\n"
        "class InvoiceNumberTest {\n\n"
        "    @Test\n"
        "    void runsWithoutError() {\n"
        "        InvoiceNumber invoiceNumber = new InvoiceNumber();\n"
        "        invoiceNumber.format(2026, 1);\n"
        "        invoiceNumber.isCurrent(2026, 2026);\n"
        "    }\n"
        "}\n"))


SCENARIOS = {
    "test-class-deleted": test_class_deleted,
    "one-better-one-worse": one_better_one_worse,
    "touched-class-cleaned-up": touched_class_cleaned_up,
    "new-code-weak-test": new_code_weak_test,
    "new-code-good-test": new_code_good_test,
    "test-without-assertion": test_without_assertion,
}

if len(sys.argv) != 2 or sys.argv[1] not in SCENARIOS:
    sys.exit("usage: chapter-09-scenario.py <%s>" % "|".join(SCENARIOS))
SCENARIOS[sys.argv[1]]()

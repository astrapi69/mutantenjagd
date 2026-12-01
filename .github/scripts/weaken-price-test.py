"""Experiment helper: weaken PriceCalculatorTest by removing the test with 3 and 4.

What stays is the test with the quantity 1, which executes the line but cannot tell
multiplication from division.
"""
PATH = "src/test/java/io/github/astrapi69/mutantenjagd/PriceCalculatorTest.java"
with open(PATH, encoding="utf-8") as handle:
    text = handle.read()
start = text.index("    @Test\n    void totalForSeveralItems()")
end = text.index("    }\n", start) + len("    }\n")
with open(PATH, "w", encoding="utf-8") as handle:
    handle.write(text[:start].rstrip("\n") + "\n" + text[end:])
print("removed totalForSeveralItems from", PATH)

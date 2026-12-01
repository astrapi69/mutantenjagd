"""Experiment helper: add a method to PriceCalculator together with a test that pins its result."""
MAIN = "src/main/java/io/github/astrapi69/mutantenjagd/PriceCalculator.java"
TEST = "src/test/java/io/github/astrapi69/mutantenjagd/PriceCalculatorTest.java"


def insert_before_last_brace(path, addition):
    with open(path, encoding="utf-8") as handle:
        text = handle.read()
    cut = text.rindex("}")
    with open(path, "w", encoding="utf-8") as handle:
        handle.write(text[:cut] + addition + text[cut:])


insert_before_last_brace(MAIN, (
    "\n    public int totalWithShipping(int unitPrice, int quantity, int shipping) {\n"
    "        return unitPrice * quantity + shipping;\n"
    "    }\n"))
insert_before_last_brace(TEST, (
    "\n    @Test\n"
    "    void totalWithShipping() {\n"
    "        assertEquals(17, calculator.totalWithShipping(3, 4, 5));\n"
    "    }\n"))
print("added totalWithShipping to", MAIN, "and", TEST)

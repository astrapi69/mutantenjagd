package io.github.astrapi69.mutantenjagd;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Start state of chapter 6, the mutant of that chapter. 5 * 1 and 5 / 1 give
 * the same result, so the Math mutant (* becomes /) survives. The repaired
 * test is kept in the tag chapter-06-solution.
 */
class PriceCalculatorTest {

    private final PriceCalculator calculator = new PriceCalculator();

    @Test
    void totalForOneItem() {
        assertEquals(5, calculator.total(5, 1));
    }
}

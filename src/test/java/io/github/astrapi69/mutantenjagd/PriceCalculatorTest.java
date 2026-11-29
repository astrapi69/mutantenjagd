package io.github.astrapi69.mutantenjagd;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Solution of chapter 6. With a quantity of 1, multiplication and division
 * give the same result, so the Math mutant survives the first test. The pair
 * 3 and 4 tells them apart: 3 * 4 is 12, 3 / 4 is 0 for integers.
 */
class PriceCalculatorTest {

    private final PriceCalculator calculator = new PriceCalculator();

    @Test
    void totalForOneItem() {
        assertEquals(5, calculator.total(5, 1));
    }

    @Test
    void totalForSeveralItems() {
        assertEquals(12, calculator.total(3, 4));
    }
}

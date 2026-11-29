package io.github.astrapi69.mutantenjagd;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Start state of chapter 6, the mutant of chapter 2. The assertion only checks
 * "greater than zero", so three of four mutants survive. The repaired test is
 * kept in the tag chapter-06-solution.
 */
class ShippingCalculatorTest {

    private final ShippingCalculator calculator = new ShippingCalculator();

    @Test
    void heavyParcelsCostMoney() {
        assertTrue(calculator.shippingCost(20) > 0);
    }
}

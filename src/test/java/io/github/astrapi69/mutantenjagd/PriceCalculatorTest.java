package io.github.astrapi69.mutantenjagd;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Mutant des Kapitels 6. Hypothese: Der Math-Mutant (* wird /) ueberlebt,
 * weil 5 * 1 und 5 / 1 dasselbe ergeben.
 */
class PriceCalculatorTest {

    private final PriceCalculator calculator = new PriceCalculator();

    @Test
    void totalForOneItem() {
        assertEquals(5, calculator.total(5, 1));
    }
}

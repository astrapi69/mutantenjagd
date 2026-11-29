package io.github.astrapi69.mutantenjagd;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * Solution of chapter 6. The boundary lies between 10 and 11 kilograms: the
 * first two rows stand directly left and right of it, the third is a value
 * far above it. The start state with the coarse assertion is kept in the tag
 * chapter-06-start.
 */
class ShippingCalculatorTest {

    private final ShippingCalculator calculator = new ShippingCalculator();

    @ParameterizedTest(name = "{0} kg cost {1}")
    @CsvSource({
        "10, 5",
        "11, 8",
        "20, 8"
    })
    void calculatesShippingCost(int weightKg, int expected) {
        assertEquals(expected, calculator.shippingCost(weightKg));
    }
}

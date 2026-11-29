package io.github.astrapi69.mutantenjagd;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Mutant des Kapitels 2. Hypothese: Der Math-Mutant (+ wird -) ueberlebt,
 * weil die Assertion nur "groesser als null" prueft.
 */
class ShippingCalculatorTest {

    private final ShippingCalculator calculator = new ShippingCalculator();

    @Test
    void heavyParcelsCostMoney() {
        assertTrue(calculator.shippingCost(20) > 0);
    }
}

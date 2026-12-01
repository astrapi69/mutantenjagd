package io.github.astrapi69.mutantenjagd.experiment;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * History experiment: the assertion of BasketTest lives here. The scenario weakens
 * this class and leaves BasketTest byte-identical.
 */
final class BasketAssertions {

    private BasketAssertions() {
    }

    static void assertTotal(int expected, Basket basket, int unitPrice, int quantity) {
        int actual = basket.total(unitPrice, quantity);
        assertEquals(expected, actual);
    }
}

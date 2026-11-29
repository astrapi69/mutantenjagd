package io.github.astrapi69.mutantenjagd;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Lösung zu Kapitel 6. Mit der Menge 1 liefern Multiplikation und Division
 * dasselbe, deshalb überlebt der Math-Mutant den ersten Test. Das Zahlenpaar
 * 3 und 4 trennt beide: 3 * 4 ist 12, 3 / 4 ist bei ganzen Zahlen 0.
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

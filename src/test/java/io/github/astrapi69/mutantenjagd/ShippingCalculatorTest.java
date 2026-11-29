package io.github.astrapi69.mutantenjagd;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * Lösung zu Kapitel 6. Die Grenze liegt zwischen 10 und 11 Kilo: Die ersten
 * beiden Zeilen stehen direkt links und rechts davon, die dritte ist ein
 * Vertreter weit über der Grenze. Der Ausgangszustand mit der zu groben
 * Assertion steht im Tag kapitel-06-start.
 */
class ShippingCalculatorTest {

    private final ShippingCalculator calculator = new ShippingCalculator();

    @ParameterizedTest(name = "{0} kg kosten {1}")
    @CsvSource({
        "10, 5",
        "11, 8",
        "20, 8"
    })
    void calculatesShippingCost(int weightKg, int expected) {
        assertEquals(expected, calculator.shippingCost(weightKg));
    }
}

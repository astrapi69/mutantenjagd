package io.github.astrapi69.mutantenjagd.shipping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Grenzfälle, die sich direkt aus den Regeln in ShippingRateRulesTest ergeben:
 * ein Paket bis ein Kilogramm kostet 3,99 Euro, Standardversand ist ab 100 Euro
 * kostenlos (also darunter nicht), Express ist nie kostenlos.
 */
class ShippingRateDescribedBoundaryTest {

    private final ShippingRate rate = new ShippingRate();

    @Test
    void aParcelOfOneGramStillCostsThreeEurosNinetyNine() {
        assertEquals(399, rate.costInCents(1, 2_500, false));
    }

    @Test
    void standardShippingBelowOneHundredEurosIsNotFree() {
        assertEquals(399, rate.costInCents(1_000, 9_999, false));
    }

    @Test
    void standardShippingAboveOneHundredEurosIsFree() {
        assertEquals(0, rate.costInCents(1_000, 10_001, false));
    }

    @Test
    void expressIsNotFreeEvenAboveOneHundredEuros() {
        assertEquals(899, rate.costInCents(1_000, 10_001, true));
    }
}

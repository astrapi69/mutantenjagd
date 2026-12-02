package io.github.astrapi69.mutantenjagd.shipping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ShippingRateRulesTest {

    private final ShippingRate rate = new ShippingRate();

    @Test
    void aParcelUpToOneKilogramCostsThreeEurosNinetyNine() {
        assertEquals(399, rate.costInCents(1_000, 2_500, false));
    }

    @Test
    void standardShippingIsFreeFromAnOrderValueOfOneHundredEuros() {
        assertEquals(0, rate.costInCents(1_000, 10_000, false));
    }

    @Test
    void expressCostsFiveEurosMoreAndIsNeverFree() {
        assertEquals(899, rate.costInCents(1_000, 15_000, true));
    }
}

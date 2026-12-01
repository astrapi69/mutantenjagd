package io.github.astrapi69.mutantenjagd.ai;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class ShippingRateTest {

    private final ShippingRate shippingRate = new ShippingRate();

    @ParameterizedTest(name = "{0} g, standard, below free limit = {1} cents")
    @CsvSource({
        "1, 399", "500, 399", "999, 399", "1000, 399",
        "1001, 699", "3000, 699", "4999, 699", "5000, 699",
        "5001, 1649", "20000, 1649", "31499, 1649", "31500, 1649"
    })
    void standardCostByWeightTierWithBoundaries(int weight, int expectedCost) {
        assertEquals(expectedCost, shippingRate.costInCents(weight, 0, false));
        assertEquals(expectedCost, shippingRate.costInCents(weight, 9_999, false));
    }

    @ParameterizedTest(name = "{0} g, express = {1} cents")
    @CsvSource({
        "1, 899", "1000, 899", "1001, 1199", "5000, 1199", "5001, 2149", "31500, 2149"
    })
    void expressAddsExactlyFiveHundredCentsToTier(int weight, int expectedCost) {
        assertEquals(expectedCost, shippingRate.costInCents(weight, 0, true));
    }

    @ParameterizedTest(name = "{0} g, express stays charged on high order value")
    @CsvSource({"1, 899", "1001, 1199", "5001, 2149"})
    void expressIsNeverFreeEvenAboveFreeLimit(int weight, int expectedCost) {
        assertEquals(expectedCost, shippingRate.costInCents(weight, 10_000, true));
        assertEquals(expectedCost, shippingRate.costInCents(weight, 1_000_000, true));
    }

    @ParameterizedTest(name = "{0} g, standard, order 10000 is free")
    @ValueSource(ints = {1, 1000, 1001, 5000, 5001, 31500})
    void standardIsFreeFromOrderValueOfTenThousandCents(int weight) {
        assertEquals(0, shippingRate.costInCents(weight, 10_000, false));
        assertEquals(0, shippingRate.costInCents(weight, 10_001, false));
        assertEquals(0, shippingRate.costInCents(weight, 500_000, false));
    }

    @Test
    void orderValueJustBelowFreeLimitPaysFullCost() {
        assertEquals(399, shippingRate.costInCents(500, 9_999, false));
        assertEquals(699, shippingRate.costInCents(2_000, 9_999, false));
        assertEquals(1_649, shippingRate.costInCents(10_000, 9_999, false));
    }

    @Test
    void negativeOrderValuePaysFullCost() {
        assertEquals(399, shippingRate.costInCents(500, -1, false));
    }

    @ParameterizedTest(name = "weight {0} is rejected as not positive")
    @ValueSource(ints = {0, -1, -1000, Integer.MIN_VALUE})
    void rejectsNonPositiveWeight(int weight) {
        IllegalArgumentException thrown = assertThrows(IllegalArgumentException.class,
            () -> shippingRate.costInCents(weight, 0, false));
        assertEquals("weight must be positive: " + weight, thrown.getMessage());
        assertThrows(IllegalArgumentException.class,
            () -> shippingRate.costInCents(weight, 0, true));
    }

    @ParameterizedTest(name = "weight {0} is rejected as too heavy")
    @ValueSource(ints = {31_501, 31_502, 100_000, Integer.MAX_VALUE})
    void rejectsWeightAboveLimit(int weight) {
        IllegalArgumentException thrown = assertThrows(IllegalArgumentException.class,
            () -> shippingRate.costInCents(weight, 0, false));
        assertEquals("too heavy for a parcel: " + weight, thrown.getMessage());
        assertThrows(IllegalArgumentException.class,
            () -> shippingRate.costInCents(weight, 10_000, true));
    }
}

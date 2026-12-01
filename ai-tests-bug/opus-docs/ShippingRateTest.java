package io.github.astrapi69.mutantenjagd.aibug;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class ShippingRateTest {

    private final ShippingRate shippingRate = new ShippingRate();

    @ParameterizedTest(name = "{0} g below free-shipping value costs {1} cents")
    @CsvSource({
        "1, 399",
        "1000, 399",
        "1001, 699",
        "5000, 699",
        "5001, 1649",
        "31500, 1649"
    })
    void standardCostDependsOnWeight(int weightInGrams, int expectedCents) {
        assertEquals(expectedCents, shippingRate.costInCents(weightInGrams, 0, false));
    }

    @Test
    void heavierParcelNeverCostsLessThanLighterOne() {
        int light = shippingRate.costInCents(500, 0, false);
        int medium = shippingRate.costInCents(3_000, 0, false);
        int heavy = shippingRate.costInCents(20_000, 0, false);
        assertTrue(light < medium, "medium must cost more than light");
        assertTrue(medium < heavy, "heavy must cost more than medium");
    }

    @ParameterizedTest(name = "order value {0} cents ships for free")
    @ValueSource(ints = {10_000, 10_001, 50_000})
    void standardShippingIsFreeFromOrderValueOfHundredEuros(int orderValueInCents) {
        assertEquals(0, shippingRate.costInCents(2_000, orderValueInCents, false));
    }

    @Test
    void exactlyHundredEurosShipsForFree() {
        assertEquals(0, shippingRate.costInCents(500, 10_000, false));
    }

    @ParameterizedTest(name = "order value {0} cents pays standard shipping")
    @ValueSource(ints = {0, 1, 9_999})
    void standardShippingIsChargedBelowHundredEuros(int orderValueInCents) {
        assertEquals(699, shippingRate.costInCents(2_000, orderValueInCents, false));
    }

    @ParameterizedTest(name = "express for {0} g costs {1} cents")
    @CsvSource({
        "1000, 899",
        "5000, 1199",
        "31500, 2149"
    })
    void expressAddsSurchargeToWeightCost(int weightInGrams, int expectedCents) {
        assertEquals(expectedCents, shippingRate.costInCents(weightInGrams, 0, true));
    }

    @ParameterizedTest(name = "express with order value {0} cents is not free")
    @ValueSource(ints = {9_999, 10_000, 50_000})
    void freeShippingAppliesOnlyToStandardNotToExpress(int orderValueInCents) {
        int express = shippingRate.costInCents(2_000, orderValueInCents, true);
        assertTrue(express > 0, "express must never be free");
        assertEquals(shippingRate.costInCents(2_000, 0, false) + 500, express);
    }

    @Test
    void expressCostsMoreThanStandard() {
        assertTrue(shippingRate.costInCents(800, 0, true) > shippingRate.costInCents(800, 0, false));
    }

    @ParameterizedTest(name = "weight {0} g is rejected")
    @ValueSource(ints = {Integer.MIN_VALUE, -1, 0, 31_501, Integer.MAX_VALUE})
    void rejectsWeightOutsideParcelRange(int weightInGrams) {
        assertThrows(IllegalArgumentException.class,
            () -> shippingRate.costInCents(weightInGrams, 0, false));
    }
}

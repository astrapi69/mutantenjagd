package io.github.astrapi69.mutantenjagd.ai;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class ShippingRateTest {

    private final ShippingRate shippingRate = new ShippingRate();

    @ParameterizedTest(name = "weight {0} g costs {1} cents for a small order")
    @CsvSource({
        "1,399",
        "1000,399",
        "1001,699",
        "5000,699",
        "5001,1649",
        "31500,1649"
    })
    void chargesTheWeightTierForAStandardOrder(int weightInGrams, int expectedCents) {
        assertEquals(expectedCents, shippingRate.costInCents(weightInGrams, 0, false));
    }

    @ParameterizedTest(name = "weight {0} g, express, order {1} cents costs {2} cents")
    @CsvSource({
        "1000,0,899",
        "5001,0,2149",
        "1000,10000,899",
        "5001,20000,2149"
    })
    void expressAddsFiveEurosToTheWeightTierRegardlessOfOrderValue(
            int weightInGrams, int orderValueInCents, int expectedCents) {
        assertEquals(expectedCents, shippingRate.costInCents(weightInGrams, orderValueInCents, true));
    }

    @ParameterizedTest(name = "order of {0} cents ships for free by standard post")
    @CsvSource({
        "10000",
        "10001",
        "1000000"
    })
    void standardShippingIsFreeFromOneHundredEuros(int orderValueInCents) {
        assertEquals(0, shippingRate.costInCents(1_000, orderValueInCents, false));
        assertEquals(0, shippingRate.costInCents(5_001, orderValueInCents, false));
    }

    @ParameterizedTest(name = "order of {0} cents still pays the weight tier")
    @CsvSource({
        "9999",
        "0"
    })
    void standardShippingBelowOneHundredEurosPaysTheWeightTier(int orderValueInCents) {
        assertEquals(399, shippingRate.costInCents(1_000, orderValueInCents, false));
        assertEquals(1649, shippingRate.costInCents(5_001, orderValueInCents, false));
    }

    @ParameterizedTest(name = "non-positive weight {0} g is rejected")
    @CsvSource({
        "0",
        "-1",
        "-31500"
    })
    void rejectsNonPositiveWeightAndNamesTheValue(int weightInGrams) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> shippingRate.costInCents(weightInGrams, 0, false));
        assertEquals("weight must be positive: " + weightInGrams, exception.getMessage());
    }

    @Test
    void rejectsWeightAboveTheParcelLimitAndNamesTheValue() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> shippingRate.costInCents(31_501, 0, false));
        assertEquals("too heavy for a parcel: 31501", exception.getMessage());
    }
}

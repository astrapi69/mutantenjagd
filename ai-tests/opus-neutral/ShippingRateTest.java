package io.github.astrapi69.mutantenjagd.ai;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class ShippingRateTest {

    private final ShippingRate shippingRate = new ShippingRate();

    @ParameterizedTest(name = "{0} g standard below free limit costs {1} cents")
    @CsvSource({
        "1, 399",
        "1000, 399",
        "1001, 699",
        "5000, 699",
        "5001, 1649",
        "31500, 1649"
    })
    void standardCostFollowsWeightBands(int weightInGrams, int expectedCents) {
        assertEquals(expectedCents, shippingRate.costInCents(weightInGrams, 9_999, false));
    }

    @ParameterizedTest(name = "{0} g express costs {1} cents")
    @CsvSource({
        "1, 899",
        "1000, 899",
        "1001, 1199",
        "5000, 1199",
        "5001, 2149",
        "31500, 2149"
    })
    void expressAddsFiveEurosToEveryBand(int weightInGrams, int expectedCents) {
        assertEquals(expectedCents, shippingRate.costInCents(weightInGrams, 0, true));
    }

    @ParameterizedTest(name = "order value {0} cents ships for free")
    @ValueSource(ints = {10_000, 10_001, 50_000})
    void standardShippingIsFreeFromOneHundredEuros(int orderValueInCents) {
        assertEquals(0, shippingRate.costInCents(5_001, orderValueInCents, false));
    }

    @Test
    void orderValueJustBelowOneHundredEurosIsCharged() {
        assertEquals(699, shippingRate.costInCents(2_000, 9_999, false));
    }

    @Test
    void expressIsChargedEvenAboveTheFreeShippingLimit() {
        assertEquals(899, shippingRate.costInCents(500, 10_000, true));
        assertEquals(2149, shippingRate.costInCents(10_000, 100_000, true));
    }

    @ParameterizedTest(name = "weight {0} g is rejected as not positive")
    @ValueSource(ints = {0, -1, Integer.MIN_VALUE})
    void rejectsNonPositiveWeight(int weightInGrams) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> shippingRate.costInCents(weightInGrams, 0, false));
        assertEquals("weight must be positive: " + weightInGrams, exception.getMessage());
    }

    @ParameterizedTest(name = "weight {0} g is rejected as too heavy")
    @ValueSource(ints = {31_501, 100_000, Integer.MAX_VALUE})
    void rejectsWeightAboveParcelLimit(int weightInGrams) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> shippingRate.costInCents(weightInGrams, 0, true));
        assertEquals("too heavy for a parcel: " + weightInGrams, exception.getMessage());
    }
}

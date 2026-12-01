package io.github.astrapi69.mutantenjagd.aibug;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class ShippingRateTest {

    private final ShippingRate shippingRate = new ShippingRate();

    @ParameterizedTest(name = "{0}")
    @CsvSource({
        "lightest weight, 1, 399",
        "upper edge of light class, 1000, 399",
        "lower edge of medium class, 1001, 699",
        "upper edge of medium class, 5000, 699",
        "lower edge of heavy class, 5001, 1649",
        "maximum weight, 31500, 1649"
    })
    void standardCostFollowsTheWeightClass(String caseName, int weight, int expectedCost) {
        assertEquals(expectedCost, shippingRate.costInCents(weight, 0, false));
    }

    @ParameterizedTest(name = "{0}")
    @CsvSource({
        "light parcel, 500, 899",
        "medium parcel, 3000, 1199",
        "heavy parcel, 20000, 2149"
    })
    void expressAddsFiveEurosSurcharge(String caseName, int weight, int expectedCost) {
        assertEquals(expectedCost, shippingRate.costInCents(weight, 0, true));
    }

    @ParameterizedTest(name = "{0}")
    @CsvSource({
        "just below threshold, 9999, 399",
        "exactly one hundred euros, 10000, 0",
        "just above threshold, 10001, 0",
        "far above threshold, 500000, 0"
    })
    void standardShippingIsFreeFromOneHundredEuros(String caseName, int orderValue, int expectedCost) {
        assertEquals(expectedCost, shippingRate.costInCents(500, orderValue, false));
    }

    @Test
    void expressIsNeverFreeEvenForHighOrderValue() {
        assertEquals(899, shippingRate.costInCents(500, 50_000, true));
        assertEquals(899, shippingRate.costInCents(500, 10_000, true));
    }

    @Test
    void freeShippingAppliesToHeavyParcelsToo() {
        assertEquals(0, shippingRate.costInCents(31_500, 20_000, false));
    }

    @ParameterizedTest(name = "weight {0}")
    @ValueSource(ints = {0, -1, Integer.MIN_VALUE})
    void rejectsNonPositiveWeight(int weight) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> shippingRate.costInCents(weight, 0, false));
        assertEquals("weight must be positive: " + weight, exception.getMessage());
    }

    @ParameterizedTest(name = "weight {0}")
    @ValueSource(ints = {31_501, 100_000, Integer.MAX_VALUE})
    void rejectsTooHeavyParcels(int weight) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> shippingRate.costInCents(weight, 0, true));
        assertEquals("too heavy for a parcel: " + weight, exception.getMessage());
    }
}

package io.github.astrapi69.mutantenjagd.ainodoc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class ShippingRateTest {

    private final ShippingRate shippingRate = new ShippingRate();

    @ParameterizedTest(name = "{0} g standard with low order value costs {1} cents")
    @CsvSource({
        "1, 399",
        "500, 399",
        "1000, 399",
        "1001, 699",
        "3000, 699",
        "5000, 699",
        "5001, 1649",
        "20000, 1649",
        "31500, 1649"
    })
    void standardCostFollowsWeightBandsAtTheirBoundaries(int weight, int expectedCost) {
        assertEquals(expectedCost, shippingRate.costInCents(weight, 0, false));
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
    void expressAddsFiveHundredCentsToTheBandCost(int weight, int expectedCost) {
        assertEquals(expectedCost, shippingRate.costInCents(weight, 0, true));
    }

    @ParameterizedTest(name = "order value {0} cents gives shipping cost {1}")
    @CsvSource({
        "0, 699",
        "9999, 699",
        "10000, 699",
        "10001, 0",
        "50000, 0"
    })
    void standardShippingIsFreeOnlyAboveTenThousandCents(int orderValue, int expectedCost) {
        assertEquals(expectedCost, shippingRate.costInCents(3000, orderValue, false));
    }

    @ParameterizedTest(name = "order value {0} cents does not make express free")
    @ValueSource(ints = {0, 10000, 10001, 1_000_000})
    void expressIsNeverFreeRegardlessOfOrderValue(int orderValue) {
        assertEquals(1199, shippingRate.costInCents(3000, orderValue, true));
    }

    @ParameterizedTest(name = "weight {0} g is rejected as not positive")
    @ValueSource(ints = {0, -1, Integer.MIN_VALUE})
    void rejectsNonPositiveWeight(int weight) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> shippingRate.costInCents(weight, 0, false));
        assertTrue(exception.getMessage().contains("weight must be positive"));
        assertTrue(exception.getMessage().contains(String.valueOf(weight)));
    }

    @ParameterizedTest(name = "weight {0} g is rejected as too heavy")
    @ValueSource(ints = {31_501, 100_000, Integer.MAX_VALUE})
    void rejectsWeightAboveParcelLimit(int weight) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> shippingRate.costInCents(weight, 0, true));
        assertTrue(exception.getMessage().contains("too heavy for a parcel"));
        assertTrue(exception.getMessage().contains(String.valueOf(weight)));
    }

    @Test
    void invalidWeightIsRejectedEvenForFreeShippingOrders() {
        assertThrows(IllegalArgumentException.class,
            () -> shippingRate.costInCents(31_501, 50_000, false));
    }
}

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

    @ParameterizedTest(name = "{0} g, standard, order {1} -> {2} cents")
    @CsvSource({
        "1,     5000, 399",
        "500,   5000, 399",
        "1000,  5000, 399",
        "1001,  5000, 699",
        "3000,  5000, 699",
        "5000,  5000, 699",
        "5001,  5000, 1649",
        "20000, 5000, 1649",
        "31500, 5000, 1649"
    })
    void standardCostFollowsWeightBands(int weight, int orderValue, int expectedCost) {
        assertEquals(expectedCost, shippingRate.costInCents(weight, orderValue, false));
    }

    @ParameterizedTest(name = "{0} g, express -> {1} cents")
    @CsvSource({
        "1,     899",
        "1000,  899",
        "1001,  1199",
        "5000,  1199",
        "5001,  2149",
        "31500, 2149"
    })
    void expressAddsFiveHundredCentsToTheBand(int weight, int expectedCost) {
        assertEquals(expectedCost, shippingRate.costInCents(weight, 0, true));
    }

    @ParameterizedTest(name = "{0} g, express, order {1} still costs {2}")
    @CsvSource({
        "1000,  10001,  899",
        "5000,  50000,  1199",
        "31500, 100000, 2149"
    })
    void expressIsNeverFreeEvenAboveTheFreeShippingThreshold(int weight, int orderValue,
        int expectedCost) {
        assertEquals(expectedCost, shippingRate.costInCents(weight, orderValue, true));
    }

    @ParameterizedTest(name = "{0} g, order {1} -> {2} cents")
    @CsvSource({
        "1000,  9999,  399",
        "1000,  10000, 399",
        "1000,  10001, 0",
        "5000,  10000, 699",
        "5000,  10001, 0",
        "31500, 10000, 1649",
        "31500, 10001, 0",
        "31500, 999999, 0"
    })
    void standardShippingIsFreeOnlyAboveTenThousandCents(int weight, int orderValue,
        int expectedCost) {
        assertEquals(expectedCost, shippingRate.costInCents(weight, orderValue, false));
    }

    @ParameterizedTest(name = "order value {0} -> full cost")
    @ValueSource(ints = { Integer.MIN_VALUE, -1, 0, 1 })
    void zeroOrNegativeOrderValueIsCharged(int orderValue) {
        assertEquals(399, shippingRate.costInCents(1000, orderValue, false));
    }

    @ParameterizedTest(name = "weight {0} is rejected as not positive")
    @ValueSource(ints = { Integer.MIN_VALUE, -1, 0 })
    void rejectsNonPositiveWeight(int weight) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> shippingRate.costInCents(weight, 5000, false));
        assertEquals("weight must be positive: " + weight, exception.getMessage());
    }

    @ParameterizedTest(name = "weight {0} is rejected as too heavy")
    @ValueSource(ints = { 31_501, 40_000, Integer.MAX_VALUE })
    void rejectsWeightAboveParcelLimit(int weight) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> shippingRate.costInCents(weight, 5000, false));
        assertEquals("too heavy for a parcel: " + weight, exception.getMessage());
    }

    @Test
    void validationHappensBeforeExpressOrFreeShippingIsConsidered() {
        IllegalArgumentException tooLight = assertThrows(IllegalArgumentException.class,
            () -> shippingRate.costInCents(0, 50_000, true));
        assertTrue(tooLight.getMessage().startsWith("weight must be positive"));
        IllegalArgumentException tooHeavy = assertThrows(IllegalArgumentException.class,
            () -> shippingRate.costInCents(31_501, 50_000, false));
        assertTrue(tooHeavy.getMessage().startsWith("too heavy for a parcel"));
    }
}

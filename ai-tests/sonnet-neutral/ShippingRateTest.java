package io.github.astrapi69.mutantenjagd.ai;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class ShippingRateTest {

    private final ShippingRate shippingRate = new ShippingRate();

    @ParameterizedTest(name = "{0} g standard below free limit costs {1}")
    @CsvSource({
        "1, 399",
        "1000, 399",
        "1001, 699",
        "5000, 699",
        "5001, 1649",
        "31500, 1649"
    })
    void chargesStandardRateByWeightBand(int weight, int expectedCost) {
        assertEquals(expectedCost, shippingRate.costInCents(weight, 0, false));
    }

    @ParameterizedTest(name = "{0} g express costs {1}")
    @CsvSource({
        "1, 899",
        "1000, 899",
        "1001, 1199",
        "5000, 1199",
        "5001, 2149",
        "31500, 2149"
    })
    void addsExpressSurchargeToEveryBand(int weight, int expectedCost) {
        assertEquals(expectedCost, shippingRate.costInCents(weight, 0, true));
    }

    @ParameterizedTest(name = "order value {0} gives standard cost {1}")
    @CsvSource({
        "9999, 399",
        "10000, 0",
        "10001, 0"
    })
    void standardShippingIsFreeFromOneHundredEuros(int orderValue, int expectedCost) {
        assertEquals(expectedCost, shippingRate.costInCents(500, orderValue, false));
    }

    @Test
    void freeShippingAppliesToHeavyBandToo() {
        assertEquals(0, shippingRate.costInCents(20_000, 10_000, false));
    }

    @ParameterizedTest(name = "order value {0} still pays express {1}")
    @CsvSource({
        "9999, 899",
        "10000, 899",
        "50000, 899"
    })
    void expressIsNeverFree(int orderValue, int expectedCost) {
        assertEquals(expectedCost, shippingRate.costInCents(500, orderValue, true));
    }

    @ParameterizedTest(name = "weight {0} is rejected as not positive")
    @ValueSource(ints = {0, -1, Integer.MIN_VALUE})
    void rejectsNonPositiveWeight(int weight) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> shippingRate.costInCents(weight, 0, false));
        assertEquals("weight must be positive: " + weight, exception.getMessage());
    }

    @ParameterizedTest(name = "weight {0} is rejected as too heavy")
    @ValueSource(ints = {31_501, Integer.MAX_VALUE})
    void rejectsTooHeavyWeight(int weight) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> shippingRate.costInCents(weight, 0, true));
        assertEquals("too heavy for a parcel: " + weight, exception.getMessage());
    }
}

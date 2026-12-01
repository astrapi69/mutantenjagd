package io.github.astrapi69.mutantenjagd.ai;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class ShippingRateTest {

    private final ShippingRate shippingRate = new ShippingRate();

    @ParameterizedTest(name = "{0} g, order {1} ct, express {2} -> {3} ct")
    @CsvSource({
        "1, 0, false, 399",
        "1000, 9999, false, 399",
        "1001, 9999, false, 699",
        "5000, 0, false, 699",
        "5001, 0, false, 1649",
        "31500, 9999, false, 1649",
        "1000, 0, true, 899",
        "5000, 0, true, 1199",
        "31500, 0, true, 2149",
        "1000, 10000, true, 899",
        "1000, 10000, false, 0",
        "31500, 20000, false, 0"
    })
    void costDependsOnWeightExpressAndOrderValue(int weight, int orderValue, boolean express, int expected) {
        assertEquals(expected, shippingRate.costInCents(weight, orderValue, express));
    }

    @ParameterizedTest(name = "weight {0} is not positive")
    @ValueSource(ints = {0, -1, Integer.MIN_VALUE})
    void rejectsNonPositiveWeight(int weight) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> shippingRate.costInCents(weight, 0, false));
        assertEquals("weight must be positive: " + weight, exception.getMessage());
    }

    @ParameterizedTest(name = "weight {0} is too heavy")
    @ValueSource(ints = {31_501, Integer.MAX_VALUE})
    void rejectsTooHeavyParcel(int weight) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> shippingRate.costInCents(weight, 0, true));
        assertEquals("too heavy for a parcel: " + weight, exception.getMessage());
    }

    @Test
    void expressIsNeverFreeEvenAboveTheFreeShippingThreshold() {
        assertTrue(shippingRate.costInCents(500, 50_000, true) > 0);
    }
}

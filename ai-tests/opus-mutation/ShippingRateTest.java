package io.github.astrapi69.mutantenjagd.ai;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class ShippingRateTest {

    private final ShippingRate shippingRate = new ShippingRate();

    @ParameterizedTest(name = "{0} g, order {1} ct, express={2} -> {3} ct")
    @CsvSource({
        // lowest valid weight and the first band
        "1,     0,     false, 399",
        "500,   9999,  false, 399",
        "1000,  9999,  false, 399",
        // second band, both edges
        "1001,  9999,  false, 699",
        "5000,  9999,  false, 699",
        // third band, both edges
        "5001,  9999,  false, 1649",
        "31500, 9999,  false, 1649",
        // express adds exactly 500 in every band
        "1,     0,     true,  899",
        "1000,  0,     true,  899",
        "1001,  0,     true,  1199",
        "5000,  0,     true,  1199",
        "5001,  0,     true,  2149",
        "31500, 0,     true,  2149",
        // express is charged even at or above the free shipping threshold
        "1000,  10000, true,  899",
        "5001,  50000, true,  2149",
        // free standard shipping from exactly 10000 cents
        "1,     10000, false, 0",
        "1000,  10000, false, 0",
        "1001,  10000, false, 0",
        "5001,  10000, false, 0",
        "31500, 10001, false, 0",
        // one cent below the threshold pays the full rate
        "1001,  9999,  false, 699",
        "5001,  -1,    false, 1649"
    })
    void costInCentsReturnsTheExactRate(int weightInGrams, int orderValueInCents, boolean express,
        int expectedCents) {
        assertEquals(expectedCents,
            shippingRate.costInCents(weightInGrams, orderValueInCents, express));
    }

    @ParameterizedTest(name = "non-positive weight {0} is rejected")
    @CsvSource({ "0", "-1", "-31500", "-2147483648" })
    void rejectsNonPositiveWeight(int weightInGrams) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> shippingRate.costInCents(weightInGrams, 0, false));
        assertEquals("weight must be positive: " + weightInGrams, exception.getMessage());
    }

    @ParameterizedTest(name = "weight {0} above 31500 is rejected")
    @CsvSource({ "31501", "40000", "2147483647" })
    void rejectsWeightAboveTheParcelLimit(int weightInGrams) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> shippingRate.costInCents(weightInGrams, 0, false));
        assertEquals("too heavy for a parcel: " + weightInGrams, exception.getMessage());
    }

    @Test
    void rejectsTooHeavyParcelEvenWhenExpressAndFree() {
        assertThrows(IllegalArgumentException.class,
            () -> shippingRate.costInCents(31501, 10000, true));
    }

    @Test
    void rejectsZeroWeightEvenWhenExpressAndFree() {
        assertThrows(IllegalArgumentException.class,
            () -> shippingRate.costInCents(0, 10000, true));
    }
}

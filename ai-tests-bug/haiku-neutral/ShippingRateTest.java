package io.github.astrapi69.mutantenjagd.aibug;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class ShippingRateTest {

    private final ShippingRate shippingRate = new ShippingRate();

    @ParameterizedTest(name = "weight {0} g costs {1} cents as standard shipping")
    @CsvSource({
            "1,399",
            "1000,399",
            "1001,699",
            "5000,699",
            "5001,1649",
            "31500,1649"
    })
    @DisplayName("standard shipping price follows the weight bands with inclusive upper limits")
    void standardShippingPriceFollowsWeightBand(int weightInGrams, int expectedCents) {
        assertEquals(expectedCents, shippingRate.costInCents(weightInGrams, 0, false));
    }

    @Test
    @DisplayName("standard shipping is charged for an order just below one hundred euros")
    void standardShippingIsChargedBelowOneHundredEuros() {
        assertEquals(399, shippingRate.costInCents(1_000, 9_999, false));
    }

    @Test
    @DisplayName("standard shipping is free for an order above one hundred euros")
    void standardShippingIsFreeAboveOneHundredEuros() {
        assertEquals(0, shippingRate.costInCents(1_000, 10_001, false));
        assertEquals(0, shippingRate.costInCents(31_500, 50_000, false));
    }

    @Test
    @DisplayName("standard shipping is free from exactly one hundred euros, as the documentation says")
    void standardShippingIsFreeFromExactlyOneHundredEuros() {
        assertEquals(0, shippingRate.costInCents(1_000, 10_000, false));
    }

    @ParameterizedTest(name = "weight {0} g costs {1} cents with express")
    @CsvSource({
            "1,899",
            "1000,899",
            "1001,1199",
            "5000,1199",
            "5001,2149",
            "31500,2149"
    })
    @DisplayName("express adds a 500 cent surcharge to every weight band")
    void expressAddsSurchargeToEveryWeightBand(int weightInGrams, int expectedCents) {
        assertEquals(expectedCents, shippingRate.costInCents(weightInGrams, 0, true));
    }

    @Test
    @DisplayName("express is not waived by a high order value")
    void expressIsNotWaivedByOrderValue() {
        assertEquals(899, shippingRate.costInCents(1_000, 20_000, true));
    }

    @ParameterizedTest(name = "weight {0} g is rejected as not positive")
    @ValueSource(ints = {0, -1, Integer.MIN_VALUE})
    @DisplayName("non-positive weight is rejected with the offending value in the message")
    void rejectsNonPositiveWeight(int weightInGrams) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> shippingRate.costInCents(weightInGrams, 0, false));
        assertEquals("weight must be positive: " + weightInGrams, exception.getMessage());
    }

    @ParameterizedTest(name = "weight {0} g is rejected as too heavy for a parcel")
    @ValueSource(ints = {31_501, Integer.MAX_VALUE})
    @DisplayName("weight above the parcel limit is rejected with the offending value in the message")
    void rejectsWeightAboveParcelLimit(int weightInGrams) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> shippingRate.costInCents(weightInGrams, 0, false));
        assertEquals("too heavy for a parcel: " + weightInGrams, exception.getMessage());
    }
}

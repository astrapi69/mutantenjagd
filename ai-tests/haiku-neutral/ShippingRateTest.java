package io.github.astrapi69.mutantenjagd.ai;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class ShippingRateTest {

    private static final int BELOW_FREE_SHIPPING_CENTS = 9_999;

    private final ShippingRate shippingRate = new ShippingRate();

    @ParameterizedTest(name = "a parcel of {0} g costs {1} cents for standard shipping")
    @CsvSource({
        "1, 399",
        "1000, 399",
        "1001, 699",
        "5000, 699",
        "5001, 1649",
        "31500, 1649"
    })
    void chargesTheWeightTierForStandardShipping(int weightInGrams, int expectedCents) {
        assertEquals(expectedCents,
            shippingRate.costInCents(weightInGrams, BELOW_FREE_SHIPPING_CENTS, false));
    }

    @ParameterizedTest(name = "an order of {0} cents ships a {1} g parcel for free")
    @CsvSource({
        "10000, 1",
        "10000, 5000",
        "50000, 31500"
    })
    void standardShippingIsFreeFromOrderValueOfOneHundredEuros(int orderValueInCents,
            int weightInGrams) {
        assertEquals(0, shippingRate.costInCents(weightInGrams, orderValueInCents, false));
    }

    @ParameterizedTest(name = "an order of {0} cents still pays {2} cents for {1} g")
    @CsvSource({
        "9999, 1, 399",
        "9999, 1001, 699",
        "9999, 5001, 1649"
    })
    void standardShippingIsPaidJustBelowTheFreeThreshold(int orderValueInCents,
            int weightInGrams, int expectedCents) {
        assertEquals(expectedCents,
            shippingRate.costInCents(weightInGrams, orderValueInCents, false));
    }

    @ParameterizedTest(name = "an express parcel of {0} g costs {1} cents")
    @CsvSource({
        "1, 899",
        "1000, 899",
        "1001, 1199",
        "5000, 1199",
        "5001, 2149",
        "31500, 2149"
    })
    void expressAddsFiveEurosToTheWeightTier(int weightInGrams, int expectedCents) {
        assertEquals(expectedCents,
            shippingRate.costInCents(weightInGrams, BELOW_FREE_SHIPPING_CENTS, true));
    }

    @Test
    void expressShippingIsNotFreeEvenFromOrderValueOfOneHundredEuros() {
        assertEquals(1_199, shippingRate.costInCents(2_000, 10_000, true));
    }

    @ParameterizedTest(name = "a weight of {0} g is rejected as not positive")
    @ValueSource(ints = {0, -1, -1_000})
    void rejectsWeightThatIsNotPositive(int weightInGrams) {
        IllegalArgumentException thrown = assertThrows(IllegalArgumentException.class,
            () -> shippingRate.costInCents(weightInGrams, 0, false));

        assertEquals("weight must be positive: " + weightInGrams, thrown.getMessage());
    }

    @ParameterizedTest(name = "a weight of {0} g is rejected as too heavy for a parcel")
    @ValueSource(ints = {31_501, 100_000})
    void rejectsWeightAboveTheParcelLimit(int weightInGrams) {
        IllegalArgumentException thrown = assertThrows(IllegalArgumentException.class,
            () -> shippingRate.costInCents(weightInGrams, 0, false));

        assertEquals("too heavy for a parcel: " + weightInGrams, thrown.getMessage());
    }
}

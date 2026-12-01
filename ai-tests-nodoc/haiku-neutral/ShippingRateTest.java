package io.github.astrapi69.mutantenjagd.ainodoc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayName("ShippingRate")
class ShippingRateTest {

    private final ShippingRate shippingRate = new ShippingRate();

    @ParameterizedTest(name = "weight {0} g costs {1} ct at the standard tier")
    @CsvSource({
        "1, 399",
        "999, 399",
        "1000, 399",
        "1001, 699",
        "4999, 699",
        "5000, 699",
        "5001, 1649",
        "31500, 1649"
    })
    void chargesTheTierPriceForTheWeightBoundaries(int weightInGrams, int expectedCents) {
        assertEquals(expectedCents, shippingRate.costInCents(weightInGrams, 0, false));
    }

    @ParameterizedTest(name = "weight {0} g is rejected as not positive")
    @ValueSource(ints = {0, -1, Integer.MIN_VALUE})
    void rejectsNonPositiveWeightAndNamesTheValue(int weightInGrams) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> shippingRate.costInCents(weightInGrams, 0, false));
        assertEquals("weight must be positive: " + weightInGrams, exception.getMessage());
    }

    @ParameterizedTest(name = "weight {0} g is rejected as too heavy for a parcel")
    @ValueSource(ints = {31_501, Integer.MAX_VALUE})
    void rejectsWeightAboveTheParcelLimitAndNamesTheValue(int weightInGrams) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> shippingRate.costInCents(weightInGrams, 0, false));
        assertEquals("too heavy for a parcel: " + weightInGrams, exception.getMessage());
    }

    @ParameterizedTest(name = "express {0} g costs {1} ct including the 500 ct surcharge")
    @CsvSource({
        "1, 899",
        "1000, 899",
        "1001, 1199",
        "5000, 1199",
        "5001, 2149",
        "31500, 2149"
    })
    void addsTheExpressSurchargeToTheTierPrice(int weightInGrams, int expectedCents) {
        assertEquals(expectedCents, shippingRate.costInCents(weightInGrams, 0, true));
    }

    @Test
    void expressIsNotWaivedEvenWhenTheOrderQualifiesForFreeShipping() {
        assertEquals(2_149, shippingRate.costInCents(6_000, 50_000, true));
    }

    @ParameterizedTest(name = "order value {0} ct ships free when not express")
    @ValueSource(ints = {10_001, 50_000, Integer.MAX_VALUE})
    void shipsForFreeAboveTheOrderValueThreshold(int orderValueInCents) {
        assertEquals(0, shippingRate.costInCents(500, orderValueInCents, false));
    }

    @ParameterizedTest(name = "order value {0} ct pays the tier price when not express")
    @ValueSource(ints = {0, 1, 9_999, 10_000})
    void chargesTheTierPriceAtOrBelowTheOrderValueThreshold(int orderValueInCents) {
        assertEquals(399, shippingRate.costInCents(500, orderValueInCents, false));
    }

    @Test
    void freeShippingAppliesToTheHeaviestParcelToo() {
        assertEquals(0, shippingRate.costInCents(31_500, 10_001, false));
    }
}

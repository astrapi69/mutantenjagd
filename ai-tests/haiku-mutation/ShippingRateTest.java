package io.github.astrapi69.mutantenjagd.ai;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class ShippingRateTest {

    private final ShippingRate shippingRate = new ShippingRate();

    @ParameterizedTest
    @CsvSource({
        "1,399",
        "999,399",
        "1000,399",
        "1001,699",
        "4999,699",
        "5000,699",
        "5001,1649",
        "31500,1649"
    })
    void standardCostFollowsWeightBracketsIncludingBoundaries(int weightInGrams, int expectedCost) {
        assertEquals(expectedCost, shippingRate.costInCents(weightInGrams, 0, false));
    }

    @ParameterizedTest
    @CsvSource({
        "1,899",
        "1000,899",
        "1001,1199",
        "5000,1199",
        "5001,2149",
        "31500,2149"
    })
    void expressAddsExactlyFiveEurosToEveryWeightBracket(int weightInGrams, int expectedCost) {
        assertEquals(expectedCost, shippingRate.costInCents(weightInGrams, 0, true));
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 1000, 1001, 5000, 5001, 31500})
    void standardShippingIsFreeAtAndAboveTenThousandCents(int weightInGrams) {
        assertEquals(0, shippingRate.costInCents(weightInGrams, 10_000, false));
        assertEquals(0, shippingRate.costInCents(weightInGrams, 10_001, false));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 9_998, 9_999})
    void standardShippingIsChargedBelowTenThousandCents(int orderValueInCents) {
        assertEquals(399, shippingRate.costInCents(1_000, orderValueInCents, false));
        assertEquals(1_649, shippingRate.costInCents(5_001, orderValueInCents, false));
    }

    @Test
    void expressIsNotWaivedByTheFreeShippingThreshold() {
        assertEquals(899, shippingRate.costInCents(1_000, 10_000, true));
        assertEquals(2_149, shippingRate.costInCents(5_001, 10_000, true));
    }

    @Test
    void expressDiffersFromStandardByExactlyFiveHundredCentsInTheSameBracket() {
        int standard = shippingRate.costInCents(3_000, 0, false);
        int express = shippingRate.costInCents(3_000, 0, true);
        assertEquals(699, standard);
        assertEquals(1_199, express);
        assertEquals(500, express - standard);
    }

    @ParameterizedTest
    @CsvSource({"0", "-1", "-2147483648"})
    void rejectsNonPositiveWeightWithReason(int weightInGrams) {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> shippingRate.costInCents(weightInGrams, 0, false));
        assertEquals("weight must be positive: " + weightInGrams, exception.getMessage());
    }

    @ParameterizedTest
    @CsvSource({"0", "-1"})
    void rejectsNonPositiveWeightEvenForExpress(int weightInGrams) {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> shippingRate.costInCents(weightInGrams, 10_000, true));
        assertEquals("weight must be positive: " + weightInGrams, exception.getMessage());
    }

    @ParameterizedTest
    @ValueSource(ints = {31_501, 100_000, Integer.MAX_VALUE})
    void rejectsWeightAboveParcelLimitWithReason(int weightInGrams) {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> shippingRate.costInCents(weightInGrams, 0, false));
        assertEquals("too heavy for a parcel: " + weightInGrams, exception.getMessage());
    }

    @Test
    void rejectsTooHeavyWeightEvenForExpress() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> shippingRate.costInCents(31_501, 10_000, true));
        assertEquals("too heavy for a parcel: 31501", exception.getMessage());
    }
}

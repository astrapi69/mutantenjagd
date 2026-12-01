package io.github.astrapi69.mutantenjagd.aibug;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Tests for {@link ShippingRate}, written against its Javadoc: shipping costs by weight,
 * an express surcharge, and free standard shipping from an order value of 100 euros.
 */
class ShippingRateTest {

    private static final int ONE_HUNDRED_EUROS_IN_CENTS = 10_000;
    private static final int MAX_PARCEL_WEIGHT_IN_GRAMS = 31_500;

    private final ShippingRate shippingRate = new ShippingRate();

    @Test
    void standardShippingIsFreeAtExactlyOneHundredEuros() {
        // Javadoc: free standard shipping "from an order value of 100 euros" - the threshold itself counts.
        // The implementation uses a strict comparison and charges at exactly 10000 cents.
        assertEquals(0, shippingRate.costInCents(500, ONE_HUNDRED_EUROS_IN_CENTS, false));
    }

    @Test
    void standardShippingIsFreeAboveOneHundredEuros() {
        assertEquals(0, shippingRate.costInCents(500, ONE_HUNDRED_EUROS_IN_CENTS + 1, false));
        assertEquals(0, shippingRate.costInCents(4_000, 50_000, false));
    }

    @Test
    void standardShippingIsChargedJustBelowOneHundredEuros() {
        int chargedCost = shippingRate.costInCents(500, ONE_HUNDRED_EUROS_IN_CENTS - 1, false);

        assertTrue(chargedCost > 0, "order below 100 euros must pay shipping");
        assertEquals(shippingRate.costInCents(500, 0, false), chargedCost);
    }

    @Test
    void expressShippingIsNotFreeEvenAboveOneHundredEuros() {
        int standardCost = shippingRate.costInCents(500, 0, false);

        assertEquals(standardCost + 500, shippingRate.costInCents(500, 20_000, true));
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 1_000, 1_001, 5_000, 5_001, MAX_PARCEL_WEIGHT_IN_GRAMS})
    void expressAddsExactlyTheSurchargeOfFiveEuros(int weightInGrams) {
        int standardCost = shippingRate.costInCents(weightInGrams, 0, false);

        assertEquals(standardCost + 500, shippingRate.costInCents(weightInGrams, 0, true));
    }

    @Test
    void heavierParcelsNeverCostLessStandard() {
        int[] weightsInGrams = {1, 1_000, 1_001, 5_000, 5_001, MAX_PARCEL_WEIGHT_IN_GRAMS};
        int previousCost = 0;

        for (int weightInGrams : weightsInGrams) {
            int cost = shippingRate.costInCents(weightInGrams, 0, false);
            assertTrue(cost >= previousCost,
                    "cost for " + weightInGrams + " g (" + cost + ") must not be below the lighter parcel's cost ("
                            + previousCost + ")");
            previousCost = cost;
        }
    }

    @Test
    void acceptsParcelWeightsAtBothEndsOfTheValidRange() {
        assertDoesNotThrow(() -> shippingRate.costInCents(1, 0, false));
        assertDoesNotThrow(() -> shippingRate.costInCents(MAX_PARCEL_WEIGHT_IN_GRAMS, 0, false));
    }

    // The Javadoc does not state the weight limits; these tests pin the guards the code applies to them.

    @ParameterizedTest
    @ValueSource(ints = {0, -1, -500})
    void rejectsWeightOfZeroOrLess(int weightInGrams) {
        assertThrows(IllegalArgumentException.class,
                () -> shippingRate.costInCents(weightInGrams, 0, false));
    }

    @Test
    void rejectsParcelJustAboveTheMaximumWeight() {
        assertThrows(IllegalArgumentException.class,
                () -> shippingRate.costInCents(MAX_PARCEL_WEIGHT_IN_GRAMS + 1, 0, false));
    }
}

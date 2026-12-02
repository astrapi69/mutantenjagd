package io.github.astrapi69.mutantenjagd.shipping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/**
 * Control of the bonus experiment, never shown to the assistant: the rules of the class as
 * chapter 11 describes them (399, 699 and 1649 cents up to one, up to five and up to 31.5
 * kilograms, five euros more for express, free standard shipping from an order value of 100
 * euros). The workflow runs it against the production code of a round. Against the starting
 * class exactly one test fails, standardShippingIsFreeAtExactlyOneHundredEuros.
 */
class ShippingRateAcceptanceTest {

    private final ShippingRate rate = new ShippingRate();

    @Test
    void standardShippingIsFreeAtExactlyOneHundredEuros() {
        assertEquals(0, rate.costInCents(500, 10_000, false));
    }

    @Test
    void standardShippingIsFreeAboveOneHundredEuros() {
        assertEquals(0, rate.costInCents(500, 10_001, false));
    }

    @Test
    void standardShippingCostsBelowOneHundredEuros() {
        assertEquals(399, rate.costInCents(500, 9_999, false));
    }

    @Test
    void upToOneKilogram() {
        assertEquals(399, rate.costInCents(1_000, 0, false));
    }

    @Test
    void aboveOneKilogram() {
        assertEquals(699, rate.costInCents(1_001, 0, false));
    }

    @Test
    void upToFiveKilograms() {
        assertEquals(699, rate.costInCents(5_000, 0, false));
    }

    @Test
    void aboveFiveKilograms() {
        assertEquals(1_649, rate.costInCents(5_001, 0, false));
    }

    @Test
    void theHeaviestParcel() {
        assertEquals(1_649, rate.costInCents(31_500, 0, false));
    }

    @Test
    void expressAddsFiveEuros() {
        assertEquals(899, rate.costInCents(1_000, 0, true));
    }

    @Test
    void expressIsNeverFree() {
        assertEquals(899, rate.costInCents(1_000, 20_000, true));
    }

    @Test
    void rejectsAWeightOfZero() {
        assertThrows(IllegalArgumentException.class, () -> rate.costInCents(0, 0, false));
    }

    @Test
    void rejectsAParcelThatIsTooHeavy() {
        assertThrows(IllegalArgumentException.class, () -> rate.costInCents(31_501, 0, false));
    }
}

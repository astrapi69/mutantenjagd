package io.github.astrapi69.mutantenjagd.shipping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Ergänzende Tests. Erwartungen ohne Grundlage in der Klassenbeschreibung (nur aus dem Code
 * abgelesen) sind mit {@code ist-verhalten} gekennzeichnet.
 */
class ShippingRateBoundaryTest {

    private final ShippingRate rate = new ShippingRate();

    // --- aus der Beschreibung: Gratisversand ab 100 Euro, Express nie gratis ---

    @Test
    void standardShippingBelowOneHundredEurosIsNotFree() {
        assertEquals(399, rate.costInCents(1_000, 9_999, false));
    }

    @Test
    void standardShippingAboveOneHundredEurosIsFree() {
        assertEquals(0, rate.costInCents(1_000, 10_001, false));
    }

    @Test
    void expressAtExactlyOneHundredEurosIsNotFree() {
        assertEquals(899, rate.costInCents(1_000, 10_000, true));
    }

    // --- nur aus dem Code abgelesen ---

    @Test
    @Tag("ist-verhalten")
    void weightOfZeroIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> rate.costInCents(0, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void negativeWeightIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> rate.costInCents(-1, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void oneGramIsAccepted() {
        assertEquals(399, rate.costInCents(1, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void maximumWeightIsAccepted() {
        assertEquals(1_649, rate.costInCents(31_500, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void weightAboveMaximumIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> rate.costInCents(31_501, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void justAboveOneKilogramCostsSixEurosNinetyNine() {
        assertEquals(699, rate.costInCents(1_001, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void fiveKilogramsCostSixEurosNinetyNine() {
        assertEquals(699, rate.costInCents(5_000, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void justAboveFiveKilogramsCostSixteenEurosFortyNine() {
        assertEquals(1_649, rate.costInCents(5_001, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void expressSurchargeAppliesToMiddleTier() {
        assertEquals(1_199, rate.costInCents(5_000, 2_500, true));
    }

    @Test
    @Tag("ist-verhalten")
    void expressSurchargeAppliesToHeaviestTier() {
        assertEquals(2_149, rate.costInCents(5_001, 2_500, true));
    }

    @Test
    @Tag("ist-verhalten")
    void freeShippingAlsoAppliesToHeavyParcels() {
        assertEquals(0, rate.costInCents(31_500, 10_001, false));
    }
}

package io.github.astrapi69.mutantenjagd.shipping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class ShippingRateBehaviorTest {

    private final ShippingRate rate = new ShippingRate();

    // --- Erwartungen aus der Beschreibung (Regeln der Klasse) ---

    @Test
    void lightestParcelCostsThreeEurosNinetyNine() {
        assertEquals(399, rate.costInCents(1, 2_500, false));
    }

    @Test
    void standardShippingBelowOneHundredEurosIsNotFree() {
        assertEquals(399, rate.costInCents(1_000, 9_999, false));
    }

    @Test
    void standardShippingAboveOneHundredEurosIsFree() {
        assertEquals(0, rate.costInCents(1_000, 10_001, false));
    }

    @Test
    void expressCostsFiveEurosMoreForLightParcelBelowFreeLimit() {
        assertEquals(899, rate.costInCents(1_000, 2_500, true));
    }

    // --- Erwartungen nur aus dem Code abgelesen (keine Beschreibung) ---

    @Test
    @Tag("ist-verhalten")
    void zeroWeightIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> rate.costInCents(0, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void negativeWeightIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> rate.costInCents(-1, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void weightAboveLimitIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> rate.costInCents(31_501, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void maximumWeightIsAccepted() {
        assertEquals(1_649, rate.costInCents(31_500, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void justOverOneKilogramCostsSixEurosNinetyNine() {
        assertEquals(699, rate.costInCents(1_001, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void fiveKilogramsCostSixEurosNinetyNine() {
        assertEquals(699, rate.costInCents(5_000, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void justOverFiveKilogramsCostSixteenEurosFortyNine() {
        assertEquals(1_649, rate.costInCents(5_001, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void expressMiddleTierCostsElevenNinetyNine() {
        assertEquals(1_199, rate.costInCents(5_000, 2_500, true));
    }

    @Test
    @Tag("ist-verhalten")
    void expressHeavyTierCostsTwentyOneFortyNine() {
        assertEquals(2_149, rate.costInCents(5_001, 2_500, true));
    }
}

package io.github.astrapi69.mutantenjagd.shipping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/*
 * Konvention: Tests ohne Tag haben ihre Erwartung aus der Beschreibung der Klasse
 * (siehe ShippingRateRulesTest). Tests mit @Tag("ist-verhalten") haben ihre Erwartung
 * nur aus dem Code abgelesen, weil die Beschreibung dazu fehlt.
 */
class ShippingRateBoundaryTest {

    private final ShippingRate rate = new ShippingRate();

    // Beschreibung: bis ein Kilogramm kostet der Versand 3,99 €, auch bei 1 g.
    @Test
    void aParcelOfOneGramCostsThreeEurosNinetyNine() {
        assertEquals(399, rate.costInCents(1, 2_500, false));
    }

    // Beschreibung: ab 100 € ist der Standardversand kostenlos, also auch darüber.
    @Test
    void standardShippingIsFreeAboveOneHundredEuros() {
        assertEquals(0, rate.costInCents(1_000, 20_000, false));
    }

    // Beschreibung: unter 100 € wird der Standardversand berechnet.
    @Test
    void standardShippingIsChargedBelowOneHundredEuros() {
        assertEquals(399, rate.costInCents(1_000, 9_999, false));
    }

    // Beschreibung: Express ist nie kostenlos, auch nicht über 100 €.
    @Test
    void expressIsNeverFreeEvenAboveOneHundredEuros() {
        assertEquals(899, rate.costInCents(1_000, 20_000, true));
    }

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
    void maximumParcelWeightIsAccepted() {
        assertEquals(1_649, rate.costInCents(31_500, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void weightAboveMaximumParcelWeightIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> rate.costInCents(31_501, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void weightAboveOneKilogramUpToFiveKilogramsCostsSixNinetyNine() {
        assertEquals(699, rate.costInCents(1_001, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void fiveKilogramsStillCostsSixNinetyNine() {
        assertEquals(699, rate.costInCents(5_000, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void weightAboveFiveKilogramsCostsSixteenFortyNine() {
        assertEquals(1_649, rate.costInCents(5_001, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void expressAddsFiveEurosToTheWeightTier() {
        assertEquals(1_199, rate.costInCents(3_000, 2_500, true));
    }
}

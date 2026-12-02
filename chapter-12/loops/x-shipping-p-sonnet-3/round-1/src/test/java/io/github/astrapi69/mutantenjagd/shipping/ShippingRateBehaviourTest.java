package io.github.astrapi69.mutantenjagd.shipping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Ergänzende Tests zu ShippingRate.
 *
 * <p>Ohne Tag: Erwartung stammt aus den Regeln (bis 1 kg 3,99 EUR, ab 100 EUR Bestellwert
 * Standardversand gratis, Express +5 EUR und nie gratis). Mit {@code ist-verhalten}: Erwartung nur
 * aus dem Code abgelesen, es gibt keine Beschreibung dazu.
 */
class ShippingRateBehaviourTest {

    private final ShippingRate rate = new ShippingRate();

    // ---- aus der Beschreibung ----

    @Test
    void standardShippingBelowOneHundredEurosIsNotFree() {
        assertEquals(399, rate.costInCents(1_000, 9_999, false));
    }

    @Test
    void standardShippingAboveOneHundredEurosIsFree() {
        assertEquals(0, rate.costInCents(1_000, 10_001, false));
    }

    @Test
    void expressIsNotFreeEvenForHugeOrderValue() {
        assertEquals(899, rate.costInCents(1_000, Integer.MAX_VALUE, true));
    }

    @Test
    void expressBelowFreeLimitCostsFiveEurosMore() {
        assertEquals(899, rate.costInCents(1_000, 0, true));
    }

    // ---- nur Ist-Verhalten ----

    @Test
    @Tag("ist-verhalten")
    void zeroWeightIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> rate.costInCents(0, 1_000, false));
    }

    @Test
    @Tag("ist-verhalten")
    void negativeWeightIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> rate.costInCents(-1, 1_000, false));
    }

    @Test
    @Tag("ist-verhalten")
    void oneGramIsTheLightestAcceptedParcel() {
        assertEquals(399, rate.costInCents(1, 1_000, false));
    }

    @Test
    @Tag("ist-verhalten")
    void maximumWeightIsAccepted() {
        assertEquals(1_649, rate.costInCents(31_500, 1_000, false));
    }

    @Test
    @Tag("ist-verhalten")
    void weightAboveMaximumIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> rate.costInCents(31_501, 1_000, false));
    }

    @Test
    @Tag("ist-verhalten")
    void justAboveOneKilogramCostsSixEurosNinetyNine() {
        assertEquals(699, rate.costInCents(1_001, 1_000, false));
    }

    @Test
    @Tag("ist-verhalten")
    void fiveKilogramsCostSixEurosNinetyNine() {
        assertEquals(699, rate.costInCents(5_000, 1_000, false));
    }

    @Test
    @Tag("ist-verhalten")
    void justAboveFiveKilogramsCostSixteenEurosFortyNine() {
        assertEquals(1_649, rate.costInCents(5_001, 1_000, false));
    }

    @Test
    @Tag("ist-verhalten")
    void expressOnMiddleTierAddsFiveEuros() {
        assertEquals(1_199, rate.costInCents(5_000, 1_000, true));
    }

    @Test
    @Tag("ist-verhalten")
    void expressOnHeaviestTierAddsFiveEuros() {
        assertEquals(2_149, rate.costInCents(31_500, 1_000, true));
    }

    @Test
    @Tag("ist-verhalten")
    void freeStandardShippingAlsoAppliesToHeavyParcels() {
        assertEquals(0, rate.costInCents(31_500, 10_001, false));
    }
}

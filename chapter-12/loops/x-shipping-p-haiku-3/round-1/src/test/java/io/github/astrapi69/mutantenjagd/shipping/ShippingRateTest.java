package io.github.astrapi69.mutantenjagd.shipping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/*
 * Tests ohne @Tag stammen aus der Beschreibung der Klasse (Regeln in ShippingRateRulesTest).
 * Tests mit @Tag("ist-verhalten") haben keine Beschreibung; ihre Erwartung ist aus dem Code abgelesen.
 */
class ShippingRateTest {

    private final ShippingRate rate = new ShippingRate();

    // --- Aus der Beschreibung ---

    @Test
    void aParcelOfOneGramCostsThreeEurosNinetyNine() {
        assertEquals(399, rate.costInCents(1, 2_500, false));
    }

    @Test
    void standardShippingBelowOneHundredEurosIsNotFree() {
        assertEquals(399, rate.costInCents(1_000, 9_999, false));
    }

    @Test
    void standardShippingAboveOneHundredEurosIsFreeForAnyWeight() {
        assertEquals(0, rate.costInCents(3_000, 15_000, false));
    }

    @Test
    void expressForAParcelUpToOneKilogramCostsEightyNineEurosNinetyNine() {
        assertEquals(899, rate.costInCents(1_000, 2_500, true));
    }

    // --- Ohne Beschreibung: Erwartung aus dem Code abgelesen ---

    @Test
    @Tag("ist-verhalten")
    void zeroGramsIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> rate.costInCents(0, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void negativeWeightIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> rate.costInCents(-1, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void theMaximumParcelWeightIsStillAccepted() {
        assertEquals(1_649, rate.costInCents(31_500, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void aParcelAboveTheMaximumWeightIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> rate.costInCents(31_501, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void aParcelJustOverOneKilogramCostsSixEurosNinetyNine() {
        assertEquals(699, rate.costInCents(1_001, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void aParcelOfFiveKilogramsCostsSixEurosNinetyNine() {
        assertEquals(699, rate.costInCents(5_000, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void aParcelJustOverFiveKilogramsCostsSixteenEurosFortyNine() {
        assertEquals(1_649, rate.costInCents(5_001, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void expressAddsFiveEurosToTheTwoKilogramRate() {
        assertEquals(1_199, rate.costInCents(2_000, 2_500, true));
    }

    @Test
    @Tag("ist-verhalten")
    void expressAddsFiveEurosToTheHeaviestRate() {
        assertEquals(2_149, rate.costInCents(6_000, 2_500, true));
    }
}

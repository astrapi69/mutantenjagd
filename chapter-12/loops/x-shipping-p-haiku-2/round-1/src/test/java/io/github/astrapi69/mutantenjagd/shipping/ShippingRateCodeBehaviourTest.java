package io.github.astrapi69.mutantenjagd.shipping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Tests, deren Erwartungen nicht aus einer Beschreibung stammen, sondern aus dem
 * bestehenden Code abgelesen wurden. Jeder Test ist einzeln mit "ist-verhalten"
 * markiert, bis die Anforderungen für Gewichtsklassen und Eingabeprüfung dokumentiert sind.
 */
class ShippingRateCodeBehaviourTest {

    private final ShippingRate rate = new ShippingRate();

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
    void weightOfOneGramOverOneKilogramBandStartsAtSixNinetyNine() {
        assertEquals(699, rate.costInCents(1_001, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void fiveKilogramsStillBelongsToTheMiddleBand() {
        assertEquals(699, rate.costInCents(5_000, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void justOverFiveKilogramsCostsSixteenFortyNine() {
        assertEquals(1_649, rate.costInCents(5_001, 2_500, false));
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
    void expressAddsFiveEurosToTheMiddleBand() {
        assertEquals(1_199, rate.costInCents(3_000, 2_500, true));
    }
}

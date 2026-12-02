package io.github.astrapi69.mutantenjagd.shipping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Ergänzende Tests zu {@link ShippingRateRulesTest}.
 *
 * <p>Tests ohne Tag leiten ihre Erwartung aus den bekannten Regeln ab:
 * <ul>
 *   <li>Ein Paket bis 1 kg kostet 3,99 EUR.</li>
 *   <li>Standardversand ist ab einem Bestellwert von 100 EUR kostenlos.</li>
 *   <li>Express kostet 5 EUR mehr und ist nie kostenlos.</li>
 * </ul>
 *
 * <p>Tests mit {@code @Tag("ist-verhalten")} prüfen Verhalten, für das es keine
 * Beschreibung gibt; ihre Erwartung ist nur aus dem Code abgelesen
 * (Gewichtsgrenzen, Preise der schwereren Stufen, Ausnahmen).
 */
class ShippingRateTest {

    private final ShippingRate rate = new ShippingRate();

    // --- aus den Regeln ---------------------------------------------------

    @Test
    void aVeryLightParcelCostsThreeEurosNinetyNine() {
        assertEquals(399, rate.costInCents(1, 2_500, false));
    }

    @Test
    void standardShippingBelowOneHundredEurosIsNotFree() {
        assertEquals(399, rate.costInCents(1_000, 9_999, false));
    }

    @Test
    void standardShippingAboveOneHundredEurosIsFree() {
        assertEquals(0, rate.costInCents(1_000, 15_000, false));
    }

    @Test
    void standardShippingOfAHeavierParcelIsAlsoFreeFromOneHundredEuros() {
        assertEquals(0, rate.costInCents(5_000, 15_000, false));
    }

    @Test
    void expressCostsFiveEurosMoreForASmallOrder() {
        assertEquals(899, rate.costInCents(1_000, 2_500, true));
    }

    @Test
    void expressIsNotFreeAtExactlyOneHundredEuros() {
        assertEquals(899, rate.costInCents(1_000, 10_000, true));
    }

    // --- nur aus dem Code abgelesen ----------------------------------------

    @Test
    @Tag("ist-verhalten")
    void aWeightOfZeroIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> rate.costInCents(0, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void aNegativeWeightIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> rate.costInCents(-1, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void justOverOneKilogramCostsSixEurosNinetyNine() {
        assertEquals(699, rate.costInCents(1_001, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void upToFiveKilogramsCostsSixEurosNinetyNine() {
        assertEquals(699, rate.costInCents(5_000, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void justOverFiveKilogramsCostsSixteenEurosFortyNine() {
        assertEquals(1_649, rate.costInCents(5_001, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void theMaximumWeightOfThirtyOneAndAHalfKilogramsIsAccepted() {
        assertEquals(1_649, rate.costInCents(31_500, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void aWeightAboveThirtyOneAndAHalfKilogramsIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> rate.costInCents(31_501, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void expressAddsFiveEurosToTheMiddleTier() {
        assertEquals(1_199, rate.costInCents(5_000, 2_500, true));
    }

    @Test
    @Tag("ist-verhalten")
    void expressAddsFiveEurosToTheHeaviestTier() {
        assertEquals(2_149, rate.costInCents(31_500, 15_000, true));
    }
}

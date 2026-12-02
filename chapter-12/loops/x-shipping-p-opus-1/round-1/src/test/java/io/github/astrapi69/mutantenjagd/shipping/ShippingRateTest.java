package io.github.astrapi69.mutantenjagd.shipping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Ergänzende Tests zu {@link ShippingRateRulesTest}.
 *
 * <p>Beschrieben sind für ShippingRate nur drei Regeln:
 * bis 1 kg kostet ein Paket 3,99 €; Standardversand ist ab einem Bestellwert von 100 € kostenlos;
 * Express kostet 5 € mehr und ist nie kostenlos.
 * Tests ohne Tag leiten ihre Erwartung aus diesen Regeln ab. Tests mit {@code @Tag("ist-verhalten")}
 * halten Verhalten fest, für das es keine Beschreibung gibt und das nur aus dem Code abgelesen ist
 * (Gewichtsgrenzen, Preise über 1 kg).
 */
class ShippingRateTest {

    private static final int LOW_ORDER_VALUE = 2_500;

    private final ShippingRate rate = new ShippingRate();

    // --- aus den Regeln abgeleitet ---------------------------------------------------------

    @Test
    void aParcelOfOneGramFallsIntoTheUpToOneKilogramPrice() {
        assertEquals(399, rate.costInCents(1, LOW_ORDER_VALUE, false));
    }

    @Test
    void standardShippingIsNotFreeJustBelowOneHundredEuros() {
        assertEquals(399, rate.costInCents(1_000, 9_999, false));
    }

    @Test
    void standardShippingIsFreeAboveOneHundredEuros() {
        assertEquals(0, rate.costInCents(1_000, 15_000, false));
    }

    @Test
    void expressCostsFiveEurosMoreThanStandardBelowTheFreeShippingThreshold() {
        assertEquals(399 + 500, rate.costInCents(1_000, LOW_ORDER_VALUE, true));
    }

    // --- nur aus dem Code abgelesen ----------------------------------------------------------

    @Test
    @Tag("ist-verhalten")
    void aWeightOfZeroIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> rate.costInCents(0, LOW_ORDER_VALUE, false));
    }

    @Test
    @Tag("ist-verhalten")
    void aNegativeWeightIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> rate.costInCents(-1, LOW_ORDER_VALUE, false));
    }

    @Test
    @Tag("ist-verhalten")
    void aParcelJustAboveOneKilogramCostsSixEurosNinetyNine() {
        assertEquals(699, rate.costInCents(1_001, LOW_ORDER_VALUE, false));
    }

    @Test
    @Tag("ist-verhalten")
    void aParcelOfFiveKilogramsCostsSixEurosNinetyNine() {
        assertEquals(699, rate.costInCents(5_000, LOW_ORDER_VALUE, false));
    }

    @Test
    @Tag("ist-verhalten")
    void aParcelJustAboveFiveKilogramsCostsSixteenEurosFortyNine() {
        assertEquals(1_649, rate.costInCents(5_001, LOW_ORDER_VALUE, false));
    }

    @Test
    @Tag("ist-verhalten")
    void aParcelOfThirtyOneAndAHalfKilogramsIsStillAccepted() {
        assertEquals(1_649, rate.costInCents(31_500, LOW_ORDER_VALUE, false));
    }

    @Test
    @Tag("ist-verhalten")
    void aParcelAboveThirtyOneAndAHalfKilogramsIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> rate.costInCents(31_501, LOW_ORDER_VALUE, false));
    }
}

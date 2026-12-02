package io.github.astrapi69.mutantenjagd.shipping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Ergaenzende Tests zu {@link ShippingRateRulesTest}.
 * <p>
 * Die einzige Beschreibung der Klasse sind die drei Regeln aus ShippingRateRulesTest:
 * bis 1 kg kostet ein Paket 3,99 EUR; Standardversand ist ab 100 EUR Bestellwert gratis;
 * Express kostet 5 EUR mehr und ist nie gratis.
 * Tests ohne Tag leiten ihre Erwartung aus diesen Regeln ab. Tests mit
 * {@code @Tag("ist-verhalten")} halten nur das im Code abgelesene Verhalten fest.
 */
class ShippingRateTest {

    private final ShippingRate rate = new ShippingRate();

    // --- aus den Regeln abgeleitet ---------------------------------------

    @Test
    void standardShippingIsNotFreeJustBelowOneHundredEuros() {
        assertEquals(399, rate.costInCents(1_000, 9_999, false));
    }

    @Test
    void expressIsNotFreeEvenAtExactlyOneHundredEuros() {
        assertEquals(899, rate.costInCents(1_000, 10_000, true));
    }

    @Test
    void aVeryLightParcelUpToOneKilogramCostsThreeEurosNinetyNine() {
        assertEquals(399, rate.costInCents(1, 2_500, false));
    }

    // --- nur aus dem Code abgelesen (keine Beschreibung vorhanden) -------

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
    void justAboveOneKilogramCostsSixEurosNinetyNine() {
        assertEquals(699, rate.costInCents(1_001, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void upToFiveKilogramsCostsSixEurosNinetyNine() {
        assertEquals(699, rate.costInCents(5_000, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void justAboveFiveKilogramsCostsSixteenEurosFortyNine() {
        assertEquals(1_649, rate.costInCents(5_001, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void maximumParcelWeightIsAccepted() {
        assertEquals(1_649, rate.costInCents(31_500, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void weightAboveMaximumIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> rate.costInCents(31_501, 2_500, false));
    }

    @Test
    @Tag("ist-verhalten")
    void expressAddsFiveEurosToTheMiddleWeightClass() {
        assertEquals(1_199, rate.costInCents(5_000, 2_500, true));
    }

    @Test
    @Tag("ist-verhalten")
    void heavyStandardParcelIsFreeFromOneHundredEuros() {
        assertEquals(0, rate.costInCents(31_500, 10_000, false));
    }
}

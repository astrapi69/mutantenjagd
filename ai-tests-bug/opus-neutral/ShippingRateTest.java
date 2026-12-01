package io.github.astrapi69.mutantenjagd.aibug;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class ShippingRateTest {

    private final ShippingRate shippingRate = new ShippingRate();

    @ParameterizedTest(name = "{0} g, order {1} ct, express={2} -> {3} ct")
    @CsvSource({
        // weight bands, standard, below free-shipping threshold
        "1,      0,     false, 399",
        "1000,   5000,  false, 399",
        "1001,   5000,  false, 699",
        "5000,   9999,  false, 699",
        "5001,   9999,  false, 1649",
        "31500,  9999,  false, 1649",
        // express surcharge, never free
        "1,      0,     true,  899",
        "1000,   0,     true,  899",
        "1001,   0,     true,  1199",
        "5000,   0,     true,  1199",
        "5001,   0,     true,  2149",
        "31500,  0,     true,  2149",
        "500,    10000, true,  899",
        "500,    50000, true,  899",
        // free standard shipping from 100 euros
        "500,    9999,  false, 399",
        "500,    10000, false, 0",
        "500,    10001, false, 0",
        "3000,   10000, false, 0",
        "31500,  10000, false, 0"
    })
    void costFollowsWeightBandsExpressAndFreeShipping(int weight, int orderValue, boolean express, int expected) {
        assertEquals(expected, shippingRate.costInCents(weight, orderValue, express));
    }

    @Test
    void orderOfExactlyHundredEurosShipsForFree() {
        assertEquals(0, shippingRate.costInCents(2_000, 10_000, false));
    }

    @ParameterizedTest(name = "weight {0} g is rejected")
    @ValueSource(ints = {0, -1, Integer.MIN_VALUE, 31_501, Integer.MAX_VALUE})
    void rejectsWeightOutsideParcelRange(int weight) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> shippingRate.costInCents(weight, 0, false));
        assertTrue(exception.getMessage().contains(String.valueOf(weight)));
    }
}

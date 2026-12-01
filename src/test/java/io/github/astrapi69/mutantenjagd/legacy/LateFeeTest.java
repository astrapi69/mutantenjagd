package io.github.astrapi69.mutantenjagd.legacy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** Chapter 9 experiment: typical legacy tests, they run the code and assert little. */
class LateFeeTest {

    private final LateFee lateFee = new LateFee();

    @Test
    void lateInvoiceHasAFee() {
        assertTrue(lateFee.fee(60, 100) >= 0);
    }

    @Test
    void earlyInvoiceHasNoFee() {
        assertEquals(0, lateFee.fee(10, 100));
    }
}

package io.github.astrapi69.mutantenjagd.experiment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** History experiment: 100 pins the boundary as long as Thresholds.freeFrom() is 100. */
class FeeTest {

    private final Fee fee = new Fee();

    @Test
    void feeBelowTheThreshold() {
        assertEquals(5, fee.fee(50));
    }

    @Test
    void feeAtTheThreshold() {
        assertEquals(5, fee.fee(100));
    }

    @Test
    void noFeeAboveTheThreshold() {
        assertEquals(0, fee.fee(200));
    }
}

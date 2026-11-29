package io.github.astrapi69.mutantenjagd.experiment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import io.github.astrapi69.mutantenjagd.DiscountCalculator;
import org.junit.jupiter.api.Test;

/** Experiment H9, baseline: the two original tests of chapter 1 with their assertions. */
class DiscountTwoOriginalTestsTest {

    private final DiscountCalculator calculator = new DiscountCalculator();

    @Test
    void grantsDiscountForLargeOrders() {
        assertEquals(new BigDecimal("20.00"),
                calculator.discountFor(new BigDecimal("200")));
    }

    @Test
    void grantsNoDiscountForSmallOrders() {
        assertEquals(BigDecimal.ZERO,
                calculator.discountFor(new BigDecimal("50")));
    }
}

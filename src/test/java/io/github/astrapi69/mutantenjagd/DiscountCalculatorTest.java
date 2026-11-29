package io.github.astrapi69.mutantenjagd;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

class DiscountCalculatorTest {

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

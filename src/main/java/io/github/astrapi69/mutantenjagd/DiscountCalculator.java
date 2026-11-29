package io.github.astrapi69.mutantenjagd;

import java.math.BigDecimal;

public class DiscountCalculator {

    private static final BigDecimal THRESHOLD = new BigDecimal("100");
    private static final BigDecimal RATE = new BigDecimal("0.10");

    public BigDecimal discountFor(BigDecimal orderValue) {
        if (orderValue.compareTo(THRESHOLD) >= 0) {
            return orderValue.multiply(RATE);
        }
        return BigDecimal.ZERO;
    }
}

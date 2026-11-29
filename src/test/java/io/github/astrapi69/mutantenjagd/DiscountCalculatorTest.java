package io.github.astrapi69.mutantenjagd;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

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

    @ParameterizedTest
    @CsvSource({
            "99.99,  0",
            "100,    10.00",
            "100.01, 10.001",
            "200,    20.00"
    })
    void appliesDiscountFromThreshold(BigDecimal orderValue, BigDecimal expected) {
        assertEquals(0, expected.compareTo(calculator.discountFor(orderValue)));
    }
}

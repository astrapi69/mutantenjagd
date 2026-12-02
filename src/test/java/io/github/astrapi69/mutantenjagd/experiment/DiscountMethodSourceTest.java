package io.github.astrapi69.mutantenjagd.experiment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import io.github.astrapi69.mutantenjagd.DiscountCalculator;

/** Open point of chapter 6: the example with a method as the source of the data, as printed. */
class DiscountMethodSourceTest {

    private final DiscountCalculator calculator = new DiscountCalculator();

    static Stream<Arguments> discountCases() {
        return Stream.of(
                Arguments.of(new BigDecimal("99.99"), new BigDecimal("0")),
                Arguments.of(new BigDecimal("100"), new BigDecimal("10")),
                Arguments.of(new BigDecimal("200"), new BigDecimal("20")));
    }

    @ParameterizedTest
    @MethodSource("discountCases")
    void appliesDiscount(BigDecimal orderValue, BigDecimal expected) {
        assertEquals(0, expected.compareTo(calculator.discountFor(orderValue)));
    }
}

package io.github.astrapi69.mutantenjagd.experiment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/** Experiment H10: first greater, second greater, both equal. */
class MaxUtilTest {

    private final MaxUtil util = new MaxUtil();

    @ParameterizedTest(name = "max({0}, {1}) = {2}")
    @CsvSource({
        "3, 2, 3",
        "2, 3, 3",
        "2, 2, 2"
    })
    void returnsTheGreaterValue(int a, int b, int expected) {
        assertEquals(expected, util.max(a, b));
    }
}

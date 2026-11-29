package io.github.astrapi69.mutantenjagd.experiment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/** Experiment H2: both outcomes and the boundary for every method. */
class ReturnShapesTest {

    private final ReturnShapes shapes = new ReturnShapes();

    @ParameterizedTest
    @CsvSource({"1, 2, true", "2, 2, false", "3, 2, false"})
    void isLess(int a, int b, boolean expected) {
        assertEquals(expected, shapes.isLess(a, b));
    }

    @ParameterizedTest
    @CsvSource({"17, false", "18, true", "19, true"})
    void isAdultFalseFirst(int age, boolean expected) {
        assertEquals(expected, shapes.isAdultFalseFirst(age));
    }

    @ParameterizedTest
    @CsvSource({"17, false", "18, true", "19, true"})
    void isAdultTrueFirst(int age, boolean expected) {
        assertEquals(expected, shapes.isAdultTrueFirst(age));
    }
}

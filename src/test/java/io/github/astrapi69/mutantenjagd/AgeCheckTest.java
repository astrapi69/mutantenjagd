package io.github.astrapi69.mutantenjagd;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * Solution of chapter 6: the boundary triple around 18. The start state with
 * the tests for 30 and 10 is kept in the tag chapter-06-start.
 */
class AgeCheckTest {

    private final AgeCheck ageCheck = new AgeCheck();

    @ParameterizedTest(name = "age {0} -> adult: {1}")
    @CsvSource({
        "17, false",
        "18, true",
        "19, true"
    })
    void checksAdulthood(int age, boolean expected) {
        assertEquals(expected, ageCheck.isAdult(age));
    }
}

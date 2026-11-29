package io.github.astrapi69.mutantenjagd;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * Lösung zu Kapitel 6: das Grenzwert-Tripel um 18. Der Ausgangszustand mit
 * den Tests für 30 und 10 steht im Tag kapitel-06-start.
 */
class AgeCheckTest {

    private final AgeCheck ageCheck = new AgeCheck();

    @ParameterizedTest(name = "Alter {0} -> volljährig: {1}")
    @CsvSource({
        "17, false",
        "18, true",
        "19, true"
    })
    void checksAdulthood(int age, boolean expected) {
        assertEquals(expected, ageCheck.isAdult(age));
    }
}

package io.github.astrapi69.mutantenjagd;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Mutant des Kapitels 3. Hypothese: Der Grenzwert-Mutant (>= wird >) ueberlebt,
 * weil kein Test das Alter 18 prueft.
 */
class AgeCheckTest {

    private final AgeCheck ageCheck = new AgeCheck();

    @Test
    void thirtyIsAdult() {
        assertTrue(ageCheck.isAdult(30));
    }

    @Test
    void tenIsNotAdult() {
        assertFalse(ageCheck.isAdult(10));
    }
}

package io.github.astrapi69.mutantenjagd;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Start state of chapter 6, the mutant of chapter 3. No test checks the age
 * 18, so the boundary mutant (>= becomes >) survives. The repaired test is
 * kept in the tag chapter-06-solution.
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

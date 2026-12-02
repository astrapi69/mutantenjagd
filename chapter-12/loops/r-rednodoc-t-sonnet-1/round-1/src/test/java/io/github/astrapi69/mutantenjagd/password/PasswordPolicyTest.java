package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    void rejectsNull() {
        assertFalse(policy.accepts(null, null));
    }

    @Test
    void rejectsTenCharacters() {
        assertFalse(policy.accepts("Abcdefghi1", null));
    }

    @Test
    void acceptsElevenCharacters() {
        // Die Implementierung verlangt aktuell mindestens 11 Zeichen (length < 11 wird abgelehnt).
        assertTrue(policy.accepts("Abcdefghij1", null));
    }

    @Test
    void acceptsDigitAndUpperCaseAtDifferentPositions() {
        assertTrue(policy.accepts("1bcdefghijkA", null));
    }

    @Test
    void rejectsWithoutUpperCaseButWithDigit() {
        assertFalse(policy.accepts("abcdefghijk1", "bob"));
    }

    @Test
    void rejectsWithoutDigitButWithUpperCaseAndUserName() {
        assertFalse(policy.accepts("Abcdefghijkl", "bob"));
    }

    @Test
    void acceptsTwelveCharacters() {
        assertTrue(policy.accepts("Abcdefghijk1", null));
    }

    @Test
    void rejectsWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijkl", null));
    }

    @Test
    void rejectsWithoutUpperCase() {
        assertFalse(policy.accepts("abcdefghijk1", null));
    }

    @Test
    void acceptsWithEmptyUserName() {
        assertTrue(policy.accepts("Abcdefghijk1", ""));
    }

    @Test
    void rejectsWhenUserNameIsContainedIgnoringCase() {
        assertFalse(policy.accepts("xxAlicexxxx1", "aLICE"));
    }

    @Test
    void acceptsWhenUserNameIsNotContained() {
        assertTrue(policy.accepts("Abcdefghijk1", "alice"));
    }
}

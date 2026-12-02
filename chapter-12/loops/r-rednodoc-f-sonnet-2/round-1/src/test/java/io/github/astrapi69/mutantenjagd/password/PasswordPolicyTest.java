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
    void rejectsElevenCharacters() {
        assertFalse(policy.accepts("Abcdefghij1", null));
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
    void rejectsEmptyPassword() {
        assertFalse(policy.accepts("", null));
    }

    @Test
    void acceptsDigitAndUpperCaseAtDifferentPositions() {
        assertTrue(policy.accepts("1bcdefghijkL", null));
        assertTrue(policy.accepts("Lbcdefghijk1", null));
    }

    @Test
    void rejectsWithoutDigitButWithUpperCaseOnly() {
        assertFalse(policy.accepts("ABCDEFGHIJKL", "x"));
    }

    @Test
    void rejectsWithoutUpperCaseButWithDigitsOnly() {
        assertFalse(policy.accepts("123456789012", "x"));
    }

    @Test
    void rejectsWhenPasswordContainsUserNameExactly() {
        assertFalse(policy.accepts("Abcalicefgh1", "alice"));
    }

    @Test
    void acceptsWhenUserNameIsNotContained() {
        assertTrue(policy.accepts("Abcdefghijk1", "alice"));
    }
}

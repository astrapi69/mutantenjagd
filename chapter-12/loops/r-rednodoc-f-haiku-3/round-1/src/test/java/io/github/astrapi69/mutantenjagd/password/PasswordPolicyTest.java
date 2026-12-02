package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    // --- null / Länge ---

    @Test
    void rejectsNull() {
        assertFalse(policy.accepts(null, null));
    }

    @Test
    void rejectsNullPasswordWithUserName() {
        assertFalse(policy.accepts(null, "alice"));
    }

    @Test
    void rejectsEmptyPassword() {
        assertFalse(policy.accepts("", null));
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
    void acceptsLongValidPassword() {
        assertTrue(policy.accepts("Abcdefghijklmnopqrstuvwxyz1234567890", null));
    }

    // --- Ziffer ---

    @Test
    void rejectsWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijkl", null));
    }

    @Test
    void rejectsWithOnlyUpperCaseLetters() {
        assertFalse(policy.accepts("ABCDEFGHIJKL", null));
    }

    @Test
    void acceptsDigitAtStart() {
        assertTrue(policy.accepts("1Bcdefghijkl", null));
    }

    // --- Großbuchstabe ---

    @Test
    void rejectsWithoutUpperCase() {
        assertFalse(policy.accepts("abcdefghijk1", null));
    }

    @Test
    void rejectsWithOnlyDigits() {
        assertFalse(policy.accepts("123456789012", null));
    }

    // --- Benutzername ---

    @Test
    void acceptsWithEmptyUserName() {
        assertTrue(policy.accepts("Abcdefghijk1", ""));
    }

    @Test
    void acceptsWithNullUserName() {
        assertTrue(policy.accepts("Abcdefghijk1", null));
    }

    @Test
    void rejectsWhenUserNameIsContainedIgnoringCase() {
        assertFalse(policy.accepts("xxAlicexxxx1", "aLICE"));
    }

    @Test
    void rejectsWhenUserNameIsContainedAtEnd() {
        assertFalse(policy.accepts("Abcdefghijk1", "K1"));
    }

    @Test
    void rejectsWhenUserNameEqualsPasswordIgnoringCase() {
        assertFalse(policy.accepts("Alice12345678", "alice12345678"));
    }

    @Test
    void acceptsWhenUserNameIsNotContained() {
        assertTrue(policy.accepts("Abcdefghijk1", "alice"));
    }

    @Test
    void acceptsWhenUserNameIsLongerThanPassword() {
        assertTrue(policy.accepts("Abcdefghijk1", "averyveryverylongusername"));
    }
}

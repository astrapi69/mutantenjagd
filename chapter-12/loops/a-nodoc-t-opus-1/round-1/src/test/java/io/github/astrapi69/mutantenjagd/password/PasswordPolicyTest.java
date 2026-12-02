package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, "anna"));
    }

    @Test
    void rejectsPasswordWithTenCharacters() {
        // 10 Zeichen, Ziffer und Großbuchstabe vorhanden
        assertFalse(policy.accepts("Abcdefghi1", "anna"));
    }

    @Test
    void acceptsPasswordWithExactlyElevenCharacters() {
        assertTrue(policy.accepts("Abcdefghij1", "anna"));
    }

    @Test
    void acceptsLongValidPassword() {
        assertTrue(policy.accepts("Xyzzy-Secret-2024", "bob"));
    }

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijkl", "anna"));
    }

    @Test
    void rejectsPasswordWithoutUpperCase() {
        assertFalse(policy.accepts("abcdefghij12", "anna"));
    }

    @Test
    void rejectsPasswordWithoutDigitAndUpperCase() {
        assertFalse(policy.accepts("abcdefghijkl", "anna"));
    }

    @Test
    void acceptsDigitAndUpperCaseAtTheEnd() {
        assertTrue(policy.accepts("abcdefghij1X", "anna"));
    }

    @Test
    void acceptsDigitAndUpperCaseAtTheStart() {
        assertTrue(policy.accepts("1Xbcdefghijk", "anna"));
    }

    @Test
    void acceptsWhenUserNameIsNull() {
        assertTrue(policy.accepts("Abcdefghij1", null));
    }

    @Test
    void acceptsWhenUserNameIsEmpty() {
        assertTrue(policy.accepts("Abcdefghij1", ""));
    }

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(policy.accepts("Xanna123456", "anna"));
    }

    @Test
    void rejectsPasswordContainingUserNameInUpperCase() {
        assertFalse(policy.accepts("ANNA1234567", "anna"));
    }

    @Test
    void rejectsPasswordContainingUserNameGivenInUpperCase() {
        assertFalse(policy.accepts("Xanna123456", "ANNA"));
    }

    @Test
    void acceptsPasswordNotContainingUserName() {
        assertTrue(policy.accepts("Xbert123456", "anna"));
    }
}

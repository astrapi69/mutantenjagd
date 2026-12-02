package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    void nullPasswordIsRejected() {
        assertFalse(policy.accepts(null, "user"));
        assertFalse(policy.accepts(null, null));
    }

    @Test
    void twelveCharactersAreAccepted() {
        assertTrue(policy.accepts("Abcdefghij1k", "user"));
    }

    @Test
    void elevenCharactersAreRejected() {
        assertFalse(policy.accepts("Abcdefghi1k", "user"));
    }

    @Test
    void emptyPasswordIsRejected() {
        assertFalse(policy.accepts("", "user"));
    }

    @Test
    void missingDigitIsRejected() {
        assertFalse(policy.accepts("Abcdefghijkl", "user"));
    }

    @Test
    void missingUpperCaseIsRejected() {
        assertFalse(policy.accepts("abcdefghij1k", "user"));
    }

    @Test
    void missingDigitAndUpperCaseIsRejected() {
        assertFalse(policy.accepts("abcdefghijkl", "user"));
    }

    @Test
    void digitAndUpperCaseAtEndAreFound() {
        assertTrue(policy.accepts("abcdefghijK1", "user"));
    }

    @Test
    void nullUserNameIsAccepted() {
        assertTrue(policy.accepts("Abcdefghij1k", null));
    }

    @Test
    void emptyUserNameIsAccepted() {
        assertTrue(policy.accepts("Abcdefghij1k", ""));
    }

    @Test
    void passwordContainingUserNameIsRejected() {
        assertFalse(policy.accepts("Abcdefghij1k", "cdef"));
    }

    @Test
    void userNameMatchIgnoresCaseOfPassword() {
        assertFalse(policy.accepts("HelloWorld12", "helloworld"));
    }

    @Test
    void userNameMatchIgnoresCaseOfUserName() {
        assertFalse(policy.accepts("xxhelloxx1Yzz", "HELLO"));
    }

    @Test
    void unrelatedUserNameIsAccepted() {
        assertTrue(policy.accepts("Abcdefghij1k", "zzz"));
    }
}

package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    void nullPasswordIsRejected() {
        assertFalse(policy.accepts(null, "bob"));
        assertFalse(policy.accepts(null, null));
    }

    @Test
    void elevenCharactersAreRejected() {
        assertFalse(policy.accepts("Abcdefghi1j", "bob"));
    }

    @Test
    void twelveCharactersAreAccepted() {
        assertTrue(policy.accepts("Abcdefghi1jk", "bob"));
    }

    @Test
    void longPasswordIsAccepted() {
        assertTrue(policy.accepts("Abcdefghijklmnopqrst1", "bob"));
    }

    @Test
    void missingDigitIsRejected() {
        assertFalse(policy.accepts("Abcdefghijkl", "bob"));
    }

    @Test
    void missingUpperCaseIsRejected() {
        assertFalse(policy.accepts("abcdefghi1jk", "bob"));
    }

    @Test
    void digitAndUpperCaseAtTheEndAreFound() {
        assertTrue(policy.accepts("abcdefghijk1A", "bob"));
    }

    @Test
    void digitAtTheEndWithoutUpperCaseIsRejected() {
        assertFalse(policy.accepts("abcdefghijkl1", "bob"));
    }

    @Test
    void upperCaseAtTheEndWithoutDigitIsRejected() {
        assertFalse(policy.accepts("abcdefghijklA", "bob"));
    }

    @Test
    void nullUserNameIsAccepted() {
        assertTrue(policy.accepts("Abcdefghi1jk", null));
    }

    @Test
    void emptyUserNameIsAccepted() {
        assertTrue(policy.accepts("Abcdefghi1jk", ""));
    }

    @Test
    void passwordContainingUserNameIsRejected() {
        assertFalse(policy.accepts("Xbobabcdefg1", "bob"));
    }

    @Test
    void userNameCheckIgnoresCaseOfPassword() {
        assertFalse(policy.accepts("xxBOBabcdef1A", "bob"));
    }

    @Test
    void userNameCheckIgnoresCaseOfUserName() {
        assertFalse(policy.accepts("Xbobabcdefg1", "BOB"));
    }

    @Test
    void passwordWithoutUserNameIsAccepted() {
        assertTrue(policy.accepts("Abcdefghi1jk", "alice"));
    }
}

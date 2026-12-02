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
    void tenCharactersAreTooShort() {
        assertFalse(policy.accepts("Abcdefghi1", null));
    }

    @Test
    void elevenCharactersAreAccepted() {
        assertTrue(policy.accepts("Abcdefghij1", null));
    }

    @Test
    void longPasswordIsAccepted() {
        assertTrue(policy.accepts("Abcdefghijklmnop1", "bob"));
    }

    @Test
    void digitAndUpperCaseAtEndAreRecognised() {
        assertTrue(policy.accepts("abcdefghijA1", null));
        assertTrue(policy.accepts("1Abcdefghij", null));
        assertTrue(policy.accepts("abcdefghij1A", null));
    }

    @Test
    void missingDigitIsRejected() {
        assertFalse(policy.accepts("Abcdefghijk", null));
        assertFalse(policy.accepts("ABCDEFGHIJK", null));
    }

    @Test
    void missingUpperCaseIsRejected() {
        assertFalse(policy.accepts("abcdefghij1", null));
        assertFalse(policy.accepts("12345678901", null));
    }

    @Test
    void neitherDigitNorUpperCaseIsRejected() {
        assertFalse(policy.accepts("abcdefghijk", null));
    }

    @Test
    void nullUserNameIsAllowed() {
        assertTrue(policy.accepts("Abcdefghij1", null));
    }

    @Test
    void emptyUserNameIsAllowed() {
        assertTrue(policy.accepts("Abcdefghij1", ""));
    }

    @Test
    void userNameNotContainedIsAllowed() {
        assertTrue(policy.accepts("Abcdefghij1", "bob"));
    }

    @Test
    void userNameContainedIsRejected() {
        assertFalse(policy.accepts("xxAbobxxxx1", "bob"));
    }

    @Test
    void passwordCaseIsIgnoredForUserNameCheck() {
        assertFalse(policy.accepts("xxBOBxxxxx1", "bob"));
        assertFalse(policy.accepts("Bobxxxxxxx1", "bob"));
    }

    @Test
    void userNameCaseIsIgnoredForUserNameCheck() {
        assertFalse(policy.accepts("bobAbcdefg1", "BOB"));
    }
}

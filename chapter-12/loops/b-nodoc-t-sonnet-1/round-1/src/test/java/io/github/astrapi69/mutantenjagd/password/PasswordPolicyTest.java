package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Für PasswordPolicy existiert keine Beschreibung. Alle Erwartungen sind aus dem Code abgelesen
 * und daher mit "ist-verhalten" gekennzeichnet.
 */
@Tag("ist-verhalten")
class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    void nullPasswordIsRejected() {
        assertFalse(policy.accepts(null, "bob"));
        assertFalse(policy.accepts(null, null));
    }

    @Test
    void passwordWithElevenCharactersIsAccepted() {
        assertTrue(policy.accepts("Abcdefghij1", "bob"));
    }

    @Test
    void passwordWithTenCharactersIsRejected() {
        assertFalse(policy.accepts("Abcdefghi1", "bob"));
    }

    @Test
    void emptyPasswordIsRejected() {
        assertFalse(policy.accepts("", "bob"));
    }

    @Test
    void passwordWithoutDigitIsRejected() {
        assertFalse(policy.accepts("Abcdefghijkl", "bob"));
    }

    @Test
    void passwordWithoutUpperCaseIsRejected() {
        assertFalse(policy.accepts("abcdefghij1k", "bob"));
    }

    @Test
    void passwordWithNeitherDigitNorUpperCaseIsRejected() {
        assertFalse(policy.accepts("abcdefghijkl", "bob"));
    }

    @Test
    void digitAsLastCharacterIsRecognised() {
        assertTrue(policy.accepts("Abcdefghijk1", "bob"));
    }

    @Test
    void digitAsFirstCharacterIsRecognised() {
        assertTrue(policy.accepts("1Abcdefghijk", "bob"));
    }

    @Test
    void upperCaseAsLastCharacterIsRecognised() {
        assertTrue(policy.accepts("1bcdefghijkL", "bob"));
    }

    @Test
    void upperCaseAsFirstCharacterIsRecognised() {
        assertTrue(policy.accepts("Abcdefghij1k", "bob"));
    }

    @Test
    void passwordContainingUserNameIsRejected() {
        assertFalse(policy.accepts("Xbobxxxxxx1", "bob"));
    }

    @Test
    void userNameMatchIsCaseInsensitiveForPassword() {
        assertFalse(policy.accepts("XBOBxxxxxx1", "bob"));
    }

    @Test
    void userNameMatchIsCaseInsensitiveForUserName() {
        assertFalse(policy.accepts("Xbobxxxxxx1", "BOB"));
    }

    @Test
    void passwordNotContainingUserNameIsAccepted() {
        assertTrue(policy.accepts("Xalicexxxx1", "bob"));
    }

    @Test
    void nullUserNameIsAccepted() {
        assertTrue(policy.accepts("Abcdefghij1", null));
    }

    @Test
    void emptyUserNameIsAccepted() {
        assertTrue(policy.accepts("Abcdefghij1", ""));
    }

    @Test
    void shortPasswordIsRejectedEvenWithNullUserName() {
        assertFalse(policy.accepts("Abc1", null));
    }

    @Test
    void invalidPasswordIsRejectedEvenWithEmptyUserName() {
        assertFalse(policy.accepts("abcdefghijkl", ""));
        assertFalse(policy.accepts("Abcdefghijkl", null));
    }
}

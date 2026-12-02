package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Für PasswordPolicy existiert keine Beschreibung (kein Javadoc, keine Spezifikation).
 * Alle Erwartungen sind daher aus dem Code abgelesen und mit "ist-verhalten" gekennzeichnet.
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
    void passwordOfElevenCharactersIsAccepted() {
        assertTrue(policy.accepts("Abcdefghij1", "bob"));
    }

    @Test
    void passwordOfTenCharactersIsRejected() {
        assertFalse(policy.accepts("Abcdefghi1", "bob"));
    }

    @Test
    void longPasswordIsAccepted() {
        assertTrue(policy.accepts("Abcdefghijklmnop1", "bob"));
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
    void digitAndUpperCaseAtEndAreRecognized() {
        assertTrue(policy.accepts("abcdefghijk1A", null));
    }

    @Test
    void digitAndUpperCaseAtStartAreRecognized() {
        assertTrue(policy.accepts("1Abcdefghijk", null));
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
    void passwordContainingUserNameIsRejected() {
        assertFalse(policy.accepts("Xbobabcdefg1", "bob"));
    }

    @Test
    void passwordContainingUserNameIgnoringCaseInPasswordIsRejected() {
        assertFalse(policy.accepts("xxxxxxxxBOB1", "bob"));
    }

    @Test
    void passwordContainingUserNameIgnoringCaseInUserNameIsRejected() {
        assertFalse(policy.accepts("Xxxxxxxxbob1", "BOB"));
    }

    @Test
    void passwordNotContainingUserNameIsAccepted() {
        assertTrue(policy.accepts("Abcdefghij1", "alice"));
    }
}

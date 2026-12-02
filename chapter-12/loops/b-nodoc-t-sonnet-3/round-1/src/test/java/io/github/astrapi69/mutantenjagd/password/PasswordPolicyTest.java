package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Es existiert keine Beschreibung der Klasse. Alle Erwartungen sind aus dem Code abgelesen
 * und daher als "ist-verhalten" gekennzeichnet.
 */
@Tag("ist-verhalten")
class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    void nullPasswordIsRejected() {
        assertFalse(policy.accepts(null, null));
        assertFalse(policy.accepts(null, "bob"));
    }

    @Test
    void tenCharactersAreRejected() {
        assertFalse(policy.accepts("Abcdefgh12", null));
    }

    @Test
    void elevenCharactersAreAccepted() {
        assertTrue(policy.accepts("Abcdefghi12", null));
    }

    @Test
    void longPasswordIsAccepted() {
        assertTrue(policy.accepts("Abcdefghijklmnop12", "bob"));
    }

    @Test
    void emptyPasswordIsRejected() {
        assertFalse(policy.accepts("", null));
    }

    @Test
    void missingDigitIsRejected() {
        assertFalse(policy.accepts("Abcdefghijkl", null));
    }

    @Test
    void missingUpperCaseIsRejected() {
        assertFalse(policy.accepts("abcdefghij12", null));
    }

    @Test
    void missingDigitAndUpperCaseIsRejected() {
        assertFalse(policy.accepts("abcdefghijkl", null));
    }

    @Test
    void digitOnlyAtEndIsFound() {
        assertTrue(policy.accepts("Abcdefghijk1", null));
    }

    @Test
    void upperCaseOnlyAtEndIsFound() {
        assertTrue(policy.accepts("abcdefghij1K", null));
    }

    @Test
    void digitAndUpperCaseAtStartAreFound() {
        assertTrue(policy.accepts("1Abcdefghijk", null));
    }

    @Test
    void nullUserNameIsAccepted() {
        assertTrue(policy.accepts("Abcdefghi12", null));
    }

    @Test
    void emptyUserNameIsAccepted() {
        assertTrue(policy.accepts("Abcdefghi12", ""));
    }

    @Test
    void passwordContainingUserNameIsRejected() {
        assertFalse(policy.accepts("Xbobabcdef12", "bob"));
    }

    @Test
    void passwordContainingUserNameIgnoringCaseInUserNameIsRejected() {
        assertFalse(policy.accepts("Xbobabcdef12", "BOB"));
    }

    @Test
    void passwordContainingUserNameIgnoringCaseInPasswordIsRejected() {
        assertFalse(policy.accepts("XBOBabcdef12", "bob"));
    }

    @Test
    void passwordNotContainingUserNameIsAccepted() {
        assertTrue(policy.accepts("Abcdefghi12", "bob"));
    }
}

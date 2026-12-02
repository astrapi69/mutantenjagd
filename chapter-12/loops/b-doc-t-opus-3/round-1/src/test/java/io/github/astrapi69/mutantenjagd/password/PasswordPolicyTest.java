package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Erwartungen aus der Klassenbeschreibung:
 * "A password is accepted when it has at least twelve characters,
 *  a digit and an upper-case letter, and does not contain the user name."
 *
 * Tests mit @Tag("ist-verhalten") prüfen Fälle, zu denen die Beschreibung
 * schweigt; ihre Erwartung ist allein aus dem Code abgelesen.
 */
class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    // --- Erwartungen aus der Beschreibung ---

    @Test
    void acceptsPasswordWithExactlyTwelveCharactersDigitAndUpperCase() {
        // 12 Zeichen: "Abcdefghij1k"
        assertTrue(policy.accepts("Abcdefghij1k", "bob"));
    }

    @Test
    void acceptsLongerPasswordWithDigitAndUpperCase() {
        assertTrue(policy.accepts("Xyzzyplugh42quux", "bob"));
    }

    @Test
    void rejectsPasswordWithElevenCharacters() {
        // 11 Zeichen, sonst alle Regeln erfüllt; laut Beschreibung zu kurz.
        assertFalse(policy.accepts("Abcdefghij1", "bob"));
    }

    @Test
    void rejectsShortPassword() {
        assertFalse(policy.accepts("Ab1", "bob"));
    }

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijklmn", "bob"));
    }

    @Test
    void rejectsPasswordWithoutUpperCaseLetter() {
        assertFalse(policy.accepts("abcdefghij12mn", "bob"));
    }

    @Test
    void rejectsPasswordWithoutDigitAndWithoutUpperCaseLetter() {
        assertFalse(policy.accepts("abcdefghijklmn", "bob"));
    }

    @Test
    void acceptsWhenDigitAndUpperCaseAreAtTheEnd() {
        assertTrue(policy.accepts("abcdefghijkl9Z", "bob"));
    }

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(policy.accepts("Xalice123456789", "alice"));
    }

    @Test
    void rejectsPasswordContainingUserNameInTheMiddle() {
        assertFalse(policy.accepts("Q1w2alicee3r4T", "alice"));
    }

    // --- Ist-Verhalten: Beschreibung schweigt, Erwartung aus dem Code ---

    @Test
    @Tag("ist-verhalten")
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, "bob"));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsValidPasswordWhenUserNameIsNull() {
        assertTrue(policy.accepts("Abcdefghij1k", null));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsValidPasswordWhenUserNameIsEmpty() {
        assertTrue(policy.accepts("Abcdefghij1k", ""));
    }

    @Test
    @Tag("ist-verhalten")
    void rejectsPasswordContainingUserNameInDifferentCase() {
        assertFalse(policy.accepts("XALICE123456789", "alice"));
    }

    @Test
    @Tag("ist-verhalten")
    void rejectsPasswordContainingUserNameGivenInUpperCase() {
        assertFalse(policy.accepts("Xalice123456789", "ALICE"));
    }
}

package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Erwartungen kommen aus der Javadoc von {@link PasswordPolicy}:
 * "A password is accepted when it has at least twelve characters, a digit and an
 * upper-case letter, and does not contain the user name."
 *
 * Tests ohne Tag stammen aus dieser Beschreibung. Tests mit @Tag("ist-verhalten")
 * haben keine Grundlage in der Beschreibung; ihre Erwartung wurde nur aus dem Code abgelesen.
 */
class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    // ---- Aus der Beschreibung ----

    @Test
    void acceptsPasswordWithTwelveCharactersDigitAndUpperCase() {
        assertTrue(policy.accepts("Passwort1234", "max"));
    }

    @Test
    void acceptsLongerPassword() {
        assertTrue(policy.accepts("Ein-sehr-langes-Passwort-2026", "max"));
    }

    @Test
    void rejectsEmptyPassword() {
        assertFalse(policy.accepts("", "max"));
    }

    @Test
    void rejectsPasswordWithTenCharacters() {
        // "Passwort12" hat 10 Zeichen
        assertFalse(policy.accepts("Passwort12", "max"));
    }

    // ABWEICHUNG: Die Beschreibung verlangt mindestens 12 Zeichen, der Code prüft `length() < 11`.
    // Dieser Test ist absichtlich rot, die Erwartung bleibt bei der Beschreibung.
    @Test
    void rejectsPasswordWithElevenCharacters() {
        // "Passwort123" hat 11 Zeichen
        assertFalse(policy.accepts("Passwort123", "max"));
    }

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Passwortabcde", "max"));
    }

    @Test
    void rejectsPasswordWithoutUpperCase() {
        assertFalse(policy.accepts("passwort1234", "max"));
    }

    @Test
    void rejectsPasswordWithoutDigitAndUpperCase() {
        assertFalse(policy.accepts("passwortabcde", "max"));
    }

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(policy.accepts("xMaxPasswort1", "Max"));
    }

    @Test
    void acceptsPasswordNotContainingUserName() {
        assertTrue(policy.accepts("Passwort1234", "Max"));
    }

    // ---- Nur aus dem Code abgelesen (keine Beschreibung) ----

    @Test
    @Tag("ist-verhalten")
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, "max"));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsNullUserName() {
        assertTrue(policy.accepts("Passwort1234", null));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsEmptyUserName() {
        assertTrue(policy.accepts("Passwort1234", ""));
    }

    @Test
    @Tag("ist-verhalten")
    void comparesUserNameCaseInsensitively() {
        assertFalse(policy.accepts("Passwort1MAX", "max"));
    }
}

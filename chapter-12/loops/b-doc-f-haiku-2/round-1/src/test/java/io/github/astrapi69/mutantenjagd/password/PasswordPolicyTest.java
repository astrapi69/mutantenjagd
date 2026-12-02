package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Erwartungen stammen aus der Klassenbeschreibung von {@link PasswordPolicy}:
 * Ein Passwort wird akzeptiert, wenn es mindestens zwölf Zeichen hat,
 * eine Ziffer und einen Großbuchstaben enthält und den Benutzernamen nicht enthält.
 *
 * Tests mit @Tag("ist-verhalten") haben keine Entsprechung in der Beschreibung;
 * ihre Erwartung wurde nur aus dem Code abgelesen.
 */
class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    void acceptsPasswordWithTwelveCharactersDigitAndUpperCase() {
        assertTrue(policy.accepts("Abcdefghijk1", "bob"));
    }

    @Test
    void rejectsPasswordWithElevenCharacters() {
        // Abweichung: Beschreibung verlangt mindestens 12 Zeichen, der Code prüft length() < 11.
        assertFalse(policy.accepts("Abcdefghij1", "bob"));
    }

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijkl", "bob"));
    }

    @Test
    void rejectsPasswordWithoutUpperCase() {
        assertFalse(policy.accepts("abcdefghijk1", "bob"));
    }

    @Test
    void rejectsPasswordWithoutDigitAndUpperCase() {
        assertFalse(policy.accepts("abcdefghijkl", "bob"));
    }

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(policy.accepts("Abcdbobefghi1", "bob"));
    }

    @Test
    void acceptsPasswordNotContainingUserName() {
        assertTrue(policy.accepts("Abcdefghijk1", "alice"));
    }

    @Test
    @Tag("ist-verhalten")
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, "bob"));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsPasswordWhenUserNameIsNull() {
        assertTrue(policy.accepts("Abcdefghijk1", null));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsPasswordWhenUserNameIsEmpty() {
        assertTrue(policy.accepts("Abcdefghijk1", ""));
    }
}

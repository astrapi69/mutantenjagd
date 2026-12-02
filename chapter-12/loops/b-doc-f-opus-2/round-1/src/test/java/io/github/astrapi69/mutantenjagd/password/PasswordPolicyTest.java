package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Erwartungen aus der Klassenbeschreibung:
 * "A password is accepted when it has at least twelve characters,
 * a digit and an upper-case letter, and does not contain the user name."
 *
 * Tests mit @Tag("ist-verhalten") pruefen Faelle, die die Beschreibung nicht
 * regelt; ihre Erwartung ist nur aus dem Code abgelesen.
 */
class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    // --- Laenge: mindestens zwoelf Zeichen (Beschreibung) ---

    @Test
    void acceptsPasswordWithExactlyTwelveCharacters() {
        // 12 Zeichen, Grossbuchstabe vorn, Ziffer hinten
        assertTrue(policy.accepts("Abcdefghijk1", "user"));
    }

    @Test
    void rejectsPasswordWithElevenCharacters() {
        // 11 Zeichen, sonst gueltig -> laut Beschreibung abzulehnen
        assertFalse(policy.accepts("Abcdefghij1", "user"));
    }

    @Test
    void rejectsVeryShortPassword() {
        assertFalse(policy.accepts("A1", "user"));
    }

    @Test
    void acceptsLongerPassword() {
        assertTrue(policy.accepts("Abcdefghijklmnopqrst9", "user"));
    }

    // --- Ziffer und Grossbuchstabe (Beschreibung) ---

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijklm", "user"));
    }

    @Test
    void rejectsPasswordWithoutUpperCaseLetter() {
        assertFalse(policy.accepts("abcdefghijk1", "user"));
    }

    @Test
    void acceptsDigitFirstAndUpperCaseLast() {
        assertTrue(policy.accepts("1bcdefghijkL", "user"));
    }

    // --- Benutzername (Beschreibung) ---

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(policy.accepts("Abcmaxdefgh1", "max"));
    }

    @Test
    void acceptsPasswordNotContainingUserName() {
        assertTrue(policy.accepts("Abcdefghijk1", "zorro"));
    }

    // --- Nicht beschriebene Faelle: nur aus dem Code abgelesen ---

    @Test
    @Tag("ist-verhalten")
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, "user"));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsValidPasswordWhenUserNameIsNull() {
        assertTrue(policy.accepts("Abcdefghijk1", null));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsValidPasswordWhenUserNameIsEmpty() {
        assertTrue(policy.accepts("Abcdefghijk1", ""));
    }

    @Test
    @Tag("ist-verhalten")
    void userNameComparisonIgnoresCase() {
        assertFalse(policy.accepts("AbcMAXdefgh1", "max"));
    }
}

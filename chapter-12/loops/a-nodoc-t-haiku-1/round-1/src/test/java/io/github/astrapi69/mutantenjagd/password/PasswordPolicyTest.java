package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class PasswordPolicyTest {

    /** Erfüllt alle Regeln: Länge 13, Großbuchstabe, Ziffer, kein Benutzername. */
    private static final String VALID = "Sicher-Pass42";

    private final PasswordPolicy policy = new PasswordPolicy();

    // ---- Länge (Zeile 6) ----

    @Test
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, "max"));
    }

    @Test
    void rejectsNullPasswordWithNullUserName() {
        assertFalse(policy.accepts(null, null));
    }

    @Test
    void rejectsPasswordOfLength10EvenIfDigitAndUpperCasePresent() {
        assertFalse(policy.accepts("Abcdefgh1X", null));
    }

    @Test
    void acceptsPasswordOfExactlyLength11() {
        assertTrue(policy.accepts("Abcdefghi1X", null));
    }

    @Test
    void rejectsEmptyPassword() {
        assertFalse(policy.accepts("", null));
    }

    // ---- Ziffer und Großbuchstabe (Zeilen 13-22) ----

    @Test
    void acceptsValidPassword() {
        assertTrue(policy.accepts(VALID, null));
    }

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijk", null));
    }

    @Test
    void rejectsPasswordWithoutUpperCase() {
        assertFalse(policy.accepts("abcdefghi12", null));
    }

    @Test
    void rejectsPasswordWithoutDigitAndUpperCase() {
        assertFalse(policy.accepts("abcdefghijk", null));
    }

    @Test
    void rejectsLongPasswordWithOnlyLetters() {
        assertFalse(policy.accepts("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOP", null));
    }

    @Test
    void acceptsDigitAsFirstCharacter() {
        assertTrue(policy.accepts("1Abcdefghij", null));
    }

    @Test
    void acceptsDigitAsLastCharacterOnly() {
        // Ziffer nur am letzten Zeichen, Großbuchstabe am ersten
        assertTrue(policy.accepts("Abcdefghij1", null));
    }

    @Test
    void acceptsUpperCaseAsLastCharacterOnly() {
        // Großbuchstabe nur am letzten Zeichen, Ziffer am vorletzten
        assertTrue(policy.accepts("abcdefghi1K", null));
    }

    @ParameterizedTest
    @ValueSource(strings = {"Sicher-Pass42", "ABCDEFGHIJ1", "Abcdefghij1", "abcdefghi1K"})
    void acceptsVariousValidPasswords(String password) {
        assertTrue(policy.accepts(password, null));
    }

    // ---- Benutzername (Zeilen 23-24) ----

    @Test
    void acceptsWhenUserNameIsNull() {
        assertTrue(policy.accepts(VALID, null));
    }

    @Test
    void acceptsWhenUserNameIsEmpty() {
        assertTrue(policy.accepts(VALID, ""));
    }

    @Test
    void acceptsWhenUserNameNotContainedInPassword() {
        assertTrue(policy.accepts(VALID, "max"));
    }

    @Test
    void rejectsWhenPasswordContainsUserName() {
        assertFalse(policy.accepts(VALID, "Sicher"));
    }

    @Test
    void rejectsWhenUserNameContainedIgnoringCaseInPasswordWithUpperCaseLetters() {
        // Passwort enthält "Pass", Benutzername "pass" -> Vergleich ohne Groß-/Kleinschreibung
        assertFalse(policy.accepts(VALID, "pass"));
    }

    @Test
    void rejectsWhenLowerCaseUserNameMatchesUpperCasePasswordPart() {
        // Benutzername klein, Passwort enthält "Sicher" groß geschrieben
        assertFalse(policy.accepts(VALID, "sicher"));
    }

    @Test
    void rejectsWhenMixedCaseUserNameMatchesLowerCasePasswordPart() {
        // Passwort enthält "pass" klein, Benutzername ist "Pass"
        String password = "Hallo-pass-1X";
        assertFalse(policy.accepts(password, "Pass"));
    }

    @Test
    void rejectsWhenUpperCaseUserNameMatchesLowerCasePasswordPart() {
        String password = "Hallo-alice-1X";
        assertFalse(policy.accepts(password, "ALICE"));
    }

    @Test
    void acceptsWhenUserNameIsLongerThanPassword() {
        assertTrue(policy.accepts("Abcdefghi1X", "Abcdefghi1Xlang"));
    }
}

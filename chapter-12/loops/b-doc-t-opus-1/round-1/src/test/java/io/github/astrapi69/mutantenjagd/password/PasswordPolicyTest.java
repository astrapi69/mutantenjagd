package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Erwartungen aus der Klassenbeschreibung:
 * "A password is accepted when it has at least twelve characters,
 * a digit and an upper-case letter, and does not contain the user name."
 * Tests mit @Tag("ist-verhalten") beschreiben Fälle, zu denen die
 * Beschreibung nichts sagt; ihre Erwartung ist aus dem Code abgelesen.
 */
class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    // --- Länge (Beschreibung: mindestens zwölf Zeichen) ---

    @Test
    void acceptsPasswordWithExactlyTwelveCharacters() {
        assertTrue(policy.accepts("Abcdefghij12", "bob"));
    }

    @Test
    void acceptsLongerPassword() {
        assertTrue(policy.accepts("Abcdefghijklmnop1234", "bob"));
    }

    /**
     * Beschreibung: mindestens zwölf Zeichen, also wird ein Passwort mit
     * elf Zeichen abgelehnt. Der Code prüft "length() < 11" und akzeptiert
     * es. Dieser Test ist gegen den aktuellen Code absichtlich rot.
     */
    @Test
    void rejectsPasswordWithElevenCharacters() {
        assertFalse(policy.accepts("Abcdefghi12", "bob"));
    }

    @Test
    void rejectsShortPassword() {
        assertFalse(policy.accepts("Ab1", "bob"));
    }

    // --- Ziffer (Beschreibung) ---

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijkl", "bob"));
    }

    @Test
    void acceptsPasswordWithSingleDigitAtEnd() {
        assertTrue(policy.accepts("Abcdefghijk1", "bob"));
    }

    // --- Großbuchstabe (Beschreibung) ---

    @Test
    void rejectsPasswordWithoutUpperCaseLetter() {
        assertFalse(policy.accepts("abcdefghij12", "bob"));
    }

    @Test
    void acceptsPasswordWithSingleUpperCaseLetterAtEnd() {
        assertTrue(policy.accepts("abcdefghij1Z", "bob"));
    }

    @Test
    void rejectsPasswordWithNeitherDigitNorUpperCaseLetter() {
        assertFalse(policy.accepts("abcdefghijkl", "bob"));
    }

    // --- Benutzername (Beschreibung: darf nicht enthalten sein) ---

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(policy.accepts("Xalice123456", "alice"));
    }

    @Test
    void acceptsPasswordNotContainingUserName() {
        assertTrue(policy.accepts("Xbobby123456", "alice"));
    }

    // --- Nicht beschriebenes Verhalten, aus dem Code abgelesen ---

    @Test
    @Tag("ist-verhalten")
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, "bob"));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsValidPasswordWhenUserNameIsNull() {
        assertTrue(policy.accepts("Abcdefghij12", null));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsValidPasswordWhenUserNameIsEmpty() {
        assertTrue(policy.accepts("Abcdefghij12", ""));
    }

    @Test
    @Tag("ist-verhalten")
    void rejectsPasswordContainingUserNameIgnoringCase() {
        assertFalse(policy.accepts("XALICE123456", "alice"));
    }
}

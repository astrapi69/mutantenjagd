package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Erwartungen stammen aus der Javadoc von {@link PasswordPolicy}:
 * Ein Passwort wird akzeptiert, wenn es mindestens zwölf Zeichen,
 * eine Ziffer und einen Großbuchstaben hat und den Benutzernamen nicht enthält.
 *
 * Tests mit {@code @Tag("ist-verhalten")} haben keine Grundlage in der Beschreibung;
 * ihre Erwartung wurde nur aus dem Code abgelesen.
 */
class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    void acceptsPasswordWithTwelveCharactersDigitAndUpperCase() {
        assertTrue(policy.accepts("Secret-Pass1", "alice"));
    }

    @Test
    void acceptsLongPasswordWithDigitAndUpperCase() {
        assertTrue(policy.accepts("Correct-Horse-Battery-Staple-42", "alice"));
    }

    // Abweichung: Die Beschreibung verlangt mindestens zwölf Zeichen, der Code prüft `< 11`
    // und akzeptiert daher elf Zeichen. Diese Erwartung bleibt bewusst rot.
    @Test
    void rejectsPasswordWithElevenCharacters() {
        assertFalse(policy.accepts("Secret-Pas1", "alice"));
    }

    @Test
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, "alice"));
    }

    @Test
    void rejectsEmptyPassword() {
        assertFalse(policy.accepts("", "alice"));
    }

    @Test
    void rejectsShortPassword() {
        assertFalse(policy.accepts("Ab1", "alice"));
    }

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Secret-Passw", "alice"));
    }

    @Test
    void rejectsPasswordWithoutUpperCase() {
        assertFalse(policy.accepts("secret-pass1", "alice"));
    }

    @Test
    void rejectsPasswordWithoutDigitAndUpperCase() {
        assertFalse(policy.accepts("secret-passw", "alice"));
    }

    @Test
    void detectsDigitAtLastPosition() {
        assertTrue(policy.accepts("Abcdefghijk1", "alice"));
    }

    @Test
    void detectsUpperCaseAtLastPosition() {
        assertTrue(policy.accepts("abcdefghij1K", "alice"));
    }

    @Test
    void rejectsPasswordContainingUserNameWithSameCase() {
        assertFalse(policy.accepts("aliceSecret1", "alice"));
    }

    @Test
    void rejectsPasswordEqualToUserName() {
        assertFalse(policy.accepts("Secret-Pass1", "Secret-Pass1"));
    }

    @Test
    void acceptsPasswordNotContainingUserName() {
        assertTrue(policy.accepts("Secret-Pass1", "bob"));
    }

    // Die Beschreibung schweigt zur Groß-/Kleinschreibung beim Benutzernamen.
    @Test
    @Tag("ist-verhalten")
    void rejectsPasswordContainingUserNameIgnoringCase() {
        assertFalse(policy.accepts("ALICESecret1", "alice"));
    }

    // Die Beschreibung schweigt zu fehlendem Benutzernamen.
    @Test
    @Tag("ist-verhalten")
    void acceptsValidPasswordWhenUserNameIsNull() {
        assertTrue(policy.accepts("Secret-Pass1", null));
    }

    // Die Beschreibung schweigt zu leerem Benutzernamen.
    @Test
    @Tag("ist-verhalten")
    void acceptsValidPasswordWhenUserNameIsEmpty() {
        assertTrue(policy.accepts("Secret-Pass1", ""));
    }
}

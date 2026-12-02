package io.github.astrapi69.mutantenjagd.password;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Erwartungen stammen aus der Javadoc von {@link PasswordPolicy}:
 * Ein Passwort wird akzeptiert, wenn es mindestens zwölf Zeichen lang ist,
 * eine Ziffer und einen Großbuchstaben enthält und den Benutzernamen nicht enthält.
 *
 * Tests mit {@code @Tag("ist-verhalten")} sind Fälle, die die Beschreibung nicht regelt
 * und deren Erwartung nur aus dem Code abgelesen wurde.
 */
class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    // --- Länge ---

    @Test
    void acceptsPasswordWithExactlyTwelveCharacters() {
        // 12 Zeichen, eine Ziffer, ein Großbuchstabe
        assertTrue(policy.accepts("Abcdefghijk1", "Bob"));
    }

    /**
     * Abweichung Code/Beschreibung: Die Beschreibung verlangt mindestens zwölf Zeichen,
     * der Code (PasswordPolicy, Zeile 10: {@code length() < 11}) akzeptiert bereits elf.
     * Dieser Test bleibt bewusst rot, bis der Code korrigiert ist.
     */
    @Test
    void rejectsPasswordWithElevenCharacters() {
        // 11 Zeichen, eine Ziffer, ein Großbuchstabe
        assertFalse(policy.accepts("Abcdefghij1", "Bob"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "A1", "Abcdefghi1"})
    void rejectsPasswordShorterThanTwelveCharacters(String password) {
        assertFalse(policy.accepts(password, "Bob"));
    }

    @Test
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, "Bob"));
    }

    // --- Ziffer und Großbuchstabe ---

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijkl", "Bob"));
    }

    @Test
    void rejectsPasswordWithoutUpperCaseLetter() {
        assertFalse(policy.accepts("abcdefghijk1", "Bob"));
    }

    @Test
    void rejectsPasswordWithoutDigitOrUpperCaseLetter() {
        assertFalse(policy.accepts("abcdefghijkl", "Bob"));
    }

    @Test
    void acceptsPasswordWithDigitAndUpperCaseLetterAnywhere() {
        assertTrue(policy.accepts("1bcdefghijkL", "Bob"));
    }

    // --- Benutzername ---

    @Test
    void rejectsPasswordContainingUserName() {
        // 12 Zeichen, enthält "Alice" exakt
        assertFalse(policy.accepts("Alice1234567", "Alice"));
    }

    @Test
    void acceptsPasswordNotContainingUserName() {
        assertTrue(policy.accepts("Abcdefghijk1", "Bob"));
    }

    @Test
    @Tag("ist-verhalten")
    void rejectsPasswordContainingUserNameInDifferentCase() {
        // Die Beschreibung legt die Groß-/Kleinschreibung nicht fest; der Code vergleicht ohne Beachtung.
        assertFalse(policy.accepts("Alice1234567", "aLiCe"));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsPasswordWhenUserNameIsNull() {
        // Die Beschreibung regelt den fehlenden Benutzernamen nicht.
        assertTrue(policy.accepts("Abcdefghijk1", null));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsPasswordWhenUserNameIsEmpty() {
        // Die Beschreibung regelt den leeren Benutzernamen nicht.
        assertTrue(policy.accepts("Abcdefghijk1", ""));
    }
}

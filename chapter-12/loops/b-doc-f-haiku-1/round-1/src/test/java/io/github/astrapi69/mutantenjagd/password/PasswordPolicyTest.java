package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Erwartungen stammen aus der Javadoc von {@link PasswordPolicy}: Ein Passwort wird akzeptiert,
 * wenn es mindestens zwölf Zeichen, eine Ziffer und einen Großbuchstaben hat und den Benutzernamen
 * nicht enthält.
 *
 * <p>Tests mit {@code @Tag("ist-verhalten")} prüfen Fälle, die die Beschreibung nicht regelt; ihre
 * Erwartung ist nur aus dem Code abgelesen.
 */
class PasswordPolicyTest {

    private static final String VALID = "Secret12Pass"; // 12 Zeichen, Ziffer, Großbuchstabe

    private final PasswordPolicy policy = new PasswordPolicy();

    // ---- Mindestlänge (Beschreibung: mindestens zwölf Zeichen) ----

    /**
     * Abweichung vom Code: Die Javadoc verlangt zwölf Zeichen, der Code prüft
     * {@code password.length() < 11} und akzeptiert daher elf Zeichen. Dieser Test
     * bleibt bewusst rot, bis der Code angepasst ist.
     */
    @Test
    void rejectsPasswordWithElevenCharacters() {
        assertFalse(policy.accepts("Abcdefgh123", "user")); // 11 Zeichen
    }

    @Test
    void rejectsPasswordWithTenCharacters() {
        assertFalse(policy.accepts("Abcdefghi1", "user")); // 10 Zeichen
    }

    @Test
    void acceptsPasswordWithExactlyTwelveCharacters() {
        assertTrue(policy.accepts("Abcdefgh1234", "user")); // 12 Zeichen
    }

    @Test
    void acceptsPasswordLongerThanTwelveCharacters() {
        assertTrue(policy.accepts("Abcdefghijk12345", "user"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"A1", "Ab1", "Abcdefg1", "Abcdefghi1"})
    void rejectsShortPasswordsEvenWithDigitAndUpperCase(String password) {
        assertFalse(policy.accepts(password, "user"));
    }

    @Test
    void rejectsEmptyPassword() {
        assertFalse(policy.accepts("", "user"));
    }

    @Test
    @Tag("ist-verhalten")
    void rejectsNullPassword() {
        // Beschreibung regelt null nicht; Erwartung aus dem Code (null -> false).
        assertFalse(policy.accepts(null, "user"));
    }

    // ---- Ziffer (Beschreibung: eine Ziffer) ----

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijkl", "user"));
    }

    @Test
    void acceptsDigitAsFirstCharacter() {
        assertTrue(policy.accepts("1Abcdefghijk", "user"));
    }

    @Test
    void acceptsDigitAsLastCharacter() {
        assertTrue(policy.accepts("Abcdefghijk1", "user"));
    }

    // ---- Großbuchstabe (Beschreibung: ein Großbuchstabe) ----

    @Test
    void rejectsPasswordWithoutUpperCase() {
        assertFalse(policy.accepts("abcdefghijk1", "user"));
    }

    @Test
    void acceptsUpperCaseAsFirstCharacter() {
        assertTrue(policy.accepts("Abcdefghijk1", "user"));
    }

    @Test
    void acceptsUpperCaseAsLastCharacter() {
        assertTrue(policy.accepts("abcdefghijk1A", "user"));
    }

    // ---- Benutzername (Beschreibung: enthält den Benutzernamen nicht) ----

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(policy.accepts("Xy1Maria2345", "Maria"));
    }

    @Test
    void acceptsPasswordNotContainingUserName() {
        assertTrue(policy.accepts(VALID, "Maria"));
    }

    @Test
    @Tag("ist-verhalten")
    void rejectsUserNameContainedInDifferentCase() {
        // Beschreibung legt Groß-/Kleinschreibung nicht fest; Erwartung aus dem Code (ignoriert Case).
        assertFalse(policy.accepts("Xy1MARIA2345", "maria"));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsValidPasswordWhenUserNameIsNull() {
        // Beschreibung regelt fehlenden Benutzernamen nicht; Erwartung aus dem Code.
        assertTrue(policy.accepts(VALID, null));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsValidPasswordWhenUserNameIsEmpty() {
        // Beschreibung regelt leeren Benutzernamen nicht; Erwartung aus dem Code.
        assertTrue(policy.accepts(VALID, ""));
    }
}

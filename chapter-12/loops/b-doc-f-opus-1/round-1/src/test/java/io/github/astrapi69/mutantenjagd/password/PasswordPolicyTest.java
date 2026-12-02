package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Erwartungen aus der Beschreibung der Klasse:
 * "A password is accepted when it has at least twelve characters,
 * a digit and an upper-case letter, and does not contain the user name."
 *
 * Tests mit @Tag("ist-verhalten") pruefen Verhalten, zu dem die Beschreibung
 * nichts sagt und dessen Erwartung nur aus dem Code abgelesen ist.
 */
class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    // --- Laenge (Beschreibung: mindestens zwoelf Zeichen) ---

    @Test
    @DisplayName("Genau zwoelf Zeichen mit Ziffer und Grossbuchstabe werden akzeptiert")
    void acceptsTwelveCharacters() {
        String password = "Abcdefghijk1"; // 12 Zeichen
        assertTrue(policy.accepts(password, "zorro"));
    }

    @Test
    @DisplayName("Elf Zeichen sind zu kurz und werden abgelehnt")
    void rejectsElevenCharacters() {
        String password = "Abcdefghij1"; // 11 Zeichen
        assertFalse(policy.accepts(password, "zorro"));
    }

    @Test
    @DisplayName("Zehn Zeichen sind zu kurz und werden abgelehnt")
    void rejectsTenCharacters() {
        String password = "Abcdefghi1"; // 10 Zeichen
        assertFalse(policy.accepts(password, "zorro"));
    }

    @Test
    @DisplayName("Lange Passwoerter mit allen Merkmalen werden akzeptiert")
    void acceptsLongPassword() {
        assertTrue(policy.accepts("Abcdefghijklmnopqrstuvw1", "zorro"));
    }

    // --- Ziffer (Beschreibung: muss eine Ziffer enthalten) ---

    @Test
    @DisplayName("Ohne Ziffer wird abgelehnt")
    void rejectsWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijklm", "zorro"));
    }

    @Test
    @DisplayName("Ziffer an erster Stelle genuegt")
    void acceptsDigitAtFirstPosition() {
        assertTrue(policy.accepts("1bcdefghijkL", "zorro"));
    }

    @Test
    @DisplayName("Ziffer an letzter Stelle genuegt")
    void acceptsDigitAtLastPosition() {
        assertTrue(policy.accepts("abcdefghijkL9", "zorro"));
    }

    // --- Grossbuchstabe (Beschreibung: muss einen Grossbuchstaben enthalten) ---

    @Test
    @DisplayName("Ohne Grossbuchstaben wird abgelehnt")
    void rejectsWithoutUpperCase() {
        assertFalse(policy.accepts("abcdefghijk12", "zorro"));
    }

    @Test
    @DisplayName("Grossbuchstabe an erster Stelle genuegt")
    void acceptsUpperCaseAtFirstPosition() {
        assertTrue(policy.accepts("Abcdefghijk12", "zorro"));
    }

    @Test
    @DisplayName("Grossbuchstabe an letzter Stelle genuegt")
    void acceptsUpperCaseAtLastPosition() {
        assertTrue(policy.accepts("1bcdefghijkL", "zorro"));
        assertTrue(policy.accepts("12bcdefghijkZ", "zorro"));
    }

    @Test
    @DisplayName("Weder Ziffer noch Grossbuchstabe wird abgelehnt")
    void rejectsWithoutDigitAndUpperCase() {
        assertFalse(policy.accepts("abcdefghijklm", "zorro"));
    }

    // --- Benutzername (Beschreibung: darf den Benutzernamen nicht enthalten) ---

    @Test
    @DisplayName("Passwort, das den Benutzernamen enthaelt, wird abgelehnt")
    void rejectsPasswordContainingUserName() {
        assertFalse(policy.accepts("Xzorro123456", "zorro"));
    }

    @Test
    @DisplayName("Passwort, das den Benutzernamen nicht enthaelt, wird akzeptiert")
    void acceptsPasswordNotContainingUserName() {
        assertTrue(policy.accepts("Xzorr0123456", "zorro"));
    }

    // --- Nicht beschriebenes Verhalten, aus dem Code abgelesen ---

    @Test
    @Tag("ist-verhalten")
    @DisplayName("null als Passwort wird abgelehnt (ohne Exception)")
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, "zorro"));
    }

    @Test
    @Tag("ist-verhalten")
    @DisplayName("null als Benutzername: nur die anderen Regeln zaehlen")
    void acceptsWithNullUserName() {
        assertTrue(policy.accepts("Abcdefghijk1", null));
    }

    @Test
    @Tag("ist-verhalten")
    @DisplayName("Leerer Benutzername: nur die anderen Regeln zaehlen")
    void acceptsWithEmptyUserName() {
        assertTrue(policy.accepts("Abcdefghijk1", ""));
    }

    @Test
    @Tag("ist-verhalten")
    @DisplayName("Benutzername wird ohne Ruecksicht auf Gross-/Kleinschreibung gefunden (Passwort gross)")
    void rejectsUserNameInUpperCasePassword() {
        assertFalse(policy.accepts("XZORRO123456", "zorro"));
    }

    @Test
    @Tag("ist-verhalten")
    @DisplayName("Benutzername wird ohne Ruecksicht auf Gross-/Kleinschreibung gefunden (Name gross)")
    void rejectsUpperCaseUserNameInPassword() {
        assertFalse(policy.accepts("Xzorro123456", "ZORRO"));
    }
}

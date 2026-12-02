package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Keine Beschreibung der Klasse vorhanden: alle Erwartungen in dieser Klasse
 * sind aus dem Code abgelesen und daher mit "ist-verhalten" markiert.
 */
@Tag("ist-verhalten")
class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    // Gültiges Basispasswort: 11 Zeichen, Großbuchstabe, Ziffer.
    private static final String VALID = "Abcdefghij1";

    // ---- Null und Länge ----

    @Test
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, null));
    }

    @Test
    void rejectsNullPasswordWithUserName() {
        assertFalse(policy.accepts(null, "max"));
    }

    @Test
    void rejectsPasswordOfTenCharacters() {
        assertFalse(policy.accepts("Abcdefghi1", null));
    }

    @Test
    void acceptsPasswordOfElevenCharacters() {
        assertTrue(policy.accepts(VALID, null));
    }

    @Test
    void acceptsLongerPassword() {
        assertTrue(policy.accepts("Abcdefghijklmnop1", null));
    }

    @Test
    void rejectsEmptyPassword() {
        assertFalse(policy.accepts("", null));
    }

    // ---- Ziffer und Großbuchstabe ----

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijk", null));
    }

    @Test
    void rejectsPasswordWithoutUpperCase() {
        assertFalse(policy.accepts("abcdefghij1", null));
    }

    @Test
    void rejectsPasswordWithoutDigitAndUpperCase() {
        assertFalse(policy.accepts("abcdefghijk", null));
    }

    @Test
    void acceptsDigitAndUpperCaseAtAnyPosition() {
        assertTrue(policy.accepts("1bcdefghijA", null));
    }

    @Test
    void acceptsUpperCaseInMiddleAndDigitAtEnd() {
        assertTrue(policy.accepts("abcdeFghijk9", null));
    }

    @Test
    void rejectsDigitsOnlyPassword() {
        assertFalse(policy.accepts("12345678901", null));
    }

    // ---- Benutzername ----

    @Test
    void acceptsNullUserName() {
        assertTrue(policy.accepts(VALID, null));
    }

    @Test
    void acceptsEmptyUserName() {
        assertTrue(policy.accepts(VALID, ""));
    }

    @Test
    void acceptsUserNameNotContained() {
        assertTrue(policy.accepts(VALID, "Bob"));
    }

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(policy.accepts(VALID, "Abcdefghij"));
    }

    @Test
    void rejectsPasswordContainingUserNameInside() {
        assertFalse(policy.accepts(VALID, "ghij"));
    }

    @Test
    void rejectsPasswordContainingUserNameIgnoringCaseOfUserName() {
        assertFalse(policy.accepts(VALID, "ABCDEFGHIJ"));
    }

    @Test
    void rejectsPasswordContainingUserNameIgnoringCaseOfPassword() {
        assertFalse(policy.accepts("MAXxxxxxxx1", "max"));
    }

    @Test
    void rejectsLowerCasePasswordContainingUpperCaseUserName() {
        assertFalse(policy.accepts("xxmaxxxxxx1A", "MAX"));
    }

    @Test
    void acceptsPartialUserNameNotContained() {
        assertTrue(policy.accepts(VALID, "Abx"));
    }

    @Test
    void acceptsValidPasswordWhenUserNameIsLongerThanPassword() {
        assertTrue(policy.accepts(VALID, "Abcdefghijklmnopqrstuvwxyz"));
    }

    @Test
    void rejectsValidPasswordWhenNoOtherRuleFailsButUserNameContained() {
        assertFalse(policy.accepts("Xyzuser1234", "user"));
    }
}

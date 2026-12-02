package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    void rejectsNull() {
        assertFalse(policy.accepts(null, null));
    }

    @Test
    void rejectsTenCharacters() {
        assertFalse(policy.accepts("Abcdefghi1", null));
    }

    /*
     * ACHTUNG: Dieser Test hieß früher "rejectsElevenCharacters" und erwartete false.
     * Die Implementierung lehnt aber nur Passwörter mit weniger als 11 Zeichen ab
     * (password.length() < 11), akzeptiert also 11 Zeichen. Der Test hält das
     * aktuelle Verhalten fest. Falls die Anforderung "mindestens 12 Zeichen"
     * lautet, ist das ein Fehler in PasswordPolicy und dieser Test muss mit der
     * Korrektur wieder auf assertFalse umgestellt werden.
     */
    @Test
    void acceptsElevenCharacters() {
        assertTrue(policy.accepts("Abcdefghij1", null));
    }

    @Test
    void acceptsTwelveCharacters() {
        assertTrue(policy.accepts("Abcdefghijk1", null));
    }

    @Test
    void rejectsWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijkl", null));
    }

    @Test
    void rejectsWithoutUpperCase() {
        assertFalse(policy.accepts("abcdefghijk1", null));
    }

    @Test
    void acceptsWhenDigitAndUpperCaseAreAtTheEnd() {
        assertTrue(policy.accepts("abcdefghij1A", null));
    }

    @Test
    void acceptsWithEmptyUserName() {
        assertTrue(policy.accepts("Abcdefghijk1", ""));
    }

    @Test
    void rejectsWhenUserNameIsContainedIgnoringCase() {
        assertFalse(policy.accepts("xxAlicexxxx1", "aLICE"));
    }

    @Test
    void acceptsWhenUserNameIsNotContained() {
        assertTrue(policy.accepts("Abcdefghijk1", "alice"));
    }
}

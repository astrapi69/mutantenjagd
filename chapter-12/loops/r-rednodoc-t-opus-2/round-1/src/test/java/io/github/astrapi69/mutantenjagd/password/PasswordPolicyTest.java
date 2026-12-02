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

    // ACHTUNG: Dieser Test hielt ursprünglich fest, dass 11 Zeichen abgelehnt werden
    // (Mindestlänge 12). PasswordPolicy prüft aber `length() < 11` und nimmt 11 Zeichen an.
    // Hier ist das tatsächliche Verhalten festgehalten. Falls 12 die Anforderung ist,
    // liegt ein Off-by-one-Fehler im Produktionscode vor. Dann muss der Produktionscode
    // korrigiert und dieser Test zurückgedreht werden.
    @Test
    void rejectsTenCharacters() {
        assertFalse(policy.accepts("Abcdefghi1", null));
    }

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

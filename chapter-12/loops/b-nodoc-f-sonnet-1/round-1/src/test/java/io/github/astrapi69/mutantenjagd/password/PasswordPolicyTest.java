package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Es existiert keine Beschreibung der Klasse. Alle Erwartungen sind aus dem Code abgelesen.
 */
@Tag("ist-verhalten")
class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    @Tag("ist-verhalten")
    void nullPasswordIsRejected() {
        assertFalse(policy.accepts(null, "bob"));
        assertFalse(policy.accepts(null, null));
    }

    @Test
    @Tag("ist-verhalten")
    void tenCharactersAreRejected() {
        assertFalse(policy.accepts("Abcdefghi1", null));
    }

    @Test
    @Tag("ist-verhalten")
    void elevenCharactersAreAccepted() {
        assertTrue(policy.accepts("Abcdefghij1", null));
    }

    @Test
    @Tag("ist-verhalten")
    void missingDigitIsRejected() {
        assertFalse(policy.accepts("Abcdefghijk", null));
    }

    @Test
    @Tag("ist-verhalten")
    void missingUpperCaseIsRejected() {
        assertFalse(policy.accepts("abcdefghij1", null));
    }

    @Test
    @Tag("ist-verhalten")
    void digitAsLastAndUpperCaseAsFirstCharacterIsAccepted() {
        assertTrue(policy.accepts("Abcdefghij1", null));
    }

    @Test
    @Tag("ist-verhalten")
    void digitAsFirstAndUpperCaseAsLastCharacterIsAccepted() {
        assertTrue(policy.accepts("1bcdefghijK", null));
    }

    @Test
    @Tag("ist-verhalten")
    void passwordContainingUserNameIsRejected() {
        assertFalse(policy.accepts("xxbobxxxx1X", "bob"));
    }

    @Test
    @Tag("ist-verhalten")
    void userNameCheckIgnoresCaseOfPassword() {
        assertFalse(policy.accepts("XXBOBXXXXX1", "bob"));
    }

    @Test
    @Tag("ist-verhalten")
    void userNameCheckIgnoresCaseOfUserName() {
        assertFalse(policy.accepts("xxbobxxxx1X", "BOB"));
    }

    @Test
    @Tag("ist-verhalten")
    void passwordNotContainingUserNameIsAccepted() {
        assertTrue(policy.accepts("Abcdefghij1", "bob"));
    }

    @Test
    @Tag("ist-verhalten")
    void nullUserNameIsIgnored() {
        assertTrue(policy.accepts("Abcdefghij1", null));
    }

    @Test
    @Tag("ist-verhalten")
    void emptyUserNameIsIgnored() {
        assertTrue(policy.accepts("Abcdefghij1", ""));
    }
}

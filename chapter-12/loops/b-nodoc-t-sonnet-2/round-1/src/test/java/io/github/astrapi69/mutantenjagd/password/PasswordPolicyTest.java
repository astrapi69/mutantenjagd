package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Für PasswordPolicy existiert keine Beschreibung. Alle Erwartungen sind aus dem Code abgelesen
 * und deshalb mit "ist-verhalten" gekennzeichnet.
 */
@Tag("ist-verhalten")
class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    void nullPasswordIsRejected() {
        assertFalse(policy.accepts(null, "bob"));
    }

    @Test
    void passwordWithTenCharactersIsRejected() {
        assertFalse(policy.accepts("Abcdefghi1", "bob"));
    }

    @Test
    void passwordWithElevenCharactersIsAccepted() {
        assertTrue(policy.accepts("Abcdefghij1", "bob"));
    }

    @Test
    void longPasswordIsAccepted() {
        assertTrue(policy.accepts("Abcdefghijklmnop1234", "bob"));
    }

    @Test
    void passwordWithoutDigitIsRejected() {
        assertFalse(policy.accepts("Abcdefghijkl", "bob"));
    }

    @Test
    void passwordWithoutUpperCaseIsRejected() {
        assertFalse(policy.accepts("abcdefghij1k", "bob"));
    }

    @Test
    void passwordWithoutDigitAndUpperCaseIsRejected() {
        assertFalse(policy.accepts("abcdefghijkl", "bob"));
    }

    @Test
    void digitAtEndAndUpperCaseAtStartIsAccepted() {
        assertTrue(policy.accepts("Abcdefghijk1", "bob"));
    }

    @Test
    void digitAtStartAndUpperCaseAtEndIsAccepted() {
        assertTrue(policy.accepts("1abcdefghijK", "bob"));
    }

    @Test
    void passwordContainingUserNameIsRejected() {
        assertFalse(policy.accepts("Xxbobxxxxxx1", "bob"));
    }

    @Test
    void userNameMatchIsCaseInsensitiveForUpperCaseUserName() {
        assertFalse(policy.accepts("Xxbobxxxxxx1", "BOB"));
    }

    @Test
    void userNameMatchIsCaseInsensitiveForUpperCasePasswordPart() {
        assertFalse(policy.accepts("XxBOBxxxxxx1", "bob"));
    }

    @Test
    void passwordNotContainingUserNameIsAccepted() {
        assertTrue(policy.accepts("Abcdefghij1k", "alice"));
    }

    @Test
    void nullUserNameIsAccepted() {
        assertTrue(policy.accepts("Abcdefghij1", null));
    }

    @Test
    void emptyUserNameIsAccepted() {
        assertTrue(policy.accepts("Abcdefghij1", ""));
    }
}

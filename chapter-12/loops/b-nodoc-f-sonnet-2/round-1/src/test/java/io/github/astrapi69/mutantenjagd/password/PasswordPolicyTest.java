package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Für PasswordPolicy existiert keine Beschreibung. Alle Erwartungen sind aus dem Code
 * abgelesen und deshalb mit "ist-verhalten" gekennzeichnet.
 */
@Tag("ist-verhalten")
class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    void nullPasswordIsRejected() {
        assertFalse(policy.accepts(null, null));
        assertFalse(policy.accepts(null, "alice"));
    }

    @Test
    void tenCharactersAreRejected() {
        assertFalse(policy.accepts("Abcdefghi1", null));
    }

    @Test
    void elevenCharactersAreAccepted() {
        assertTrue(policy.accepts("Abcdefghij1", null));
    }

    @Test
    void longPasswordIsAccepted() {
        assertTrue(policy.accepts("Abcdefghijklmnop1234", null));
    }

    @Test
    void emptyPasswordIsRejected() {
        assertFalse(policy.accepts("", null));
    }

    @Test
    void missingDigitIsRejected() {
        assertFalse(policy.accepts("Abcdefghijkl", null));
    }

    @Test
    void missingUpperCaseIsRejected() {
        assertFalse(policy.accepts("abcdefghij1", null));
    }

    @Test
    void digitOnlyAtLastPositionIsFound() {
        assertTrue(policy.accepts("Abcdefghij1", null));
    }

    @Test
    void upperCaseOnlyAtLastPositionIsFound() {
        assertTrue(policy.accepts("abcdefghij1K", null));
    }

    @Test
    void digitOnlyAtFirstPositionIsFound() {
        assertTrue(policy.accepts("1bcdefghijK", null));
    }

    @Test
    void upperCaseOnlyAtFirstPositionIsFound() {
        assertTrue(policy.accepts("Abcdefghij1", ""));
    }

    @Test
    void nullUserNameIsAccepted() {
        assertTrue(policy.accepts("Abcdefghij1", null));
    }

    @Test
    void emptyUserNameIsAccepted() {
        assertTrue(policy.accepts("Abcdefghij1", ""));
    }

    @Test
    void passwordContainingUserNameIsRejected() {
        assertFalse(policy.accepts("Xalicexxxx1", "alice"));
    }

    @Test
    void passwordNotContainingUserNameIsAccepted() {
        assertTrue(policy.accepts("Xbobxxxxxx1", "alice"));
    }

    @Test
    void userNameComparisonIgnoresCaseOfUserName() {
        assertFalse(policy.accepts("Xalicexxxx1", "ALICE"));
    }

    @Test
    void userNameComparisonIgnoresCaseOfPassword() {
        assertFalse(policy.accepts("ALICEabcde1", "alice"));
    }

    @Test
    void userNameCheckAppliesEvenWhenPasswordOtherwiseInvalid() {
        assertFalse(policy.accepts("alicealice", "alice"));
    }
}

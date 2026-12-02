package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    void acceptsValidPasswordWithExactlyTwelveCharacters() {
        assertTrue(policy.accepts("Abcdefghij1k", "bob"));
    }

    @Test
    void rejectsElevenCharacters() {
        assertFalse(policy.accepts("Abcdefghi1j", "bob"));
    }

    @Test
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, "bob"));
    }

    @Test
    void rejectsMissingDigit() {
        assertFalse(policy.accepts("Abcdefghijkl", "bob"));
    }

    @Test
    void rejectsMissingUpperCase() {
        assertFalse(policy.accepts("abcdefghij1k", "bob"));
    }

    @Test
    void acceptsDigitAndUpperCaseAtEnd() {
        assertTrue(policy.accepts("abcdefghi1jK", "bob"));
    }

    @Test
    void acceptsNullUserName() {
        assertTrue(policy.accepts("Abcdefghij1k", null));
    }

    @Test
    void acceptsEmptyUserName() {
        assertTrue(policy.accepts("Abcdefghij1k", ""));
    }

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(policy.accepts("Xalicex12345", "alice"));
    }

    @Test
    void rejectsUserNameIgnoringCaseOfUserName() {
        assertFalse(policy.accepts("xalicex1234A", "ALICE"));
    }

    @Test
    void rejectsUserNameIgnoringCaseOfPassword() {
        assertFalse(policy.accepts("XALICEX12345", "alice"));
    }
}

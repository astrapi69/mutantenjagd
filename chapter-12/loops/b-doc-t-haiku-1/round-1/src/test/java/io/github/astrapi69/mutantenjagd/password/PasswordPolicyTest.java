package io.github.astrapi69.mutantenjagd.password;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Expectations are taken from the class description of {@link PasswordPolicy}:
 * a password is accepted when it has at least twelve characters, a digit and an
 * upper-case letter, and does not contain the user name.
 *
 * Tests tagged "ist-verhalten" describe behaviour that the description does not
 * specify; their expectation was read from the code only.
 */
class PasswordPolicyTest {

    private static final String USER_NAME = "tester";

    /** 12 characters, one upper-case letter, one digit, does not contain USER_NAME. */
    private static final String VALID_PASSWORD = "Abcdefghij1k";

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, USER_NAME));
    }

    @Test
    void rejectsPasswordWithTenCharacters() {
        assertFalse(policy.accepts("Abcdefghi1", USER_NAME));
    }

    /*
     * DEVIATION: The description requires at least twelve characters, but
     * PasswordPolicy.accepts() only rejects passwords shorter than eleven characters.
     * This test follows the description and is therefore red against the current code.
     */
    @Test
    void rejectsPasswordWithElevenCharacters() {
        assertFalse(policy.accepts("Abcdefghij1", USER_NAME));
    }

    @Test
    void acceptsPasswordWithTwelveCharacters() {
        assertTrue(policy.accepts(VALID_PASSWORD, USER_NAME));
    }

    @Test
    void acceptsLongerPassword() {
        assertTrue(policy.accepts("Abcdefghijklmnopqrstu1", USER_NAME));
    }

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijklm", USER_NAME));
    }

    @Test
    void rejectsPasswordWithoutUpperCaseLetter() {
        assertFalse(policy.accepts("abcdefghij1k", USER_NAME));
    }

    @Test
    void rejectsPasswordWithoutDigitAndUpperCaseLetter() {
        assertFalse(policy.accepts("abcdefghijkl", USER_NAME));
    }

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(policy.accepts("Abtesterxyz1", USER_NAME));
    }

    @Test
    void acceptsPasswordNotContainingUserName() {
        assertTrue(policy.accepts(VALID_PASSWORD, USER_NAME));
    }

    @Test
    @Tag("ist-verhalten")
    void rejectsUserNameInDifferentCase() {
        assertFalse(policy.accepts("AbTESTERxyz1", USER_NAME));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsAnyPasswordWhenUserNameIsNull() {
        assertTrue(policy.accepts(VALID_PASSWORD, null));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsAnyPasswordWhenUserNameIsEmpty() {
        assertTrue(policy.accepts(VALID_PASSWORD, ""));
    }
}

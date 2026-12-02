package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    /** Valid: 12 characters, contains a digit and an upper-case letter. */
    private static final String VALID = "Abcdefgh1234";

    private PasswordPolicy policy;

    @BeforeEach
    void setUp() {
        policy = new PasswordPolicy();
    }

    // --- null and length ---

    @Test
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, "bob"));
    }

    @Test
    void rejectsPasswordWithTenCharacters() {
        // 10 characters, valid otherwise
        assertFalse(policy.accepts("Abcdefg123", "bob"));
    }

    @Test
    void acceptsPasswordWithExactlyElevenCharacters() {
        // 11 characters, valid otherwise (current minimum length in code)
        assertTrue(policy.accepts("Abcdefgh123", "bob"));
    }

    @Test
    void acceptsPasswordWithTwelveCharacters() {
        assertTrue(policy.accepts(VALID, "bob"));
    }

    @Test
    void rejectsEmptyPassword() {
        assertFalse(policy.accepts("", "bob"));
    }

    // --- digit and upper-case requirements ---

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijkl", "bob"));
    }

    @Test
    void rejectsPasswordWithoutUpperCase() {
        assertFalse(policy.accepts("abcdefgh1234", "bob"));
    }

    @Test
    void rejectsPasswordWithUpperCaseButNoDigit() {
        assertFalse(policy.accepts("ABCDEFGHIJKL", "bob"));
    }

    @Test
    void rejectsPasswordWithDigitButNoUpperCase() {
        assertFalse(policy.accepts("abcdefghijk1", "bob"));
    }

    @Test
    void rejectsPasswordWithNeitherDigitNorUpperCase() {
        assertFalse(policy.accepts("abcdefghijkl", "bob"));
    }

    @Test
    void acceptsDigitAndUpperCaseAtEndOfPassword() {
        assertTrue(policy.accepts("abcdefghijkL1", "bob"));
    }

    // --- user name check ---

    @Test
    void acceptsWhenUserNameIsNull() {
        assertTrue(policy.accepts(VALID, null));
    }

    @Test
    void acceptsWhenUserNameIsEmpty() {
        assertTrue(policy.accepts(VALID, ""));
    }

    @Test
    void acceptsWhenUserNameNotContained() {
        assertTrue(policy.accepts(VALID, "alice"));
    }

    @Test
    void rejectsWhenPasswordContainsUserName() {
        assertFalse(policy.accepts("Abcdbob1234", "bob"));
    }

    @Test
    void rejectsWhenUserNameAtStartOfPassword() {
        assertFalse(policy.accepts("Bobcdefgh1234", "bob"));
    }

    @Test
    void rejectsWhenUserNameAtEndOfPassword() {
        assertFalse(policy.accepts("Abcdefgh123bob", "bob"));
    }

    @Test
    void rejectsUserNameContainedIgnoringCaseOfPassword() {
        assertFalse(policy.accepts("ABCDbob1234", "bob"));
    }

    @Test
    void rejectsUserNameContainedIgnoringCaseOfUserName() {
        assertFalse(policy.accepts("Abcdbob1234", "BOB"));
    }

    @Test
    void rejectsUpperCaseUserNameMatchingLowerCasePassword() {
        assertFalse(policy.accepts("Abcdbob1234", "BoB"));
    }
}

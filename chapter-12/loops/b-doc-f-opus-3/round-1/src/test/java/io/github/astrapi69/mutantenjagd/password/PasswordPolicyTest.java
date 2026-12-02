package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Tests for {@link PasswordPolicy}.
 * <p>
 * Specification (Javadoc of the class): "A password is accepted when it has at least
 * twelve characters, a digit and an upper-case letter, and does not contain the user name."
 * <p>
 * Tests without a tag derive their expectation from this specification. Tests tagged
 * {@code ist-verhalten} cover cases the specification does not describe; their
 * expectation was read from the code only.
 */
class PasswordPolicyTest {

    private static final String USER = "alice";

    private final PasswordPolicy policy = new PasswordPolicy();

    // --- Specification: length ---------------------------------------------------------

    @Test
    void acceptsPasswordWithExactlyTwelveCharacters() {
        // 12 characters, digit, upper case, does not contain the user name
        assertTrue(policy.accepts("Abcdefghij12", USER));
    }

    @Test
    void rejectsPasswordWithElevenCharacters() {
        // 11 characters, otherwise valid -> specification requires at least twelve
        assertFalse(policy.accepts("Abcdefghij1", USER));
    }

    @Test
    void rejectsPasswordWithTenCharacters() {
        assertFalse(policy.accepts("Abcdefghi1", USER));
    }

    @Test
    void acceptsLongPassword() {
        assertTrue(policy.accepts("Correct7HorseBatteryStaple", USER));
    }

    // --- Specification: digit ----------------------------------------------------------

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijklm", USER));
    }

    @Test
    void acceptsPasswordWhoseOnlyDigitIsTheLastCharacter() {
        assertTrue(policy.accepts("Abcdefghijkl9", USER));
    }

    // --- Specification: upper-case letter ----------------------------------------------

    @Test
    void rejectsPasswordWithoutUpperCaseLetter() {
        assertFalse(policy.accepts("abcdefghijk12", USER));
    }

    @Test
    void acceptsPasswordWhoseOnlyUpperCaseLetterIsTheLastCharacter() {
        assertTrue(policy.accepts("1bcdefghijklZ", USER));
    }

    @Test
    void rejectsPasswordWithoutDigitAndWithoutUpperCaseLetter() {
        assertFalse(policy.accepts("abcdefghijklm", USER));
    }

    // --- Specification: user name ------------------------------------------------------

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(policy.accepts("Xalice123456Q", USER));
    }

    @Test
    void acceptsPasswordNotContainingUserName() {
        assertTrue(policy.accepts("Xbobby123456Q", USER));
    }

    // --- Not described by the specification: expectations read from the code ------------

    @Test
    @Tag("ist-verhalten")
    void rejectsPasswordContainingUserNameInDifferentCase() {
        assertFalse(policy.accepts("XALICE123456q", USER));
    }

    @Test
    @Tag("ist-verhalten")
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, USER));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsValidPasswordWhenUserNameIsNull() {
        assertTrue(policy.accepts("Abcdefghij12", null));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsValidPasswordWhenUserNameIsEmpty() {
        assertTrue(policy.accepts("Abcdefghij12", ""));
    }
}

package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private static final String USER = "carol";

    /**
     * Builds a password of the given length that contains exactly one upper-case letter
     * and one digit, so only the length rule decides the result.
     */
    private static String password(int length) {
        return "A" + "a".repeat(length - 2) + "1";
    }

    private static PasswordPolicy defaultPolicy() {
        return new PasswordPolicy(0);
    }

    // --- minimum length without configuration (12 characters) ---

    @Test
    void rejectsPasswordOneCharacterBelowDefaultMinimum() {
        assertFalse(defaultPolicy().accepts(password(11), USER));
    }

    @Test
    void acceptsPasswordExactlyAtDefaultMinimum() {
        assertTrue(defaultPolicy().accepts(password(12), USER));
    }

    @Test
    void acceptsPasswordAboveDefaultMinimum() {
        assertTrue(defaultPolicy().accepts(password(13), USER));
    }

    // --- configured minimum ---

    @Test
    void configuredMinimumBelowDefaultDoesNotLowerTheDefault() {
        assertFalse(new PasswordPolicy(5).accepts(password(11), USER));
    }

    @Test
    void configuredMinimumEqualToDefaultKeepsDefault() {
        assertTrue(new PasswordPolicy(12).accepts(password(12), USER));
    }

    @Test
    void configuredMinimumAboveDefaultRejectsShorterPassword() {
        assertFalse(new PasswordPolicy(20).accepts(password(19), USER));
    }

    @Test
    void configuredMinimumAboveDefaultAcceptsPasswordAtThatLength() {
        assertTrue(new PasswordPolicy(20).accepts(password(20), USER));
    }

    @Test
    void configuredMinimumAboveDefaultAcceptsLongerPassword() {
        assertTrue(new PasswordPolicy(20).accepts(password(25), USER));
    }

    // --- null password ---

    @Test
    void rejectsNullPassword() {
        assertFalse(defaultPolicy().accepts(null, USER));
    }

    // --- digit and upper-case rules ---

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(defaultPolicy().accepts("Abcdefghijkl", USER));
    }

    @Test
    void rejectsPasswordWithoutUpperCase() {
        assertFalse(defaultPolicy().accepts("abcdefghijk1", USER));
    }

    @Test
    void rejectsPasswordWithoutDigitAndUpperCase() {
        assertFalse(defaultPolicy().accepts("abcdefghijkl", USER));
    }

    @Test
    void acceptsPasswordWithDigitAndUpperCaseAtEnd() {
        assertTrue(defaultPolicy().accepts("aBcdefghijk1", USER));
    }

    @Test
    void acceptsPasswordWithDigitAndUpperCaseAtStart() {
        assertTrue(defaultPolicy().accepts("1Abcdefghijk", USER));
    }

    @Test
    void acceptsPasswordWithDigitAndUpperCaseInTheMiddle() {
        assertTrue(defaultPolicy().accepts("abcdeFghi1jk", USER));
    }

    @Test
    void rejectsLongPasswordWithoutUpperCase() {
        assertFalse(defaultPolicy().accepts("abcdefghijk123", USER));
    }

    @Test
    void acceptsNonAsciiUpperCaseWithDigit() {
        assertTrue(defaultPolicy().accepts("Äbcdefghijk1", USER));
    }

    // --- user name rule ---

    @Test
    void acceptsNullUserName() {
        assertTrue(defaultPolicy().accepts(password(12), null));
    }

    @Test
    void acceptsEmptyUserName() {
        assertTrue(defaultPolicy().accepts(password(12), ""));
    }

    @Test
    void acceptsPasswordNotContainingUserName() {
        assertTrue(defaultPolicy().accepts("Abcdefghijk1", USER));
    }

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(defaultPolicy().accepts("Xcarolyzzzz1", USER));
    }

    @Test
    void rejectsPasswordContainingUserNameInDifferentCase() {
        assertFalse(defaultPolicy().accepts("XCAROLyzzzz1", "carol"));
    }

    @Test
    void rejectsPasswordContainingUpperCaseUserNameInLowerCase() {
        assertFalse(defaultPolicy().accepts("Xcarolyzzzz1", "CAROL"));
    }

    @Test
    void rejectsPasswordContainingMixedCaseUserName() {
        assertFalse(defaultPolicy().accepts("ZBOBzzzzzzz1", "bob"));
    }
}

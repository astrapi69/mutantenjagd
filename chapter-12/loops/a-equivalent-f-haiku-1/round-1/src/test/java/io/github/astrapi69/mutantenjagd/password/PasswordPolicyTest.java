package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class PasswordPolicyTest {

    /** 12 characters, one digit, one upper-case letter. */
    private static final String VALID_12 = "Abcdefghijk1";

    private final PasswordPolicy defaultPolicy = new PasswordPolicy(0);

    // ---- minimum length, default (12) ----

    @Test
    void acceptsPasswordWithExactlyTwelveCharacters() {
        assertTrue(defaultPolicy.accepts(VALID_12, "bob"));
    }

    @Test
    void rejectsPasswordWithElevenCharacters() {
        assertFalse(defaultPolicy.accepts("Abcdefghij1", "bob"));
    }

    @Test
    void acceptsLongPasswordWellAboveMinimum() {
        assertTrue(defaultPolicy.accepts("Abcdefghijklmnopqrstuvwxyz0123456789ABCD", "bob"));
    }

    @Test
    void rejectsNullPassword() {
        assertFalse(defaultPolicy.accepts(null, "bob"));
    }

    @Test
    void rejectsEmptyPassword() {
        assertFalse(defaultPolicy.accepts("", "bob"));
    }

    @Test
    void negativeConfiguredMinimumFallsBackToTwelve() {
        PasswordPolicy policy = new PasswordPolicy(-5);
        assertTrue(policy.accepts(VALID_12, "bob"));
        assertFalse(policy.accepts("Abcdefghij1", "bob"));
    }

    // ---- configured minimum ----

    @Test
    void configuredMinimumEqualToDefaultAcceptsTwelveAndRejectsEleven() {
        PasswordPolicy policy = new PasswordPolicy(12);
        assertTrue(policy.accepts(VALID_12, "bob"));
        assertFalse(policy.accepts("Abcdefghij1", "bob"));
    }

    @Test
    void configuredMinimumBelowDefaultKeepsTwelveAsFloor() {
        PasswordPolicy policy = new PasswordPolicy(5);
        assertFalse(policy.accepts("Abcdefghij1", "bob"));
        assertTrue(policy.accepts(VALID_12, "bob"));
    }

    @Test
    void configuredMinimumAboveDefaultRejectsShorterPassword() {
        PasswordPolicy policy = new PasswordPolicy(13);
        assertFalse(policy.accepts(VALID_12, "bob"));
    }

    @Test
    void configuredMinimumAboveDefaultAcceptsPasswordOfExactlyThatLength() {
        PasswordPolicy policy = new PasswordPolicy(13);
        assertTrue(policy.accepts("Abcdefghijkl1", "bob"));
    }

    @Test
    void configuredMinimumTwentyBoundary() {
        PasswordPolicy policy = new PasswordPolicy(20);
        assertFalse(policy.accepts("Abcdefghijklmnopqr1", "bob"));   // 19 characters
        assertTrue(policy.accepts("Abcdefghijklmnopqrs1", "bob"));   // 20 characters
    }

    // ---- digit and upper-case requirements ----

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(defaultPolicy.accepts("Abcdefghijklm", "bob"));
    }

    @Test
    void rejectsPasswordWithoutUpperCaseLetter() {
        assertFalse(defaultPolicy.accepts("abcdefghijk1", "bob"));
    }

    @Test
    void rejectsPasswordWithoutDigitAndUpperCase() {
        assertFalse(defaultPolicy.accepts("abcdefghijklm", "bob"));
    }

    @Test
    void rejectsPasswordWithOnlyUpperCaseLetters() {
        assertFalse(defaultPolicy.accepts("ABCDEFGHIJKLM", "bob"));
    }

    @Test
    void rejectsPasswordWithOnlyDigits() {
        assertFalse(defaultPolicy.accepts("1234567890123", "bob"));
    }

    @Test
    void acceptsDigitAndUpperCaseAtAnyPosition() {
        assertTrue(defaultPolicy.accepts("abcdefghijkZ9", "bob"));
        assertTrue(defaultPolicy.accepts("9Zabcdefghijk", "bob"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"aBcdefghijklm", "abcdefghijkl1", "abcdefghijklmnopqrstuvwxyz"})
    void requiresBothDigitAndUpperCaseEvenWhenLengthIsFine(String password) {
        // "aBcdefghijklm" -> no digit, "abcdefghijkl1" -> no upper case,
        // lower-case letters only -> neither
        assertFalse(defaultPolicy.accepts(password, "bob"));
    }

    // ---- user name ----

    @Test
    void acceptsWhenUserNameIsNull() {
        assertTrue(defaultPolicy.accepts(VALID_12, null));
    }

    @Test
    void acceptsWhenUserNameIsEmpty() {
        assertTrue(defaultPolicy.accepts(VALID_12, ""));
    }

    @Test
    void acceptsWhenPasswordDoesNotContainUserName() {
        assertTrue(defaultPolicy.accepts("Secret-bob-42X", "alice"));
    }

    @Test
    void rejectsWhenPasswordContainsUserName() {
        assertFalse(defaultPolicy.accepts("Secret-bob-42X", "bob"));
    }

    @Test
    void userNameCheckIgnoresCase() {
        assertFalse(defaultPolicy.accepts("Secret-bob-42X", "BOB"));
        assertFalse(defaultPolicy.accepts("Secret-BOB-42X", "bob"));
    }

    @Test
    void rejectsWhenUserNameIsWholePassword() {
        assertFalse(defaultPolicy.accepts("Alice-Alice-1", "alice"));
    }
}

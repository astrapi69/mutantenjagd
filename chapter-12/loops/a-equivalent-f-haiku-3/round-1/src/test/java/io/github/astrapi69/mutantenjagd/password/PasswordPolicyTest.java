package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private static final String USER = "alice";

    /** 15 characters, digit and upper-case letter, does not contain {@link #USER}. */
    private static final String VALID = "Secret-Passw0rd";

    private final PasswordPolicy defaultPolicy = new PasswordPolicy(0);

    // --- default minimum length of twelve ---

    @Test
    void acceptsTwelveCharactersWithDigitAndUpperCase() {
        assertTrue(defaultPolicy.accepts("Abcdefghij1K", USER));
    }

    @Test
    void rejectsElevenCharactersEvenWithDigitAndUpperCase() {
        assertFalse(defaultPolicy.accepts("Abcdefghi1K", USER));
    }

    @Test
    void rejectsShortPasswordBelowDefaultMinimum() {
        assertFalse(defaultPolicy.accepts("Ab1", USER));
    }

    @Test
    void acceptsValidPasswordLongerThanMinimum() {
        assertTrue(defaultPolicy.accepts(VALID, USER));
    }

    // --- configured minimum below the default must not lower the limit ---

    @Test
    void configuredMinimumBelowDefaultKeepsTwelveAsLimit() {
        PasswordPolicy policy = new PasswordPolicy(5);
        assertFalse(policy.accepts("Abcdefghi1K", USER));
        assertTrue(policy.accepts("Abcdefghij1K", USER));
    }

    @Test
    void configuredMinimumOfTwelveAcceptsTwelveCharacters() {
        PasswordPolicy policy = new PasswordPolicy(12);
        assertTrue(policy.accepts("Abcdefghij1K", USER));
        assertFalse(policy.accepts("Abcdefghi1K", USER));
    }

    // --- configured minimum above the default is used ---

    @Test
    void configuredMinimumThirteenRejectsTwelveAndAcceptsThirteen() {
        PasswordPolicy policy = new PasswordPolicy(13);
        assertFalse(policy.accepts("Abcdefghij1K", USER));
        assertTrue(policy.accepts("Abcdefghij1KL", USER));
    }

    @Test
    void configuredMinimumTwentyRejectsNineteenAndAcceptsTwenty() {
        PasswordPolicy policy = new PasswordPolicy(20);
        assertFalse(policy.accepts("Abcdefghijklmnopq1S", USER)); // 19 characters
        assertTrue(policy.accepts("Abcdefghijklmnopq1ST", USER)); // 20 characters
    }

    // --- null password ---

    @Test
    void rejectsNullPassword() {
        assertFalse(defaultPolicy.accepts(null, USER));
    }

    @Test
    void rejectsNullPasswordWithNullUserName() {
        assertFalse(defaultPolicy.accepts(null, null));
    }

    // --- digit and upper-case rules ---

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(defaultPolicy.accepts("Abcdefghijkl", USER));
    }

    @Test
    void rejectsPasswordWithoutUpperCase() {
        assertFalse(defaultPolicy.accepts("abcdefghij1k", USER));
    }

    @Test
    void rejectsPasswordWithoutDigitAndUpperCase() {
        assertFalse(defaultPolicy.accepts("abcdefghijkl", USER));
    }

    @Test
    void acceptsDigitAtFirstPositionAndUpperCaseAtLastPosition() {
        assertTrue(defaultPolicy.accepts("1abcdefghijK", USER));
    }

    @Test
    void acceptsUpperCaseAtFirstPositionAndDigitAtLastPosition() {
        assertTrue(defaultPolicy.accepts("Abcdefghijk1", USER));
    }

    @Test
    void acceptsDigitAndUpperCaseInMiddle() {
        assertTrue(defaultPolicy.accepts("abcd5Efghijkl", USER));
    }

    // --- user name rule ---

    @Test
    void acceptsValidPasswordWithNullUserName() {
        assertTrue(defaultPolicy.accepts(VALID, null));
    }

    @Test
    void acceptsValidPasswordWithEmptyUserName() {
        assertTrue(defaultPolicy.accepts(VALID, ""));
    }

    @Test
    void acceptsValidPasswordNotContainingUserName() {
        assertTrue(defaultPolicy.accepts(VALID, USER));
    }

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(defaultPolicy.accepts("Alice-Passw0rd1", "alice"));
    }

    @Test
    void rejectsPasswordContainingUserNameIgnoringCase() {
        assertFalse(defaultPolicy.accepts("Secret-Passw0rd", "SECRET"));
    }

    @Test
    void rejectsPasswordContainingUserNameWhenUserNameIsUpperCase() {
        assertFalse(defaultPolicy.accepts("xxALICExx-Passw0rd", "Alice"));
    }

    @Test
    void acceptsPasswordWhenUserNameIsOnlyPartlyContained() {
        assertTrue(defaultPolicy.accepts("Alic-Passw0rd1", "alice"));
    }
}

package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy defaultPolicy = new PasswordPolicy(0);

    // ---- length: default minimum of 12 ----

    @Test
    void acceptsPasswordWithExactlyTwelveCharacters() {
        // 12 chars, one upper-case letter, one digit
        assertTrue(defaultPolicy.accepts("Abcdefghijk1", null));
    }

    @Test
    void rejectsPasswordWithElevenCharacters() {
        // 11 chars, otherwise valid
        assertFalse(defaultPolicy.accepts("Abcdefghij1", null));
    }

    @Test
    void rejectsEmptyPassword() {
        assertFalse(defaultPolicy.accepts("", null));
    }

    @Test
    void rejectsNullPassword() {
        assertFalse(defaultPolicy.accepts(null, null));
    }

    @Test
    void acceptsLongPasswordWithDefaultPolicy() {
        assertTrue(defaultPolicy.accepts("Abcdefghijklmnopqrstuvwxyz0123", null));
    }

    // ---- configured minimum ----

    @Test
    void configuredMinimumBelowDefaultDoesNotLowerRequiredLength() {
        PasswordPolicy policy = new PasswordPolicy(5);
        // 6 chars would pass a configured minimum of 5, but the default 12 still applies
        assertFalse(policy.accepts("Abcde1", null));
    }

    @Test
    void configuredMinimumOfTenDoesNotLowerRequiredLength() {
        PasswordPolicy policy = new PasswordPolicy(10);
        // 10 chars: equals the configured minimum but is below the default of 12
        assertFalse(policy.accepts("Abcdefghi1", null));
    }

    @Test
    void negativeConfiguredMinimumFallsBackToDefault() {
        PasswordPolicy policy = new PasswordPolicy(-3);
        assertFalse(policy.accepts("Abcdefghij1", null));
        assertTrue(policy.accepts("Abcdefghijk1", null));
    }

    @Test
    void configuredMinimumAboveDefaultIsEnforced() {
        PasswordPolicy policy = new PasswordPolicy(16);
        // 12 chars satisfy the default but not the configured 16
        assertFalse(policy.accepts("Abcdefghijk1", null));
    }

    @Test
    void acceptsPasswordWithExactlyConfiguredMinimumAboveDefault() {
        PasswordPolicy policy = new PasswordPolicy(16);
        assertTrue(policy.accepts("Abcdefghijklmno1", null));
    }

    @Test
    void rejectsPasswordOneCharacterShortOfConfiguredMinimumAboveDefault() {
        PasswordPolicy policy = new PasswordPolicy(16);
        // 15 chars
        assertFalse(policy.accepts("Abcdefghijklmn1", null));
    }

    // ---- digit ----

    @Test
    void rejectsPasswordWithoutDigit() {
        // 13 chars, upper-case present, no digit
        assertFalse(defaultPolicy.accepts("Abcdefghijklm", null));
    }

    @Test
    void acceptsDigitAtStartOfPassword() {
        assertTrue(defaultPolicy.accepts("1bcdefghijkL", null));
    }

    // ---- upper-case letter ----

    @Test
    void rejectsPasswordWithoutUpperCaseLetter() {
        // 12 chars, digit present, only lower-case letters
        assertFalse(defaultPolicy.accepts("abcdefghijk1", null));
    }

    @Test
    void acceptsUpperCaseLetterAtEndOfPassword() {
        assertTrue(defaultPolicy.accepts("1bcdefghijkL", null));
    }

    @Test
    void rejectsPasswordWithoutDigitAndWithoutUpperCase() {
        assertFalse(defaultPolicy.accepts("abcdefghijklm", null));
    }

    @Test
    void rejectsPasswordWithOnlyDigitsAndLowerCase() {
        assertFalse(defaultPolicy.accepts("123456789abc", null));
    }

    @Test
    void rejectsPasswordWithOnlyUpperCaseLetters() {
        assertFalse(defaultPolicy.accepts("ABCDEFGHIJKLM", null));
    }

    @Test
    void acceptsValidPasswordWithDigitsAndUpperCaseInAnyOrder() {
        assertTrue(defaultPolicy.accepts("1234567890Ab", null));
    }

    // ---- user name ----

    @Test
    void acceptsValidPasswordWhenUserNameIsNull() {
        assertTrue(defaultPolicy.accepts("Abcdefghijk1", null));
    }

    @Test
    void acceptsValidPasswordWhenUserNameIsEmpty() {
        assertTrue(defaultPolicy.accepts("Abcdefghijk1", ""));
    }

    @Test
    void acceptsValidPasswordNotContainingUserName() {
        assertTrue(defaultPolicy.accepts("Abcdefghijk1", "bob"));
    }

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(defaultPolicy.accepts("Abcalice1234", "alice"));
    }

    @Test
    void rejectsPasswordContainingUserNameIgnoringCase() {
        assertFalse(defaultPolicy.accepts("Abcalice1234", "ALICE"));
    }

    @Test
    void rejectsPasswordContainingUpperCaseUserNameIgnoringCase() {
        assertFalse(defaultPolicy.accepts("ABCALICE1234", "alice"));
    }

    @Test
    void acceptsPasswordWhenUserNameIsOnlyPartiallyContained() {
        // "alix" is not contained in the password
        assertTrue(defaultPolicy.accepts("Abcalice1234", "alix"));
    }
}

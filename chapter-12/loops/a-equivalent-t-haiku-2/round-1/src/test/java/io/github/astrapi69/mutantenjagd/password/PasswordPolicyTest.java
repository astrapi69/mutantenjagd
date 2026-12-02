package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    /** Configured minimum below the built-in twelve characters, so the default applies. */
    private static final int NO_LONGER_MINIMUM = 0;

    // ---- minimum length, default (12) ----

    @Test
    void acceptsTwelveCharactersWithDigitAndUpperCase() {
        PasswordPolicy policy = new PasswordPolicy(NO_LONGER_MINIMUM);

        assertTrue(policy.accepts("Abcdefghij1k", "alice"));
    }

    @Test
    void rejectsElevenCharactersWithDigitAndUpperCase() {
        PasswordPolicy policy = new PasswordPolicy(NO_LONGER_MINIMUM);

        assertFalse(policy.accepts("Abcdefghi1j", "alice"));
    }

    @Test
    void acceptsThirteenCharactersWithDigitAndUpperCase() {
        PasswordPolicy policy = new PasswordPolicy(NO_LONGER_MINIMUM);

        assertTrue(policy.accepts("Abcdefghij1kl", "alice"));
    }

    @Test
    void rejectsNullPassword() {
        PasswordPolicy policy = new PasswordPolicy(NO_LONGER_MINIMUM);

        assertFalse(policy.accepts(null, "alice"));
        assertFalse(policy.accepts(null, null));
    }

    @Test
    void rejectsShortPasswordEvenWithDigitAndUpperCase() {
        PasswordPolicy policy = new PasswordPolicy(NO_LONGER_MINIMUM);

        assertFalse(policy.accepts("Abcdef1g", "alice"));
    }

    // ---- configured minimum above twelve ----

    @Test
    void configuredMinimumOfTwentyRejectsFifteenCharacterPassword() {
        PasswordPolicy policy = new PasswordPolicy(20);

        assertFalse(policy.accepts("Secure-Passw0rd", "alice"));
    }

    @Test
    void configuredMinimumOfTwentyRejectsNineteenCharacters() {
        PasswordPolicy policy = new PasswordPolicy(20);

        assertFalse(policy.accepts("Abcdefghijklmnopqr1", "alice"));
    }

    @Test
    void configuredMinimumOfTwentyAcceptsTwentyCharacters() {
        PasswordPolicy policy = new PasswordPolicy(20);

        assertTrue(policy.accepts("Abcdefghijklmnopqr12", "alice"));
    }

    // ---- configured minimum below twelve is ignored ----

    @Test
    void configuredMinimumBelowTwelveDoesNotLowerTheDefault() {
        PasswordPolicy policy = new PasswordPolicy(5);

        assertFalse(policy.accepts("Abcdef1g", "alice"));
        assertFalse(policy.accepts("Abcdefghi1j", "alice"));
        assertTrue(policy.accepts("Abcdefghij1k", "alice"));
    }

    @Test
    void configuredMinimumOfTwelveAcceptsTwelveAndRejectsEleven() {
        PasswordPolicy policy = new PasswordPolicy(12);

        assertFalse(policy.accepts("Abcdefghi1j", "alice"));
        assertTrue(policy.accepts("Abcdefghij1k", "alice"));
    }

    // ---- digit and upper-case requirements ----

    @Test
    void rejectsPasswordWithoutDigit() {
        PasswordPolicy policy = new PasswordPolicy(NO_LONGER_MINIMUM);

        assertFalse(policy.accepts("Abcdefghijklm", "alice"));
    }

    @Test
    void rejectsPasswordWithoutUpperCase() {
        PasswordPolicy policy = new PasswordPolicy(NO_LONGER_MINIMUM);

        assertFalse(policy.accepts("abcdefghijk1", "alice"));
    }

    @Test
    void rejectsPasswordWithoutDigitAndWithoutUpperCase() {
        PasswordPolicy policy = new PasswordPolicy(NO_LONGER_MINIMUM);

        assertFalse(policy.accepts("abcdefghijklm", "alice"));
    }

    @Test
    void rejectsPasswordWithOnlyDigits() {
        PasswordPolicy policy = new PasswordPolicy(NO_LONGER_MINIMUM);

        assertFalse(policy.accepts("1234567890123", "alice"));
    }

    // ---- user name check ----

    @Test
    void acceptsNullUserName() {
        PasswordPolicy policy = new PasswordPolicy(NO_LONGER_MINIMUM);

        assertTrue(policy.accepts("Abcdefghij1k", null));
    }

    @Test
    void acceptsEmptyUserName() {
        PasswordPolicy policy = new PasswordPolicy(NO_LONGER_MINIMUM);

        assertTrue(policy.accepts("Abcdefghij1k", ""));
    }

    @Test
    void acceptsPasswordThatDoesNotContainUserName() {
        PasswordPolicy policy = new PasswordPolicy(NO_LONGER_MINIMUM);

        assertTrue(policy.accepts("Secure-Passw0rd", "alice"));
    }

    @Test
    void rejectsPasswordContainingUserNameInSameCase() {
        PasswordPolicy policy = new PasswordPolicy(NO_LONGER_MINIMUM);

        assertFalse(policy.accepts("Secure-Passw0rd", "secure"));
    }

    @Test
    void rejectsPasswordContainingUserNameWithDifferentCaseInUserName() {
        PasswordPolicy policy = new PasswordPolicy(NO_LONGER_MINIMUM);

        assertFalse(policy.accepts("Secure-Passw0rd", "SECURE"));
    }

    @Test
    void rejectsPasswordContainingUserNameWithDifferentCaseInPassword() {
        PasswordPolicy policy = new PasswordPolicy(NO_LONGER_MINIMUM);

        assertFalse(policy.accepts("SECURE-PASSW0RD", "secure"));
    }

    @Test
    void rejectsPasswordContainingUserNameWithMixedCaseOnBothSides() {
        PasswordPolicy policy = new PasswordPolicy(NO_LONGER_MINIMUM);

        assertFalse(policy.accepts("SeCuRe-Passw0rd", "sEcUrE"));
    }
}

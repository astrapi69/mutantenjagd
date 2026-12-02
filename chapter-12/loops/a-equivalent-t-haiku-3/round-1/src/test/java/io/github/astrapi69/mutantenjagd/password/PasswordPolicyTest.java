package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class PasswordPolicyTest {

    private static final PasswordPolicy DEFAULT_POLICY = new PasswordPolicy(0);

    /**
     * Builds a password of exactly the given length that contains one upper-case letter and
     * one digit, and otherwise only lower-case letters.
     */
    private static String valid(int length) {
        return "A" + "b".repeat(length - 2) + "1";
    }

    @Nested
    class MinimumLength {

        @Test
        void rejectsElevenCharactersWithDefaultMinimum() {
            assertFalse(DEFAULT_POLICY.accepts(valid(11), null));
        }

        @Test
        void acceptsExactlyTwelveCharactersWithDefaultMinimum() {
            assertTrue(DEFAULT_POLICY.accepts(valid(12), null));
        }

        @Test
        void acceptsThirteenCharactersWithDefaultMinimum() {
            assertTrue(DEFAULT_POLICY.accepts(valid(13), null));
        }

        @Test
        void configuredMinimumBelowTwelveDoesNotLowerTheDefault() {
            PasswordPolicy policy = new PasswordPolicy(5);
            assertFalse(policy.accepts(valid(11), null));
            assertTrue(policy.accepts(valid(12), null));
        }

        @Test
        void negativeConfiguredMinimumDoesNotLowerTheDefault() {
            PasswordPolicy policy = new PasswordPolicy(-1);
            assertFalse(policy.accepts(valid(11), null));
            assertTrue(policy.accepts(valid(12), null));
        }

        @Test
        void configuredMinimumOfTwelveKeepsTwelveAsMinimum() {
            PasswordPolicy policy = new PasswordPolicy(12);
            assertFalse(policy.accepts(valid(11), null));
            assertTrue(policy.accepts(valid(12), null));
        }

        @Test
        void configuredMinimumAboveTwelveRaisesTheMinimum() {
            PasswordPolicy policy = new PasswordPolicy(16);
            assertFalse(policy.accepts(valid(12), null));
            assertFalse(policy.accepts(valid(15), null));
            assertTrue(policy.accepts(valid(16), null));
        }

        @Test
        void configuredMinimumOfThirteenRejectsTwelveAndAcceptsThirteen() {
            PasswordPolicy policy = new PasswordPolicy(13);
            assertFalse(policy.accepts(valid(12), null));
            assertTrue(policy.accepts(valid(13), null));
        }
    }

    @Nested
    class NullPassword {

        @Test
        void rejectsNullPasswordWithUserName() {
            assertFalse(DEFAULT_POLICY.accepts(null, "alice"));
        }

        @Test
        void rejectsNullPasswordWithoutUserName() {
            assertFalse(DEFAULT_POLICY.accepts(null, null));
        }
    }

    @Nested
    class CharacterClasses {

        @Test
        void acceptsPasswordWithDigitAndUpperCase() {
            assertTrue(DEFAULT_POLICY.accepts("Abcdefghijk1", null));
        }

        @Test
        void digitAndUpperCaseCanBeAnywhereInThePassword() {
            assertTrue(DEFAULT_POLICY.accepts("1bcdefghijkL", null));
        }

        @Test
        void rejectsPasswordWithoutDigit() {
            assertFalse(DEFAULT_POLICY.accepts("Abcdefghijkl", null));
        }

        @Test
        void rejectsPasswordWithoutUpperCase() {
            assertFalse(DEFAULT_POLICY.accepts("abcdefghijk1", null));
        }

        @Test
        void rejectsPasswordWithNeitherDigitNorUpperCase() {
            assertFalse(DEFAULT_POLICY.accepts("abcdefghijkl", null));
        }

        @Test
        void rejectsPasswordWithOnlyDigits() {
            assertFalse(DEFAULT_POLICY.accepts("1234567890123", null));
        }

        @Test
        void symbolsDoNotCountAsDigit() {
            assertFalse(DEFAULT_POLICY.accepts("Abcdefghijk!", null));
        }

        @Test
        void symbolsDoNotCountAsUpperCase() {
            assertFalse(DEFAULT_POLICY.accepts("abcdefghij1!", null));
        }
    }

    @Nested
    class UserNameCheck {

        @Test
        void acceptsValidPasswordWithNullUserName() {
            assertTrue(DEFAULT_POLICY.accepts("Abcdefghij1x", null));
        }

        @Test
        void acceptsValidPasswordWithEmptyUserName() {
            assertTrue(DEFAULT_POLICY.accepts("Abcdefghij1x", ""));
        }

        @Test
        void acceptsValidPasswordNotContainingUserName() {
            assertTrue(DEFAULT_POLICY.accepts("Zebra-Tiger-9999", "bob"));
        }

        @ParameterizedTest
        @CsvSource({
            "Alice12345678, alice",
            "Alice12345678, ALICE",
            "Zebra-BOB-9999, bob",
            "Zebra-bob-9999, BOB"
        })
        void rejectsPasswordContainingUserNameIgnoringCase(String password, String userName) {
            assertFalse(DEFAULT_POLICY.accepts(password, userName));
        }

        @Test
        void rejectsPasswordContainingUserNameAsWholePassword() {
            assertFalse(DEFAULT_POLICY.accepts("Abcdefghij1x", "Abcdefghij1x"));
        }

        @Test
        void acceptsPasswordWhenUserNameOnlyPartlyMatches() {
            assertTrue(DEFAULT_POLICY.accepts("Alice12345678", "alicia"));
        }

        @ParameterizedTest
        @ValueSource(strings = {"Zebra-Tiger-9999", "Abcdefghij1x"})
        void userNameCheckIsSkippedWhenUserNameIsNull(String password) {
            assertTrue(DEFAULT_POLICY.accepts(password, null));
        }
    }
}

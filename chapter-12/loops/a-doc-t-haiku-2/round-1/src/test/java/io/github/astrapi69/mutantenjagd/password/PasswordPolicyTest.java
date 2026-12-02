package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    /** Eleven characters, one digit (last position), one upper-case letter (first position). */
    private static final String VALID_ELEVEN = "Abcdefghij1";

    @Nested
    class Length {

        @Test
        void acceptsPasswordWithExactlyElevenCharacters() {
            assertTrue(policy.accepts(VALID_ELEVEN, "bob"));
        }

        @Test
        void rejectsPasswordWithTenCharacters() {
            assertFalse(policy.accepts("Abcdefghi1", "bob"));
        }

        @Test
        void rejectsNullPassword() {
            assertFalse(policy.accepts(null, "bob"));
        }

        @Test
        void rejectsNullPasswordWithNullUserName() {
            assertFalse(policy.accepts(null, null));
        }

        @Test
        void rejectsEmptyPassword() {
            assertFalse(policy.accepts("", "bob"));
        }

        @Test
        void acceptsLongPassword() {
            assertTrue(policy.accepts("Abcdefghijklmnopqrstuvwxyz1234567890", "bob"));
        }
    }

    @Nested
    class DigitAndUpperCase {

        @Test
        void rejectsPasswordWithoutDigit() {
            assertFalse(policy.accepts("Abcdefghijk", "bob"));
        }

        @Test
        void rejectsPasswordWithoutUpperCase() {
            assertFalse(policy.accepts("abcdefghij1", "bob"));
        }

        @Test
        void rejectsPasswordWithoutDigitAndUpperCase() {
            assertFalse(policy.accepts("abcdefghijk", "bob"));
        }

        @Test
        void acceptsUpperCaseAsLastCharacter() {
            assertTrue(policy.accepts("abcdefghij1K", "bob"));
        }

        @Test
        void acceptsDigitAsLastCharacter() {
            assertTrue(policy.accepts("abcdefghijK1", "bob"));
        }

        @Test
        void acceptsDigitAtOddIndex() {
            assertTrue(policy.accepts("A1bcdefghij", "bob"));
        }

        @Test
        void acceptsUpperCaseAtOddIndex() {
            assertTrue(policy.accepts("aBcdefghij1", "bob"));
        }

        @ParameterizedTest
        @ValueSource(strings = {"Abcdefghij1", "ABCDEFGHIJ9", "a1B2c3d4e5f"})
        void acceptsValidCombinations(String password) {
            assertTrue(policy.accepts(password, "bob"));
        }
    }

    @Nested
    class UserName {

        @Test
        void acceptsWhenUserNameIsNull() {
            assertTrue(policy.accepts(VALID_ELEVEN, null));
        }

        @Test
        void acceptsWhenUserNameIsEmpty() {
            assertTrue(policy.accepts(VALID_ELEVEN, ""));
        }

        @Test
        void acceptsWhenUserNameIsNotContained() {
            assertTrue(policy.accepts("Alice1234567", "bob"));
        }

        @Test
        void rejectsWhenPasswordContainsUserName() {
            assertFalse(policy.accepts("Alice1234567", "Alice"));
        }

        @Test
        void rejectsWhenPasswordContainsUserNameInDifferentCase() {
            assertFalse(policy.accepts("ALICE1234567", "alice"));
        }

        @Test
        void rejectsWhenUserNameInUpperCaseIsContainedInLowerCasePassword() {
            assertFalse(policy.accepts("alice1234Xyz", "ALICE"));
        }

        @Test
        void rejectsWhenUserNameIsPartOfPassword() {
            assertFalse(policy.accepts("xxBOBxx12345A", "bob"));
        }
    }
}

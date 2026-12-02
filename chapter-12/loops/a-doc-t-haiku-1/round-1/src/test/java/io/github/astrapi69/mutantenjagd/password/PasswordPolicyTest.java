package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    void acceptsPasswordWithMinimumLengthDigitAndUpperCase() {
        // exactly 11 characters: boundary of the length check
        assertTrue(policy.accepts("Abcdefghij1", "bob"));
    }

    @Test
    void rejectsPasswordOneCharacterBelowMinimumLength() {
        // exactly 10 characters
        assertFalse(policy.accepts("Abcdefghi1", "bob"));
    }

    @Test
    void acceptsLongPasswordWithDigitAndUpperCase() {
        assertTrue(policy.accepts("Correct-Horse-42-Battery", "bob"));
    }

    @Test
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, "alice"));
    }

    @Test
    void rejectsEmptyPassword() {
        assertFalse(policy.accepts("", "alice"));
    }

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijkl", "bob"));
    }

    @Test
    void rejectsPasswordWithoutUpperCase() {
        assertFalse(policy.accepts("abcdefghij1x", "bob"));
    }

    @Test
    void rejectsPasswordWithOnlyDigits() {
        assertFalse(policy.accepts("123456789012", "bob"));
    }

    @Test
    void acceptsWhenUserNameIsNull() {
        assertTrue(policy.accepts("Abcdefghij12", null));
    }

    @Test
    void acceptsWhenUserNameIsEmpty() {
        assertTrue(policy.accepts("Abcdefghij12", ""));
    }

    @Test
    void acceptsWhenPasswordDoesNotContainUserName() {
        assertTrue(policy.accepts("Abcdefghij12", "alice"));
    }

    @Test
    void rejectsWhenPasswordContainsUserName() {
        assertFalse(policy.accepts("Xy-alice-2024Z", "alice"));
    }

    @Test
    void rejectsWhenUserNameIsContainedInDifferentCase() {
        assertFalse(policy.accepts("XY-ALICE-2024Z", "alice"));
    }

    @Test
    void rejectsWhenUserNameInUpperCaseIsContainedInLowerCasePassword() {
        assertFalse(policy.accepts("Xy-alice-2024Z", "ALICE"));
    }
}

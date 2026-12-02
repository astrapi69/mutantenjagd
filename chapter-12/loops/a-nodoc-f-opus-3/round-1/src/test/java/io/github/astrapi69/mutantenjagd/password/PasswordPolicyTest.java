package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, "user"));
    }

    @Test
    void rejectsPasswordWithTenCharacters() {
        assertFalse(policy.accepts("Abcdefghi1", null));
    }

    @Test
    void acceptsPasswordWithExactlyElevenCharacters() {
        assertTrue(policy.accepts("Abcdefghij1", null));
    }

    @Test
    void acceptsWhenDigitIsLastAndUpperCaseIsLast() {
        assertTrue(policy.accepts("abcdefghi1Z", null));
        assertTrue(policy.accepts("abcdefghiZ1", null));
    }

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijk", null));
    }

    @Test
    void rejectsPasswordWithoutUpperCase() {
        assertFalse(policy.accepts("abcdefghij1", null));
    }

    @Test
    void rejectsPasswordWithoutDigitAndUpperCase() {
        assertFalse(policy.accepts("abcdefghijk", null));
    }

    @Test
    void acceptsWithEmptyUserName() {
        assertTrue(policy.accepts("Abcdefghij1", ""));
    }

    @Test
    void acceptsWhenUserNameNotContained() {
        assertTrue(policy.accepts("Abcdefghij1", "max"));
    }

    @Test
    void rejectsWhenUserNameContainedSameCase() {
        assertFalse(policy.accepts("Xmaxdefghij1", "max"));
    }

    @Test
    void rejectsWhenUserNameContainedWithUpperCaseInPassword() {
        assertFalse(policy.accepts("AMAXimal123", "max"));
    }

    @Test
    void rejectsWhenUserNameContainedWithUpperCaseInUserName() {
        assertFalse(policy.accepts("Amaximal123", "MAX"));
    }
}

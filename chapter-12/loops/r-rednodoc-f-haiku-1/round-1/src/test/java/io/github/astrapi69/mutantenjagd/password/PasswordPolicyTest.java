package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    void rejectsNull() {
        assertFalse(policy.accepts(null, null));
    }

    @Test
    void rejectsElevenCharacters() {
        assertFalse(policy.accepts("Abcdefghij1", null));
    }

    @Test
    void acceptsTwelveCharacters() {
        assertTrue(policy.accepts("Abcdefghijk1", null));
    }

    @Test
    void rejectsWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijkl", null));
    }

    @Test
    void rejectsWithoutUpperCase() {
        assertFalse(policy.accepts("abcdefghijk1", null));
    }

    @Test
    void acceptsWithEmptyUserName() {
        assertTrue(policy.accepts("Abcdefghijk1", ""));
    }

    @Test
    void rejectsWhenUserNameIsContainedIgnoringCase() {
        assertFalse(policy.accepts("xxAlicexxxx1", "aLICE"));
    }

    @Test
    void acceptsWhenUserNameIsNotContained() {
        assertTrue(policy.accepts("Abcdefghijk1", "alice"));
    }

    @Test
    void rejectsTenCharacters() {
        assertFalse(policy.accepts("Abcdefghi1", null));
    }

    @Test
    void rejectsEmptyPassword() {
        assertFalse(policy.accepts("", null));
    }

    @Test
    void acceptsLongValidPassword() {
        assertTrue(policy.accepts("Abcdefghijklmnopqrstuvwxyz0123456789", null));
    }

    @Test
    void rejectsWithoutDigitWhenUpperCaseIsPresent() {
        assertFalse(policy.accepts("ABCDEFGHIJKLM", null));
    }

    @Test
    void rejectsWithoutUpperCaseWhenDigitIsPresent() {
        assertFalse(policy.accepts("abcdefghijklm1", null));
    }

    @Test
    void rejectsWhenDigitAndUpperCaseAreMissing() {
        assertFalse(policy.accepts("abcdefghijklm", null));
    }

    @Test
    void acceptsWhenUpperCaseAndDigitAreAtEnd() {
        assertTrue(policy.accepts("abcdefghijklM9", null));
    }

    @Test
    void rejectsWhenUserNameEqualsPasswordIgnoringCase() {
        assertFalse(policy.accepts("Abcdefghijk1", "ABCDEFGHIJK1"));
    }

    @Test
    void acceptsWhenUserNameIsLongerThanPassword() {
        assertTrue(policy.accepts("Abcdefghijk1", "alice-and-bob-the-long-name"));
    }

    @Test
    void acceptsWhenUserNameIsNullAndPasswordValid() {
        assertTrue(policy.accepts("Abcdefghijk1", null));
    }

    @Test
    void rejectsWhenUserNameIsContainedAtStart() {
        assertFalse(policy.accepts("ALICEpassword1", "alice"));
    }
}

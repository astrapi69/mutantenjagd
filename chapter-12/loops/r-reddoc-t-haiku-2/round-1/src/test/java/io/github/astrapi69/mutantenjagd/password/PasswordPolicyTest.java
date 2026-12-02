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
    void rejectsNullPasswordEvenWithUserName() {
        assertFalse(policy.accepts(null, "alice"));
    }

    @Test
    void rejectsEmptyPassword() {
        assertFalse(policy.accepts("", null));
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
    void acceptsLongerThanTwelveCharacters() {
        assertTrue(policy.accepts("Abcdefghijklmnop1", null));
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
    void rejectsWithoutDigitAndWithoutUpperCase() {
        assertFalse(policy.accepts("abcdefghijkl", null));
    }

    @Test
    void rejectsDigitsOnlyWithoutUpperCase() {
        assertFalse(policy.accepts("123456789012", null));
    }

    @Test
    void acceptsUpperCaseAndDigitAtEndOfTwelveCharacters() {
        assertTrue(policy.accepts("abcdefghijA1", null));
    }

    @Test
    void acceptsWithEmptyUserName() {
        assertTrue(policy.accepts("Abcdefghijk1", ""));
    }

    @Test
    void acceptsWithNullUserName() {
        assertTrue(policy.accepts("Abcdefghijk1", null));
    }

    @Test
    void rejectsWhenUserNameIsContainedIgnoringCase() {
        assertFalse(policy.accepts("xxAlicexxxx1", "aLICE"));
    }

    @Test
    void rejectsWhenUserNameIsContainedAtStart() {
        assertFalse(policy.accepts("Alice12345678", "alice"));
    }

    @Test
    void rejectsWhenUserNameIsContainedAtEnd() {
        assertFalse(policy.accepts("Abcdefgh1ALICE", "alice"));
    }

    @Test
    void rejectsWhenUserNameEqualsPassword() {
        assertFalse(policy.accepts("Abcdefghijk1", "Abcdefghijk1"));
    }

    @Test
    void acceptsWhenUserNameIsNotContained() {
        assertTrue(policy.accepts("Abcdefghijk1", "alice"));
    }

    @Test
    void acceptsWhenUserNameIsLongerThanPassword() {
        assertTrue(policy.accepts("Abcdefghijk1", "Abcdefghijk1XYZ"));
    }

    @Test
    void acceptsWhenOnlyPartOfUserNameMatches() {
        assertTrue(policy.accepts("Abcdefghijk1", "Abcx"));
    }
}

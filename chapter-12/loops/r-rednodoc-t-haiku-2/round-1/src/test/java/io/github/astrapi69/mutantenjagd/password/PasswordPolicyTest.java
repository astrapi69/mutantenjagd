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
    void rejectsNullPasswordWithUserName() {
        assertFalse(policy.accepts(null, "alice"));
    }

    @Test
    void rejectsTenCharacters() {
        assertFalse(policy.accepts("Abcdefghi1", null));
    }

    @Test
    void acceptsElevenCharacters() {
        assertTrue(policy.accepts("Abcdefghij1", null));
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
    void rejectsWithoutDigitAndUpperCase() {
        assertFalse(policy.accepts("abcdefghijkl", null));
    }

    @Test
    void acceptsWhenUpperCaseIsLastCharacter() {
        assertTrue(policy.accepts("abcdefghij1K", null));
    }

    @Test
    void acceptsWhenDigitIsLastCharacter() {
        assertTrue(policy.accepts("abcdefghijK1", null));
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
    void rejectsWhenUserNameEqualsPasswordIgnoringCase() {
        assertFalse(policy.accepts("Abcdefghijk1", "abcdefghijk1"));
    }

    @Test
    void acceptsWhenUserNameIsNotContained() {
        assertTrue(policy.accepts("Abcdefghijk1", "alice"));
    }
}

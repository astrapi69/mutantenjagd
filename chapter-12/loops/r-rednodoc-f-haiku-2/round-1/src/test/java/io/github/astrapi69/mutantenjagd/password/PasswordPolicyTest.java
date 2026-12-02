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
    void acceptsMoreThanTwelveCharacters() {
        assertTrue(policy.accepts("Abcdefghijklmnopqrstu1", null));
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
    void rejectsWithDigitsOnlyAndNoUpperCase() {
        assertFalse(policy.accepts("abcdefghijk12", null));
    }

    @Test
    void acceptsWhenDigitAndUpperCaseAreOnlyAtTheEnd() {
        assertTrue(policy.accepts("abcdefghijkL1", null));
    }

    @Test
    void acceptsWhenDigitAndUpperCaseAreOnlyAtTheStart() {
        assertTrue(policy.accepts("1Abcdefghijk", null));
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
    void rejectsWhenUserNameIsContainedInUpperCasePassword() {
        assertFalse(policy.accepts("XXALICEXXXX1", "alice"));
    }

    @Test
    void rejectsWhenPasswordEqualsUserName() {
        assertFalse(policy.accepts("Abcdefghijk1", "Abcdefghijk1"));
    }

    @Test
    void acceptsWhenUserNameIsNotContained() {
        assertTrue(policy.accepts("Abcdefghijk1", "alice"));
    }
}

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
    void rejectsNullPasswordWithUserName() {
        assertFalse(policy.accepts(null, "alice"));
    }

    @Test
    void rejectsWithoutDigitAndUpperCase() {
        assertFalse(policy.accepts("abcdefghijkl", null));
    }

    @Test
    void acceptsTwelveCharactersWithDigitAndUpperCaseAtBothEnds() {
        assertTrue(policy.accepts("Abcdefghijk1", "bob"));
    }

    @Test
    void acceptsLongerPasswordWithDigitAndUpperCase() {
        assertTrue(policy.accepts("Abcdefghijklmnop1234", "alice"));
    }

    @Test
    void rejectsWhenUserNameIsAtStart() {
        assertFalse(policy.accepts("Alice1234567", "alice"));
    }

    @Test
    void rejectsWhenUserNameIsAtEnd() {
        assertFalse(policy.accepts("Abcdefgh1234ALICE", "alice"));
    }
}

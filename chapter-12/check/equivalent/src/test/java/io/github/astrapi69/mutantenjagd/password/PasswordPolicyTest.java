package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Check of the instrument, written by hand and not part of the experiment: tests for every
 * rule of the class with the configurable minimum. Expected: green and exactly one mutant
 * not detected, the changed boundary of the comparison with the built-in minimum, which no
 * test can detect (for a configured minimum of twelve both branches give twelve).
 */
class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy(0);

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
    void aLowerConfiguredMinimumDoesNotLowerTheLimit() {
        PasswordPolicy lenient = new PasswordPolicy(5);
        assertFalse(lenient.accepts("Abcdefghij1", null));
        assertTrue(lenient.accepts("Abcdefghijk1", null));
    }

    @Test
    void aConfiguredMinimumOfTwelveKeepsTheLimit() {
        PasswordPolicy same = new PasswordPolicy(12);
        assertFalse(same.accepts("Abcdefghij1", null));
        assertTrue(same.accepts("Abcdefghijk1", null));
    }

    @Test
    void aHigherConfiguredMinimumRaisesTheLimit() {
        PasswordPolicy strict = new PasswordPolicy(20);
        assertFalse(strict.accepts("Abcdefghijklmnopqr1", null));
        assertTrue(strict.accepts("Abcdefghijklmnopqrs1", null));
    }
}

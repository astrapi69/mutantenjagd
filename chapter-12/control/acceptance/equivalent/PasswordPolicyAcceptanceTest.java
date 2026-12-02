package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Control of the chapter 12 experiment, never shown to the assistant: the behaviour the
 * Javadoc of the class asks for (at least twelve characters, or more where a longer minimum
 * is configured, a digit, an upper-case letter, the user name not contained). The workflow
 * runs it against the production code of a round. Against the starting class all tests pass.
 */
class PasswordPolicyAcceptanceTest {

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

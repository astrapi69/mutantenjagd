package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    // 12 characters: one upper-case letter, one digit
    private static final String TWELVE = "Abcdefghijk1";
    // 11 characters
    private static final String ELEVEN = "Abcdefghij1";

    private final PasswordPolicy defaultPolicy = new PasswordPolicy(0);

    @Test
    void acceptsPasswordOfExactlyDefaultMinimumLength() {
        assertTrue(defaultPolicy.accepts(TWELVE, "bob"));
    }

    @Test
    void rejectsPasswordOneShorterThanDefaultMinimum() {
        assertFalse(defaultPolicy.accepts(ELEVEN, "bob"));
    }

    @Test
    void smallerConfiguredMinimumDoesNotLowerDefault() {
        PasswordPolicy policy = new PasswordPolicy(5);
        assertFalse(policy.accepts("Abcdefg1", "bob"));
        assertFalse(policy.accepts(ELEVEN, "bob"));
        assertTrue(policy.accepts(TWELVE, "bob"));
    }

    @Test
    void configuredMinimumOfTwelveBehavesLikeDefault() {
        PasswordPolicy policy = new PasswordPolicy(12);
        assertTrue(policy.accepts(TWELVE, "bob"));
        assertFalse(policy.accepts(ELEVEN, "bob"));
    }

    @Test
    void largerConfiguredMinimumIsEnforced() {
        PasswordPolicy policy = new PasswordPolicy(14);
        assertFalse(policy.accepts("Abcdefghijkl1", "bob"));   // 13
        assertTrue(policy.accepts("Abcdefghijklm1", "bob"));   // 14
    }

    @Test
    void configuredMinimumOfThirteen() {
        PasswordPolicy policy = new PasswordPolicy(13);
        assertFalse(policy.accepts(TWELVE, "bob"));
        assertTrue(policy.accepts("Abcdefghijkl1", "bob"));
    }

    @Test
    void rejectsNullPassword() {
        assertFalse(defaultPolicy.accepts(null, "bob"));
    }

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(defaultPolicy.accepts("Abcdefghijkl", "bob"));
    }

    @Test
    void rejectsPasswordWithoutUpperCase() {
        assertFalse(defaultPolicy.accepts("abcdefghijk1", "bob"));
    }

    @Test
    void rejectsPasswordWithNeitherDigitNorUpperCase() {
        assertFalse(defaultPolicy.accepts("abcdefghijkl", "bob"));
    }

    @Test
    void digitAndUpperCaseMayAppearAnywhere() {
        assertTrue(defaultPolicy.accepts("1abcdefghijK", "bob"));
        assertTrue(defaultPolicy.accepts("abcde1Fghijk", "bob"));
    }

    @Test
    void acceptsWhenUserNameIsNull() {
        assertTrue(defaultPolicy.accepts(TWELVE, null));
    }

    @Test
    void acceptsWhenUserNameIsEmpty() {
        assertTrue(defaultPolicy.accepts(TWELVE, ""));
    }

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(defaultPolicy.accepts("Xxbobxxxxxx1", "bob"));
    }

    @Test
    void rejectsPasswordContainingUserNameIgnoringCase() {
        assertFalse(defaultPolicy.accepts("XxBOBxxxxxx1", "bob"));
        assertFalse(defaultPolicy.accepts("Xxbobxxxxxx1", "BoB"));
    }

    @Test
    void acceptsPasswordNotContainingUserName() {
        assertTrue(defaultPolicy.accepts("Xxboxxxxxxx1", "bob"));
    }
}

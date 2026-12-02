package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy defaultPolicy = new PasswordPolicy(0);

    @Test
    void acceptsExactlyTwelveCharacters() {
        assertTrue(defaultPolicy.accepts("Abcdefghij1k", "bob"));
    }

    @Test
    void rejectsElevenCharacters() {
        assertFalse(defaultPolicy.accepts("Abcdefghi1k", "bob"));
    }

    @Test
    void rejectsNullPassword() {
        assertFalse(defaultPolicy.accepts(null, "bob"));
        assertFalse(defaultPolicy.accepts(null, null));
    }

    @Test
    void smallConfiguredMinimumDoesNotLowerTwelve() {
        PasswordPolicy policy = new PasswordPolicy(5);
        assertFalse(policy.accepts("Abcdefghi1k", "bob"));
        assertTrue(policy.accepts("Abcdefghij1k", "bob"));
    }

    @Test
    void configuredMinimumTwelveBehavesLikeDefault() {
        PasswordPolicy policy = new PasswordPolicy(12);
        assertFalse(policy.accepts("Abcdefghi1k", "bob"));
        assertTrue(policy.accepts("Abcdefghij1k", "bob"));
    }

    @Test
    void configuredMinimumThirteenRaisesLimit() {
        PasswordPolicy policy = new PasswordPolicy(13);
        assertFalse(policy.accepts("Abcdefghij1k", "bob"));
        assertTrue(policy.accepts("Abcdefghij1kl", "bob"));
    }

    @Test
    void configuredMinimumFifteenBoundary() {
        PasswordPolicy policy = new PasswordPolicy(15);
        assertFalse(policy.accepts("Abcdefghij1klm", "bob"));
        assertTrue(policy.accepts("Abcdefghij1klmn", "bob"));
    }

    @Test
    void rejectsWithoutDigit() {
        assertFalse(defaultPolicy.accepts("Abcdefghijkl", "bob"));
    }

    @Test
    void rejectsWithoutUpperCase() {
        assertFalse(defaultPolicy.accepts("abcdefghij1k", "bob"));
    }

    @Test
    void rejectsWithoutDigitAndUpperCase() {
        assertFalse(defaultPolicy.accepts("abcdefghijkl", "bob"));
    }

    @Test
    void digitAndUpperCaseAnywhere() {
        assertTrue(defaultPolicy.accepts("1bcdefghijkL", "bob"));
        assertTrue(defaultPolicy.accepts("Lbcdefghijk1", "bob"));
    }

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(defaultPolicy.accepts("Xxbobxxxxxx1", "bob"));
    }

    @Test
    void userNameCheckIgnoresCaseOfPassword() {
        assertFalse(defaultPolicy.accepts("XxBOBxxxxxx1", "bob"));
    }

    @Test
    void userNameCheckIgnoresCaseOfUserName() {
        assertFalse(defaultPolicy.accepts("Xxbobxxxxxx1", "BOB"));
    }

    @Test
    void acceptsPasswordNotContainingUserName() {
        assertTrue(defaultPolicy.accepts("Abcdefghij1k", "bob"));
    }

    @Test
    void nullUserNameIsIgnored() {
        assertTrue(defaultPolicy.accepts("Abcdefghij1k", null));
    }

    @Test
    void emptyUserNameIsIgnored() {
        assertTrue(defaultPolicy.accepts("Abcdefghij1k", ""));
    }
}

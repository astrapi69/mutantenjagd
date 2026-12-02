package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    // 12 characters, digit, upper-case
    private static final String VALID12 = "Abcdefghij1k";

    @Test
    void nullPasswordIsRejected() {
        assertFalse(new PasswordPolicy(0).accepts(null, "bob"));
    }

    @Test
    void defaultMinimumBoundary() {
        PasswordPolicy policy = new PasswordPolicy(0);
        assertTrue(policy.accepts(VALID12, "bob"));
        assertFalse(policy.accepts("Abcdefghi1k", "bob"));
    }

    @Test
    void smallConfiguredMinimumDoesNotLowerDefault() {
        PasswordPolicy policy = new PasswordPolicy(5);
        assertTrue(policy.accepts(VALID12, "bob"));
        assertFalse(policy.accepts("Abcdefghi1k", "bob"));
    }

    @Test
    void configuredMinimumEqualToDefault() {
        PasswordPolicy policy = new PasswordPolicy(12);
        assertTrue(policy.accepts(VALID12, "bob"));
        assertFalse(policy.accepts("Abcdefghi1k", "bob"));
    }

    @Test
    void largerConfiguredMinimumApplies() {
        PasswordPolicy policy = new PasswordPolicy(15);
        assertFalse(policy.accepts("Abcdefghijklm1", "bob"));
        assertTrue(policy.accepts("Abcdefghijklmn1", "bob"));
        assertTrue(policy.accepts("Abcdefghijklmno1", "bob"));
    }

    @Test
    void digitIsRequired() {
        assertFalse(new PasswordPolicy(0).accepts("Abcdefghijklm", "bob"));
    }

    @Test
    void upperCaseIsRequired() {
        assertFalse(new PasswordPolicy(0).accepts("abcdefghij1k", "bob"));
    }

    @Test
    void neitherDigitNorUpperCase() {
        assertFalse(new PasswordPolicy(0).accepts("abcdefghijklm", "bob"));
    }

    @Test
    void digitAndUpperCaseAtEndAndStart() {
        PasswordPolicy policy = new PasswordPolicy(0);
        assertTrue(policy.accepts("1bcdefghijkL", "bob"));
        assertTrue(policy.accepts("Lbcdefghijk1", "bob"));
    }

    @Test
    void userNameInPasswordIsRejected() {
        PasswordPolicy policy = new PasswordPolicy(0);
        assertFalse(policy.accepts("Xxbobxxxxxx1", "bob"));
        assertFalse(policy.accepts("Xxbobxxxxxx1", "BOB"));
        assertFalse(policy.accepts("XxBOBxxxxxx1", "bob"));
        assertFalse(policy.accepts("XxBoBxxxxxx1", "bOb"));
    }

    @Test
    void nullUserNameIsAccepted() {
        assertTrue(new PasswordPolicy(0).accepts(VALID12, null));
    }

    @Test
    void emptyUserNameIsAccepted() {
        assertTrue(new PasswordPolicy(0).accepts(VALID12, ""));
    }

    @Test
    void unrelatedUserNameIsAccepted() {
        assertTrue(new PasswordPolicy(0).accepts(VALID12, "zzz"));
    }
}

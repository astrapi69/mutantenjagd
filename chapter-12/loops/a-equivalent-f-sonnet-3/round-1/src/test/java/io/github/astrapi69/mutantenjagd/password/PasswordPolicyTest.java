package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy(0);

    @Test
    void nullPasswordIsRejected() {
        assertFalse(policy.accepts(null, "bob"));
        assertFalse(policy.accepts(null, null));
    }

    @Test
    void defaultMinimumLengthBoundary() {
        assertFalse(policy.accepts("Abcdefghi1k", "bob")); // 11
        assertTrue(policy.accepts("Abcdefghij1k", "bob")); // 12
        assertTrue(policy.accepts("Abcdefghij1kl", "bob")); // 13
    }

    @Test
    void smallConfiguredMinimumDoesNotLowerTwelve() {
        PasswordPolicy small = new PasswordPolicy(5);
        assertFalse(small.accepts("Abcdefghi1k", "bob"));
        assertTrue(small.accepts("Abcdefghij1k", "bob"));
    }

    @Test
    void configuredMinimumEqualToTwelve() {
        PasswordPolicy p = new PasswordPolicy(12);
        assertFalse(p.accepts("Abcdefghi1k", "bob"));
        assertTrue(p.accepts("Abcdefghij1k", "bob"));
    }

    @Test
    void largerConfiguredMinimumApplies() {
        PasswordPolicy p = new PasswordPolicy(15);
        assertFalse(p.accepts("Abcdefghij1k", "bob")); // 12
        assertFalse(p.accepts("Abcdefghijklm1", "bob")); // 14
        assertTrue(p.accepts("Abcdefghijklmn1", "bob")); // 15
        assertTrue(p.accepts("Abcdefghijklmno1", "bob")); // 16
    }

    @Test
    void configuredMinimumThirteen() {
        PasswordPolicy p = new PasswordPolicy(13);
        assertFalse(p.accepts("Abcdefghij1k", "bob"));
        assertTrue(p.accepts("Abcdefghij1kl", "bob"));
    }

    @Test
    void digitIsRequired() {
        assertFalse(policy.accepts("Abcdefghijkl", "bob"));
    }

    @Test
    void upperCaseIsRequired() {
        assertFalse(policy.accepts("abcdefghij1k", "bob"));
    }

    @Test
    void neitherDigitNorUpperCase() {
        assertFalse(policy.accepts("abcdefghijkl", "bob"));
    }

    @Test
    void digitAndUpperCaseAtDifferentPositions() {
        assertTrue(policy.accepts("1bcdefghijkL", "bob")); // digit first, upper last
        assertTrue(policy.accepts("Abcdefghijk1", "bob")); // upper first, digit last
        assertFalse(policy.accepts("1bcdefghijkl", "bob")); // only digit, first
        assertFalse(policy.accepts("abcdefghijk1", "bob")); // only digit, last
        assertFalse(policy.accepts("Abcdefghijkl", "bob")); // only upper, first
        assertFalse(policy.accepts("abcdefghijkL", "bob")); // only upper, last
    }

    @Test
    void userNameContainedIsRejected() {
        assertFalse(policy.accepts("Abcdefbob1xyz", "bob"));
    }

    @Test
    void userNameCheckIgnoresCase() {
        assertFalse(policy.accepts("Abcdefbob1xyz", "BOB"));
        assertFalse(policy.accepts("AbcdefBOB1xyz", "bob"));
        assertFalse(policy.accepts("AbcdefBoB1xyz", "bOb"));
    }

    @Test
    void userNameNotContainedIsAccepted() {
        assertTrue(policy.accepts("Abcdefghij1k", "bob"));
    }

    @Test
    void nullUserNameIsIgnored() {
        assertTrue(policy.accepts("Abcdefghij1k", null));
    }

    @Test
    void emptyUserNameIsIgnored() {
        assertTrue(policy.accepts("Abcdefghij1k", ""));
    }

    @Test
    void userNameAtStartAndEnd() {
        assertFalse(policy.accepts("bobAbcdefgh1", "bob"));
        assertFalse(policy.accepts("Abcdefgh1bob", "bob"));
    }
}

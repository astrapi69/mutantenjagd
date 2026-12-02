package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy(0);

    @Test
    void acceptsValidPasswordOfExactlyTwelveCharacters() {
        assertTrue(policy.accepts("Abcdefghij12", "bob"));
    }

    @Test
    void rejectsElevenCharacters() {
        assertFalse(policy.accepts("Abcdefghi12", "bob"));
    }

    @Test
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, "bob"));
    }

    @Test
    void configuredMinimumRaisesLimit() {
        PasswordPolicy longer = new PasswordPolicy(15);
        assertFalse(longer.accepts("Abcdefghijkl12", "bob"));
        assertTrue(longer.accepts("Abcdefghijklm12", "bob"));
    }

    @Test
    void configuredMinimumBelowTwelveDoesNotLowerLimit() {
        PasswordPolicy shorter = new PasswordPolicy(5);
        assertFalse(shorter.accepts("Abcdefghi12", "bob"));
        assertTrue(shorter.accepts("Abcdefghij12", "bob"));
    }

    @Test
    void configuredMinimumOfTwelveBehavesLikeDefault() {
        PasswordPolicy twelve = new PasswordPolicy(12);
        assertFalse(twelve.accepts("Abcdefghi12", "bob"));
        assertTrue(twelve.accepts("Abcdefghij12", "bob"));
    }

    @Test
    void rejectsMissingDigit() {
        assertFalse(policy.accepts("Abcdefghijklm", "bob"));
    }

    @Test
    void rejectsMissingUpperCase() {
        assertFalse(policy.accepts("abcdefghij12", "bob"));
    }

    @Test
    void digitOnlyAtLastPositionIsFound() {
        assertTrue(policy.accepts("Abcdefghijk1", "bob"));
    }

    @Test
    void upperCaseOnlyAtLastPositionIsFound() {
        assertTrue(policy.accepts("1bcdefghijkZ", "bob"));
    }

    @Test
    void digitOnlyAtFirstPositionIsFound() {
        assertTrue(policy.accepts("1Bcdefghijkl", "bob"));
    }

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(policy.accepts("Xxbobxxxxx12", "bob"));
    }

    @Test
    void userNameCheckIgnoresCaseOfPassword() {
        assertFalse(policy.accepts("XxBOBxxxxx12", "bob"));
    }

    @Test
    void userNameCheckIgnoresCaseOfUserName() {
        assertFalse(policy.accepts("Xxbobxxxxx12", "BOB"));
    }

    @Test
    void acceptsWhenUserNameNotContained() {
        assertTrue(policy.accepts("Xxalicexxx12", "bob"));
    }

    @Test
    void nullUserNameIsIgnored() {
        assertTrue(policy.accepts("Abcdefghij12", null));
    }

    @Test
    void emptyUserNameIsIgnored() {
        assertTrue(policy.accepts("Abcdefghij12", ""));
    }
}

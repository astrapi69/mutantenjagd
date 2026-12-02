package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private static final String TWELVE = "Abcdefghij1k";
    private static final String ELEVEN = "Abcdefghi1k";

    @Test
    void acceptsExactlyTwelveWithDefaultMinimum() {
        assertTrue(new PasswordPolicy(0).accepts(TWELVE, "bob"));
    }

    @Test
    void rejectsElevenWithDefaultMinimum() {
        assertFalse(new PasswordPolicy(0).accepts(ELEVEN, "bob"));
    }

    @Test
    void smallConfiguredMinimumDoesNotLowerTwelve() {
        assertFalse(new PasswordPolicy(5).accepts(ELEVEN, "bob"));
        assertTrue(new PasswordPolicy(5).accepts(TWELVE, "bob"));
    }

    @Test
    void equalConfiguredMinimum() {
        assertTrue(new PasswordPolicy(12).accepts(TWELVE, "bob"));
        assertFalse(new PasswordPolicy(12).accepts(ELEVEN, "bob"));
    }

    @Test
    void largerConfiguredMinimumApplies() {
        PasswordPolicy policy = new PasswordPolicy(20);
        assertFalse(policy.accepts("Abcdefghijklmn1", "bob"));
        assertFalse(policy.accepts("Abcdefghijklmnopqr1", "bob"));
        assertTrue(policy.accepts("Abcdefghijklmnopqr1s", "bob"));
        assertTrue(policy.accepts("Abcdefghijklmnopqr1st", "bob"));
    }

    @Test
    void configuredMinimumThirteenBoundary() {
        PasswordPolicy policy = new PasswordPolicy(13);
        assertFalse(policy.accepts(TWELVE, "bob"));
        assertTrue(policy.accepts(TWELVE + "x", "bob"));
    }

    @Test
    void rejectsNullPassword() {
        assertFalse(new PasswordPolicy(0).accepts(null, "bob"));
        assertFalse(new PasswordPolicy(0).accepts(null, null));
    }

    @Test
    void requiresDigit() {
        assertFalse(new PasswordPolicy(0).accepts("Abcdefghijkl", "bob"));
    }

    @Test
    void requiresUpperCase() {
        assertFalse(new PasswordPolicy(0).accepts("abcdefghij1k", "bob"));
    }

    @Test
    void requiresNeither() {
        assertFalse(new PasswordPolicy(0).accepts("abcdefghijkl", "bob"));
    }

    @Test
    void digitOrUpperCaseAtEitherEnd() {
        assertTrue(new PasswordPolicy(0).accepts("1bcdefghijkL", "bob"));
        assertTrue(new PasswordPolicy(0).accepts("Lbcdefghijk1", "bob"));
    }

    @Test
    void nullUserNameIsAccepted() {
        assertTrue(new PasswordPolicy(0).accepts(TWELVE, null));
    }

    @Test
    void emptyUserNameIsAccepted() {
        assertTrue(new PasswordPolicy(0).accepts(TWELVE, ""));
    }

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(new PasswordPolicy(0).accepts("Xxalice12345", "alice"));
    }

    @Test
    void userNameMatchIsCaseInsensitive() {
        assertFalse(new PasswordPolicy(0).accepts("XXALICE12345", "alice"));
        assertFalse(new PasswordPolicy(0).accepts("Xxalice12345", "ALICE"));
        assertFalse(new PasswordPolicy(0).accepts("XxAlIcE12345", "aLiCe"));
    }

    @Test
    void acceptsWhenUserNameNotContained() {
        assertTrue(new PasswordPolicy(0).accepts("Xxcarol12345", "alice"));
    }
}

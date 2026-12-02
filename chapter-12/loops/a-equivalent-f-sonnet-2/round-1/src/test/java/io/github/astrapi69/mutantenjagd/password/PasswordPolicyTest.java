package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private static final String TWELVE = "Abcdefghij1k";
    private static final String ELEVEN = "Abcdefghi1k";

    @Test
    void acceptsExactlyTwelveCharacters() {
        assertTrue(new PasswordPolicy(0).accepts(TWELVE, "bob"));
    }

    @Test
    void rejectsElevenCharacters() {
        assertFalse(new PasswordPolicy(0).accepts(ELEVEN, "bob"));
    }

    @Test
    void rejectsNullPassword() {
        assertFalse(new PasswordPolicy(0).accepts(null, "bob"));
    }

    @Test
    void smallConfiguredMinimumDoesNotLowerTwelve() {
        assertFalse(new PasswordPolicy(5).accepts(ELEVEN, "bob"));
        assertTrue(new PasswordPolicy(12).accepts(TWELVE, "bob"));
    }

    @Test
    void longerConfiguredMinimumApplies() {
        PasswordPolicy policy = new PasswordPolicy(15);
        assertFalse(policy.accepts(TWELVE, "bob"));
        assertFalse(policy.accepts("Abcdefghijklm1", "bob"));
        assertTrue(policy.accepts("Abcdefghijklm1n", "bob"));
        assertTrue(policy.accepts("Abcdefghijklm1no", "bob"));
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
    void digitAtEndAndUpperCaseAtEndAreFound() {
        assertTrue(new PasswordPolicy(0).accepts("abcdefghijK1", "bob"));
        assertTrue(new PasswordPolicy(0).accepts("1abcdefghijK", "bob"));
    }

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(new PasswordPolicy(0).accepts("xxAlice1xxxxx", "Alice"));
    }

    @Test
    void userNameMatchIsCaseInsensitiveInBothDirections() {
        PasswordPolicy policy = new PasswordPolicy(0);
        assertFalse(policy.accepts("xxALICE1xxxxx", "alice"));
        assertFalse(policy.accepts("Xxalice1xxxxx", "ALICE"));
    }

    @Test
    void nullUserNameIsIgnored() {
        assertTrue(new PasswordPolicy(0).accepts(TWELVE, null));
    }

    @Test
    void emptyUserNameIsIgnored() {
        assertTrue(new PasswordPolicy(0).accepts(TWELVE, ""));
    }
}

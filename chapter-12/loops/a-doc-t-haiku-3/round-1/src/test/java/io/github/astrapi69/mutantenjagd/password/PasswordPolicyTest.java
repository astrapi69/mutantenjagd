package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    /** Length 13, contains a digit and upper-case letters, does not contain "alice". */
    private static final String VALID = "Secure-Pass42";

    private final PasswordPolicy policy = new PasswordPolicy();

    // ---- length rules ----

    @Test
    @DisplayName("null password is rejected")
    void nullPasswordIsRejected() {
        assertFalse(policy.accepts(null, "alice"));
    }

    @Test
    @DisplayName("null password with null user name is rejected")
    void nullPasswordWithNullUserNameIsRejected() {
        assertFalse(policy.accepts(null, null));
    }

    @Test
    @DisplayName("empty password is rejected")
    void emptyPasswordIsRejected() {
        assertFalse(policy.accepts("", "alice"));
    }

    @Test
    @DisplayName("password of length 10 is rejected even if digit and upper case are present")
    void lengthTenIsRejected() {
        // A b c d e f g h i 1 -> exactly 10 characters
        assertFalse(policy.accepts("Abcdefghi1", "alice"));
    }

    @Test
    @DisplayName("password of length 11 is accepted (boundary)")
    void lengthElevenIsAccepted() {
        // A b c d e f g h i 1 2 -> exactly 11 characters
        assertTrue(policy.accepts("Abcdefghi12", "alice"));
    }

    @Test
    @DisplayName("password of length 12 is accepted")
    void lengthTwelveIsAccepted() {
        assertTrue(policy.accepts("Abcdefghij12", "alice"));
    }

    // ---- digit rule ----

    @Test
    @DisplayName("password without digit is rejected")
    void noDigitIsRejected() {
        assertFalse(policy.accepts("Abcdefghijk", "alice"));
    }

    @Test
    @DisplayName("digit as last character is found")
    void digitAtLastPositionIsFound() {
        assertTrue(policy.accepts("Abcdefghijk1", "alice"));
    }

    @Test
    @DisplayName("digit at an odd index is found")
    void digitAtOddPositionIsFound() {
        // index 0 = 'A' (upper case, even), index 1 = '1' (digit, odd)
        assertTrue(policy.accepts("A1cdefghijk", "alice"));
    }

    // ---- upper-case rule ----

    @Test
    @DisplayName("password without upper-case letter is rejected")
    void noUpperCaseIsRejected() {
        assertFalse(policy.accepts("abcdefghij1", "alice"));
    }

    @Test
    @DisplayName("upper-case letter as last character is found")
    void upperCaseAtLastPositionIsFound() {
        // digit at index 1 (odd), upper case only at last index 11
        assertTrue(policy.accepts("a1cdefghijkZ", "alice"));
    }

    @Test
    @DisplayName("upper-case letter at an odd index is found")
    void upperCaseAtOddPositionIsFound() {
        // index 1 = 'K' (upper case, odd), index 2 = '1' (digit, even)
        assertTrue(policy.accepts("aK1defghijk", "alice"));
    }

    // ---- combined digit / upper-case rule ----

    @Test
    @DisplayName("password with digit but no upper-case letter is rejected")
    void digitWithoutUpperCaseIsRejected() {
        assertFalse(policy.accepts("abcdefghij1k", "alice"));
    }

    @Test
    @DisplayName("password with upper-case letter but no digit is rejected")
    void upperCaseWithoutDigitIsRejected() {
        assertFalse(policy.accepts("Abcdefghijkl", "alice"));
    }

    @Test
    @DisplayName("password with neither digit nor upper-case letter is rejected")
    void neitherDigitNorUpperCaseIsRejected() {
        assertFalse(policy.accepts("abcdefghijkl", "alice"));
    }

    @Test
    @DisplayName("valid password is accepted")
    void validPasswordIsAccepted() {
        assertTrue(policy.accepts(VALID, "alice"));
    }

    // ---- user name rule ----

    @Test
    @DisplayName("null user name does not block a valid password")
    void nullUserNameIsAccepted() {
        assertTrue(policy.accepts(VALID, null));
    }

    @Test
    @DisplayName("empty user name does not block a valid password")
    void emptyUserNameIsAccepted() {
        assertTrue(policy.accepts(VALID, ""));
    }

    @Test
    @DisplayName("password that does not contain the user name is accepted")
    void userNameAbsentIsAccepted() {
        assertTrue(policy.accepts(VALID, "bob"));
    }

    @Test
    @DisplayName("password containing the user name in the same case is rejected")
    void userNamePresentIsRejected() {
        assertFalse(policy.accepts("Alice-Pass42", "alice"));
    }

    @Test
    @DisplayName("user name is matched case-insensitively against an upper-case password")
    void userNameMatchedAgainstUpperCasePassword() {
        assertFalse(policy.accepts("Pa1-ALICE-xyz", "alice"));
    }

    @Test
    @DisplayName("upper-case user name is matched against a lower-case password")
    void upperCaseUserNameMatchedAgainstLowerCasePassword() {
        assertFalse(policy.accepts("pa1-alice-xyzQ", "ALICE"));
    }
}

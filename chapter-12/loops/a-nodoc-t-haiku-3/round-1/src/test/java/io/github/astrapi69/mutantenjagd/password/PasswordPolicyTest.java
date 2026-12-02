package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private static final String USER = "alice";

    /** 12 Zeichen, enthält Ziffer und Großbuchstaben, enthält den Benutzernamen nicht. */
    private static final String VALID = "Secret12345A";

    /** Genau 11 Zeichen, Ziffer und Großbuchstabe. */
    private static final String ELEVEN = "Abcdefghi1A";

    /** Genau 10 Zeichen, Ziffer und Großbuchstabe. */
    private static final String TEN = "Abcdefgh1A";

    private final PasswordPolicy policy = new PasswordPolicy();

    // --- null und Länge -------------------------------------------------

    @Test
    void nullPasswordIsRejected() {
        assertFalse(policy.accepts(null, USER));
        assertFalse(policy.accepts(null, null));
    }

    @Test
    void emptyPasswordIsRejected() {
        assertFalse(policy.accepts("", null));
    }

    @Test
    void passwordOfTenCharactersIsRejectedEvenIfOtherwiseValid() {
        assertFalse(policy.accepts(TEN, null));
        assertFalse(policy.accepts(TEN, USER));
    }

    @Test
    void passwordOfElevenCharactersIsAcceptedIfOtherwiseValid() {
        assertTrue(policy.accepts(ELEVEN, null));
        assertTrue(policy.accepts(ELEVEN, USER));
    }

    @Test
    void longerPasswordIsAccepted() {
        assertTrue(policy.accepts(VALID, null));
        assertTrue(policy.accepts("Abcdefghijklmnopqrstuvwxyz0123456789", null));
    }

    // --- Ziffer ---------------------------------------------------------

    @Test
    void passwordWithoutDigitIsRejected() {
        assertFalse(policy.accepts("Abcdefghijk", null));
        assertFalse(policy.accepts("ABCDEFGHIJK", null));
    }

    @Test
    void digitAtStartOrEndIsDetected() {
        assertTrue(policy.accepts("1Abcdefghij", null));
        assertTrue(policy.accepts("Abcdefghij1", null));
    }

    @Test
    void digitInTheMiddleIsDetected() {
        assertTrue(policy.accepts("Abcde1ghijk", null));
    }

    // --- Großbuchstabe -------------------------------------------------

    @Test
    void passwordWithoutUpperCaseIsRejected() {
        assertFalse(policy.accepts("abcdefghij1", null));
        assertFalse(policy.accepts("abcdefghijk", null));
        assertFalse(policy.accepts("1234567890123", null));
    }

    @Test
    void upperCaseAtStartOrEndIsDetected() {
        assertTrue(policy.accepts("Abcdefghij1", null));
        assertTrue(policy.accepts("abcdefghi1A", null));
    }

    @Test
    void upperCaseInTheMiddleIsDetected() {
        assertTrue(policy.accepts("abcdeFghij1", null));
    }

    @Test
    void digitAndUpperCaseAreBothRequired() {
        // nur Ziffer fehlt
        assertFalse(policy.accepts("ABCDEFGHIJK", null));
        // nur Großbuchstabe fehlt
        assertFalse(policy.accepts("abcdefghij1", null));
        // beides fehlt
        assertFalse(policy.accepts("abcdefghijk", null));
    }

    // --- Benutzername -----------------------------------------------------

    @Test
    void nullUserNameIsIgnored() {
        assertTrue(policy.accepts(VALID, null));
    }

    @Test
    void emptyUserNameIsIgnored() {
        assertTrue(policy.accepts(VALID, ""));
    }

    @Test
    void passwordNotContainingUserNameIsAccepted() {
        assertTrue(policy.accepts(VALID, USER));
    }

    @Test
    void passwordContainingUserNameIsRejected() {
        assertFalse(policy.accepts("Alice12345A", USER));
        assertFalse(policy.accepts("Xx12alice34AB", USER));
    }

    @Test
    void userNameCheckIsCaseInsensitiveForPassword() {
        // Passwort in Großbuchstaben, Benutzername klein
        assertFalse(policy.accepts("ALICE12345A", USER));
    }

    @Test
    void userNameCheckIsCaseInsensitiveForUserName() {
        // Benutzername in Großbuchstaben, Passwort klein geschrieben
        assertFalse(policy.accepts("alice12345A", "ALICE"));
        assertFalse(policy.accepts("Alice12345A", "AlIcE"));
    }

    @Test
    void userNameThatIsOnlyPartiallyContainedIsAccepted() {
        assertTrue(policy.accepts(VALID, "alicia"));
    }

    @Test
    void userNameChecksOnlyContainmentNotEquality() {
        // Passwort ist länger und enthält den Namen als Teilstring
        assertFalse(policy.accepts("Xalice123456", USER));
    }
}

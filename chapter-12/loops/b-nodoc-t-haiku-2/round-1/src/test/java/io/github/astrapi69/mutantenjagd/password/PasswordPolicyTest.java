package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Tests für {@link PasswordPolicy}.
 * <p>
 * Zu dieser Klasse existiert keine Beschreibung (kein Javadoc, keine Spezifikation im Repository).
 * Alle Erwartungen in dieser Datei sind deshalb aus dem Code abgeleitet und mit
 * {@code @Tag("ist-verhalten")} gekennzeichnet.
 */
class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    @Tag("ist-verhalten")
    void nullPasswordIsRejected() {
        assertFalse(policy.accepts(null, null));
    }

    @Test
    @Tag("ist-verhalten")
    void passwordWithTenCharactersIsRejectedEvenWithDigitAndUppercase() {
        // 10 Zeichen, Ziffer und Großbuchstabe vorhanden: scheitert allein an der Länge
        assertFalse(policy.accepts("Abcdefghi1", null));
    }

    @Test
    @Tag("ist-verhalten")
    void passwordWithElevenCharactersWithDigitAndUppercaseIsAccepted() {
        assertTrue(policy.accepts("Abcdefghi12", null));
    }

    @Test
    @Tag("ist-verhalten")
    void passwordWithoutDigitIsRejected() {
        assertFalse(policy.accepts("ABCDEFGHIJKL", null));
    }

    @Test
    @Tag("ist-verhalten")
    void passwordWithoutUppercaseIsRejected() {
        assertFalse(policy.accepts("abcdefghij12", null));
    }

    @Test
    @Tag("ist-verhalten")
    void uppercaseAndDigitMayAppearAnywhereInPassword() {
        assertTrue(policy.accepts("abcdefghijK1", null));
    }

    @Test
    @Tag("ist-verhalten")
    void nullUserNameIsIgnored() {
        assertTrue(policy.accepts("Abcdefghi12", null));
    }

    @Test
    @Tag("ist-verhalten")
    void emptyUserNameIsIgnored() {
        assertTrue(policy.accepts("Abcdefghi12", ""));
    }

    @Test
    @Tag("ist-verhalten")
    void passwordContainingUserNameIsRejected() {
        assertFalse(policy.accepts("Alice-secret-42", "alice"));
    }

    @Test
    @Tag("ist-verhalten")
    void userNameIsMatchedCaseInsensitivelyAgainstUpperCasePassword() {
        assertFalse(policy.accepts("ALICE-secret-42", "alice"));
    }

    @Test
    @Tag("ist-verhalten")
    void userNameIsMatchedCaseInsensitivelyWhenUserNameIsUpperCase() {
        assertFalse(policy.accepts("my-alice-pass-1X", "ALICE"));
    }

    @Test
    @Tag("ist-verhalten")
    void passwordNotContainingUserNameIsAccepted() {
        assertTrue(policy.accepts("Alice-secret-42", "bob"));
    }
}

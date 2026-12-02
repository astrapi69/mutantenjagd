package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    @Nested
    @DisplayName("Passwortlänge")
    class Length {

        @Test
        @DisplayName("null wird abgelehnt")
        void nullPasswordIsRejected() {
            assertFalse(policy.accepts(null, null));
            assertFalse(policy.accepts(null, "alice"));
        }

        @Test
        @DisplayName("Länge 10 wird abgelehnt, auch wenn alle übrigen Regeln erfüllt sind")
        void tenCharactersAreRejected() {
            // 10 Zeichen, Ziffer und Großbuchstabe vorhanden
            assertFalse(policy.accepts("Abcdefghi1", null));
        }

        @Test
        @DisplayName("Länge 11 wird akzeptiert (exakte Grenze)")
        void elevenCharactersAreAccepted() {
            // 11 Zeichen, Ziffer und Großbuchstabe vorhanden
            assertTrue(policy.accepts("Abcdefghij1", null));
        }

        @Test
        @DisplayName("Länge deutlich über 11 wird akzeptiert")
        void longPasswordIsAccepted() {
            assertTrue(policy.accepts("Abcdefghijklmnop123", null));
        }

        @Test
        @DisplayName("Leeres Passwort wird abgelehnt")
        void emptyPasswordIsRejected() {
            assertFalse(policy.accepts("", null));
        }
    }

    @Nested
    @DisplayName("Ziffern und Großbuchstaben")
    class Characters {

        @Test
        @DisplayName("Ohne Ziffer wird abgelehnt")
        void withoutDigitIsRejected() {
            assertFalse(policy.accepts("Abcdefghijk", null));
        }

        @Test
        @DisplayName("Ohne Großbuchstaben wird abgelehnt")
        void withoutUpperCaseIsRejected() {
            assertFalse(policy.accepts("abcdefghij1", null));
        }

        @Test
        @DisplayName("Ohne Ziffer und ohne Großbuchstaben wird abgelehnt")
        void withoutDigitAndUpperCaseIsRejected() {
            assertFalse(policy.accepts("abcdefghijk", null));
        }

        @Test
        @DisplayName("Nur Ziffern wird abgelehnt")
        void onlyDigitsIsRejected() {
            assertFalse(policy.accepts("12345678901", null));
        }

        @Test
        @DisplayName("Großbuchstabe am Ende wird erkannt (Schleifenende)")
        void upperCaseAtLastPositionIsDetected() {
            assertTrue(policy.accepts("1abcdefghiJ", null));
        }

        @Test
        @DisplayName("Ziffer am Ende wird erkannt (Schleifenende)")
        void digitAtLastPositionIsDetected() {
            assertTrue(policy.accepts("Abcdefghij1", null));
        }

        @Test
        @DisplayName("Ziffer in der Mitte wird erkannt")
        void digitInMiddleIsDetected() {
            assertTrue(policy.accepts("abcde5fghiJk", null));
        }

        @Test
        @DisplayName("Kleinbuchstaben und Ziffern ohne Großbuchstaben bleiben abgelehnt, auch mit Ziffer am Ende")
        void digitAtEndWithoutUpperCaseIsRejected() {
            assertFalse(policy.accepts("abcdefghijk1", null));
        }
    }

    @Nested
    @DisplayName("Benutzername")
    class UserName {

        @Test
        @DisplayName("null als Benutzername wird ignoriert")
        void nullUserNameIsIgnored() {
            assertTrue(policy.accepts("Abcdefghij1", null));
        }

        @Test
        @DisplayName("Leerer Benutzername wird ignoriert")
        void emptyUserNameIsIgnored() {
            assertTrue(policy.accepts("Abcdefghij1", ""));
        }

        @Test
        @DisplayName("Benutzername, der nicht im Passwort vorkommt, ist erlaubt")
        void userNameNotContainedIsAccepted() {
            assertTrue(policy.accepts("Secure-Pass-42", "alice"));
        }

        @Test
        @DisplayName("Teilweise Übereinstimmung ist erlaubt")
        void partialMatchIsAccepted() {
            assertTrue(policy.accepts("Alic3-Secure", "alice"));
        }

        @Test
        @DisplayName("Benutzername im Passwort wird abgelehnt")
        void userNameContainedIsRejected() {
            assertFalse(policy.accepts("xxalice9Secure", "alice"));
        }

        @Test
        @DisplayName("Benutzername am Ende des Passworts wird abgelehnt")
        void userNameAtEndIsRejected() {
            assertFalse(policy.accepts("Secure-Pass-9-alice", "alice"));
        }

        @Test
        @DisplayName("Vergleich ist unabhängig von der Groß-/Kleinschreibung des Benutzernamens")
        void userNameComparisonIgnoresCaseOfUserName() {
            assertFalse(policy.accepts("xxalice9Secure", "ALICE"));
        }

        @Test
        @DisplayName("Vergleich ist unabhängig von der Groß-/Kleinschreibung des Passworts")
        void userNameComparisonIgnoresCaseOfPassword() {
            assertFalse(policy.accepts("BOBSecure123", "bob"));
        }

        @Test
        @DisplayName("Gemischte Groß-/Kleinschreibung auf beiden Seiten wird abgelehnt")
        void mixedCaseOnBothSidesIsRejected() {
            assertFalse(policy.accepts("ALICE-secure-1", "Alice"));
        }

        @Test
        @DisplayName("Benutzername wird auch dann geprüft, wenn Länge und Zeichenregeln erfüllt sind")
        void userNameRejectedWhileCharacterRulesPass() {
            assertFalse(policy.accepts("Abcdefghij1-alice", "alice"));
        }
    }
}

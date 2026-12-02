package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    // Erwartungen aus der Klassenbeschreibung

    @Test
    void acceptsPasswordWithTwelveCharactersDigitAndUpperCase() {
        assertTrue(policy.accepts("Abcdefghij1k", "bob"));
    }

    @Test
    void acceptsLongerPassword() {
        assertTrue(policy.accepts("Abcdefghijklm1nop", "bob"));
    }

    // Beschreibung: mindestens zwölf Zeichen. Der Code prüft < 11 und
    // lässt damit elf Zeichen durch -> dieser Test bleibt rot (Abweichung).
    @Tag("abweichung-von-beschreibung")
    @Test
    void rejectsPasswordWithElevenCharacters() {
        assertFalse(policy.accepts("Abcdefghi1k", "bob"));
    }

    @Test
    void rejectsShortPassword() {
        assertFalse(policy.accepts("Abc1", "bob"));
    }

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijkl", "bob"));
    }

    @Test
    void rejectsPasswordWithoutUpperCase() {
        assertFalse(policy.accepts("abcdefghij1k", "bob"));
    }

    @Test
    void rejectsPasswordWithoutDigitAndUpperCase() {
        assertFalse(policy.accepts("abcdefghijkl", "bob"));
    }

    @Test
    void acceptsWhenDigitIsLastAndUpperCaseIsFirst() {
        assertTrue(policy.accepts("Aaaaaaaaaaa1", "bob"));
    }

    @Test
    void acceptsWhenUpperCaseIsLastAndDigitIsFirst() {
        assertTrue(policy.accepts("1aaaaaaaaaaA", "bob"));
    }

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(policy.accepts("Xxxxxbob1xxxx", "bob"));
    }

    @Test
    void acceptsPasswordNotContainingUserName() {
        assertTrue(policy.accepts("Xxxxxxxxxxx1", "bob"));
    }

    // Erwartungen nur aus dem Code abgelesen (Beschreibung schweigt)

    @Tag("ist-verhalten")
    @Test
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, "bob"));
    }

    @Tag("ist-verhalten")
    @Test
    void nullUserNameIsIgnored() {
        assertTrue(policy.accepts("Abcdefghij1k", null));
    }

    @Tag("ist-verhalten")
    @Test
    void emptyUserNameIsIgnored() {
        assertTrue(policy.accepts("Abcdefghij1k", ""));
    }

    @Tag("ist-verhalten")
    @Test
    void userNameCheckIgnoresCaseOfPassword() {
        assertFalse(policy.accepts("Zzzzzzzz1ALICE", "alice"));
    }

    @Tag("ist-verhalten")
    @Test
    void userNameCheckIgnoresCaseOfUserName() {
        assertFalse(policy.accepts("Zzzzzzzz1alice", "ALICE"));
    }
}

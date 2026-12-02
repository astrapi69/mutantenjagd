package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Tests fuer {@link PasswordPolicy}.
 * <p>
 * Zur Klasse existiert keine Beschreibung (kein Javadoc, keine Doku im Projekt).
 * Saemtliche Erwartungen sind daher aus dem Code abgelesen und jeder Test traegt
 * {@code @Tag("ist-verhalten")}. Die Tests sichern das Ist-Verhalten, nicht eine
 * bestaetigte Anforderung.
 */
class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    @Tag("ist-verhalten")
    void lehntNullPasswortAb() {
        assertFalse(policy.accepts(null, null));
        assertFalse(policy.accepts(null, "max"));
    }

    @Test
    @Tag("ist-verhalten")
    void akzeptiertPasswortMitGenauElfZeichen() {
        assertTrue(policy.accepts("Abcdefghij1", null));
    }

    @Test
    @Tag("ist-verhalten")
    void lehntPasswortMitZehnZeichenAb() {
        assertFalse(policy.accepts("Abcdefghi1", null));
    }

    @Test
    @Tag("ist-verhalten")
    void lehntLeeresPasswortAb() {
        assertFalse(policy.accepts("", null));
    }

    @Test
    @Tag("ist-verhalten")
    void lehntPasswortOhneZifferAb() {
        assertFalse(policy.accepts("Abcdefghijk", null));
    }

    @Test
    @Tag("ist-verhalten")
    void lehntPasswortOhneGrossbuchstabenAb() {
        assertFalse(policy.accepts("abcdefghij1", null));
    }

    @Test
    @Tag("ist-verhalten")
    void erkenntZifferUndGrossbuchstabenAuchAmLetztenZeichen() {
        assertTrue(policy.accepts("1bcdefghijA", null));
        assertTrue(policy.accepts("Abcdefghij1", null));
    }

    @Test
    @Tag("ist-verhalten")
    void akzeptiertBeiLeeremBenutzernamen() {
        assertTrue(policy.accepts("Abcdefghij1", ""));
    }

    @Test
    @Tag("ist-verhalten")
    void akzeptiertWennBenutzernameNichtEnthalten() {
        assertTrue(policy.accepts("Abcdefghij1", "max"));
    }

    @Test
    @Tag("ist-verhalten")
    void lehntAbWennBenutzernameEnthalten() {
        assertFalse(policy.accepts("Xmaxdefghij1", "max"));
    }

    @Test
    @Tag("ist-verhalten")
    void vergleichtBenutzernameOhneBeachtungDerGrossKleinschreibung() {
        assertFalse(policy.accepts("XMAXdefghij1", "max"));
        assertFalse(policy.accepts("Xmaxdefghij1", "MAX"));
    }
}

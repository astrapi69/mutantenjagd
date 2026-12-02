package io.github.astrapi69.mutantenjagd.experiment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Open point of chapter 3, second design: this test passes only if
 * {@link AStateSetterTest} ran before it in the same JVM. It calls
 * {@code Notifier.message} and checks nothing about it.
 */
class BStateUserTest {

    @Test
    void buildsAMessage() {
        new Notifier().message(5);
        assertEquals("de", Shared.language);
    }
}

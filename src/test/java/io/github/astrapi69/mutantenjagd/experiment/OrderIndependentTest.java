package io.github.astrapi69.mutantenjagd.experiment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Open point of chapter 3, the control: the same test as in
 * {@link OrderDependentTest}, but it sets the state it needs itself. It
 * still checks nothing about what {@code Notifier.message} returns.
 */
class OrderIndependentTest {

    @BeforeEach
    void setTheLanguage() {
        Shared.language = "de";
    }

    @Test
    void buildsAMessage() {
        new Notifier().message(5);
        assertEquals("de", Shared.language);
    }
}

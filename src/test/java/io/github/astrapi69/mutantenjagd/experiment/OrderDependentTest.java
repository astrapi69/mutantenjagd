package io.github.astrapi69.mutantenjagd.experiment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

/**
 * Open point of chapter 3: the second test passes only after the first one
 * has run. It calls {@code Notifier.message} and checks nothing about it.
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class OrderDependentTest {

    @Test
    @Order(1)
    void setsTheLanguage() {
        Shared.language = "de";
        assertEquals("de", Shared.language);
    }

    @Test
    @Order(2)
    void buildsAMessage() {
        new Notifier().message(5);
        assertEquals("de", Shared.language);
    }
}

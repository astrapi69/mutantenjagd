package io.github.astrapi69.mutantenjagd.experiment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Open point of chapter 3, second design: the state is set in one test
 * class and expected in another one, {@link BStateUserTest}. The names
 * put this class first in alphabetical order.
 */
class AStateSetterTest {

    @Test
    void setsTheLanguage() {
        Shared.language = "de";
        assertEquals("de", Shared.language);
    }
}

package io.github.astrapi69.mutantenjagd.experiment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** Open point of chapter 5: tests for the behaviour only. */
class LabelTest {

    @Test
    void shoutsAboveFive() {
        assertEquals("ACHTUNG!", new Label("Achtung", 6).shout());
    }

    @Test
    void staysQuietAtFive() {
        assertEquals("Hinweis", new Label("Hinweis", 5).shout());
    }
}

package io.github.astrapi69.mutantenjagd.experiment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** History experiment, scenario "earlier timeout". */
class CountdownTest {

    private final Countdown countdown = new Countdown();

    @Test
    void countsThreeSteps() {
        assertEquals(3, countdown.steps(3));
    }

    @Test
    void zeroNeedsNoStep() {
        assertEquals(0, countdown.steps(0));
    }
}

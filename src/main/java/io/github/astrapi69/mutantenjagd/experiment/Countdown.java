package io.github.astrapi69.mutantenjagd.experiment;

/**
 * History experiment, scenario "earlier timeout" (taken from experiment/hypotheses, H6): a loop whose counter mutant does not terminate. With
 * "i - 1" changed to "i + 1" a long counter never reaches zero in any
 * realistic time.
 */
public class Countdown {

    public int steps(long start) {
        int steps = 0;
        long i = start;
        while (i > 0) {
            i = i - 1;
            steps = steps + 1;
        }
        return steps;
    }
}

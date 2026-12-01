package io.github.astrapi69.mutantenjagd.experiment;

/**
 * History experiment, scenario "production dependency moved". The value is returned
 * by a method on purpose: javac copies a static final int of another class into the
 * class that uses it, and Fee would then change with this class.
 */
public final class Thresholds {

    private Thresholds() {
    }

    public static int freeFrom() {
        return 100;
    }
}

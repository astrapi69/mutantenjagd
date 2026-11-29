package io.github.astrapi69.mutantenjagd.experiment;

/**
 * Experiment H2: boolean methods whose compiled form ends on a different
 * constant. The question is which return mutant the filter FRETEQUIV removes.
 */
public class ReturnShapes {

    /** Same shape as AgeCheck: a comparison returned directly. */
    public boolean isLess(int a, int b) {
        return a < b;
    }

    /** The two outcomes in source order false, true. */
    public boolean isAdultFalseFirst(int age) {
        return age < 18 ? false : true;
    }

    /** The two outcomes in source order true, false. */
    public boolean isAdultTrueFirst(int age) {
        return age >= 18 ? true : false;
    }
}

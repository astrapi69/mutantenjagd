package io.github.astrapi69.mutantenjagd.environment;

/** Right versions experiment: a rate that depends on a system property the build sets. */
public class TaxOffice {

    public int vatPercent() {
        if ("DE".equals(System.getProperty("mutantenjagd.country"))) {
            return 19;
        }
        return 0;
    }
}

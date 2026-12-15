package io.github.astrapi69.mutantenjagd.environment;

/** Right versions experiment: the same rate, with the country handed in. */
public class TaxOffice {

    private final String country;

    public TaxOffice(String country) {
        this.country = country;
    }

    public int vatPercent() {
        if ("DE".equals(country)) {
            return 19;
        }
        return 0;
    }
}

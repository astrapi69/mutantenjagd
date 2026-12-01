package io.github.astrapi69.mutantenjagd.legacy;

/** Chapter 9 experiment: the one class of the legacy package with a test that pins its result. */
public class Vat {

    public int vat(int net) {
        return net * 19 / 100;
    }
}

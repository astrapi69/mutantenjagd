package io.github.astrapi69.mutantenjagd.experiment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

/** Experiment H10: empty list, one element, several elements. */
class ListSumTest {

    private final ListSum listSum = new ListSum();

    @Test
    void emptyListSumsToZero() {
        assertEquals(0, listSum.sum(List.of()));
    }

    @Test
    void singleElement() {
        assertEquals(5, listSum.sum(List.of(5)));
    }

    @Test
    void severalElements() {
        assertEquals(6, listSum.sum(List.of(1, 2, 3)));
    }
}

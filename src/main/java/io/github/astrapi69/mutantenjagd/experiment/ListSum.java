package io.github.astrapi69.mutantenjagd.experiment;

import java.util.List;

/** Experiment H10: the example sum from chapter 3, with the redundant shortcut. */
public class ListSum {

    public int sum(List<Integer> values) {
        if (values.isEmpty()) {
            return 0;
        }
        int total = 0;
        for (int value : values) {
            total += value;
        }
        return total;
    }
}

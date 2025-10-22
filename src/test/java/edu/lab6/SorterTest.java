package edu.lab6;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SorterTest {

    private final Sorter sorter = new Sorter();

    @Test
    void testAscendingSort() {
        int[] input = {3, 1, 2};
        int[] expected = {1, 2, 3};
        assertArrayEquals(expected, sorter.sort(input));
    }

    @Test
    void testEmptyArray() {
        int[] input = {};
        assertArrayEquals(new int[]{}, sorter.sort(input));
    }

    @Test
    void testNullInput() {
        assertThrows(IllegalArgumentException.class, () -> sorter.sort(null));
    }
}
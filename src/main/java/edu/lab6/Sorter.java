package edu.lab6;

import java.util.Arrays;

public class Sorter {
    public int[] sort(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }
        int[] copy = Arrays.copyOf(numbers, numbers.length);
        Arrays.sort(copy);
        return copy;
    }
}
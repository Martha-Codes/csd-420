package com.guzman.csd420;

import java.util.Arrays;
import java.util.Comparator;

/**
 * CSD-420 Module 6 Programming Assignment
 * Author: Martha Guzman
 *
 * Demonstrates two generic bubble sort methods:
 * one using Comparable and one using Comparator.
 */
public class Guzman_Mod6_CSD420 {

    /**
     * Sorts an array using the natural ordering
     * defined by Comparable.
     *
     * @param <T> the element type
     * @param array the array to sort
     */
    public static <T extends Comparable<? super T>>
            void bubbleSort(T[] array) {

        for (int i = 0; i < array.length - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < array.length - 1 - i; j++) {

                if (array[j].compareTo(array[j + 1]) > 0) {
                    T temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swapped = true;
                }
            }

            // Stop early if the array is sorted.
            if (!swapped) {
                break;
            }
        }
    }

    /**
     * Sorts an array using a custom Comparator.
     *
     * @param <T> the element type
     * @param array the array to sort
     * @param comparator the comparison rule
     */
    public static <T> void bubbleSort(
            T[] array, Comparator<? super T> comparator) {

        for (int i = 0; i < array.length - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < array.length - 1 - i; j++) {

                if (comparator.compare(
                        array[j], array[j + 1]) > 0) {

                    T temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }
    }

    /**
     * Checks whether actual output matches expected output.
     */
    private static <T> void test(
            String name, T[] actual, T[] expected) {

        boolean passed = Arrays.equals(actual, expected);

        System.out.println(name + ": "
                + (passed ? "PASS" : "FAIL"));

        if (!passed) {
            System.out.println("Expected: "
                    + Arrays.toString(expected));
            System.out.println("Actual: "
                    + Arrays.toString(actual));
            throw new AssertionError(name + " failed");
        }
    }

    public static void main(String[] args) {

        // Test 1: Comparable sorts numbers ascending.
        Integer[] numbers = {50, 10, 40, 20, 30};
        bubbleSort(numbers);
        test("Comparable Integer Test", numbers,
                new Integer[]{10, 20, 30, 40, 50});

        // Test 2: Comparable sorts strings.
        String[] names = {"Maria", "Alex", "John"};
        bubbleSort(names);
        test("Comparable String Test", names,
                new String[]{"Alex", "John", "Maria"});

        // Test 3: Comparator sorts numbers descending.
        Integer[] amounts = {350, 150, 500, 250};
        bubbleSort(amounts, Comparator.reverseOrder());
        test("Comparator Descending Test", amounts,
                new Integer[]{500, 350, 250, 150});

        // Test 4: Comparator sorts strings by length.
        String[] tasks = {"Payroll", "Tax", "Bookkeeping"};
        bubbleSort(tasks, Comparator.comparingInt(String::length));
        test("Comparator Length Test", tasks,
                new String[]{"Tax", "Payroll", "Bookkeeping"});

        // Test 5: Handle duplicate values.
        Integer[] duplicates = {4, 2, 4, 1, 2};
        bubbleSort(duplicates);
        test("Duplicate Values Test", duplicates,
                new Integer[]{1, 2, 2, 4, 4});

        // Test 6: Handle an empty array.
        Integer[] empty = {};
        bubbleSort(empty);
        test("Empty Array Test", empty, new Integer[]{});

        System.out.println("\nAll 6 tests passed!");
    }
}
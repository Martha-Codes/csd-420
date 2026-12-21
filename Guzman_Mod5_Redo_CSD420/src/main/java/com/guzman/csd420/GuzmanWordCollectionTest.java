
package com.guzman.csd420;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.NavigableSet;

/**
 * CSD-420 Module 11.3 Makeup Assignment
 * Redo of Module 5.2 - Word Collections.
 *
 * Tests file reading, duplicate removal,
 * ascending sorting, and descending sorting.
 *
 * @author Martha Guzman
 */
public class GuzmanWordCollectionTest {

    public static void main(String[] args) {

        int passed = 0;
        int total = 4;

        try {
            // Read the words using the main program.
            NavigableSet<String> words =
                    Guzman_Mod5_Redo_CSD420.readWords();

            // Test 1: Confirm the file was read successfully.
            if (!words.isEmpty()) {
                System.out.println("PASS: Text file read successfully");
                passed++;
            } else {
                System.out.println("FAIL: Text file is empty");
            }

            // Test 2: Confirm duplicate words were removed.
            if (words.size() == 12) {
                System.out.println("PASS: Duplicate words removed");
                passed++;
            } else {
                System.out.println("FAIL: Unexpected number of unique words");
            }

            // Test 3: Verify ascending alphabetical order.
            List<String> ascending = new ArrayList<>(words);

            if (ascending.equals(Arrays.asList(
                    "apple", "banana", "blueberry", "cherry",
                    "grape", "kiwi", "mango", "orange",
                    "peach", "pineapple", "strawberry", "watermelon"))) {
                System.out.println("PASS: Ascending order correct");
                passed++;
            } else {
                System.out.println("FAIL: Ascending order incorrect");
            }

            // Test 4: Verify descending alphabetical order.
            List<String> descending =
                    new ArrayList<>(words.descendingSet());

            List<String> expectedDescending =
                    new ArrayList<>(ascending);
            java.util.Collections.reverse(expectedDescending);

            if (descending.equals(expectedDescending)) {
                System.out.println("PASS: Descending order correct");
                passed++;
            } else {
                System.out.println("FAIL: Descending order incorrect");
            }

        } catch (IOException e) {
            System.out.println("FAIL: Could not read text file: "
                    + e.getMessage());
        }

        System.out.println("\nTests passed: " + passed + "/" + total);
    }
}


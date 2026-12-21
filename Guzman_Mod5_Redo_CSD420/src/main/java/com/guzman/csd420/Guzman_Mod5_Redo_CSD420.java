
package com.guzman.csd420;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.NavigableSet;
import java.util.TreeSet;

/**
 * CSD-420 Module 5.2 Programming Assignment
 * Redo submitted for Module 11.3.
 *
 * Reads words from a text file, removes duplicates,
 * and displays the words in ascending and descending order.
 *
 * @author Martha Guzman
 */
public class Guzman_Mod5_Redo_CSD420 {

    /**
     * Reads the words from the required text file.
     *
     * @return a sorted collection of unique words
     * @throws IOException if the file cannot be read
     */
    public static NavigableSet<String> readWords() throws IOException {

        // The file is referenced directly, not through command-line arguments.
        Path filePath = Path.of("collection_of_words.txt");

        TreeSet<String> words = new TreeSet<>();

        for (String line : Files.readAllLines(filePath)) {
            // Split each line in case it contains multiple words.
            Arrays.stream(line.trim().split("\\s+"))
                    .filter(word -> !word.isEmpty())
                    .map(String::toLowerCase)
                    .forEach(words::add);
        }

        return words;
    }

    /**
     * Displays unique words in both alphabetical orders.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {

        try {
            NavigableSet<String> words = readWords();

            System.out.println("=== UNIQUE WORDS: ASCENDING ORDER ===");
            for (String word : words) {
                System.out.println(word);
            }

            System.out.println("\n=== UNIQUE WORDS: DESCENDING ORDER ===");
            for (String word : words.descendingSet()) {
                System.out.println(word);
            }

            System.out.println("\nTotal unique words: " + words.size());

        } catch (IOException e) {
            System.err.println("Unable to read collection_of_words.txt: "
                    + e.getMessage());
        }
    }
}


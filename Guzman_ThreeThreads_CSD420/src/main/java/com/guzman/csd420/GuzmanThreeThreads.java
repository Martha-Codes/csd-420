
package com.guzman.csd420;

import java.awt.BorderLayout;
import java.awt.Font;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

/**
 * CSD-420 - Three Threads Assignment
 *
 * Creates three threads that generate random letters,
 * numbers, and special characters.
 * Each thread generates 10,000 characters.
 * The characters are displayed together as they are generated.
 *
 * @author Martha Guzman
 */
public class GuzmanThreeThreads extends JFrame {

    private static final int CHARACTERS_PER_THREAD = 10000;
    private static final String SYMBOLS = "!@#$%&*^";

    private final JTextArea textArea = new JTextArea();
    private final JLabel statusLabel = new JLabel("Generating characters...");

    private final AtomicInteger letterCount = new AtomicInteger();
    private final AtomicInteger digitCount = new AtomicInteger();
    private final AtomicInteger symbolCount = new AtomicInteger();

    /**
     * Sets up the window and starts all three threads.
     */
    public GuzmanThreeThreads() {
        setTitle("Guzman - Three Threads");
        setSize(850, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        textArea.setEditable(false);
        textArea.setLineWrap(true);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

        add(new JScrollPane(textArea), BorderLayout.CENTER);
        add(statusLabel, BorderLayout.SOUTH);

        setVisible(true);
        startThreads();
    }

    /**
     * Creates and starts the three worker threads.
     */
    private void startThreads() {

        Thread letters = new Thread(() -> {
            for (int i = 0; i < CHARACTERS_PER_THREAD; i++) {
                char c = (char) ('a'
                        + ThreadLocalRandom.current().nextInt(26));
                displayCharacter(c, letterCount);
            }
        }, "Letters Thread");

        Thread digits = new Thread(() -> {
            for (int i = 0; i < CHARACTERS_PER_THREAD; i++) {
                char c = (char) ('0'
                        + ThreadLocalRandom.current().nextInt(10));
                displayCharacter(c, digitCount);
            }
        }, "Digits Thread");

        Thread symbols = new Thread(() -> {
            for (int i = 0; i < CHARACTERS_PER_THREAD; i++) {
                char c = SYMBOLS.charAt(
                        ThreadLocalRandom.current().nextInt(SYMBOLS.length()));
                displayCharacter(c, symbolCount);
            }
        }, "Symbols Thread");

        letters.start();
        digits.start();
        symbols.start();
    }

    /**
     * Adds each character to the shared text area safely.
     *
     * @param character the randomly generated character
     * @param counter the counter for that character type
     */
    private void displayCharacter(char character, AtomicInteger counter) {

        SwingUtilities.invokeLater(() -> {
            textArea.append(String.valueOf(character));
            counter.incrementAndGet();

            int letters = letterCount.get();
            int digits = digitCount.get();
            int symbols = symbolCount.get();

            statusLabel.setText(
                    "Letters: " + letters
                    + " | Digits: " + digits
                    + " | Symbols: " + symbols
                    + " | Total: " + (letters + digits + symbols)
            );
        });
    }

    /**
     * Launches the GUI on the Swing event dispatch thread.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(GuzmanThreeThreads::new);
    }
}


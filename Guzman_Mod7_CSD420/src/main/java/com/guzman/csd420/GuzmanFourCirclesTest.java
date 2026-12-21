
package com.guzman.csd420;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import javafx.scene.shape.Circle;

/**
 * CSD-420 Module 7.2
 * Tests the circle configuration and external CSS stylesheet.
 *
 * @author Martha Guzman
 */
public class GuzmanFourCirclesTest {

    public static void main(String[] args) {
        int passed = 0;
        int total = 4;

        // Test 1: Confirm the external CSS file exists.
        try (InputStream stream = GuzmanFourCirclesTest.class
                .getResourceAsStream("/com/guzman/csd420/mystyle.css")) {

            if (stream == null) {
                throw new AssertionError("CSS file was not found.");
            }

            String css = new String(
                    stream.readAllBytes(), StandardCharsets.UTF_8);

            // Test 2: Check the white circle CSS class.
            if (css.contains(".plaincircle")
                    && css.contains("-fx-fill: white")
                    && css.contains("-fx-stroke: black")) {
                System.out.println("PASS: White circle CSS class");
                passed++;
            } else {
                System.out.println("FAIL: White circle CSS class");
            }

            // Test 3: Check the red circle ID.
            if (css.contains("#redcircle")
                    && css.contains("-fx-fill: red")) {
                System.out.println("PASS: Red circle CSS ID");
                passed++;
            } else {
                System.out.println("FAIL: Red circle CSS ID");
            }

            // Test 4: Check the green circle ID.
            if (css.contains("#greencircle")
                    && css.contains("-fx-fill: green")) {
                System.out.println("PASS: Green circle CSS ID");
                passed++;
            } else {
                System.out.println("FAIL: Green circle CSS ID");
            }

            // Check that JavaFX Circle objects can be created.
            Circle testCircle = new Circle(45);
            if (testCircle.getRadius() == 45) {
                System.out.println("PASS: JavaFX circle creation");
                passed++;
            } else {
                System.out.println("FAIL: JavaFX circle creation");
            }

        } catch (Exception e) {
            System.out.println("FAIL: " + e.getMessage());
        }

        System.out.println("\nTests passed: " + passed + "/" + total);
    }
}

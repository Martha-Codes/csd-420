
package com.guzman.csd420;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

/**
 * CSD-420 Module 7.2 Programming Assignment
 *
 * Displays four circles using an external CSS stylesheet.
 * The stylesheet defines a class for white circles with
 * black outlines and IDs for red and green circles.
 *
 * @author Martha Guzman
 */
public class GuzmanFourCircles extends Application {

    /**
     * Creates a circle with the plaincircle CSS class.
     *
     * @return a circle styled using the CSS class
     */
    private Circle createPlainCircle() {
        Circle circle = new Circle(45);
        circle.getStyleClass().add("plaincircle");
        return circle;
    }

    /**
     * Sets up the JavaFX window and applies the CSS styles.
     *
     * @param stage the main application window
     */
    @Override
    public void start(Stage stage) {

        // Create four circles.
        Circle circle1 = createPlainCircle();
        Circle circle2 = createPlainCircle();
        Circle circle3 = createPlainCircle();
        Circle circle4 = createPlainCircle();

        // Apply IDs to two circles for their colors.
        circle2.setId("redcircle");
        circle3.setId("greencircle");

        // Place the circles next to each other.
        HBox circles = new HBox(20);
        circles.getChildren().addAll(
                new StackPane(circle1),
                new StackPane(circle2),
                new StackPane(circle3),
                new StackPane(circle4)
        );

        circles.setStyle("-fx-padding: 30;");

        Scene scene = new Scene(circles, 500, 160);

        // Load the external CSS file.
        String css = getClass()
                .getResource("/com/guzman/csd420/mystyle.css")
                .toExternalForm();

        scene.getStylesheets().add(css);

        stage.setTitle("Guzman - Module 7 Four Circles");
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Launches the JavaFX application.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
}


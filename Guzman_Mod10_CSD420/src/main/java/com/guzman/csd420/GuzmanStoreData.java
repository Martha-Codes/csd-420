
package com.guzman.csd420;

import java.awt.GridLayout;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/**
 * CSD-420 Module 10.2
 * Displays and updates fan records using JDBC and MySQL.
 *
 * @author Martha Guzman
 */
public class GuzmanStoreData {

    private static final String URL =
            "jdbc:mysql://localhost:3306/databasedb";
    private static final String USER = "student1";
    private static final String PASSWORD = "pass";

    private JTextField idField;
    private JTextField firstNameField;
    private JTextField lastNameField;
    private JTextField teamField;

    private int displayedId = -1;

    /**
     * Creates the GUI for displaying and updating fan data.
     */
    public void storeData() {

        JFrame frame = new JFrame("Fan Database - Guzman");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));

        idField = new JTextField();
        firstNameField = new JTextField();
        lastNameField = new JTextField();
        teamField = new JTextField();

        JButton displayButton = new JButton("Display");
        JButton updateButton = new JButton("Update");

        panel.add(new JLabel("Fan ID:"));
        panel.add(idField);

        panel.add(new JLabel("First Name:"));
        panel.add(firstNameField);

        panel.add(new JLabel("Last Name:"));
        panel.add(lastNameField);

        panel.add(new JLabel("Favorite Team:"));
        panel.add(teamField);

        panel.add(displayButton);
        panel.add(updateButton);

        displayButton.addActionListener(e -> displayFan());
        updateButton.addActionListener(e -> updateFan());

        frame.add(panel);
        frame.setSize(450, 250);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    /**
     * Retrieves a fan record by ID.
     */
    private void displayFan() {

        int id;

        try {
            id = Integer.parseInt(idField.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
                    "Please enter a valid numeric ID.");
            return;
        }

        String sql = "SELECT firstname, lastname, favoriteteam "
                + "FROM fans WHERE ID = ?";

        try (Connection conn = DriverManager.getConnection(
                URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                    firstNameField.setText(rs.getString("firstname"));
                    lastNameField.setText(rs.getString("lastname"));
                    teamField.setText(rs.getString("favoriteteam"));
                    displayedId = id;
                } else {
                    displayedId = -1;
                    firstNameField.setText("");
                    lastNameField.setText("");
                    teamField.setText("");

                    JOptionPane.showMessageDialog(null,
                            "No fan found with that ID.");
                }
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Database error: " + e.getMessage());
        }
    }

    /**
     * Updates the currently displayed fan record.
     */
    private void updateFan() {

        if (displayedId == -1) {
            JOptionPane.showMessageDialog(null,
                    "Please display a fan record first.");
            return;
        }

        String firstName = firstNameField.getText().trim();
        String lastName = lastNameField.getText().trim();
        String team = teamField.getText().trim();

        if (firstName.isEmpty() || lastName.isEmpty()
                || team.isEmpty()
                || firstName.length() > 25
                || lastName.length() > 25
                || team.length() > 25) {

            JOptionPane.showMessageDialog(null,
                    "All fields are required and must "
                    + "contain 25 characters or fewer.");
            return;
        }

        String sql = "UPDATE fans SET firstname = ?, "
                + "lastname = ?, favoriteteam = ? WHERE ID = ?";

        try (Connection conn = DriverManager.getConnection(
                URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, firstName);
            stmt.setString(2, lastName);
            stmt.setString(3, team);
            stmt.setInt(4, displayedId);

            int rows = stmt.executeUpdate();

            if (rows > 0) {
                JOptionPane.showMessageDialog(null,
                        "Fan record updated successfully!");
            } else {
                JOptionPane.showMessageDialog(null,
                        "No record was updated.");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Database error: " + e.getMessage());
        }
    }

    /**
     * Launches the fan database application.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new GuzmanStoreData().storeData());
    }
}

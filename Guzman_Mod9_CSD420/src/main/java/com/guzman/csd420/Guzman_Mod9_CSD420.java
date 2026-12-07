package com.guzman.csd420;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Guzman_Mod9_CSD420 {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/databasedb";
        String username = "student1";
        String password = "pass";

        System.out.println("CSD-420 Module 9 - MySQL Connection Test");
        System.out.println("--------------------------------------");

        try (Connection connection =
                DriverManager.getConnection(url, username, password)) {

            System.out.println("Database connection successful!");
            System.out.println("Connected to: " + connection.getCatalog());
            System.out.println("User: " + username);
            System.out.println("MySQL Version: "
                    + connection.getMetaData().getDatabaseProductVersion());

        } catch (SQLException e) {
            System.out.println("Database connection failed!");
            System.out.println("Error: " + e.getMessage());
        }
    }
}
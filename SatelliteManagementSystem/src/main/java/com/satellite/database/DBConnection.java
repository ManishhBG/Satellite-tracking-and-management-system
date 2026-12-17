package com.satellite.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/satellite_tracking";

    private static final String USER = "root";

    private static final String PASSWORD = "MANISHGOUD07";

    public static Connection getConnection() throws SQLException {

        return DriverManager.getConnection(URL, USER, PASSWORD);

    }

    public static void main(String[] args) {

        try (Connection connection = getConnection()) {

            System.out.println("================================");
            System.out.println("SATELLITE MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("Database Connected Successfully!");
            System.out.println("Connection: " + connection);

        } catch (SQLException e) {

            System.out.println("Database Connection Failed!");
            e.printStackTrace();

        }

    }
}
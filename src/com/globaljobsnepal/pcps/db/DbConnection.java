package com.globaljobsnepal.pcps.db;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 * DbConnection is a utility class that provides a connection
 * to the PostgreSQL database using JDBC DriverManager.
 */
public class DbConnection {

    /**
     * Establishes and returns a connection to the PostgreSQL database.
     * Loads the PostgreSQL JDBC driver, then connects using
     * the database URL, username, and password.
     *
     * @return Connection object connected to student_management database
     * @throws Exception if driver not found or connection fails
     */
    public static Connection getConnection() throws Exception {

        // Load the PostgreSQL JDBC driver class
        Class.forName("org.postgresql.Driver");

        // Database connection URL for local PostgreSQL server
        String url = "jdbc:postgresql://localhost:5432/student_management";
        // Database credentials
        String username = "postgres";
        String password = "password";
        // Return a connection using DriverManager
        return DriverManager.getConnection(url, username, password);
    }
}

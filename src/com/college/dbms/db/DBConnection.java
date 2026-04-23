package com.college.dbms.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Central place for creating database connections.
 * Update values through environment variables or JVM properties:
 * DB_URL, DB_USER, DB_PASSWORD.
 */
public final class DBConnection {
    private static final String DEFAULT_DB_URL =
        "jdbc:mysql://localhost:3306/CollegeDB?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String DEFAULT_DB_USER = "root";
    private static final String DEFAULT_DB_PASSWORD = "";

    private DBConnection() {
    }

    public static Connection getConnection() throws SQLException {
        String dbUrl = getSetting("DB_URL", DEFAULT_DB_URL);
        String dbUser = getSetting("DB_USER", DEFAULT_DB_USER);
        String dbPassword = getSetting("DB_PASSWORD", DEFAULT_DB_PASSWORD);

        return DriverManager.getConnection(dbUrl, dbUser, dbPassword);
    }

    private static String getSetting(String key, String fallback) {
        String value = System.getProperty(key);
        if (value == null || value.trim().isEmpty()) {
            value = System.getenv(key);
        }
        if (value == null || value.trim().isEmpty()) {
            return fallback;
        }
        return value.trim();
    }
}

package com.library.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    public static Connection getConnection() throws SQLException {
        String url = DatabaseConfig.getProperty("db.url");
        String user = DatabaseConfig.getProperty("db.username");
        String pass = DatabaseConfig.getProperty("db.password");
        return DriverManager.getConnection(url, user, pass);
    }
}

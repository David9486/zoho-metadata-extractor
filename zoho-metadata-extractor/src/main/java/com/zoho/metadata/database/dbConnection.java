package com.zoho.metadata.database;

import com.zoho.metadata.AppConfig;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class dbConnection {

    private static final String URL = AppConfig.get("DB_URL");
    private static final String USER = AppConfig.get("DB_USER");
    private static final String PASSWORD = AppConfig.get("DB_PASSWORD");

    public static Connection getConnection() throws SQLException {

        return DriverManager.getConnection(URL,USER,PASSWORD);

    }

}

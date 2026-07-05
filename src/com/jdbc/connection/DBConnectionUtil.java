package com.jdbc.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnectionUtil {

    private static final String URL = "jdbc:mysql://localhost:3306/studentdb";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "sathish9846";

    private static Connection con = null;

    private DBConnectionUtil() {

    }

    public static Connection getConnection() throws SQLException {

        if (con == null || con.isClosed()) {
            con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
        }

        return con;
    }
}
package com.bank;
import java.sql.*;
public class DB {
    // UPDATE these to match your MySQL setup
    private static final String URL = "jdbc:mysql://localhost:3306/bankdb?serverTimezone=UTC";
    private static final String USER = "bankuser";
    private static final String PASS = "bankpass";

    static {
        try {
            // load driver (optional with modern drivers)
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}

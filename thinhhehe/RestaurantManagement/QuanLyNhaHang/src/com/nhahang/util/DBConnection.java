package com.nhahang.util;

import java.sql.*;

public class DBConnection {
    private static String URL = "jdbc:mysql://localhost:3306/QuanLyNhaHang";
    private static String USER = "root";
    private static String PASS = "123456";

    public static Connection getConnection() throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
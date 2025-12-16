package com.ibss.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {

    private static final String URL =
        "jdbc:sqlserver://192.168.11.219:1433;databaseName=FreshersCheck;encrypt=false;trustServerCertificate=true";

    private static final String USER = "freshertraining";          // 🔴 CHANGE
    private static final String PASS = "FrEsherP@ssw0rd";    // 🔴 CHANGE

    public static Connection getConnection() {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
}

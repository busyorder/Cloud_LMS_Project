package com.cloudlms.dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnector {

    private static final String URL =
        "jdbc:mysql://database-1.cm9ikusy84i5.us-east-1.rds.amazonaws.com:3306/cloudlms" +
        "?useSSL=false" +
        "&allowPublicKeyRetrieval=true" +
        "&serverTimezone=UTC" +
        "&autoReconnect=true";

    private static final String USER = "admin";
    private static final String PASS = "krithi10";

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Connecting to AWS RDS...");
            Connection con = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("🎉 AWS RDS Connected Successfully!");
            return con;
        } catch (Exception e) {
            System.out.println("❌ DATABASE CONNECTION FAILED");
            e.printStackTrace();
            return null;
        }
    }
}

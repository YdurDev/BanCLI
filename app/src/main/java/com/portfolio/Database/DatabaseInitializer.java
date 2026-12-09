package com.portfolio.Database;

import java.sql.*;

public class DatabaseInitializer {
    //-------------------------User Table

    public void createUserTable(){
        String sql = "CREATE TABLE IF NOT EXISTS users (" +
            "username VARCHAR(255) PRIMARY KEY, " +
            "password VARCHAR(255) NOT NULL" +
            ");";

        try (Connection conn = ConnectionFactory.getAutoCommitConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("User table created successfully.");
        } catch (SQLException e) {
            System.out.println("Error creating user table: " + e.getMessage());
        }
    }

    
    //------------------------------Accounts Table
    public void createAccountTable() {
        String sql = "CREATE TABLE IF NOT EXISTS accounts (" +
                "id INTEGER PRIMARY KEY AUTO INCREMENT, " +
                "user_name VARCHAR(255) NOT NULL, " +
                "account_type VARCHAR(255) NOT NULL, " +
                "balance BigDecimal(10, 2) DEFAULT 0.00, " +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                "FOREIGN KEY (user_name) REFERENCES users(username)" +
                ");";

        try (Connection conn = ConnectionFactory.getAutoCommitConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Account table created successfully.");
        } catch (SQLException e) {
            System.out.println("Error creating account table: " + e.getMessage());
        }
    }


     //------------------------------Default Admin Account
    public void createAdminUser() {
    String sql = "INSERT OR IGNORE INTO users (username, password) VALUES ('admin', 'admin')";

    try (Connection conn = ConnectionFactory.getAutoCommitConnection();
         Statement stmt = conn.createStatement()) {
        stmt.executeUpdate(sql);
        System.out.println("Admin user ready.");
    } catch (SQLException e) {
        throw new RuntimeException("Error creating admin user", e);
    }
}
    
}

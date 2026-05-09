package com.school.database;

import java.sql.*;

public class DatabaseManager {

    public static void createTables() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        Statement stmt = conn.createStatement();

        // Create Equipment table
        String equipmentTable = "CREATE TABLE IF NOT EXISTS equipment (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT NOT NULL, " +
                "category TEXT NOT NULL, " +
                "quantity INTEGER NOT NULL, " +
                "available_quantity INTEGER NOT NULL, " +
                "description TEXT, " +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP " +
                ")";
        stmt.execute(equipmentTable);

        // Create Users table
        String usersTable = "CREATE TABLE IF NOT EXISTS users (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "username TEXT UNIQUE NOT NULL, " +
                "password TEXT NOT NULL, " +
                "email TEXT UNIQUE, " +
                "role TEXT DEFAULT 'user', " +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP " +
                ")";
        stmt.execute(usersTable);

        // Create Lending Records table
        String lendingTable = "CREATE TABLE IF NOT EXISTS lending_records (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "equipment_id INTEGER NOT NULL, " +
                "user_id INTEGER NOT NULL, " +
                "lend_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                "return_date TIMESTAMP, " +
                "status TEXT DEFAULT 'active', " +
                "notes TEXT, " +
                "FOREIGN KEY (equipment_id) REFERENCES equipment(id), " +
                "FOREIGN KEY (user_id) REFERENCES users(id) " +
                ")";
        stmt.execute(lendingTable);

        stmt.close();
    }

    public static void executeQuery(String query) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        Statement stmt = conn.createStatement();
        stmt.execute(query);
        stmt.close();
    }

    public static ResultSet executeSelectQuery(String query) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        Statement stmt = conn.createStatement();
        return stmt.executeQuery(query);
    }
}
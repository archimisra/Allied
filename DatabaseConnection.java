package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {
    private static final String URL = "jdbc:sqlite:allied.db";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void initializeDatabase() {
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            // Users table
            stmt.execute("CREATE TABLE IF NOT EXISTS users (id INTEGER PRIMARY KEY AUTOINCREMENT, username TEXT, role TEXT);");
            // Beds table
            stmt.execute("CREATE TABLE IF NOT EXISTS beds (id INTEGER PRIMARY KEY AUTOINCREMENT, hospital_name TEXT, location TEXT, available_icu INTEGER, distance_km REAL);");
            // Blood Requests table
            stmt.execute("CREATE TABLE IF NOT EXISTS blood_requests (id INTEGER PRIMARY KEY AUTOINCREMENT, patient_name TEXT, blood_group TEXT, units INTEGER, hospital TEXT);");
            // Medicines table
            stmt.execute("CREATE TABLE IF NOT EXISTS medicines (id INTEGER PRIMARY KEY AUTOINCREMENT, medicine_name TEXT, expiry_date TEXT, status TEXT);");
            
            System.out.println("[Database] All Allied tables initialized successfully.");
        } catch (SQLException e) {
            System.out.println("[DB Error] " + e.getMessage());
        }
    }
}
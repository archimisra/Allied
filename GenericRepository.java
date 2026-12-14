package dao;

import db.DatabaseConnection;
import model.Bed;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GenericRepository {

    // CREATE / INSERT using PreparedStatement
    public void addBed(Bed bed) {
        String sql = "INSERT INTO beds (hospital_name, location, available_icu, distance_km) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            // Parameter binding
            pstmt.setString(1, bed.getHospitalName());
            pstmt.setString(2, bed.getLocation());
            pstmt.setInt(3, bed.getAvailableIcu());
            pstmt.setDouble(4, bed.getDistanceKm());
            
            pstmt.executeUpdate();
            System.out.println("[DB] Bed record added successfully.");
        } catch (SQLException e) {
            System.out.println("[DB Error] " + e.getMessage());
        }
    }

    // READ using ResultSet cursor iteration and object mapping
    public List<Bed> getAllBeds() {
        List<Bed> beds = new ArrayList<>();
        String sql = "SELECT * FROM beds";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) { // Cursor iteration
                Bed bed = new Bed( 
                    rs.getInt("id"),
                    rs.getString("hospital_name"),
                    rs.getString("location"),
                    rs.getInt("available_icu"),
                    rs.getDouble("distance_km")
                );
                beds.add(bed);
            }
        } catch (SQLException e) {
            System.out.println("[DB Error] " + e.getMessage());
        }
        return beds;
    }
}
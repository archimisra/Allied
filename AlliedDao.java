package dao;

import db.DatabaseConnection;
import model.Bed;
import model.BloodRequest;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlliedDao {
    public void addBed(Bed b) {
        String sql = "INSERT INTO beds (hospital_name, location, available_icu, distance_km) VALUES (?, ?, ?, ?)";
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, b.getHospitalName()); 
            ps.setString(2, b.getLocation()); 
            ps.setInt(3, b.getAvailableIcu()); 
            ps.setDouble(4, b.getDistanceKm());
            ps.executeUpdate();
        } catch (SQLException e) { System.out.println(e.getMessage()); }
    }

    public List<Bed> getBeds() {
        List<Bed> list = new ArrayList<>();
        try (Connection c = DatabaseConnection.getConnection(); Statement s = c.createStatement(); ResultSet rs = s.executeQuery("SELECT * FROM beds")) {
            while (rs.next()) {
                list.add(new Bed(
                    rs.getInt("id"),
                    rs.getString("hospital_name"),
                    rs.getString("location"),
                    rs.getInt("available_icu"),
                    rs.getDouble("distance_km")
                ));
            }
        } catch (SQLException e) { System.out.println(e.getMessage()); }
        return list;
    }

    public void addBloodRequest(BloodRequest br) {
        String sql = "INSERT INTO blood_requests (patient_name, blood_group, units, hospital) VALUES (?, ?, ?, ?)";
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, "Emergency Patient"); 
            ps.setString(2, br.getBloodGroup()); 
            ps.setInt(3, 2); 
            ps.setString(4, "City Hospital");
            ps.executeUpdate();
        } catch (SQLException e) { System.out.println(e.getMessage()); }
    }
}
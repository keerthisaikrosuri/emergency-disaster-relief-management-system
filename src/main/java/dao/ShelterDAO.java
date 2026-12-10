package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import config.DBConnection;
import model.Shelter;

public class ShelterDAO {

    // =========================
    // 1. CREATE
    // =========================
    public boolean addShelter(Shelter shelter) {

        String sql =
                "INSERT INTO Shelter " +
                "(Shelter_ID, Disaster_ID, Shelter_Name, Location, " +
                "Capacity, Contact_Number, Status) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, shelter.getShelterId());
            ps.setString(2, shelter.getDisasterId());
            ps.setString(3, shelter.getShelterName());
            ps.setString(4, shelter.getLocation());

            if (shelter.getCapacity() != null) {
                ps.setInt(5, shelter.getCapacity());
            } else {
                ps.setNull(5, Types.INTEGER);
            }

            ps.setString(6, shelter.getContactNumber());
            ps.setString(7, shelter.getStatus());

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    // =========================
    // 2. READ
    // =========================
    public List<Shelter> getAllShelters() {

        List<Shelter> shelters = new ArrayList<>();

        String sql = "SELECT * FROM Shelter";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Shelter shelter = new Shelter();

                shelter.setShelterId(
                        rs.getString("Shelter_ID"));

                shelter.setDisasterId(
                        rs.getString("Disaster_ID"));

                shelter.setShelterName(
                        rs.getString("Shelter_Name"));

                shelter.setLocation(
                        rs.getString("Location"));

                int capacity =
                        rs.getInt("Capacity");

                if (rs.wasNull()) {
                    shelter.setCapacity(null);
                } else {
                    shelter.setCapacity(capacity);
                }

                shelter.setContactNumber(
                        rs.getString("Contact_Number"));

                shelter.setStatus(
                        rs.getString("Status"));

                shelters.add(shelter);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return shelters;
    }


    // =========================
    // 3. UPDATE
    // =========================
    public boolean updateShelter(Shelter shelter) {

        String sql =
                "UPDATE Shelter SET " +
                "Disaster_ID = ?, " +
                "Shelter_Name = ?, " +
                "Location = ?, " +
                "Capacity = ?, " +
                "Contact_Number = ?, " +
                "Status = ? " +
                "WHERE Shelter_ID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, shelter.getDisasterId());
            ps.setString(2, shelter.getShelterName());
            ps.setString(3, shelter.getLocation());

            if (shelter.getCapacity() != null) {
                ps.setInt(4, shelter.getCapacity());
            } else {
                ps.setNull(4, Types.INTEGER);
            }

            ps.setString(5, shelter.getContactNumber());
            ps.setString(6, shelter.getStatus());
            ps.setString(7, shelter.getShelterId());

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    // =========================
    // 4. DELETE
    // =========================
    public boolean deleteShelter(String shelterId) {

        String sql =
                "DELETE FROM Shelter WHERE Shelter_ID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, shelterId);

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}

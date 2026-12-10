package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import config.DBConnection;
import model.ShelterRegistration;

public class ShelterRegistrationDAO {

    // CREATE
    public boolean addRegistration(
            ShelterRegistration registration) {

        String sql =
                "INSERT INTO Shelter_Registration " +
                "(Registration_ID, Victim_ID, Shelter_ID, " +
                "Check_In_Date, Check_Out_Date, Status) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, registration.getRegistrationId());
            ps.setString(2, registration.getVictimId());
            ps.setString(3, registration.getShelterId());

            if (registration.getCheckInDate() != null) {
                ps.setDate(
                        4,
                        Date.valueOf(
                                registration.getCheckInDate()));
            } else {
                ps.setNull(4, Types.DATE);
            }

            if (registration.getCheckOutDate() != null) {
                ps.setDate(
                        5,
                        Date.valueOf(
                                registration.getCheckOutDate()));
            } else {
                ps.setNull(5, Types.DATE);
            }

            ps.setString(6, registration.getStatus());

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    // READ
    public List<ShelterRegistration>
            getAllRegistrations() {

        List<ShelterRegistration> registrations =
                new ArrayList<>();

        String sql =
                "SELECT * FROM Shelter_Registration";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                ShelterRegistration registration =
                        new ShelterRegistration();

                registration.setRegistrationId(
                        rs.getString("Registration_ID"));

                registration.setVictimId(
                        rs.getString("Victim_ID"));

                registration.setShelterId(
                        rs.getString("Shelter_ID"));

                Date checkIn =
                        rs.getDate("Check_In_Date");

                if (checkIn != null) {
                    registration.setCheckInDate(
                            checkIn.toLocalDate());
                }

                Date checkOut =
                        rs.getDate("Check_Out_Date");

                if (checkOut != null) {
                    registration.setCheckOutDate(
                            checkOut.toLocalDate());
                }

                registration.setStatus(
                        rs.getString("Status"));

                registrations.add(registration);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return registrations;
    }


    // UPDATE
    public boolean updateRegistration(
            ShelterRegistration registration) {

        String sql =
                "UPDATE Shelter_Registration SET " +
                "Victim_ID = ?, " +
                "Shelter_ID = ?, " +
                "Check_In_Date = ?, " +
                "Check_Out_Date = ?, " +
                "Status = ? " +
                "WHERE Registration_ID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, registration.getVictimId());
            ps.setString(2, registration.getShelterId());

            if (registration.getCheckInDate() != null) {
                ps.setDate(
                        3,
                        Date.valueOf(
                                registration.getCheckInDate()));
            } else {
                ps.setNull(3, Types.DATE);
            }

            if (registration.getCheckOutDate() != null) {
                ps.setDate(
                        4,
                        Date.valueOf(
                                registration.getCheckOutDate()));
            } else {
                ps.setNull(4, Types.DATE);
            }

            ps.setString(5, registration.getStatus());
            ps.setString(6, registration.getRegistrationId());

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    // DELETE
    public boolean deleteRegistration(
            String registrationId) {

        String sql =
                "DELETE FROM Shelter_Registration " +
                "WHERE Registration_ID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, registrationId);

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}

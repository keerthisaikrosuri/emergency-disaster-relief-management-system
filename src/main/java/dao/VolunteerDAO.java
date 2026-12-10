package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import config.DBConnection;
import model.Volunteer;

public class VolunteerDAO {

    // CREATE
    public boolean addVolunteer(Volunteer volunteer) {

        String sql =
                "INSERT INTO Volunteer " +
                "(Volunteer_ID, Name, Age, Phone, Email, Skill, Availability, Status) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, volunteer.getVolunteerId());
            ps.setString(2, volunteer.getName());

            if (volunteer.getAge() != null) {
                ps.setInt(3, volunteer.getAge());
            } else {
                ps.setNull(3, Types.INTEGER);
            }

            ps.setString(4, volunteer.getPhone());
            ps.setString(5, volunteer.getEmail());
            ps.setString(6, volunteer.getSkill());
            ps.setString(7, volunteer.getAvailability());
            ps.setString(8, volunteer.getStatus());

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    // READ
    public List<Volunteer> getAllVolunteers() {

        List<Volunteer> volunteers = new ArrayList<>();

        String sql = "SELECT * FROM Volunteer";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Volunteer volunteer = new Volunteer();

                volunteer.setVolunteerId(
                        rs.getString("Volunteer_ID"));

                volunteer.setName(
                        rs.getString("Name"));

                int age = rs.getInt("Age");

                if (rs.wasNull()) {
                    volunteer.setAge(null);
                } else {
                    volunteer.setAge(age);
                }

                volunteer.setPhone(
                        rs.getString("Phone"));

                volunteer.setEmail(
                        rs.getString("Email"));

                volunteer.setSkill(
                        rs.getString("Skill"));

                volunteer.setAvailability(
                        rs.getString("Availability"));

                volunteer.setStatus(
                        rs.getString("Status"));

                volunteers.add(volunteer);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return volunteers;
    }


    // UPDATE
    public boolean updateVolunteer(Volunteer volunteer) {

        String sql =
                "UPDATE Volunteer SET " +
                "Name = ?, Age = ?, Phone = ?, Email = ?, " +
                "Skill = ?, Availability = ?, Status = ? " +
                "WHERE Volunteer_ID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, volunteer.getName());

            if (volunteer.getAge() != null) {
                ps.setInt(2, volunteer.getAge());
            } else {
                ps.setNull(2, Types.INTEGER);
            }

            ps.setString(3, volunteer.getPhone());
            ps.setString(4, volunteer.getEmail());
            ps.setString(5, volunteer.getSkill());
            ps.setString(6, volunteer.getAvailability());
            ps.setString(7, volunteer.getStatus());

            ps.setString(8, volunteer.getVolunteerId());

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    // DELETE
    public boolean deleteVolunteer(String volunteerId) {

        String sql =
                "DELETE FROM Volunteer WHERE Volunteer_ID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, volunteerId);

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
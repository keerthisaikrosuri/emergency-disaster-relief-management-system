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
import model.VolunteerAssignment;

public class VolunteerAssignmentDAO {

    // =====================================
    // CREATE
    // =====================================
    public boolean addAssignment(
            VolunteerAssignment assignment) {

        String sql =
                "INSERT INTO Volunteer_Assignment " +
                "(Assignment_ID, Volunteer_ID, Disaster_ID, " +
                "Role, Assigned_Date, Status) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con =
                     DBConnection.getConnection();

             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setString(
                    1,
                    assignment.getAssignmentId());

            ps.setString(
                    2,
                    assignment.getVolunteerId());

            ps.setString(
                    3,
                    assignment.getDisasterId());

            ps.setString(
                    4,
                    assignment.getRole());

            if (assignment.getAssignedDate() != null) {

                ps.setDate(
                        5,
                        Date.valueOf(
                                assignment.getAssignedDate()));

            } else {

                ps.setNull(
                        5,
                        Types.DATE);
            }

            ps.setString(
                    6,
                    assignment.getStatus());

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    // =====================================
    // READ
    // =====================================
    public List<VolunteerAssignment>
            getAllAssignments() {

        List<VolunteerAssignment> assignments =
                new ArrayList<>();

        String sql =
                "SELECT * FROM Volunteer_Assignment";

        try (Connection con =
                     DBConnection.getConnection();

             PreparedStatement ps =
                     con.prepareStatement(sql);

             ResultSet rs =
                     ps.executeQuery()) {

            while (rs.next()) {

                VolunteerAssignment assignment =
                        new VolunteerAssignment();

                assignment.setAssignmentId(
                        rs.getString("Assignment_ID"));

                assignment.setVolunteerId(
                        rs.getString("Volunteer_ID"));

                assignment.setDisasterId(
                        rs.getString("Disaster_ID"));

                assignment.setRole(
                        rs.getString("Role"));

                Date assignedDate =
                        rs.getDate("Assigned_Date");

                if (assignedDate != null) {
                    assignment.setAssignedDate(
                            assignedDate.toLocalDate());
                }

                assignment.setStatus(
                        rs.getString("Status"));

                assignments.add(assignment);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return assignments;
    }


    // =====================================
    // UPDATE
    // =====================================
    public boolean updateAssignment(
            VolunteerAssignment assignment) {

        String sql =
                "UPDATE Volunteer_Assignment SET " +
                "Volunteer_ID = ?, " +
                "Disaster_ID = ?, " +
                "Role = ?, " +
                "Assigned_Date = ?, " +
                "Status = ? " +
                "WHERE Assignment_ID = ?";

        try (Connection con =
                     DBConnection.getConnection();

             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setString(
                    1,
                    assignment.getVolunteerId());

            ps.setString(
                    2,
                    assignment.getDisasterId());

            ps.setString(
                    3,
                    assignment.getRole());

            if (assignment.getAssignedDate() != null) {

                ps.setDate(
                        4,
                        Date.valueOf(
                                assignment.getAssignedDate()));

            } else {

                ps.setNull(
                        4,
                        Types.DATE);
            }

            ps.setString(
                    5,
                    assignment.getStatus());

            ps.setString(
                    6,
                    assignment.getAssignmentId());

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    // =====================================
    // DELETE
    // =====================================
    public boolean deleteAssignment(
            String assignmentId) {

        String sql =
                "DELETE FROM Volunteer_Assignment " +
                "WHERE Assignment_ID = ?";

        try (Connection con =
                     DBConnection.getConnection();

             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setString(1, assignmentId);

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}

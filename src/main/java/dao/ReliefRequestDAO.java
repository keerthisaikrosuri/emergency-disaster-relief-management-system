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
import model.ReliefRequest;

public class ReliefRequestDAO {

    // CREATE
    public boolean addReliefRequest(ReliefRequest request) {

        String sql =
                "INSERT INTO Relief_Request " +
                "(Request_ID, Disaster_ID, Victim_ID, Resource_ID, " +
                "Quantity_Requested, Request_Date, Priority, Status) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, request.getRequestId());
            ps.setString(2, request.getDisasterId());
            ps.setString(3, request.getVictimId());
            ps.setString(4, request.getResourceId());
            ps.setInt(5, request.getQuantityRequested());

            if (request.getRequestDate() != null) {
                ps.setDate(
                        6,
                        Date.valueOf(request.getRequestDate()));
            } else {
                ps.setNull(6, Types.DATE);
            }

            ps.setString(7, request.getPriority());
            ps.setString(8, request.getStatus());

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    // READ
    public List<ReliefRequest> getAllReliefRequests() {

        List<ReliefRequest> requests =
                new ArrayList<>();

        String sql = "SELECT * FROM Relief_Request";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                ReliefRequest request =
                        new ReliefRequest();

                request.setRequestId(
                        rs.getString("Request_ID"));

                request.setDisasterId(
                        rs.getString("Disaster_ID"));

                request.setVictimId(
                        rs.getString("Victim_ID"));

                request.setResourceId(
                        rs.getString("Resource_ID"));

                request.setQuantityRequested(
                        rs.getInt("Quantity_Requested"));

                Date date =
                        rs.getDate("Request_Date");

                if (date != null) {
                    request.setRequestDate(
                            date.toLocalDate());
                }

                request.setPriority(
                        rs.getString("Priority"));

                request.setStatus(
                        rs.getString("Status"));

                requests.add(request);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return requests;
    }


    // UPDATE
    public boolean updateReliefRequest(
            ReliefRequest request) {

        String sql =
                "UPDATE Relief_Request SET " +
                "Disaster_ID = ?, " +
                "Victim_ID = ?, " +
                "Resource_ID = ?, " +
                "Quantity_Requested = ?, " +
                "Request_Date = ?, " +
                "Priority = ?, " +
                "Status = ? " +
                "WHERE Request_ID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, request.getDisasterId());
            ps.setString(2, request.getVictimId());
            ps.setString(3, request.getResourceId());
            ps.setInt(4, request.getQuantityRequested());

            if (request.getRequestDate() != null) {
                ps.setDate(
                        5,
                        Date.valueOf(request.getRequestDate()));
            } else {
                ps.setNull(5, Types.DATE);
            }

            ps.setString(6, request.getPriority());
            ps.setString(7, request.getStatus());
            ps.setString(8, request.getRequestId());

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    // DELETE
    public boolean deleteReliefRequest(
            String requestId) {

        String sql =
                "DELETE FROM Relief_Request " +
                "WHERE Request_ID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, requestId);

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
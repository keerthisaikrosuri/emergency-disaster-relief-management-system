package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import config.DBConnection;
import model.Distribution;

public class DistributionDAO {

    public boolean processDistribution(Distribution distribution) {

        Connection con = null;

        try {
            con = DBConnection.getConnection();

            // Start transaction
            con.setAutoCommit(false);

            // ---------------------------------
            // 1. Validate distribution quantity
            // ---------------------------------
            if (distribution.getQuantityDistributed() <= 0) {
                throw new SQLException(
                        "Distribution quantity must be greater than zero.");
            }

            // ---------------------------------
            // 2. Read and lock relief request
            // ---------------------------------
            String requestSql =
                    "SELECT Resource_ID, Quantity_Requested, Status " +
                    "FROM Relief_Request " +
                    "WHERE Request_ID = ? FOR UPDATE";

            String requestedResourceId;
            int quantityRequested;
            String requestStatus;

            try (PreparedStatement ps =
                         con.prepareStatement(requestSql)) {

                ps.setString(1, distribution.getRequestId());

                try (ResultSet rs = ps.executeQuery()) {

                    if (!rs.next()) {
                        throw new SQLException(
                                "Relief request does not exist.");
                    }

                    requestedResourceId =
                            rs.getString("Resource_ID");

                    quantityRequested =
                            rs.getInt("Quantity_Requested");

                    requestStatus =
                            rs.getString("Status");
                }
            }

            // ---------------------------------
            // 3. Validate request status
            // ---------------------------------
            if ("Fulfilled".equalsIgnoreCase(requestStatus)
                    || "Rejected".equalsIgnoreCase(requestStatus)
                    || "Cancelled".equalsIgnoreCase(requestStatus)) {

                throw new SQLException(
                        "Request cannot be distributed. Status: "
                                + requestStatus);
            }

            // ---------------------------------
            // 4. Resource must match request
            // ---------------------------------
            if (!requestedResourceId.equals(
                    distribution.getResourceId())) {

                throw new SQLException(
                        "Distribution resource does not match requested resource.");
            }

            // ---------------------------------
            // 5. Calculate previous completed
            //    distributions
            // ---------------------------------
            String totalSql =
                    "SELECT COALESCE(SUM(Quantity_Distributed), 0) AS Total " +
                    "FROM Distribution " +
                    "WHERE Request_ID = ? " +
                    "AND Status = 'Completed'";

            int alreadyDistributed;

            try (PreparedStatement ps =
                         con.prepareStatement(totalSql)) {

                ps.setString(1, distribution.getRequestId());

                try (ResultSet rs = ps.executeQuery()) {
                    rs.next();
                    alreadyDistributed = rs.getInt("Total");
                }
            }

            int remaining =
                    quantityRequested - alreadyDistributed;

            if (remaining <= 0) {
                throw new SQLException(
                        "Request has already been fully distributed.");
            }

            if (distribution.getQuantityDistributed() > remaining) {
                throw new SQLException(
                        "Distribution quantity exceeds remaining request quantity.");
            }

            // ---------------------------------
            // 6. Read and lock resource stock
            // ---------------------------------
            String resourceSql =
                    "SELECT Quantity_Available " +
                    "FROM Resource " +
                    "WHERE Resource_ID = ? FOR UPDATE";

            int available;

            try (PreparedStatement ps =
                         con.prepareStatement(resourceSql)) {

                ps.setString(
                        1,
                        distribution.getResourceId());

                try (ResultSet rs = ps.executeQuery()) {

                    if (!rs.next()) {
                        throw new SQLException(
                                "Resource does not exist.");
                    }

                    available =
                            rs.getInt("Quantity_Available");
                }
            }

            if (available <
                    distribution.getQuantityDistributed()) {

                throw new SQLException(
                        "Insufficient resource stock.");
            }

            // ---------------------------------
            // 7. Insert distribution
            // ---------------------------------
            String insertSql =
                    "INSERT INTO Distribution " +
                    "(Distribution_ID, Request_ID, Resource_ID, " +
                    "Quantity_Distributed, Distribution_Date, Status) " +
                    "VALUES (?, ?, ?, ?, ?, ?)";

            try (PreparedStatement ps =
                         con.prepareStatement(insertSql)) {

                ps.setString(
                        1,
                        distribution.getDistributionId());

                ps.setString(
                        2,
                        distribution.getRequestId());

                ps.setString(
                        3,
                        distribution.getResourceId());

                ps.setInt(
                        4,
                        distribution.getQuantityDistributed());

                ps.setDate(
                        5,
                        Date.valueOf(
                                distribution.getDistributionDate()));

                ps.setString(6, "Completed");

                ps.executeUpdate();
            }

            // ---------------------------------
            // 8. Reduce resource inventory
            // ---------------------------------
            String stockSql =
                    "UPDATE Resource " +
                    "SET Quantity_Available = Quantity_Available - ? " +
                    "WHERE Resource_ID = ?";

            try (PreparedStatement ps =
                         con.prepareStatement(stockSql)) {

                ps.setInt(
                        1,
                        distribution.getQuantityDistributed());

                ps.setString(
                        2,
                        distribution.getResourceId());

                ps.executeUpdate();
            }

            // ---------------------------------
            // 9. Determine new request status
            // ---------------------------------
            int newTotal =
                    alreadyDistributed
                            + distribution.getQuantityDistributed();

            String newStatus;

            if (newTotal >= quantityRequested) {
                newStatus = "Fulfilled";
            } else {
                newStatus = "Approved";
            }

            String statusSql =
                    "UPDATE Relief_Request " +
                    "SET Status = ? " +
                    "WHERE Request_ID = ?";

            try (PreparedStatement ps =
                         con.prepareStatement(statusSql)) {

                ps.setString(1, newStatus);
                ps.setString(
                        2,
                        distribution.getRequestId());

                ps.executeUpdate();
            }

            // ---------------------------------
            // 10. Commit transaction
            // ---------------------------------
            con.commit();

            System.out.println(
                    "TRANSACTION COMMITTED SUCCESSFULLY");

            return true;

        } catch (SQLException e) {

            if (con != null) {
                try {
                    con.rollback();

                    System.out.println(
                            "TRANSACTION ROLLED BACK");

                } catch (SQLException rollbackError) {
                    rollbackError.printStackTrace();
                }
            }

            System.out.println(
                    "Distribution failed: "
                            + e.getMessage());

            return false;

        } finally {

            if (con != null) {

                try {
                    con.setAutoCommit(true);
                    con.close();

                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}

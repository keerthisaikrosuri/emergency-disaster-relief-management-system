package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import config.DBConnection;
import model.Resource;

public class ResourceDAO {

    // =========================
    // 1. CREATE
    // =========================
    public boolean addResource(Resource resource) {

        String sql =
                "INSERT INTO Resource " +
                "(Resource_ID, Resource_Name, Resource_Type, Unit, " +
                "Quantity_Available, Minimum_Required) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, resource.getResourceId());
            ps.setString(2, resource.getResourceName());
            ps.setString(3, resource.getResourceType());
            ps.setString(4, resource.getUnit());

            if (resource.getQuantityAvailable() != null) {
                ps.setInt(5, resource.getQuantityAvailable());
            } else {
                ps.setNull(5, Types.INTEGER);
            }

            if (resource.getMinimumRequired() != null) {
                ps.setInt(6, resource.getMinimumRequired());
            } else {
                ps.setNull(6, Types.INTEGER);
            }

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    // =========================
    // 2. READ
    // =========================
    public List<Resource> getAllResources() {

        List<Resource> resources = new ArrayList<>();

        String sql = "SELECT * FROM Resource";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Resource resource = new Resource();

                resource.setResourceId(
                        rs.getString("Resource_ID"));

                resource.setResourceName(
                        rs.getString("Resource_Name"));

                resource.setResourceType(
                        rs.getString("Resource_Type"));

                resource.setUnit(
                        rs.getString("Unit"));

                int quantity =
                        rs.getInt("Quantity_Available");

                if (rs.wasNull()) {
                    resource.setQuantityAvailable(null);
                } else {
                    resource.setQuantityAvailable(quantity);
                }

                int minimum =
                        rs.getInt("Minimum_Required");

                if (rs.wasNull()) {
                    resource.setMinimumRequired(null);
                } else {
                    resource.setMinimumRequired(minimum);
                }

                resources.add(resource);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return resources;
    }


    // =========================
    // 3. UPDATE
    // =========================
    public boolean updateResource(Resource resource) {

        String sql =
                "UPDATE Resource SET " +
                "Resource_Name = ?, " +
                "Resource_Type = ?, " +
                "Unit = ?, " +
                "Quantity_Available = ?, " +
                "Minimum_Required = ? " +
                "WHERE Resource_ID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, resource.getResourceName());
            ps.setString(2, resource.getResourceType());
            ps.setString(3, resource.getUnit());

            if (resource.getQuantityAvailable() != null) {
                ps.setInt(4, resource.getQuantityAvailable());
            } else {
                ps.setNull(4, Types.INTEGER);
            }

            if (resource.getMinimumRequired() != null) {
                ps.setInt(5, resource.getMinimumRequired());
            } else {
                ps.setNull(5, Types.INTEGER);
            }

            ps.setString(6, resource.getResourceId());

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    // =========================
    // 4. DELETE
    // =========================
    public boolean deleteResource(String resourceId) {

        String sql =
                "DELETE FROM Resource WHERE Resource_ID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, resourceId);

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
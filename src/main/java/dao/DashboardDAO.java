package dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import config.DBConnection;
import model.Resource;

public class DashboardDAO {

    // =========================================
    // COMMON COUNT HELPER
    // =========================================
    private int getCount(String sql) {

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }


    // =========================================
    // 1. ACTIVE DISASTERS
    // =========================================
    public int getActiveDisasterCount() {

        String sql =
                "SELECT COUNT(*) " +
                "FROM Disaster " +
                "WHERE Status = 'Active'";

        return getCount(sql);
    }


    // =========================================
    // 2. TOTAL VICTIMS
    // =========================================
    public int getTotalVictimCount() {

        String sql =
                "SELECT COUNT(*) FROM Victim";

        return getCount(sql);
    }


    // =========================================
    // 3. ACTIVE VOLUNTEERS
    // =========================================
    public int getActiveVolunteerCount() {

        String sql =
                "SELECT COUNT(*) " +
                "FROM Volunteer " +
                "WHERE Status = 'Active'";

        return getCount(sql);
    }


    // =========================================
    // 4. OPEN SHELTERS
    // =========================================
    public int getOpenShelterCount() {

        String sql =
                "SELECT COUNT(*) " +
                "FROM Shelter " +
                "WHERE Status = 'Open'";

        return getCount(sql);
    }


    // =========================================
    // 5. PENDING RELIEF REQUESTS
    // =========================================
    public int getPendingRequestCount() {

        String sql =
                "SELECT COUNT(*) " +
                "FROM Relief_Request " +
                "WHERE Status = 'Pending'";

        return getCount(sql);
    }


    // =========================================
    // 6. ACTIVE SHELTER OCCUPANCY
    // =========================================
    public int getCurrentShelterOccupancy() {

        String sql =
                "SELECT COUNT(*) " +
                "FROM Shelter_Registration " +
                "WHERE Status = 'Active'";

        return getCount(sql);
    }


    // =========================================
    // 7. TOTAL DONATION AMOUNT
    // =========================================
    public BigDecimal getTotalMoneyDonations() {

        String sql =
                "SELECT COALESCE(SUM(Amount), 0) " +
                "FROM Donation " +
                "WHERE Donation_Type = 'Money'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                BigDecimal amount =
                        rs.getBigDecimal(1);

                if (amount != null) {
                    return amount;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return BigDecimal.ZERO;
    }


    // =========================================
    // 8. LOW STOCK RESOURCE COUNT
    // =========================================
    public int getLowStockResourceCount() {

        String sql =
                "SELECT COUNT(*) " +
                "FROM Resource " +
                "WHERE Quantity_Available <= Minimum_Required";

        return getCount(sql);
    }


    // =========================================
    // 9. LOW STOCK RESOURCE LIST
    // =========================================
    public List<Resource> getLowStockResources() {

        List<Resource> resources =
                new ArrayList<>();

        String sql =
                "SELECT * FROM Resource " +
                "WHERE Quantity_Available <= Minimum_Required " +
                "ORDER BY Quantity_Available ASC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Resource resource =
                        new Resource();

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
}

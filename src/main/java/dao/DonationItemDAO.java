package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import config.DBConnection;
import model.DonationItem;

public class DonationItemDAO {

    // CREATE
    public boolean addDonationItem(DonationItem item) {

        String sql =
                "INSERT INTO Donation_Item " +
                "(Donation_Item_ID, Donation_ID, Resource_ID, " +
                "Quantity, Description) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, item.getDonationItemId());
            ps.setString(2, item.getDonationId());
            ps.setString(3, item.getResourceId());
            ps.setInt(4, item.getQuantity());
            ps.setString(5, item.getDescription());

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    // READ
    public List<DonationItem> getAllDonationItems() {

        List<DonationItem> items = new ArrayList<>();

        String sql = "SELECT * FROM Donation_Item";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                DonationItem item = new DonationItem();

                item.setDonationItemId(
                        rs.getString("Donation_Item_ID"));

                item.setDonationId(
                        rs.getString("Donation_ID"));

                item.setResourceId(
                        rs.getString("Resource_ID"));

                item.setQuantity(
                        rs.getInt("Quantity"));

                item.setDescription(
                        rs.getString("Description"));

                items.add(item);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return items;
    }


    // UPDATE
    public boolean updateDonationItem(DonationItem item) {

        String sql =
                "UPDATE Donation_Item SET " +
                "Donation_ID = ?, " +
                "Resource_ID = ?, " +
                "Quantity = ?, " +
                "Description = ? " +
                "WHERE Donation_Item_ID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, item.getDonationId());
            ps.setString(2, item.getResourceId());
            ps.setInt(3, item.getQuantity());
            ps.setString(4, item.getDescription());
            ps.setString(5, item.getDonationItemId());

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    // DELETE
    public boolean deleteDonationItem(String donationItemId) {

        String sql =
                "DELETE FROM Donation_Item " +
                "WHERE Donation_Item_ID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, donationItemId);

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}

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
import model.Donation;

public class DonationDAO {

    // CREATE
    public boolean addDonation(Donation donation) {

        String sql =
                "INSERT INTO Donation " +
                "(Donation_ID, Disaster_ID, Donor_Name, Donor_Type, " +
                "Phone, Donation_Type, Amount, Donation_Date) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, donation.getDonationId());
            ps.setString(2, donation.getDisasterId());
            ps.setString(3, donation.getDonorName());
            ps.setString(4, donation.getDonorType());
            ps.setString(5, donation.getPhone());
            ps.setString(6, donation.getDonationType());

            if (donation.getAmount() != null) {
                ps.setBigDecimal(7, donation.getAmount());
            } else {
                ps.setNull(7, Types.DECIMAL);
            }

            if (donation.getDonationDate() != null) {
                ps.setDate(
                        8,
                        Date.valueOf(donation.getDonationDate()));
            } else {
                ps.setNull(8, Types.DATE);
            }

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    // READ
    public List<Donation> getAllDonations() {

        List<Donation> donations = new ArrayList<>();

        String sql = "SELECT * FROM Donation";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Donation donation = new Donation();

                donation.setDonationId(
                        rs.getString("Donation_ID"));

                donation.setDisasterId(
                        rs.getString("Disaster_ID"));

                donation.setDonorName(
                        rs.getString("Donor_Name"));

                donation.setDonorType(
                        rs.getString("Donor_Type"));

                donation.setPhone(
                        rs.getString("Phone"));

                donation.setDonationType(
                        rs.getString("Donation_Type"));

                donation.setAmount(
                        rs.getBigDecimal("Amount"));

                Date date =
                        rs.getDate("Donation_Date");

                if (date != null) {
                    donation.setDonationDate(
                            date.toLocalDate());
                }

                donations.add(donation);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return donations;
    }


    // UPDATE
    public boolean updateDonation(Donation donation) {

        String sql =
                "UPDATE Donation SET " +
                "Disaster_ID = ?, " +
                "Donor_Name = ?, " +
                "Donor_Type = ?, " +
                "Phone = ?, " +
                "Donation_Type = ?, " +
                "Amount = ?, " +
                "Donation_Date = ? " +
                "WHERE Donation_ID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, donation.getDisasterId());
            ps.setString(2, donation.getDonorName());
            ps.setString(3, donation.getDonorType());
            ps.setString(4, donation.getPhone());
            ps.setString(5, donation.getDonationType());

            if (donation.getAmount() != null) {
                ps.setBigDecimal(6, donation.getAmount());
            } else {
                ps.setNull(6, Types.DECIMAL);
            }

            if (donation.getDonationDate() != null) {
                ps.setDate(
                        7,
                        Date.valueOf(donation.getDonationDate()));
            } else {
                ps.setNull(7, Types.DATE);
            }

            ps.setString(8, donation.getDonationId());

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    // DELETE
    public boolean deleteDonation(String donationId) {

        String sql =
                "DELETE FROM Donation WHERE Donation_ID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, donationId);

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}

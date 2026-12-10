package test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import dao.DonationDAO;
import model.Donation;

public class DonationDAOTest {

    public static void main(String[] args) {

        DonationDAO dao = new DonationDAO();

        // ==============================
        // 1. CREATE
        // ==============================
        System.out.println("=== 1. ADD DONATION ===");

        Donation donation = new Donation(
                "DON005",
                "D001",
                "Test Donor",
                "Individual",
                "9999999999",
                "Money",
                new BigDecimal("10000.00"),
                LocalDate.of(2026, 10, 4)
        );

        boolean added = dao.addDonation(donation);

        if (added) {
            System.out.println(
                    "SUCCESS: Donation added!");
        } else {
            System.out.println(
                    "FAILED: Donation not added.");
        }


        // ==============================
        // 2. READ
        // ==============================
        System.out.println(
                "\n=== 2. DONATION LIST ===");

        List<Donation> donations =
                dao.getAllDonations();

        for (Donation d : donations) {
            System.out.println(d);
        }


        // ==============================
        // 3. UPDATE
        // ==============================
        System.out.println(
                "\n=== 3. UPDATE DONATION ===");

        donation.setAmount(
                new BigDecimal("15000.00"));

        boolean updated =
                dao.updateDonation(donation);

        if (updated) {
            System.out.println(
                    "SUCCESS: Donation updated!");
        } else {
            System.out.println(
                    "FAILED: Donation not updated.");
        }


        // ==============================
        // 4. DELETE
        // ==============================
        System.out.println(
                "\n=== 4. DELETE DONATION ===");

        boolean deleted =
                dao.deleteDonation("DON005");

        if (deleted) {
            System.out.println(
                    "SUCCESS: Test donation deleted!");
        } else {
            System.out.println(
                    "FAILED: Donation not deleted.");
        }


        System.out.println(
                "\n=== DONATION CRUD TEST COMPLETE ===");
    }
}

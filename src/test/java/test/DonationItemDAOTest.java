package test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import dao.DonationDAO;
import dao.DonationItemDAO;
import model.Donation;
import model.DonationItem;

public class DonationItemDAOTest {

    public static void main(String[] args) {

        DonationDAO donationDAO = new DonationDAO();
        DonationItemDAO itemDAO = new DonationItemDAO();


        // =====================================
        // 1. CREATE TEMPORARY DONATION
        // =====================================
        System.out.println(
                "=== 1. CREATE PARENT DONATION ===");

        Donation donation = new Donation(
                "DON005",
                "D001",
                "Test Material Donor",
                "Individual",
                "9999999999",
                "Materials",
                BigDecimal.ZERO,
                LocalDate.of(2026, 10, 4)
        );

        boolean donationAdded =
                donationDAO.addDonation(donation);

        if (donationAdded) {
            System.out.println(
                    "SUCCESS: Parent donation added!");
        } else {
            System.out.println(
                    "FAILED: Parent donation not added.");
            return;
        }


        // =====================================
        // 2. CREATE DONATION ITEM
        // =====================================
        System.out.println(
                "\n=== 2. ADD DONATION ITEM ===");

        DonationItem item = new DonationItem(
                "DI005",
                "DON005",
                "R001",
                50,
                "Test donated relief materials"
        );

        boolean itemAdded =
                itemDAO.addDonationItem(item);

        if (itemAdded) {
            System.out.println(
                    "SUCCESS: Donation item added!");
        } else {
            System.out.println(
                    "FAILED: Donation item not added.");

            donationDAO.deleteDonation("DON005");
            return;
        }


        // =====================================
        // 3. READ
        // =====================================
        System.out.println(
                "\n=== 3. DONATION ITEM LIST ===");

        List<DonationItem> items =
                itemDAO.getAllDonationItems();

        for (DonationItem i : items) {
            System.out.println(i);
        }


        // =====================================
        // 4. UPDATE
        // =====================================
        System.out.println(
                "\n=== 4. UPDATE DONATION ITEM ===");

        item.setQuantity(75);
        item.setDescription(
                "Updated test donated materials");

        boolean updated =
                itemDAO.updateDonationItem(item);

        if (updated) {
            System.out.println(
                    "SUCCESS: Donation item updated!");
        } else {
            System.out.println(
                    "FAILED: Donation item not updated.");
        }


        // =====================================
        // 5. DELETE DONATION ITEM
        // =====================================
        System.out.println(
                "\n=== 5. DELETE DONATION ITEM ===");

        boolean itemDeleted =
                itemDAO.deleteDonationItem("DI005");

        if (itemDeleted) {
            System.out.println(
                    "SUCCESS: Donation item deleted!");
        } else {
            System.out.println(
                    "FAILED: Donation item not deleted.");
        }


        // =====================================
        // 6. DELETE TEMPORARY PARENT DONATION
        // =====================================
        System.out.println(
                "\n=== 6. DELETE PARENT DONATION ===");

        boolean donationDeleted =
                donationDAO.deleteDonation("DON005");

        if (donationDeleted) {
            System.out.println(
                    "SUCCESS: Parent donation deleted!");
        } else {
            System.out.println(
                    "FAILED: Parent donation not deleted.");
        }


        System.out.println(
                "\n=== DONATION ITEM CRUD TEST COMPLETE ===");
    }
}

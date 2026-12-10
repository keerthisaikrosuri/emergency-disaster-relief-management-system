package test;

import java.time.LocalDate;
import java.util.List;

import dao.ShelterRegistrationDAO;
import model.ShelterRegistration;

public class ShelterRegistrationDAOTest {

    public static void main(String[] args) {

        ShelterRegistrationDAO dao =
                new ShelterRegistrationDAO();


        // =====================================
        // 1. ADD
        // =====================================
        System.out.println(
                "=== 1. ADD SHELTER REGISTRATION ===");

        ShelterRegistration registration =
                new ShelterRegistration(
                        "REG005",
                        "V001",
                        "S001",
                        LocalDate.of(2026, 10, 4),
                        null,
                        "Active"
                );

        boolean added =
                dao.addRegistration(registration);

        if (added) {
            System.out.println(
                    "SUCCESS: Registration added!");
        } else {
            System.out.println(
                    "FAILED: Registration not added.");
        }


        // =====================================
        // 2. READ
        // =====================================
        System.out.println(
                "\n=== 2. REGISTRATION LIST ===");

        List<ShelterRegistration> registrations =
                dao.getAllRegistrations();

        for (ShelterRegistration r : registrations) {
            System.out.println(r);
        }


        // =====================================
        // 3. UPDATE / CHECK OUT
        // =====================================
        System.out.println(
                "\n=== 3. UPDATE REGISTRATION ===");

        registration.setCheckOutDate(
                LocalDate.of(2026, 10, 5));

        registration.setStatus("Completed");

        boolean updated =
                dao.updateRegistration(registration);

        if (updated) {
            System.out.println(
                    "SUCCESS: Registration updated!");
        } else {
            System.out.println(
                    "FAILED: Registration not updated.");
        }


        // =====================================
        // 4. DELETE
        // =====================================
        System.out.println(
                "\n=== 4. DELETE REGISTRATION ===");

        boolean deleted =
                dao.deleteRegistration("REG005");

        if (deleted) {
            System.out.println(
                    "SUCCESS: Test registration deleted!");
        } else {
            System.out.println(
                    "FAILED: Registration not deleted.");
        }


        System.out.println(
                "\n=== SHELTER REGISTRATION CRUD TEST COMPLETE ===");
    }
}
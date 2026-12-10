package test;

import java.util.List;

import dao.ShelterDAO;
import model.Shelter;

public class ShelterDAOTest {

    public static void main(String[] args) {

        ShelterDAO dao = new ShelterDAO();

        // =====================================
        // 1. CREATE
        // =====================================
        System.out.println("=== 1. ADD SHELTER ===");

        Shelter shelter = new Shelter(
                "S005",
                "D001",
                "Test Relief Shelter",
                "Hyderabad",
                150,
                "9999999999",
                "Open"
        );

        boolean added = dao.addShelter(shelter);

        if (added) {
            System.out.println(
                    "SUCCESS: Shelter added!");
        } else {
            System.out.println(
                    "FAILED: Shelter not added.");
        }


        // =====================================
        // 2. READ
        // =====================================
        System.out.println(
                "\n=== 2. SHELTER LIST ===");

        List<Shelter> shelters =
                dao.getAllShelters();

        for (Shelter s : shelters) {
            System.out.println(s);
        }


        // =====================================
        // 3. UPDATE
        // =====================================
        System.out.println(
                "\n=== 3. UPDATE SHELTER ===");

        shelter.setCapacity(200);
        shelter.setStatus("Full");

        boolean updated =
                dao.updateShelter(shelter);

        if (updated) {
            System.out.println(
                    "SUCCESS: Shelter updated!");
        } else {
            System.out.println(
                    "FAILED: Shelter not updated.");
        }


        // =====================================
        // 4. DELETE
        // =====================================
        System.out.println(
                "\n=== 4. DELETE SHELTER ===");

        boolean deleted =
                dao.deleteShelter("S005");

        if (deleted) {
            System.out.println(
                    "SUCCESS: Test shelter deleted!");
        } else {
            System.out.println(
                    "FAILED: Shelter not deleted.");
        }


        System.out.println(
                "\n=== SHELTER CRUD TEST COMPLETE ===");
    }
}

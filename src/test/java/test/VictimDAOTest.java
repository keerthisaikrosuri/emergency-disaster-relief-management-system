package test;

import java.util.List;

import dao.VictimDAO;
import model.Victim;

public class VictimDAOTest {

    public static void main(String[] args) {

        VictimDAO dao = new VictimDAO();

        // =====================================
        // 1. CREATE
        // =====================================
        System.out.println("=== 1. ADD VICTIM ===");

        Victim newVictim = new Victim(
                "V005",
                "D001",
                "Test Victim",
                30,
                "Male",
                "9999999999",
                "Hyderabad",
                "Stable",
                "Food and Water"
        );

        boolean added = dao.addVictim(newVictim);

        if (added) {
            System.out.println("SUCCESS: Victim added!");
        } else {
            System.out.println("FAILED: Victim not added.");
        }


        // =====================================
        // 2. READ
        // =====================================
        System.out.println("\n=== 2. VICTIM LIST ===");

        List<Victim> victims = dao.getAllVictims();

        for (Victim victim : victims) {
            System.out.println(victim);
        }


        // =====================================
        // 3. UPDATE
        // =====================================
        System.out.println("\n=== 3. UPDATE VICTIM ===");

        newVictim.setMedicalStatus("Needs Attention");
        newVictim.setNeeds("Food, Water and Medicine");

        boolean updated = dao.updateVictim(newVictim);

        if (updated) {
            System.out.println("SUCCESS: Victim updated!");
        } else {
            System.out.println("FAILED: Victim not updated.");
        }


        // =====================================
        // 4. DELETE
        // =====================================
        System.out.println("\n=== 4. DELETE VICTIM ===");

        boolean deleted = dao.deleteVictim("V005");

        if (deleted) {
            System.out.println("SUCCESS: Test victim deleted!");
        } else {
            System.out.println("FAILED: Victim not deleted.");
        }


        System.out.println("\n=== VICTIM CRUD TEST COMPLETE ===");
    }
}

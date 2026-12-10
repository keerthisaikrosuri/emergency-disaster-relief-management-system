package test;

import java.time.LocalDate;
import java.util.List;

import dao.VolunteerAssignmentDAO;
import model.VolunteerAssignment;

public class VolunteerAssignmentDAOTest {

    public static void main(String[] args) {

        VolunteerAssignmentDAO dao =
                new VolunteerAssignmentDAO();


        // =====================================
        // 1. ADD
        // =====================================
        System.out.println(
                "=== 1. ADD VOLUNTEER ASSIGNMENT ===");

        VolunteerAssignment assignment =
                new VolunteerAssignment(
                        "A005",
                        "V101",
                        "D001",
                        "Medical Support",
                        LocalDate.of(2026, 10, 4),
                        "Active"
                );

        boolean added =
                dao.addAssignment(assignment);

        if (added) {

            System.out.println(
                    "SUCCESS: Assignment added!");

        } else {

            System.out.println(
                    "FAILED: Assignment not added.");
        }


        // =====================================
        // 2. READ
        // =====================================
        System.out.println(
                "\n=== 2. ASSIGNMENT LIST ===");

        List<VolunteerAssignment> assignments =
                dao.getAllAssignments();

        for (VolunteerAssignment a : assignments) {
            System.out.println(a);
        }


        // =====================================
        // 3. UPDATE
        // =====================================
        System.out.println(
                "\n=== 3. UPDATE ASSIGNMENT ===");

        assignment.setRole(
                "Emergency Medical Support");

        assignment.setStatus(
                "Completed");

        boolean updated =
                dao.updateAssignment(assignment);

        if (updated) {

            System.out.println(
                    "SUCCESS: Assignment updated!");

        } else {

            System.out.println(
                    "FAILED: Assignment not updated.");
        }


        // =====================================
        // 4. DELETE
        // =====================================
        System.out.println(
                "\n=== 4. DELETE ASSIGNMENT ===");

        boolean deleted =
                dao.deleteAssignment("A005");

        if (deleted) {

            System.out.println(
                    "SUCCESS: Test assignment deleted!");

        } else {

            System.out.println(
                    "FAILED: Assignment not deleted.");
        }


        System.out.println(
                "\n=== VOLUNTEER ASSIGNMENT CRUD TEST COMPLETE ===");
    }
}

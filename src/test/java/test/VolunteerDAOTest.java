package test;

import java.util.List;

import dao.VolunteerDAO;
import model.Volunteer;

public class VolunteerDAOTest {

    public static void main(String[] args) {

        VolunteerDAO dao = new VolunteerDAO();

        // CREATE
        System.out.println("=== 1. ADD VOLUNTEER ===");

        Volunteer volunteer = new Volunteer(
                "VOL005",
                "Test Volunteer",
                28,
                "9999999999",
                "testvolunteer@gmail.com",
                "Medical Support",
                "Available",
                "Active"
        );

        boolean added = dao.addVolunteer(volunteer);

        if (added) {
            System.out.println("SUCCESS: Volunteer added!");
        } else {
            System.out.println("FAILED: Volunteer not added.");
        }


        // READ
        System.out.println("\n=== 2. VOLUNTEER LIST ===");

        List<Volunteer> volunteers =
                dao.getAllVolunteers();

        for (Volunteer v : volunteers) {
            System.out.println(v);
        }


        // UPDATE
        System.out.println("\n=== 3. UPDATE VOLUNTEER ===");

        volunteer.setSkill("First Aid");
        volunteer.setAvailability("Unavailable");

        boolean updated =
                dao.updateVolunteer(volunteer);

        if (updated) {
            System.out.println("SUCCESS: Volunteer updated!");
        } else {
            System.out.println("FAILED: Volunteer not updated.");
        }


        // DELETE
        System.out.println("\n=== 4. DELETE VOLUNTEER ===");

        boolean deleted =
                dao.deleteVolunteer("VOL005");

        if (deleted) {
            System.out.println(
                    "SUCCESS: Test volunteer deleted!");
        } else {
            System.out.println(
                    "FAILED: Volunteer not deleted.");
        }

        System.out.println(
                "\n=== VOLUNTEER CRUD TEST COMPLETE ===");
    }
}

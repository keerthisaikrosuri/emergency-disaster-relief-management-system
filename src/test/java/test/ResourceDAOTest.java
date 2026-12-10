package test;

import java.util.List;

import dao.ResourceDAO;
import model.Resource;

public class ResourceDAOTest {

    public static void main(String[] args) {

        ResourceDAO dao = new ResourceDAO();

        // =====================================
        // 1. CREATE
        // =====================================
        System.out.println("=== 1. ADD RESOURCE ===");

        Resource resource = new Resource(
                "R005",
                "Test Water Bottles",
                "Water",
                "Bottles",
                500,
                100
        );

        boolean added = dao.addResource(resource);

        if (added) {
            System.out.println(
                    "SUCCESS: Resource added!");
        } else {
            System.out.println(
                    "FAILED: Resource not added.");
        }


        // =====================================
        // 2. READ
        // =====================================
        System.out.println(
                "\n=== 2. RESOURCE LIST ===");

        List<Resource> resources =
                dao.getAllResources();

        for (Resource r : resources) {
            System.out.println(r);
        }


        // =====================================
        // 3. UPDATE
        // =====================================
        System.out.println(
                "\n=== 3. UPDATE RESOURCE ===");

        resource.setQuantityAvailable(450);
        resource.setMinimumRequired(150);

        boolean updated =
                dao.updateResource(resource);

        if (updated) {
            System.out.println(
                    "SUCCESS: Resource updated!");
        } else {
            System.out.println(
                    "FAILED: Resource not updated.");
        }


        // =====================================
        // 4. DELETE
        // =====================================
        System.out.println(
                "\n=== 4. DELETE RESOURCE ===");

        boolean deleted =
                dao.deleteResource("R005");

        if (deleted) {
            System.out.println(
                    "SUCCESS: Test resource deleted!");
        } else {
            System.out.println(
                    "FAILED: Resource not deleted.");
        }


        System.out.println(
                "\n=== RESOURCE CRUD TEST COMPLETE ===");
    }
}

package test;

import java.time.LocalDate;
import java.util.List;

import dao.ReliefRequestDAO;
import model.ReliefRequest;

public class ReliefRequestDAOTest {

    public static void main(String[] args) {

        ReliefRequestDAO dao =
                new ReliefRequestDAO();

        // =====================================
        // 1. CREATE
        // =====================================
        System.out.println(
                "=== 1. ADD RELIEF REQUEST ===");

        ReliefRequest request =
                new ReliefRequest(
                        "REQ005",
                        "D001",
                        "V001",
                        "R001",
                        10,
                        LocalDate.of(2026, 10, 4),
                        "High",
                        "Pending"
                );

        boolean added =
                dao.addReliefRequest(request);

        if (added) {
            System.out.println(
                    "SUCCESS: Relief request added!");
        } else {
            System.out.println(
                    "FAILED: Relief request not added.");
        }


        // =====================================
        // 2. READ
        // =====================================
        System.out.println(
                "\n=== 2. RELIEF REQUEST LIST ===");

        List<ReliefRequest> requests =
                dao.getAllReliefRequests();

        for (ReliefRequest r : requests) {
            System.out.println(r);
        }


        // =====================================
        // 3. UPDATE
        // =====================================
        System.out.println(
                "\n=== 3. UPDATE RELIEF REQUEST ===");

        request.setQuantityRequested(15);
        request.setPriority("Critical");
        request.setStatus("Approved");

        boolean updated =
                dao.updateReliefRequest(request);

        if (updated) {
            System.out.println(
                    "SUCCESS: Relief request updated!");
        } else {
            System.out.println(
                    "FAILED: Relief request not updated.");
        }


        // =====================================
        // 4. DELETE
        // =====================================
        System.out.println(
                "\n=== 4. DELETE RELIEF REQUEST ===");

        boolean deleted =
                dao.deleteReliefRequest("REQ005");

        if (deleted) {
            System.out.println(
                    "SUCCESS: Test relief request deleted!");
        } else {
            System.out.println(
                    "FAILED: Relief request not deleted.");
        }


        System.out.println(
                "\n=== RELIEF REQUEST CRUD TEST COMPLETE ===");
    }
}

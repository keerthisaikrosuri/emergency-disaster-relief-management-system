package test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.LocalDate;

import config.DBConnection;
import dao.DistributionDAO;
import dao.ReliefRequestDAO;
import model.Distribution;
import model.ReliefRequest;

public class DistributionDAOTest {

    public static void main(String[] args) {

        ReliefRequestDAO requestDAO =
                new ReliefRequestDAO();

        DistributionDAO distributionDAO =
                new DistributionDAO();

        // =====================================
        // 1. CREATE TEMP REQUEST
        // =====================================
        System.out.println(
                "=== 1. CREATE TEST REQUEST ===");

        ReliefRequest request =
                new ReliefRequest(
                        "REQ005",
                        "D001",
                        "V001",
                        "R001",
                        5,
                        LocalDate.of(2026, 10, 4),
                        "High",
                        "Approved"
                );

        boolean requestAdded =
                requestDAO.addReliefRequest(request);

        if (!requestAdded) {
            System.out.println(
                    "FAILED: Could not create test request.");
            return;
        }

        System.out.println(
                "SUCCESS: Test request created!");


        // =====================================
        // 2. PROCESS DISTRIBUTION
        // =====================================
        System.out.println(
                "\n=== 2. PROCESS DISTRIBUTION ===");

        Distribution distribution =
                new Distribution(
                        "DIST005",
                        "REQ005",
                        "R001",
                        5,
                        LocalDate.of(2026, 10, 4),
                        "Completed"
                );

        boolean result =
                distributionDAO.processDistribution(
                        distribution);

        if (result) {
            System.out.println(
                    "SUCCESS: Distribution processed!");
        } else {
            System.out.println(
                    "FAILED: Distribution not processed.");
            return;
        }


     // =====================================
     // 3. CLEAN TEST DATA
     // =====================================
     System.out.println(
             "\n=== 3. CLEAN TEST DATA ===");

     // -------------------------------------
     // A. Delete test distribution
     // -------------------------------------
     String deleteDistribution =
             "DELETE FROM Distribution " +
             "WHERE Distribution_ID = ?";

     try (Connection con =
                  DBConnection.getConnection();

          PreparedStatement ps =
                  con.prepareStatement(
                          deleteDistribution)) {

         ps.setString(1, "DIST005");
         ps.executeUpdate();

         System.out.println(
                 "Test distribution deleted.");

     } catch (Exception e) {
         e.printStackTrace();
     }


     // -------------------------------------
     // B. Restore the 5 units to R001
     // -------------------------------------
     String restoreStock =
             "UPDATE Resource " +
             "SET Quantity_Available = Quantity_Available + 5 " +
             "WHERE Resource_ID = 'R001'";

     try (Connection con =
                  DBConnection.getConnection();

          PreparedStatement ps =
                  con.prepareStatement(restoreStock)) {

         ps.executeUpdate();

         System.out.println(
                 "Resource stock restored.");

     } catch (Exception e) {
         e.printStackTrace();
     }


     // -------------------------------------
     // C. Delete test relief request
     // -------------------------------------
     boolean requestDeleted =
             requestDAO.deleteReliefRequest("REQ005");

     if (requestDeleted) {
         System.out.println(
                 "SUCCESS: Test records removed!");
     } else {
         System.out.println(
                 "WARNING: Test request not removed.");
     }


     System.out.println( "\n=== DISTRIBUTION TRANSACTION TEST COMPLETE ===");
    }
}
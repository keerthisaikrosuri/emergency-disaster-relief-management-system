package test;

import java.math.BigDecimal;
import java.util.List;

import dao.DashboardDAO;
import model.Resource;

public class DashboardDAOTest {

    public static void main(String[] args) {

        DashboardDAO dao =
                new DashboardDAO();


        System.out.println(
                "==========================================");

        System.out.println(
                " EMERGENCY RELIEF MANAGEMENT DASHBOARD");

        System.out.println(
                "==========================================");


        // =====================================
        // 1. ACTIVE DISASTERS
        // =====================================
        int disasters =
                dao.getActiveDisasterCount();

        System.out.println(
                "Active Disasters       : "
                        + disasters);


        // =====================================
        // 2. TOTAL VICTIMS
        // =====================================
        int victims =
                dao.getTotalVictimCount();

        System.out.println(
                "Total Victims          : "
                        + victims);


        // =====================================
        // 3. ACTIVE VOLUNTEERS
        // =====================================
        int volunteers =
                dao.getActiveVolunteerCount();

        System.out.println(
                "Active Volunteers      : "
                        + volunteers);


        // =====================================
        // 4. OPEN SHELTERS
        // =====================================
        int shelters =
                dao.getOpenShelterCount();

        System.out.println(
                "Open Shelters          : "
                        + shelters);


        // =====================================
        // 5. PENDING REQUESTS
        // =====================================
        int requests =
                dao.getPendingRequestCount();

        System.out.println(
                "Pending Requests       : "
                        + requests);


        // =====================================
        // 6. SHELTER OCCUPANCY
        // =====================================
        int occupancy =
                dao.getCurrentShelterOccupancy();

        System.out.println(
                "Current Occupancy      : "
                        + occupancy);


        // =====================================
        // 7. MONEY DONATIONS
        // =====================================
        BigDecimal donations =
                dao.getTotalMoneyDonations();

        System.out.println(
                "Money Donations        : "
                        + donations);


        // =====================================
        // 8. LOW STOCK COUNT
        // =====================================
        int lowStock =
                dao.getLowStockResourceCount();

        System.out.println(
                "Low Stock Resources    : "
                        + lowStock);


        // =====================================
        // 9. LOW STOCK DETAILS
        // =====================================
        System.out.println(
                "\n=== LOW STOCK RESOURCE DETAILS ===");

        List<Resource> resources =
                dao.getLowStockResources();

        if (resources.isEmpty()) {

            System.out.println(
                    "No low stock resources.");

        } else {

            for (Resource resource : resources) {

                System.out.println(
                        resource.getResourceId()
                        + " | "
                        + resource.getResourceName()
                        + " | Available: "
                        + resource.getQuantityAvailable()
                        + " | Minimum: "
                        + resource.getMinimumRequired());
            }
        }


        System.out.println(
                "\n==========================================");

        System.out.println(
                " DASHBOARD DAO TEST COMPLETE");

        System.out.println(
                "==========================================");
    }
}

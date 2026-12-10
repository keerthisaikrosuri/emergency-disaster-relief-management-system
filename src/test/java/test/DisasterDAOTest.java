package test;

import java.util.List;

import dao.DisasterDAO;
import model.Disaster;

public class DisasterDAOTest {

    public static void main(String[] args) {

        DisasterDAO disasterDAO = new DisasterDAO();

        List<Disaster> disasters =
                disasterDAO.getAllDisasters();

        System.out.println("=== DISASTER LIST ===");

        for (Disaster disaster : disasters) {

            System.out.println(
                    disaster.getDisasterId()
                    + " | "
                    + disaster.getDisasterName()
                    + " | "
                    + disaster.getLocation()
                    + " | "
                    + disaster.getSeverity()
                    + " | "
                    + disaster.getStatus()
            );
        }
    }
    
}

package test;

import java.time.LocalDate;

import dao.DisasterDAO;
import model.Disaster;

public class AddDisasterTest {

    public static void main(String[] args) {

        Disaster disaster = new Disaster(
                "D004",
                "Nalgonda Floods",
                "Flood",
                "Nalgonda",
                LocalDate.of(2026, 10, 4),
                null,
                "Medium",
                "Active",
                "Flooding reported in several areas"
        );

        DisasterDAO disasterDAO = new DisasterDAO();

        boolean result = disasterDAO.addDisaster(disaster);

        if (result) {
            System.out.println("SUCCESS: Disaster added to MySQL!");
        } else {
            System.out.println("FAILED: Disaster was not added.");
        }
    }
}
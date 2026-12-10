package test;

import java.time.LocalDate;

import dao.DisasterDAO;
import model.Disaster;

public class UpdateDisasterTest {

    public static void main(String[] args) {

        Disaster disaster = new Disaster(
                "D004",
                "Nalgonda Flood Emergency",
                "Flood",
                "Nalgonda",
                LocalDate.of(2026, 10, 4),
                null,
                "High",
                "Active",
                "Flood situation upgraded to high severity"
        );

        DisasterDAO dao = new DisasterDAO();

        boolean result = dao.updateDisaster(disaster);

        if (result) {
            System.out.println(
                    "SUCCESS: Disaster updated in MySQL!"
            );
        } else {
            System.out.println(
                    "FAILED: Disaster was not updated."
            );
        }
    }
}
package test;

import dao.DisasterDAO;

public class DeleteDisasterTest {

    public static void main(String[] args) {

        DisasterDAO dao = new DisasterDAO();

        boolean result = dao.deleteDisaster("D004");

        if (result) {
            System.out.println(
                    "SUCCESS: Disaster deleted from MySQL!"
            );
        } else {
            System.out.println(
                    "FAILED: Disaster was not deleted."
            );
        }
    }
}
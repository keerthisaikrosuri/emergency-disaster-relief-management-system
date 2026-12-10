package test;

import java.sql.Connection;
import config.DBConnection;

public class ConnectionTest {

    public static void main(String[] args) {

        try (Connection con = DBConnection.getConnection()) {

            if (con != null && !con.isClosed()) {
                System.out.println("SUCCESS: Java connected to MySQL!");
                System.out.println(
                    "Database: " + con.getCatalog()
                );
            }

        } catch (Exception e) {
            System.out.println("ERROR: Database connection failed.");
            e.printStackTrace();
        }
    }
}

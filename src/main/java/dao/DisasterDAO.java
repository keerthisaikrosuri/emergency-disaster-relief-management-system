package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import config.DBConnection;
import model.Disaster;

public class DisasterDAO {

    // =========================
    // 1. READ ALL DISASTERS
    // =========================
    public List<Disaster> getAllDisasters() {

        List<Disaster> disasters = new ArrayList<>();

        String sql = "SELECT * FROM Disaster";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Disaster disaster = new Disaster();

                disaster.setDisasterId(rs.getString("Disaster_ID"));
                disaster.setDisasterName(rs.getString("Disaster_Name"));
                disaster.setDisasterType(rs.getString("Disaster_Type"));
                disaster.setLocation(rs.getString("Location"));

                Date startDate = rs.getDate("Start_Date");
                if (startDate != null) {
                    disaster.setStartDate(startDate.toLocalDate());
                }

                Date endDate = rs.getDate("End_Date");
                if (endDate != null) {
                    disaster.setEndDate(endDate.toLocalDate());
                }

                disaster.setSeverity(rs.getString("Severity"));
                disaster.setStatus(rs.getString("Status"));
                disaster.setDescription(rs.getString("Description"));

                disasters.add(disaster);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return disasters;
    }


    // =========================
    // 2. ADD A NEW DISASTER
    // =========================
    public boolean addDisaster(Disaster disaster) {

        String sql =
                "INSERT INTO Disaster " +
                "(Disaster_ID, Disaster_Name, Disaster_Type, Location, " +
                "Start_Date, End_Date, Severity, Status, Description) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, disaster.getDisasterId());
            ps.setString(2, disaster.getDisasterName());
            ps.setString(3, disaster.getDisasterType());
            ps.setString(4, disaster.getLocation());

            ps.setDate(
                    5,
                    Date.valueOf(disaster.getStartDate())
            );

            if (disaster.getEndDate() != null) {

                ps.setDate(
                        6,
                        Date.valueOf(disaster.getEndDate())
                );

            } else {

                ps.setNull(
                        6,
                        java.sql.Types.DATE
                );
            }

            ps.setString(7, disaster.getSeverity());
            ps.setString(8, disaster.getStatus());
            ps.setString(9, disaster.getDescription());

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;
        }
    }
 // =========================
 // 3. UPDATE A DISASTER
 // =========================
 public boolean updateDisaster(Disaster disaster) {

     String sql =
             "UPDATE Disaster SET " +
             "Disaster_Name = ?, " +
             "Disaster_Type = ?, " +
             "Location = ?, " +
             "Start_Date = ?, " +
             "End_Date = ?, " +
             "Severity = ?, " +
             "Status = ?, " +
             "Description = ? " +
             "WHERE Disaster_ID = ?";

     try (Connection con = DBConnection.getConnection();
          PreparedStatement ps = con.prepareStatement(sql)) {

         ps.setString(1, disaster.getDisasterName());
         ps.setString(2, disaster.getDisasterType());
         ps.setString(3, disaster.getLocation());

         ps.setDate(4, Date.valueOf(disaster.getStartDate()));

         if (disaster.getEndDate() != null) {
             ps.setDate(5, Date.valueOf(disaster.getEndDate()));
         } else {
             ps.setNull(5, java.sql.Types.DATE);
         }

         ps.setString(6, disaster.getSeverity());
         ps.setString(7, disaster.getStatus());
         ps.setString(8, disaster.getDescription());

         // Which disaster should be updated?
         ps.setString(9, disaster.getDisasterId());

         return ps.executeUpdate() == 1;

     } catch (SQLException e) {
         e.printStackTrace();
         return false;
     }
 }
//=========================
//4. DELETE A DISASTER
//=========================
public boolean deleteDisaster(String disasterId) {

  String sql = "DELETE FROM Disaster WHERE Disaster_ID = ?";

  try (Connection con = DBConnection.getConnection();
       PreparedStatement ps = con.prepareStatement(sql)) {

      ps.setString(1, disasterId);

      return ps.executeUpdate() == 1;

  } catch (SQLException e) {
      e.printStackTrace();
      return false;
  }
}
} 


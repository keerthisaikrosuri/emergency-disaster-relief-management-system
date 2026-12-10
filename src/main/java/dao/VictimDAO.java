package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import config.DBConnection;
import model.Victim;

public class VictimDAO {

    // =========================
    // 1. CREATE - ADD VICTIM
    // =========================
    public boolean addVictim(Victim victim) {

        String sql =
                "INSERT INTO Victim " +
                "(Victim_ID, Disaster_ID, Name, Age, Gender, Phone, " +
                "Address, Medical_Status, Needs) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, victim.getVictimId());
            ps.setString(2, victim.getDisasterId());
            ps.setString(3, victim.getName());

            if (victim.getAge() != null) {
                ps.setInt(4, victim.getAge());
            } else {
                ps.setNull(4, Types.INTEGER);
            }

            ps.setString(5, victim.getGender());
            ps.setString(6, victim.getPhone());
            ps.setString(7, victim.getAddress());
            ps.setString(8, victim.getMedicalStatus());
            ps.setString(9, victim.getNeeds());

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    // =========================
    // 2. READ - GET ALL VICTIMS
    // =========================
    public List<Victim> getAllVictims() {

        List<Victim> victims = new ArrayList<>();

        String sql = "SELECT * FROM Victim";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Victim victim = new Victim();

                victim.setVictimId(rs.getString("Victim_ID"));
                victim.setDisasterId(rs.getString("Disaster_ID"));
                victim.setName(rs.getString("Name"));

                int age = rs.getInt("Age");

                if (rs.wasNull()) {
                    victim.setAge(null);
                } else {
                    victim.setAge(age);
                }

                victim.setGender(rs.getString("Gender"));
                victim.setPhone(rs.getString("Phone"));
                victim.setAddress(rs.getString("Address"));
                victim.setMedicalStatus(
                        rs.getString("Medical_Status"));
                victim.setNeeds(rs.getString("Needs"));

                victims.add(victim);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return victims;
    }


    // =========================
    // 3. UPDATE VICTIM
    // =========================
    public boolean updateVictim(Victim victim) {

        String sql =
                "UPDATE Victim SET " +
                "Disaster_ID = ?, " +
                "Name = ?, " +
                "Age = ?, " +
                "Gender = ?, " +
                "Phone = ?, " +
                "Address = ?, " +
                "Medical_Status = ?, " +
                "Needs = ? " +
                "WHERE Victim_ID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, victim.getDisasterId());
            ps.setString(2, victim.getName());

            if (victim.getAge() != null) {
                ps.setInt(3, victim.getAge());
            } else {
                ps.setNull(3, Types.INTEGER);
            }

            ps.setString(4, victim.getGender());
            ps.setString(5, victim.getPhone());
            ps.setString(6, victim.getAddress());
            ps.setString(7, victim.getMedicalStatus());
            ps.setString(8, victim.getNeeds());

            ps.setString(9, victim.getVictimId());

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    // =========================
    // 4. DELETE VICTIM
    // =========================
    public boolean deleteVictim(String victimId) {

        String sql =
                "DELETE FROM Victim WHERE Victim_ID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, victimId);

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}

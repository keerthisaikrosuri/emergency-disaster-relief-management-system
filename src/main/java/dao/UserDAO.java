
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.mindrot.jbcrypt.BCrypt;

import config.DBConnection;
import model.User;

public class UserDAO {

    // =========================================
    // LOGIN WITH BCRYPT
    // =========================================
    public User login(String username, String password) {

        String sql =
                "SELECT * FROM `User` " +
                "WHERE Username = ? " +
                "AND Status = 'Active'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    String storedHash =
                            rs.getString("Password_Hash");

                    if (storedHash != null &&
                            BCrypt.checkpw(password, storedHash)) {

                        return mapUser(rs);
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();

        } catch (IllegalArgumentException e) {
            System.err.println("Invalid stored password hash.");
        }

        return null;
    }

    // =========================================
    // FIND USER BY USERNAME
    // =========================================
    public User getUserByUsername(String username) {

        String sql =
                "SELECT * FROM `User` " +
                "WHERE Username = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapUser(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // =========================================
    // MAP DATABASE RECORD TO USER OBJECT
    // =========================================
    private User mapUser(ResultSet rs) throws SQLException {

        User user = new User();

        user.setUserId(rs.getString("User_ID"));
        user.setUsername(rs.getString("Username"));
        user.setPasswordHash(rs.getString("Password_Hash"));
        user.setFullName(rs.getString("Full_Name"));
        user.setRole(rs.getString("Role"));
        user.setStatus(rs.getString("Status"));

        if (rs.getTimestamp("Created_At") != null) {

            user.setCreatedAt(
                    rs.getTimestamp("Created_At")
                            .toLocalDateTime());
        }

        return user;
    }
}

package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * LoginDAO - Data Access Object for admin authentication.
 *
 * NOTE: Passwords are stored in plain text here as per the original spec.
 * In production, use BCrypt or another hashing algorithm.
 */
public class LoginDAO {

    /**
     * Validates admin credentials against the database.
     *
     * @param username entered username
     * @param password entered password
     * @return true if credentials match a record in the admin table
     */
    public boolean validate(String username, String password) {
        String sql = "SELECT * FROM admin WHERE username = ? AND password = ?";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            return rs.next(); // true if at least one row found

        } catch (SQLException e) {
            System.err.println("[LoginDAO] Validation error: " + e.getMessage());
        }
        return false;
    }
}

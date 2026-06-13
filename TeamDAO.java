package dao;

import model.Team;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * TeamDAO - CRUD operations for the 'team' table.
 */
public class TeamDAO {

    private final Connection con;

    public TeamDAO() {
        this.con = DBConnection.getConnection();
    }

    // ── Create ─────────────────────────────────────────────────────────────────

    /**
     * Inserts a new team into the database.
     *
     * @param name  team name
     * @param coach coach name
     * @param owner owner / franchise name
     */
    public boolean addTeam(String name, String coach, String owner) {
        String sql = "INSERT INTO team (name, coach, owner) VALUES (?, ?, ?)";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, coach);
            ps.setString(3, owner);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[TeamDAO] addTeam error: " + e.getMessage());
        }
        return false;
    }

    // ── Read ───────────────────────────────────────────────────────────────────

    /**
     * Returns all teams ordered by points descending (points table view).
     */
    public List<Team> getAllTeams() {
        List<Team> teams = new ArrayList<>();
        String sql = "SELECT * FROM team ORDER BY points DESC";
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                teams.add(mapRow(rs));
            }
        } catch (SQLException e) {
            System.err.println("[TeamDAO] getAllTeams error: " + e.getMessage());
        }
        return teams;
    }

    /**
     * Returns a single team by its ID.
     */
    public Team getTeamById(int id) {
        String sql = "SELECT * FROM team WHERE id = ?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) {
            System.err.println("[TeamDAO] getTeamById error: " + e.getMessage());
        }
        return null;
    }

    // ── Update ─────────────────────────────────────────────────────────────────

    /**
     * Updates an existing team's details.
     */
    public boolean updateTeam(int id, String name, String coach, String owner) {
        String sql = "UPDATE team SET name = ?, coach = ?, owner = ? WHERE id = ?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, coach);
            ps.setString(3, owner);
            ps.setInt(4, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[TeamDAO] updateTeam error: " + e.getMessage());
        }
        return false;
    }

    // ── Delete ─────────────────────────────────────────────────────────────────

    /**
     * Deletes a team by ID.
     */
    public boolean deleteTeam(int id) {
        String sql = "DELETE FROM team WHERE id = ?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[TeamDAO] deleteTeam error: " + e.getMessage());
        }
        return false;
    }

    // ── Helper ─────────────────────────────────────────────────────────────────

    private Team mapRow(ResultSet rs) throws SQLException {
        Team t = new Team();
        t.setId(rs.getInt("id"));
        t.setName(rs.getString("name"));
        t.setCoach(rs.getString("coach"));
        t.setOwner(rs.getString("owner"));
        t.setPoints(rs.getInt("points"));
        return t;
    }
}

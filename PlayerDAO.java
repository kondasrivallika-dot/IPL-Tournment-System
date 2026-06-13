package dao;

import model.Player;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * PlayerDAO - CRUD operations for the 'player' table.
 */
public class PlayerDAO {

    private final Connection con;

    public PlayerDAO() {
        this.con = DBConnection.getConnection();
    }

    // ── Create ─────────────────────────────────────────────────────────────────

    public boolean addPlayer(String name, String role, int teamId) {
        String sql = "INSERT INTO player (name, role, team_id) VALUES (?, ?, ?)";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, role);
            ps.setInt(3, teamId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[PlayerDAO] addPlayer error: " + e.getMessage());
        }
        return false;
    }

    // ── Read ───────────────────────────────────────────────────────────────────

    /** Returns all players with their team name via a JOIN. */
    public List<Player> getAllPlayers() {
        List<Player> list = new ArrayList<>();
        String sql = "SELECT p.*, t.name AS team_name " +
                     "FROM player p LEFT JOIN team t ON p.team_id = t.id " +
                     "ORDER BY t.name, p.name";
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                Player p = mapRow(rs);
                p.setTeamName(rs.getString("team_name")); // enriched field
                list.add(p);
            }
        } catch (SQLException e) {
            System.err.println("[PlayerDAO] getAllPlayers error: " + e.getMessage());
        }
        return list;
    }

    /** Returns players belonging to a specific team. */
    public List<Player> getPlayersByTeam(int teamId) {
        List<Player> list = new ArrayList<>();
        String sql = "SELECT * FROM player WHERE team_id = ? ORDER BY name";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, teamId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            System.err.println("[PlayerDAO] getPlayersByTeam error: " + e.getMessage());
        }
        return list;
    }

    public Player getPlayerById(int id) {
        String sql = "SELECT * FROM player WHERE id = ?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) {
            System.err.println("[PlayerDAO] getPlayerById error: " + e.getMessage());
        }
        return null;
    }

    // ── Update ─────────────────────────────────────────────────────────────────

    public boolean updatePlayer(int id, String name, String role, int teamId) {
        String sql = "UPDATE player SET name = ?, role = ?, team_id = ? WHERE id = ?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, role);
            ps.setInt(3, teamId);
            ps.setInt(4, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[PlayerDAO] updatePlayer error: " + e.getMessage());
        }
        return false;
    }

    // ── Delete ─────────────────────────────────────────────────────────────────

    public boolean deletePlayer(int id) {
        String sql = "DELETE FROM player WHERE id = ?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[PlayerDAO] deletePlayer error: " + e.getMessage());
        }
        return false;
    }

    // ── Helper ─────────────────────────────────────────────────────────────────

    private Player mapRow(ResultSet rs) throws SQLException {
        Player p = new Player();
        p.setId(rs.getInt("id"));
        p.setName(rs.getString("name"));
        p.setRole(rs.getString("role"));
        p.setTeamId(rs.getInt("team_id"));
        return p;
    }
}

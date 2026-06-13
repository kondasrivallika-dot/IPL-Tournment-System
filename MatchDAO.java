package dao;

import model.Match;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * MatchDAO - CRUD operations for the 'match_table' table.
 * Also handles automatic points update when a match result is recorded.
 */
public class MatchDAO {

    private final Connection con;

    public MatchDAO() {
        this.con = DBConnection.getConnection();
    }

    // ── Create ─────────────────────────────────────────────────────────────────

    /**
     * Records a match result and awards 2 points to the winning team.
     * Both operations are wrapped in a transaction for data integrity.
     */
    public boolean addMatch(String team1, String team2, String winner,
                             String matchDate, String venue) {
        String insertSql = "INSERT INTO match_table (team1, team2, winner, match_date, venue) " +
                           "VALUES (?, ?, ?, ?, ?)";
        String updateSql = "UPDATE team SET points = points + 2 WHERE name = ?";

        try {
            con.setAutoCommit(false); // begin transaction

            PreparedStatement ps = con.prepareStatement(insertSql);
            ps.setString(1, team1);
            ps.setString(2, team2);
            ps.setString(3, winner);
            ps.setString(4, matchDate);
            ps.setString(5, venue);
            ps.executeUpdate();

            // Award points to winner (if a winner is specified)
            if (winner != null && !winner.trim().isEmpty() && !winner.equalsIgnoreCase("No Result")) {
                PreparedStatement pts = con.prepareStatement(updateSql);
                pts.setString(1, winner);
                pts.executeUpdate();
            }

            con.commit(); // commit transaction
            return true;

        } catch (SQLException e) {
            System.err.println("[MatchDAO] addMatch error: " + e.getMessage());
            try { con.rollback(); } catch (SQLException ex) { /* ignore */ }
        } finally {
            try { con.setAutoCommit(true); } catch (SQLException ex) { /* ignore */ }
        }
        return false;
    }

    // ── Read ───────────────────────────────────────────────────────────────────

    public List<Match> getAllMatches() {
        List<Match> list = new ArrayList<>();
        String sql = "SELECT * FROM match_table ORDER BY id DESC";
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            System.err.println("[MatchDAO] getAllMatches error: " + e.getMessage());
        }
        return list;
    }

    public Match getMatchById(int id) {
        String sql = "SELECT * FROM match_table WHERE id = ?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) {
            System.err.println("[MatchDAO] getMatchById error: " + e.getMessage());
        }
        return null;
    }

    // ── Delete ─────────────────────────────────────────────────────────────────

    public boolean deleteMatch(int id) {
        String sql = "DELETE FROM match_table WHERE id = ?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[MatchDAO] deleteMatch error: " + e.getMessage());
        }
        return false;
    }

    // ── Helper ─────────────────────────────────────────────────────────────────

    private Match mapRow(ResultSet rs) throws SQLException {
        Match m = new Match();
        m.setId(rs.getInt("id"));
        m.setTeam1(rs.getString("team1"));
        m.setTeam2(rs.getString("team2"));
        m.setWinner(rs.getString("winner"));
        m.setMatchDate(rs.getString("match_date"));
        m.setVenue(rs.getString("venue"));
        return m;
    }
}

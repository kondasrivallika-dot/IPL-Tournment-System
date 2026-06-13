package model;

/**
 * Match - Model class representing an IPL match record.
 */
public class Match {

    private int    id;
    private String team1;
    private String team2;
    private String winner;
    private String matchDate;
    private String venue;

    // ── Constructors ──────────────────────────────────────────────────────────

    public Match() {}

    public Match(int id, String team1, String team2, String winner,
                 String matchDate, String venue) {
        this.id        = id;
        this.team1     = team1;
        this.team2     = team2;
        this.winner    = winner;
        this.matchDate = matchDate;
        this.venue     = venue;
    }

    // ── Getters & Setters ─────────────────────────────────────────────────────

    public int    getId()            { return id;   }
    public void   setId(int id)      { this.id = id; }

    public String getTeam1()           { return team1; }
    public void   setTeam1(String t)   { this.team1 = t; }

    public String getTeam2()           { return team2; }
    public void   setTeam2(String t)   { this.team2 = t; }

    public String getWinner()          { return winner; }
    public void   setWinner(String w)  { this.winner = w; }

    public String getMatchDate()         { return matchDate; }
    public void   setMatchDate(String d) { this.matchDate = d; }

    public String getVenue()           { return venue; }
    public void   setVenue(String v)   { this.venue = v; }

    @Override
    public String toString() {
        return "Match{id=" + id + ", " + team1 + " vs " + team2 + ", winner=" + winner + "}";
    }
}

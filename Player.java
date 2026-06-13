package model;

/**
 * Player - Model class representing an IPL cricket player.
 *
 * Assumption: 'teamName' is a transient/display field populated via JOIN in PlayerDAO;
 * it is NOT persisted directly in the player table.
 */
public class Player {

    private int    id;
    private String name;
    private String role;
    private int    teamId;

    /** Transient field – populated from a JOIN with the team table. */
    private String teamName;

    // ── Constructors ──────────────────────────────────────────────────────────

    public Player() {}

    public Player(int id, String name, String role, int teamId) {
        this.id     = id;
        this.name   = name;
        this.role   = role;
        this.teamId = teamId;
    }

    // ── Getters & Setters ─────────────────────────────────────────────────────

    public int    getId()            { return id;   }
    public void   setId(int id)      { this.id = id; }

    public String getName()          { return name; }
    public void   setName(String n)  { this.name = n; }

    public String getRole()          { return role; }
    public void   setRole(String r)  { this.role = r; }

    public int    getTeamId()            { return teamId; }
    public void   setTeamId(int teamId)  { this.teamId = teamId; }

    public String getTeamName()              { return teamName; }
    public void   setTeamName(String name)   { this.teamName = name; }

    @Override
    public String toString() {
        return "Player{id=" + id + ", name='" + name + "', role='" + role + "', teamId=" + teamId + "}";
    }
}

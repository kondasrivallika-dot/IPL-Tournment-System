package model;

/**
 * Team - Model class representing an IPL franchise.
 */
public class Team {

    private int    id;
    private String name;
    private String coach;
    private String owner;
    private int    points;

    // ── Constructors ──────────────────────────────────────────────────────────

    public Team() {}

    public Team(int id, String name, String coach, String owner, int points) {
        this.id     = id;
        this.name   = name;
        this.coach  = coach;
        this.owner  = owner;
        this.points = points;
    }

    // ── Getters & Setters ─────────────────────────────────────────────────────

    public int    getId()              { return id;     }
    public void   setId(int id)        { this.id = id;  }

    public String getName()            { return name;   }
    public void   setName(String name) { this.name = name; }

    public String getCoach()             { return coach;  }
    public void   setCoach(String coach) { this.coach = coach; }

    public String getOwner()             { return owner;  }
    public void   setOwner(String owner) { this.owner = owner; }

    public int  getPoints()              { return points; }
    public void setPoints(int points)    { this.points = points; }

    @Override
    public String toString() {
        return "Team{id=" + id + ", name='" + name + "', points=" + points + "}";
    }
}

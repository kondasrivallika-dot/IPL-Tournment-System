<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="dao.PlayerDAO, dao.TeamDAO, model.Player, model.Team, java.util.List" %>
<%-- Session guard --%>
<%
    if (session.getAttribute("admin") == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp"); return;
    }
    PlayerDAO playerDAO = new PlayerDAO();
    TeamDAO   teamDAO   = new TeamDAO();
    List<Player> players = playerDAO.getAllPlayers();
    List<Team>   teams   = teamDAO.getAllTeams();
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Players — IPL TMS</title>
    <link rel="stylesheet" href="../css/style.css">
</head>
<body>

<nav class="navbar">
    <a class="brand" href="dashboard.jsp">🏏 IPL TMS</a>
    <nav>
        <a href="team.jsp">Teams</a>
        <a href="player.jsp">Players</a>
        <a href="match.jsp">Matches</a>
        <a href="points.jsp">Points Table</a>
    </nav>
    <a href="../LoginServlet?action=logout" class="logout-btn">Logout</a>
</nav>

<div class="container">

    <!-- ── Add Player Form ────────────────────────────────── -->
    <div class="card">
        <h2>➕ Add New Player</h2>
        <div id="error-box" class="error-msg" style="display:none;"></div>
        <form action="../PlayerServlet" method="post" onsubmit="return validatePlayer()">
            <input type="hidden" name="action" value="add">
            <div class="form-group">
                <label>Player Name *</label>
                <input type="text" name="name" placeholder="e.g. Rohit Sharma">
            </div>
            <div class="form-group">
                <label>Role</label>
                <select name="role">
                    <option value="">-- Select Role --</option>
                    <option value="Batsman">Batsman</option>
                    <option value="Bowler">Bowler</option>
                    <option value="All-Rounder">All-Rounder</option>
                    <option value="Wicket-Keeper">Wicket-Keeper</option>
                </select>
            </div>
            <div class="form-group">
                <label>Team *</label>
                <select name="teamId">
                    <option value="0">-- Select Team --</option>
                    <% for (Team t : teams) { %>
                    <option value="<%= t.getId() %>"><%= t.getName() %></option>
                    <% } %>
                </select>
            </div>
            <button type="submit" class="btn btn-primary">Add Player</button>
        </form>
    </div>

    <!-- ── Players Table ──────────────────────────────────── -->
    <div class="card">
        <h2>📋 All Players</h2>
        <div class="table-wrapper">
            <table>
                <thead>
                    <tr>
                        <th>#</th>
                        <th>Name</th>
                        <th>Role</th>
                        <th>Team</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                <% if (players.isEmpty()) { %>
                    <tr><td colspan="5" style="text-align:center;color:var(--text-muted);">No players added yet.</td></tr>
                <% } else { for (Player p : players) { %>
                    <tr>
                        <td><%= p.getId() %></td>
                        <td><%= p.getName() %></td>
                        <td><%= p.getRole() != null ? p.getRole() : "—" %></td>
                        <td><%= p.getTeamName() != null ? p.getTeamName() : "—" %></td>
                        <td>
                            <a href="../PlayerServlet?action=delete&id=<%= p.getId() %>"
                               class="btn btn-danger"
                               style="padding:5px 12px; font-size:0.8rem;"
                               onclick="return confirmDelete()">Delete</a>
                        </td>
                    </tr>
                <% }} %>
                </tbody>
            </table>
        </div>
    </div>

</div>

<script src="../js/validation.js"></script>
</body>
</html>

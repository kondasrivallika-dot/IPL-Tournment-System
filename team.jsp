<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="dao.TeamDAO, model.Team, java.util.List" %>
<%-- Session guard --%>
<%
    if (session.getAttribute("admin") == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp"); return;
    }
    TeamDAO teamDAO = new TeamDAO();
    List<Team> teams = teamDAO.getAllTeams();
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Teams — IPL TMS</title>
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

    <!-- ── Add Team Form ──────────────────────────────────── -->
    <div class="card">
        <h2>➕ Add New Team</h2>
        <div id="error-box" class="error-msg" style="display:none;"></div>
        <form action="../TeamServlet" method="post" onsubmit="return validateTeam()">
            <input type="hidden" name="action" value="add">
            <div class="form-group">
                <label>Team Name *</label>
                <input type="text" name="name" placeholder="e.g. Mumbai Indians">
            </div>
            <div class="form-group">
                <label>Coach</label>
                <input type="text" name="coach" placeholder="e.g. Mark Boucher">
            </div>
            <div class="form-group">
                <label>Owner / Franchise</label>
                <input type="text" name="owner" placeholder="e.g. Reliance Industries">
            </div>
            <button type="submit" class="btn btn-primary">Add Team</button>
        </form>
    </div>

    <!-- ── Teams Table ──────────────────────────────────────── -->
    <div class="card">
        <h2>📋 All Teams</h2>
        <div class="table-wrapper">
            <table>
                <thead>
                    <tr>
                        <th>#</th>
                        <th>Team Name</th>
                        <th>Coach</th>
                        <th>Owner</th>
                        <th>Points</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                <% if (teams.isEmpty()) { %>
                    <tr><td colspan="6" style="text-align:center;color:var(--text-muted);">No teams added yet.</td></tr>
                <% } else { for (Team t : teams) { %>
                    <tr>
                        <td><%= t.getId() %></td>
                        <td><%= t.getName() %></td>
                        <td><%= t.getCoach() != null ? t.getCoach() : "—" %></td>
                        <td><%= t.getOwner() != null ? t.getOwner() : "—" %></td>
                        <td><strong><%= t.getPoints() %></strong></td>
                        <td>
                            <a href="../TeamServlet?action=delete&id=<%= t.getId() %>"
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

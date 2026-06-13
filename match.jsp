<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="dao.MatchDAO, dao.TeamDAO, model.Match, model.Team, java.util.List" %>
<%-- Session guard --%>
<%
    if (session.getAttribute("admin") == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp"); return;
    }
    MatchDAO matchDAO = new MatchDAO();
    TeamDAO  teamDAO  = new TeamDAO();
    List<Match> matches = matchDAO.getAllMatches();
    List<Team>  teams   = teamDAO.getAllTeams();
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Matches — IPL TMS</title>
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

    <!-- ── Add Match Form ─────────────────────────────────── -->
    <div class="card">
        <h2>➕ Record Match Result</h2>
        <div id="error-box" class="error-msg" style="display:none;"></div>
        <form action="../MatchServlet" method="post" onsubmit="return validateMatch()">
            <input type="hidden" name="action" value="add">

            <div style="display:grid; grid-template-columns:1fr 1fr; gap:16px;">
                <div class="form-group">
                    <label>Team 1 *</label>
                    <select name="team1" id="team1" onchange="updateWinnerOptions()">
                        <option value="">-- Select Team --</option>
                        <% for (Team t : teams) { %>
                        <option value="<%= t.getName() %>"><%= t.getName() %></option>
                        <% } %>
                    </select>
                </div>
                <div class="form-group">
                    <label>Team 2 *</label>
                    <select name="team2" id="team2" onchange="updateWinnerOptions()">
                        <option value="">-- Select Team --</option>
                        <% for (Team t : teams) { %>
                        <option value="<%= t.getName() %>"><%= t.getName() %></option>
                        <% } %>
                    </select>
                </div>
            </div>

            <div style="display:grid; grid-template-columns:1fr 1fr 1fr; gap:16px;">
                <div class="form-group">
                    <label>Winner *</label>
                    <select name="winner" id="winner">
                        <option value="">-- Select Winner --</option>
                        <option value="No Result">No Result</option>
                    </select>
                </div>
                <div class="form-group">
                    <label>Match Date</label>
                    <input type="date" name="matchDate">
                </div>
                <div class="form-group">
                    <label>Venue</label>
                    <input type="text" name="venue" placeholder="e.g. Wankhede Stadium">
                </div>
            </div>

            <button type="submit" class="btn btn-primary">Save Match</button>
        </form>
    </div>

    <!-- ── Matches Table ──────────────────────────────────── -->
    <div class="card">
        <h2>📋 All Matches</h2>
        <div class="table-wrapper">
            <table>
                <thead>
                    <tr>
                        <th>#</th><th>Team 1</th><th>Team 2</th>
                        <th>Winner</th><th>Date</th><th>Venue</th><th>Action</th>
                    </tr>
                </thead>
                <tbody>
                <% if (matches.isEmpty()) { %>
                    <tr><td colspan="7" style="text-align:center;color:var(--text-muted);">No matches recorded yet.</td></tr>
                <% } else { for (Match m : matches) { %>
                    <tr>
                        <td><%= m.getId() %></td>
                        <td><%= m.getTeam1() %></td>
                        <td><%= m.getTeam2() %></td>
                        <td><strong style="color:var(--success)"><%= m.getWinner() != null ? m.getWinner() : "—" %></strong></td>
                        <td><%= m.getMatchDate() != null ? m.getMatchDate() : "—" %></td>
                        <td><%= m.getVenue() != null ? m.getVenue() : "—" %></td>
                        <td>
                            <a href="../MatchServlet?action=delete&id=<%= m.getId() %>"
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
<script>
    // Dynamically populate winner dropdown based on selected teams
    function updateWinnerOptions() {
        const t1  = document.getElementById('team1').value;
        const t2  = document.getElementById('team2').value;
        const sel = document.getElementById('winner');
        sel.innerHTML = '<option value="">-- Select Winner --</option><option value="No Result">No Result</option>';
        if (t1) sel.innerHTML += `<option value="${t1}">${t1}</option>`;
        if (t2) sel.innerHTML += `<option value="${t2}">${t2}</option>`;
    }
</script>
</body>
</html>

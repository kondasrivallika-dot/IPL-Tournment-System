<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="dao.TeamDAO, model.Team, java.util.List" %>
<%-- Session guard --%>
<%
    if (session.getAttribute("admin") == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp"); return;
    }
    TeamDAO teamDAO = new TeamDAO();
    List<Team> teams = teamDAO.getAllTeams(); // already sorted by points DESC
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Points Table — IPL TMS</title>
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
    <div class="card">
        <h2>🏆 IPL Points Table</h2>
        <div class="table-wrapper">
            <table>
                <thead>
                    <tr>
                        <th>Rank</th>
                        <th>Team</th>
                        <th>Coach</th>
                        <th>Owner</th>
                        <th>Points</th>
                    </tr>
                </thead>
                <tbody>
                <% if (teams.isEmpty()) { %>
                    <tr><td colspan="5" style="text-align:center;color:var(--text-muted);">No teams yet.</td></tr>
                <% } else {
                    int rank = 1;
                    for (Team t : teams) {
                        String rankClass = rank == 1 ? "rank-1" : rank == 2 ? "rank-2" : rank == 3 ? "rank-3" : "";
                %>
                    <tr>
                        <td class="<%= rankClass %>">
                            <%= rank == 1 ? "🥇" : rank == 2 ? "🥈" : rank == 3 ? "🥉" : rank %>
                        </td>
                        <td class="<%= rankClass %>"><%= t.getName() %></td>
                        <td><%= t.getCoach() != null ? t.getCoach() : "—" %></td>
                        <td><%= t.getOwner() != null ? t.getOwner() : "—" %></td>
                        <td class="<%= rankClass %>"><strong><%= t.getPoints() %></strong></td>
                    </tr>
                <% rank++; }} %>
                </tbody>
            </table>
        </div>
    </div>
</div>

</body>
</html>

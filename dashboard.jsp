<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%-- Session guard: redirect to login if not authenticated --%>
<%
    if (session.getAttribute("admin") == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
    String adminUser = (String) session.getAttribute("admin");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard — IPL TMS</title>
    <link rel="stylesheet" href="../css/style.css">
</head>
<body>

<!-- ── Navbar ──────────────────────────────────────────────── -->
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

<!-- ── Main Content ────────────────────────────────────────── -->
<div class="container">

    <h1 style="margin-bottom:8px;">Welcome, <%= adminUser %>!</h1>
    <p style="color:var(--text-muted); margin-bottom:8px;">IPL Tournament Management Dashboard</p>

    <div class="dash-grid">

        <a href="team.jsp" class="dash-card">
            <div class="icon">🏟️</div>
            <h3>Manage Teams</h3>
            <p style="color:var(--text-muted);font-size:0.85rem;margin-top:6px;">Add, view, edit teams</p>
        </a>

        <a href="player.jsp" class="dash-card">
            <div class="icon">🏏</div>
            <h3>Manage Players</h3>
            <p style="color:var(--text-muted);font-size:0.85rem;margin-top:6px;">Add, view, edit players</p>
        </a>

        <a href="match.jsp" class="dash-card">
            <div class="icon">📋</div>
            <h3>Manage Matches</h3>
            <p style="color:var(--text-muted);font-size:0.85rem;margin-top:6px;">Record match results</p>
        </a>

        <a href="points.jsp" class="dash-card">
            <div class="icon">🏆</div>
            <h3>Points Table</h3>
            <p style="color:var(--text-muted);font-size:0.85rem;margin-top:6px;">Live standings</p>
        </a>

    </div>
</div>

</body>
</html>

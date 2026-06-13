<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Error — IPL TMS</title>
    <link rel="stylesheet" href="../css/style.css">
</head>
<body>
<div style="display:flex;flex-direction:column;align-items:center;justify-content:center;min-height:100vh;text-align:center;">
    <h1 style="font-size:5rem;color:var(--accent);">⚠️</h1>
    <h2 style="margin:16px 0 8px;">Something went wrong</h2>
    <p style="color:var(--text-muted);margin-bottom:24px;">
        <%= request.getAttribute("javax.servlet.error.message") != null
            ? request.getAttribute("javax.servlet.error.message")
            : "An unexpected error occurred." %>
    </p>
    <a href="dashboard.jsp" class="btn btn-primary">Back to Dashboard</a>
</div>
</body>
</html>

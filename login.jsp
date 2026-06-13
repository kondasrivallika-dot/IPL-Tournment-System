<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>IPL Admin Login</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<div class="login-wrapper">
    <div class="login-card">

        <h1>🏏 IPL</h1>
        <p class="subtitle">Tournament Management System</p>

        <!-- Error message on failed login -->
        <% if ("1".equals(request.getParameter("error"))) { %>
        <div class="error-msg">Invalid username or password.</div>
        <% } %>

        <div id="error-box" class="error-msg" style="display:none;"></div>

        <form action="LoginServlet" method="post" onsubmit="return validateLogin()">

            <div class="form-group">
                <label for="username">Username</label>
                <input type="text" id="username" name="username"
                       placeholder="Enter username" autocomplete="username">
            </div>

            <div class="form-group">
                <label for="password">Password</label>
                <input type="password" id="password" name="password"
                       placeholder="Enter password" autocomplete="current-password">
            </div>

            <button type="submit" class="btn btn-primary" style="width:100%; margin-top:8px;">
                Login
            </button>

        </form>
    </div>
</div>

<script src="js/validation.js"></script>
</body>
</html>

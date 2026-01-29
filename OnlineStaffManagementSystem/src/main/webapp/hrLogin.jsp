<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>HR login</title>
<link rel="stylesheet" type="text/css" href="CSS/hrLogin.css">
</head>
<body>


<div class="login-container">
        <h2>Login</h2>
        <% String errorMessage = (String) request.getAttribute("errorMessage"); %>
<% if (errorMessage != null) { %>
    <p class="error-message"><%= errorMessage %></p>
<% } %>

        <form action="login" method="post">
            <label for="email">Email</label>
            <input type="email" name="hremail" id="email" required>

            <label for="password">Password</label>
            <input type="password" name="hrpassword" id="password" required>

            <button type="submit">Login</button>
        </form>
    </div>
    
    



</body>
</html>
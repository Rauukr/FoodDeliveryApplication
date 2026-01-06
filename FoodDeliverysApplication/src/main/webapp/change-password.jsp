<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.rau.model.User" %>


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Change Password</title>

<style>
body {
    background: #f4f6fb;
    font-family: "Segoe UI", sans-serif;
    padding: 20px;
}

.pass-container {
    max-width: 500px;
    margin: auto;
    background: #fff;
    padding: 25px;
    border-radius: 16px;
    box-shadow: 0 15px 35px rgba(0,0,0,0.1);
}

h1 {
    text-align: center;
    margin-bottom: 25px;
}

.form-group {
    margin-bottom: 18px;
}

label {
    font-size: 14px;
    color: #666;
}

input {
    width: 100%;
    padding: 10px;
    border-radius: 10px;
    border: 1px solid #ccc;
    font-size: 15px;
}

.btn-save {
    width: 100%;
    padding: 12px;
    border-radius: 25px;
    border: none;
    background: #ff5722;
    color: white;
    font-size: 16px;
    cursor: pointer;
}

.btn-save:hover {
    background: #e64a19;
}

.msg-error {
    background: #fdecea;
    color: #d32f2f;
    padding: 10px;
    border-radius: 10px;
    margin-bottom: 15px;
}

.msg-success {
    background: #e8f5e9;
    color: #2e7d32;
    padding: 10px;
    border-radius: 10px;
    margin-bottom: 15px;
}
</style>
</head>

<body>
<%@ include file="navbar.jsp" %>
<%
if (user == null) {
    response.sendRedirect("login.jsp");
}
String error = (String) request.getAttribute("error");
String success = (String) request.getAttribute("success");
%>

<div class="pass-container">
    <h1>🔐 Change Password</h1>

    <% if (error != null) { %>
        <div class="msg-error"><%= error %></div>
    <% } %>

    <% if (success != null) { %>
        <div class="msg-success"><%= success %></div>
    <% } %>

    <form action="change-password" method="post">

        <div class="form-group">
            <label>Old Password</label>
            <input type="password" name="oldPassword" required>
        </div>

        <div class="form-group">
            <label>New Password</label>
            <input type="password" name="newPassword" required>
        </div>

        <div class="form-group">
            <label>Confirm New Password</label>
            <input type="password" name="confirmPassword" required>
        </div>

        <button type="submit" class="btn-save">🔄 Update Password</button>
    </form>
</div>

</body>
</html>

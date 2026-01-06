<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.rau.model.User" %>


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Profile</title>

<style>
body {
    background: #f4f6fb;
    font-family: "Segoe UI", sans-serif;
    padding: 20px;
}

.edit-container {
    max-width: 600px;
    margin: auto;
    background: #fff;
    border-radius: 16px;
    padding: 25px;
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

input, textarea {
    width: 100%;
    padding: 10px;
    border-radius: 10px;
    border: 1px solid #ccc;
    font-size: 15px;
}

textarea {
    resize: none;
}

.btn-save {
    width: 100%;
    padding: 12px;
    border-radius: 25px;
    border: none;
    background: #2196f3;
    color: white;
    font-size: 16px;
    cursor: pointer;
}

.btn-save:hover {
    background: #1e88e5;
}
</style>
</head>

<body>
<%@ include file="navbar.jsp" %>
<%

if (user == null) {
    response.sendRedirect("login.jsp");
}
%>
<div class="edit-container">
    <h1>✏️ Edit Profile</h1>

    <form action="edit-profile" method="post">

        <div class="form-group">
            <label>Name</label>
            <input type="text" name="name" value="<%= user.getUsername() %>" required>
        </div>

        <div class="form-group">
            <label>Phone</label>
            <input type="text" name="phone" value="<%= user.getPhoneNumber() %>" required>
        </div>

        <div class="form-group">
            <label>Address</label>
            <textarea name="address" rows="4" required><%= user.getAddress() %></textarea>
        </div>

        <button type="submit" class="btn-save">💾 Save Changes</button>
    </form>
</div>

</body>
</html>

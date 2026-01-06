
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.rau.model.User" %>


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Profile</title>

<style>
* {
    margin: 0;
    padding: 0;
    box-sizing: border-box;
    font-family: "Segoe UI", sans-serif;
}

main {
    background: #f4f6fb;
    padding: 20px;
}

/* ===== CONTAINER ===== */
.profile-container {
    max-width: 780px;
    margin: auto;
    background: #ffffff;
    border-radius: 18px;
    padding: 25px;
    box-shadow: 0 15px 35px rgba(0,0,0,0.1);
}

/* ===== HEADER ===== */
.profile-header {
    text-align: center;
    margin-bottom: 25px;
}

.profile-header h1 {
    font-size: 28px;
    color: #333;
}

/* ===== IMAGE ===== */
.profile-image-box {
    text-align: center;
    margin-bottom: 25px;
}

.profile-image-box img {
    width: 130px;
    height: 130px;
    border-radius: 50%;
    object-fit: cover;
    border: 4px solid #ff5722;
    margin-bottom: 10px;
}

/* ===== UPLOAD ===== */
.upload-form input[type="file"] {
    margin: 10px auto;
    display: block;
}

.upload-btn {
    background: #ff5722;
    color: #fff;
    padding: 8px 22px;
    border-radius: 20px;
    border: none;
    cursor: pointer;
    font-size: 14px;
}

.upload-btn:hover {
    background: #e64a19;
}

/* ===== DETAILS ===== */
.profile-details {
    display: grid;
    grid-template-columns: 1fr 1fr;
    gap: 18px;
}

/* ===== CARD ===== */
.detail-card {
    background: #f9fafc;
    padding: 15px;
    border-radius: 12px;
}

.detail-card label {
    font-size: 13px;
    color: #777;
}

.detail-card p {
    font-size: 16px;
    font-weight: 600;
    color: #333;
    margin-top: 5px;
}

/* ===== FULL WIDTH ===== */
.full-width {
    grid-column: 1 / -1;
}

/* ===== ACTIONS ===== */
.profile-actions {
    margin-top: 25px;
    display: flex;
    justify-content: center;
    gap: 15px;
}

.btn {
    padding: 10px 24px;
    border-radius: 25px;
    border: none;
    font-size: 15px;
    cursor: pointer;
}

.btn-edit {
    background: #2196f3;
    color: white;
}

.btn-logout {
    background: #f44336;
    color: white;
}

.btn:hover {
    opacity: 0.9;
}

/* ===== RESPONSIVE ===== */
@media (max-width: 600px) {
    .profile-details {
        grid-template-columns: 1fr;
    }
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
<main>
<div class="profile-container">

    <!-- HEADER -->
    <div class="profile-header">
        <h1>👤 My Profile</h1>
    </div>

    <!-- PROFILE IMAGE -->
    <div class="profile-image-box">
        <img src="uploads/<%= user.getProfileImage() != null ? user.getProfileImage() : "default.png" %>">

        <form action="uploadProfileImage" method="post"
              enctype="multipart/form-data" class="upload-form">
            <input type="file" name="profileImage" required>
            <button type="submit" class="upload-btn">Upload Photo</button>
        </form>
    </div>

    <!-- USER DETAILS -->
    <div class="profile-details">

        <div class="detail-card">
            <label>Name</label>
            <p><%= user.getUsername() %></p>
        </div>

        <div class="detail-card">
            <label>Email</label>
            <p><%= user.getEmail() %></p>
        </div>

        <div class="detail-card">
            <label>Phone</label>
            <p><%= user.getPhoneNumber() %></p>
        </div>

        <div class="detail-card full-width">
            <label>Address</label>
            <p><%= user.getAddress() %></p>
        </div>

    </div>

    <!-- ACTIONS -->
    <div class="profile-actions">
        <a href="edit-profile.jsp">
            <button class="btn btn-edit">✏️ Edit Profile</button>
        </a>

        <a href="logout">
            <button class="btn btn-logout">🚪 Logout</button>
        </a>
         <a href="my-orders">
            <button class="btn btn-logout">🚪 My Order</button>
        </a>
        <a href="change-password.jsp">
    <button class="btn btn-edit">🔐 Change Password</button>
</a>
        
    </div>

</div>
</main>
</body>
</html>

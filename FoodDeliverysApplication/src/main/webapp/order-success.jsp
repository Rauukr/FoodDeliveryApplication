<%@page import="com.rau.model.User"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Order Placed</title>

<style>
body{
    margin:0;
    height:100vh;
    display:flex;
    justify-content:center;
    align-items:center;
    background:linear-gradient(135deg,#00b09b,#96c93d);
    font-family:'Segoe UI',sans-serif;
}

.success-box{
    background:#fff;
    padding:40px;
    border-radius:20px;
    width:90%;
    max-width:500px;
    text-align:center;
    box-shadow:0 20px 50px rgba(0,0,0,.25);
    animation:pop 0.6s ease;
}

@keyframes pop{
    from{transform:scale(.8); opacity:0;}
    to{transform:scale(1); opacity:1;}
}

.success-icon{
    font-size:70px;
    color:#4caf50;
}

h1{
    margin:15px 0;
    color:#2e7d32;
}

p{
    color:#555;
    font-size:16px;
}

.btn-group{
    margin-top:25px;
    display:flex;
    gap:15px;
    justify-content:center;
}

.btn{
    padding:12px 20px;
    border-radius:25px;
    text-decoration:none;
    font-weight:bold;
    transition:.3s;
}

.btn-orders{
    background:#ff5722;
    color:#fff;
}

.btn-home{
    background:#eee;
    color:#333;
}

.btn:hover{
    transform:scale(1.05);
}
</style>
</head>

<body>

<div class="success-box">
    <div class="success-icon">✅</div>
    <h1>Order Placed Successfully!</h1>
    <p>Your food is being prepared 🍽️</p>

    <div class="btn-group">
    <%
User user = (User) session.getAttribute("user");
if (user == null) {
    response.sendRedirect("login.jsp");
    return;
}
%>
        <a href="my-orders" class="btn btn-orders">📦 My Orders</a>
        <a href="restaurantss" class="btn btn-home">🏠 Home</a>
    </div>
</div>

</body>
</html>

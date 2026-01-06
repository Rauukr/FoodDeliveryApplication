<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register | Foodie India</title>

<style>
*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:'Segoe UI',sans-serif;
}

main{
    height:100vh;
    background:linear-gradient(135deg,#fff3e0,#ffe0b2);
    display:flex;
    justify-content:center;
    align-items:center;
}

.register-box{
    width:420px;
    background:white;
    padding:35px;
    border-radius:20px;
    box-shadow:0 30px 80px rgba(0,0,0,0.3);
    animation:slideIn .8s ease;
}

@keyframes slideIn{
    from{opacity:0;transform:translateY(30px);}
    to{opacity:1;transform:translateY(0);}
}

.register-box h2{
    text-align:center;
    color:#0072ff;
    margin-bottom:25px;
}

.input-group{
    margin-bottom:15px;
}

.input-group label{
    font-weight:600;
    color:#444;
}

.input-group input,
.input-group textarea{
    width:100%;
    padding:10px;
    border-radius:12px;
    border:1px solid #ccc;
    outline:none;
    margin-top:5px;
}

.input-group input:focus,
.input-group textarea:focus{
    border-color:#0072ff;
    box-shadow:0 0 8px rgba(0,114,255,.4);
}

.btn{
    width:100%;
    padding:12px;
    border:none;
    border-radius:20px;
    background:linear-gradient(135deg,#0072ff,#00c6ff);
    color:white;
    font-size:16px;
    font-weight:bold;
    cursor:pointer;
    transition:.4s;
}

.btn:hover{
    transform:scale(1.05);
    box-shadow:0 12px 30px rgba(0,114,255,.6);
}

.text{
    margin-top:15px;
    text-align:center;
}

.text a{
    color:#0072ff;
    font-weight:bold;
    text-decoration:none;
}

.error{
    color:red;
    text-align:center;
    margin-bottom:10px;
}
</style>
</head>

<body>
<%@ include file="navbar.jsp" %>
<main>
<div class="register-box">
    <h2>📝 Register</h2>

    <% if(request.getParameter("error") != null){ %>
        <div class="error">Registration Failed! Try Again</div>
    <% } %>

    <form action="register" method="post">

        <div class="input-group">
            <label>Username</label>
            <input type="text" name="username" required>
        </div>

        <div class="input-group">
            <label>Email</label>
            <input type="email" name="email" required>
        </div>

        <div class="input-group">
            <label>Password</label>
            <input type="password" name="password" required>
        </div>

        <div class="input-group">
            <label>Phone</label>
            <input type="text" name="phone">
        </div>

        <div class="input-group">
            <label>Address</label>
            <textarea name="address" rows="2"></textarea>
        </div>

        <button class="btn">Register</button>
    </form>

    <div class="text">
        Already have an account? <a href="login.jsp">Login</a>
    </div>
</div>
</main>
</body>
</html>

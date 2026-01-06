<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login | Foodie India</title>

<style>
*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:'Segoe UI',sans-serif;
}

main{
    background:linear-gradient(135deg,#fff3e0,#ffe0b2);
    height:100vh;
    display:flex;
    justify-content:center;
    align-items:center;
}

.login-box{
    width:380px;
    background:rgba(255,255,255,0.95);
    padding:35px;
    border-radius:20px;
    box-shadow:0 30px 80px rgba(0,0,0,0.3);
    animation:floatBox 3s ease-in-out infinite;
}

@keyframes floatBox{
    0%{transform:translateY(0);}
    50%{transform:translateY(-8px);}
    100%{transform:translateY(0);}
}

.login-box h2{
    text-align:center;
    color:#ff5722;
    margin-bottom:25px;
}

.input-group{
    margin-bottom:18px;
}

.input-group label{
    font-weight:600;
    color:#555;
}

.input-group input{
    width:100%;
    padding:12px;
    border-radius:12px;
    border:1px solid #ccc;
    outline:none;
    margin-top:6px;
    transition:.3s;
}

.input-group input:focus{
    border-color:#ff5722;
    box-shadow:0 0 10px rgba(255,87,34,.4);
}

.btn{
    width:100%;
    padding:12px;
    border:none;
    border-radius:20px;
    background:linear-gradient(135deg,#ff5722,#ff7043);
    color:white;
    font-size:16px;
    font-weight:bold;
    cursor:pointer;
    transition:.4s;
}

.btn:hover{
    transform:scale(1.05);
    box-shadow:0 12px 30px rgba(255,87,34,.6);
}

.text{
    margin-top:15px;
    text-align:center;
}

.text a{
    color:#ff5722;
    text-decoration:none;
    font-weight:bold;
}

.msg{
    text-align:center;
    margin-bottom:12px;
    color:green;
}

.error{
    text-align:center;
    margin-bottom:12px;
    color:red;
}
</style>
</head>

<body>
<%@ include file="navbar.jsp" %>
<main>
<div class="login-box">
    <h2>🔐 Login</h2>

    <% if(request.getParameter("error") != null){ %>
        <div class="error">Invalid Email or Password</div>
    <% } %>

    <% if(request.getParameter("msg") != null){ %>
        <div class="msg">Registered Successfully! Please Login</div>
    <% } %>

    <form action="login" method="post">
        <div class="input-group">
            <label>Email</label>
            <input type="email" name="email" required>
        </div>

        <div class="input-group">
            <label>Password</label>
            <input type="password" name="password" required>
        </div>

        <button type="submit" class="btn">Login</button>
    </form>

    <div class="text">
        New user? <a href="register.jsp">Create Account</a>
    </div>
</div>
</main>
</body>
</html>

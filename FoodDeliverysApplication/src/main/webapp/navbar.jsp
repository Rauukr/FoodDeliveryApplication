
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="com.rau.model.Cart" %>
    <%@page import="com.rau.model.User"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style>
*{margin:0;padding:0;box-sizing:border-box;font-family:'Segoe UI',sans-serif;}
body{
  background: linear-gradient(135deg,#fff3e0,#ffe0b2);
  min-height: 100vh;
}
/* NAVBAR */
nav{
  background: #E63946;
    color: #fff;
  padding:15px;
  display:flex;
  justify-content:space-between;
  align-items:cente
  gap:20px;
  flex-wrap:wrap;
  box-shadow:0 12px 30px rgba(0,0,0,.25);
  position: sticky;
  top:0;
  z-index:100;
}

/* LOGO */
.logo{
  color:#fff;
  font-size:28px;
  font-weight:800;
  letter-spacing:1px;
  animation:logoPulse 2.5s infinite;
}
@keyframes logoPulse{
  0%{transform:scale(1);}
  50%{transform:scale(1.08);text-shadow:0 0 15px rgba(255,255,255,.9);}
  100%{transform:scale(1);}
}



/* MENU */
.menu{
  display:flex;
  gap:28px;
}
.menu a{
  color:white;
  text-decoration:none;
  font-size:16px;
  position:relative;
  padding:6px 6px 6px 28px;
  transition:.3s ease;
}
/* CSS ICONS */
.menu a::before{
  position:absolute;
  left:0;
  top:50%;
  transform:translateY(-50%);
  font-size:18px;
}
.menu a.home::before{ content:"🏠"; }
.menu a.login::before{ content:"🔑"; }
.menu a.cart::before{ content:"🛒"; }
.menu a.profile::before{ content:"👤"; }
/* underline */
.menu a::after{
  content:'';
  position:absolute;
  width:0;
  height:3px;
  background:white;
  left:50%;
  bottom:-6px;
  border-radius:10px;
  transition:.3s;
}
.menu a:hover{
  transform:translateY(-3px);
  text-shadow:0 4px 12px rgba(255,255,255,.9);
}
.menu a:hover::after{
  width:100%; left:0;
}



.navbar {
    position: sticky;
    top: 0;
    z-index: 999;
    background:blue;
    display: flex;
    justify-content: space-between;
    align-items: center;
    padding: 14px 30px;
    box-shadow: 0 4px 12px rgba(0,0,0,.08);
}

.nav-left a {
    margin-right: 20px;
    font-weight: 600;
    color: #333;
    text-decoration: none;
}

.cart-icon {
    position: relative;
    font-size: 22px;
    cursor: pointer;
}

.cart-badge {
    position: absolute;
    top: -6px;
    right: -10px;
    background: #ff5722;
    color: #fff;
    font-size: 12px;
    font-weight: bold;
    padding: 2px 7px;
    border-radius: 50%;
    min-width: 18px;
    text-align: center;
}


</style>
</head>
<body>



<%
    Cart cart = (Cart) session.getAttribute("cart");
    int cartCount = (cart != null) ? cart.getTotalQuantity() : 0;
%>
<%
User user = (User) session.getAttribute("user");
%>
<nav>
  <div class="logo">🍔 Bhojan</div>
  

  <div class="menu">
    <a href="restaurantss" class="home">Home</a>
    <% if (user == null) { %>
    <a href="login.jsp" class="login">Login</a>
<% } else { %>
    <a href="logout" class="login">Logout</a>
<% } %>
    <a href="cart" class="cart">Cart 
            <% if (cartCount > 0) { %>
                <span class="cart-badge"><%= cartCount %></span>
            <% } %>
    </a>
   
    <%if(user!=null){ %>
     <a href="profile.jsp" class="profile">
    <%= user.getUsername() %>
    <% } else{ %>
     <a href="login.jsp" class="profile">Profile</a>
     <% } %>
    </a>
    
  </div>
</nav>

</body>
</html>
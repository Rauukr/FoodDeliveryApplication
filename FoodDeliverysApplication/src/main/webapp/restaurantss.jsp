
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"  %>
   <%@ page import="java.util.List" %>
<%@ page import="com.rau.model.Restaurant" %>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Foodie India</title>
<style>
/* RESET */
*{margin:0;padding:0;box-sizing:border-box;font-family:'Segoe UI',sans-serif;}
body{
  background: linear-gradient(135deg,#fff3e0,#ffe0b2);
  min-height: 100vh;
}

/* NAVBAR */
nav{
  background: linear-gradient(90deg,#ff5722,#ff7043);
  padding:15px 40px;
  display:flex;
  justify-content:space-between;
  align-items:center;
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

/* SEARCH BAR */
.search-box{
  position:relative;
  flex:1;
  max-width:380px;
}
.search-box input{
  width:100%;
  padding:10px 40px 10px 18px;
  border:none;
  outline:none;
  border-radius:30px;
  font-size:15px;
  transition:.4s ease;
  box-shadow:0 5px 15px rgba(0,0,0,.15);
}
.search-box input:focus{
  transform:scale(1.05);
  box-shadow:0 0 25px rgba(255,255,255,.9);
}
/* CSS search icon */
.search-box::after{
  content:"🔍";
  position:absolute;
  right:15px;
  top:50%;
  transform:translateY(-50%);
  font-size:18px;
  opacity:.7;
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

/* GRID */
.grid{
  padding:40px;
  display:grid;
  grid-template-columns:repeat(auto-fit,minmax(260px,1fr));
  gap:30px;
}

/* CARD */
.card{
  background: linear-gradient(145deg,#ffffff,#f5f5f5);
  border-radius:22px;
  overflow:hidden;
  position:relative;
  transition:all .45s cubic-bezier(.23,1,.32,1);
  box-shadow:0 14px 35px rgba(0,0,0,.18);
}
.card:hover{
  transform:translateY(-18px) scale(1.05);
  box-shadow:0 35px 80px rgba(255,87,34,.45);
}

/* IMAGE */
.card img{
  width:100%;
  height:180px;
  object-fit:cover;
  transition:.6s ease;
}
.card:hover img{
  transform:scale(1.15);
}

/* BADGE */
.badge{
  position:absolute;
  top:15px;
  left:15px;
  background:linear-gradient(135deg,#ff6f00,#ff8f00);
  color:white;
  padding:6px 14px;
  border-radius:20px;
  font-size:12px;
  font-weight:bold;
  animation:floatBadge 2.5s infinite ease-in-out;
}
@keyframes floatBadge{
  0%{transform:translateY(0);}
  50%{transform:translateY(-6px);}
  100%{transform:translateY(0);}
}

/* CONTENT */
.card-content{padding:18px;}
.card-header{display:flex; justify-content:space-between; align-items:center;}
.name{font-size:18px; font-weight:bold; color:#333;}

/* RATING */
.rating{
  position:relative;
  background:linear-gradient(135deg,#00c853,#64dd17);
  color:white;
  padding:6px 14px;
  border-radius:16px;
  font-size:14px;
  font-weight:bold;
  cursor:pointer;
  overflow:hidden;
  animation:pulseGlow 2s infinite;
  transition:.4s ease;
}
@keyframes pulseGlow{
  0%{box-shadow:0 0 0 rgba(0,200,83,.4);}
  50%{box-shadow:0 0 18px rgba(0,200,83,.9);}
  100%{box-shadow:0 0 0 rgba(0,200,83,.4);}
}
.rating:hover{
  transform:scale(1.45) rotate(-6deg);
  box-shadow:0 0 12px rgba(0,200,83,.7),0 0 30px rgba(0,200,83,1),0 0 55px rgba(0,200,83,1);
}
.rating::before{
  content:'';
  position:absolute;
  top:-50%;
  left:-60%;
  width:200%;
  height:200%;
  background:linear-gradient(120deg,transparent,rgba(255,255,255,.8),transparent);
  transform:rotate(25deg);
  transition:.6s;
}
.rating:hover::before{ left:120%; }
.card:hover .rating{ animation:ratingBounce .6s ease; }
@keyframes ratingBounce{
  0%{transform:scale(1);}
  30%{transform:scale(1.35) rotate(6deg);}
  60%{transform:scale(.95) rotate(-6deg);}
  100%{transform:scale(1);}
}

.eta{margin-top:8px; font-weight:bold; color:#ff5722;}
.desc{margin-top:5px; font-size:14px; color:#666;}
.location{margin-top:4px; font-size:13px; color:#888;}

/* BUTTONS */
.card-buttons{
  display:flex;
  justify-content:space-between;
  margin-top:12px;
  gap:10px;
}
/* DETAILS BUTTON */
.details-btn{
  flex:1;
  padding:10px 20px;
  border:none;
  border-radius:20px;
  background:linear-gradient(135deg,#ff5722,#ff7043);
  color:white;
  font-weight:bold;
  cursor:pointer;
  font-size:14px;
  transition:all 0.4s ease;
  box-shadow:0 4px 15px rgba(255,87,34,0.3);
}
.details-btn:hover{
  transform:translateY(-3px) scale(1.05);
  box-shadow:0 8px 25px rgba(255,87,34,0.6);
  background:linear-gradient(135deg,#ff7043,#ff8a50);
}

/* ADD BUTTON */
.add-btn{
  flex:1;
  padding:10px 20px;
  border:none;
  border-radius:20px;
  background:linear-gradient(135deg,#00c853,#64dd17);
  color:white;
  font-weight:bold;
  cursor:pointer;
  font-size:14px;
  transition:all 0.4s ease;
  box-shadow:0 4px 15px rgba(0,200,83,0.3);
}
.add-btn:hover{
  transform:translateY(-3px) scale(1.05);
  box-shadow:0 8px 25px rgba(0,200,83,0.6);
  background:linear-gradient(135deg,#64dd17,#00e676);
}

.grid a {
  display: block;
  text-decoration: none;
}
.card:hover {
  transform:translateY(-18px) scale(1.05);
  box-shadow:0 35px 80px rgba(255,87,34,.45);
}
.badge.veg { background: linear-gradient(135deg,#00c853,#64dd17); }
.badge.nonveg { background: linear-gradient(135deg,#ff1744,#d50000); }


.card {
  opacity: 0;
  transform: translateY(20px);
  animation: fadeInUp 0.5s forwards;
}

@keyframes fadeInUp {
  to { opacity: 1; transform: translateY(0); }
}

/* RESPONSIVE */
@media(max-width:768px){
  nav{flex-direction:column;align-items:stretch;}
  .menu{justify-content:center;}
}


</style>
</head>
<body>

<!-- NAVBAR -->
<%@ include file="navbar.jsp" %>

<!-- GRID -->
<div class="grid">
  <!-- CARD 1 -->
  <%
 List<Restaurant> allRestaurants =
        (List<Restaurant>) request.getAttribute("allRestaurants");

    if (allRestaurants == null || allRestaurants.isEmpty()) {
%>
        <p style="color:red;">No restaurants found.</p>
<%
    } else {
    	int delay = 0;
        for (Restaurant restaurant : allRestaurants) {
%>
<a href="menu?restaurantId=<%= restaurant.getRestaurantId() %>">
  <div class="card" style="animation-delay:<%= delay*0.1 %>s">
  <span class="badge <%= restaurant.getCuisineType().toLowerCase().contains("veg") ? "veg" : "nonveg" %>">
    <%= restaurant.getCuisineType() %>
</span>
    <img src="<%= restaurant.getImageUrl() %>" alt="<%= restaurant.getName() %>">
    <div class="card-content">
      <div class="card-header">
        <div class="name"><%= restaurant.getName() %></div>
        <div class="rating">★ <%= restaurant.getRating() %></div>
      </div>
      <div class="eta">ETA <%= restaurant.getEta() %></div>
      <div class="desc"><%= restaurant.getDescription() %></div>
      <div class="location"><%= restaurant.getAddress() %></div>
    </div>
  </div>
</a>
<%
  delay++;
}}
%>
  
  <!-- Continue adding up to 20 cards with unique random images & names... -->
</div>

</body>
</html>

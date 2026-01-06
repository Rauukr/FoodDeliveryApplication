<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.util.List" %>
<%@ page import="com.rau.model.MenuItem" %>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Menu</title>
<style>
    body {
        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        background: #f9f9f9;
        margin: 0;
        padding: 0;
    }

    .header {
        text-align: center;
        font-size: 2.5rem;
        color: #ff5722;
        margin: 20px 0;
        font-weight: bold;
    }

    .menu-wrapper {
        display: flex;
        flex-wrap: wrap;
        justify-content: center;
        gap: 20px;
        padding: 20px;
    }

    .menu-card {
        width: 280px;
        background: #fff;
        border-radius: 15px;
        box-shadow: 0 8px 15px rgba(0,0,0,0.1);
        overflow: hidden;
        transition: transform 0.3s, box-shadow 0.3s;
        opacity: 0;
        animation: fadeInUp 0.5s forwards;
    }

    .menu-card:hover {
        transform: translateY(-5px);
        box-shadow: 0 12px 20px rgba(0,0,0,0.2);
    }

    .menu-card img {
        width: 100%;
        height: 180px;
        object-fit: cover;
    }

    .menu-body {
        padding: 15px;
    }

    .menu-title {
        font-size: 1.2rem;
        font-weight: 600;
        display: flex;
        justify-content: space-between;
        align-items: center;
    }

    .rating {
        color: #ff9800;
        font-weight: bold;
    }

    .menu-desc {
        font-size: 0.9rem;
        margin: 10px 0;
        color: #555;
        min-height: 40px;
    }

    .tag {
        padding: 5px 10px;
        border-radius: 20px;
        font-size: 0.8rem;
        font-weight: bold;
        display: inline-block;
    }

    .veg {
        background: #c8e6c9;
        color: #2e7d32;
    }

    .nonveg {
        background: #ffcdd2;
        color: #c62828;
    }

    .menu-footer {
        display: flex;
        justify-content: space-between;
        align-items: center;
        margin-top: 10px;
    }

    .price {
        font-size: 1rem;
        font-weight: bold;
        color: #333;
    }

    .cart-btn {
        background: #ff5722;
        color: #fff;
        border: none;
        padding: 5px 12px;
        border-radius: 8px;
        cursor: pointer;
        transition: background 0.3s;
    }

    .cart-btn:hover {
        background: #e64a19;
    }

    @keyframes fadeInUp {
        0% {
            opacity: 0;
            transform: translateY(20px);
        }
        100% {
            opacity: 1;
            transform: translateY(0);
        }
    }

    @media (max-width: 768px) {
        .menu-card {
            width: 45%;
        }
    }

    @media (max-width: 480px) {
        .menu-card {
            width: 90%;
        }
    }
    .btn{
    background:red;
    color:white;
    border:none;
    padding:12px 26px;
    border-radius:24px;
    font-weight:700;
    cursor:pointer;
}

.btn:hover{
    transform:scale(1.1);
}
</style>
</head>
<body>
<%@ include file="navbar.jsp" %>

<div class="header">🍽 Delicious Menu</div>

<div class="menu-wrapper">

<%
    List<MenuItem> menuItemsByRestaurantId = 
        (List<MenuItem>) request.getAttribute("menuItemsByRestaurantId");

    if (menuItemsByRestaurantId == null || menuItemsByRestaurantId.isEmpty()) {
%>
    <h2 style="text-align:center;color:red;">No Menu Items Available 😔</h2>
<%
    } else {
        int delay = 0;
        for (MenuItem item : menuItemsByRestaurantId) {
%>
    <div class="menu-card" style="animation-delay:<%= delay * 0.1 %>s">
        <img src="<%= item.getImageUrl() %>" alt="<%= item.getName() %>">

        <div class="menu-body">
            <div class="menu-title">
                <%= item.getName() %>
                <span class="rating">⭐ <%= item.getRating() %></span>
            </div>

            <p class="menu-desc"><%= item.getDescription() %></p>

            <span class="tag <%= item.getType().equalsIgnoreCase("Veg") ? "veg" : "nonveg" %>">
                <%= item.getType() %>
            </span>

            <div class="menu-footer">
                <span class="price">₹ <%= item.getPrice() %></span>
   <form action="cart" method="post">
    <input type="hidden" name="menuItemId" value="<%= item.getMenuItemId() %>">
    <input type="hidden" name="restaurantId" value="<%= item.getRestaurantId() %>">
    <input type="hidden" name="quantity" value="1">
    <input type="hidden" name="action" value="add">
    <button type="submit" class="btn">Add to Cart</button>
</form>
            </div>
        </div>
    </div>
<%
            delay++;
        }
    }
%>

</div>

</body>
</html>

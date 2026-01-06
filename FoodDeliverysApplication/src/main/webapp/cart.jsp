<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.Map" %>

<%@ page import="com.rau.model.CartItem" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Your Cart</title>

<style>
/* ===== RESET ===== */
*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:'Segoe UI',sans-serif;
}

body{
    background:linear-gradient(135deg,#fff3e0,#ffe0b2);
    min-height:100vh;
}

/* ===== NAVBAR ===== */
nav{
    position:sticky;
    top:0;
    z-index:999;
    background:linear-gradient(90deg,#ff5722,#ff7043);
    padding:14px 40px;
    display:flex;
    justify-content:space-between;
    align-items:center;
    box-shadow:0 8px 25px rgba(0,0,0,.25);
}

.logo{
    color:white;
    font-size:26px;
    font-weight:800;
}

.menu a{
    color:white;
    margin-left:20px;
    text-decoration:none;
    font-weight:600;
}

.menu a:hover{
    text-decoration:underline;
}

/* ===== CART CONTAINER ===== */
.cart-container{
    max-width:1200px;
    margin:40px auto;
    background:white;
    border-radius:22px;
    padding:30px;
    box-shadow:0 25px 60px rgba(0,0,0,.2);
}

/* ===== HEADER ===== */
.cart-header{
    display:flex;
    justify-content:space-between;
    align-items:center;
    margin-bottom:30px;
}

.cart-header h1{
    color:#ff5722;
    font-size:30px;
}

/* ===== GRID ===== */
.cart-grid{
    display:grid;
    grid-template-columns:repeat(auto-fit,minmax(260px,1fr));
    gap:25px;
}

/* ===== CARD ===== */
.cart-card{
    background:linear-gradient(145deg,#ffffff,#f6f6f6);
    border-radius:20px;
    overflow:hidden;
    box-shadow:0 12px 30px rgba(0,0,0,.15);
    transition:.4s ease;
    animation:fadeUp .6s ease both;
}

@keyframes fadeUp{
    from{opacity:0; transform:translateY(30px);}
    to{opacity:1; transform:translateY(0);}
}

.cart-card:hover{
    transform:translateY(-10px) scale(1.04);
    box-shadow:0 30px 70px rgba(255,87,34,.45);
}

/* ===== IMAGE ===== */
.cart-card img{
    width:100%;
    height:170px;
    object-fit:cover;
}

/* ===== BODY ===== */
.cart-body{
    padding:18px;
}

.cart-title{
    font-size:18px;
    font-weight:700;
    margin-bottom:6px;
}

/* ===== PRICE ===== */
.price{
    font-size:16px;
    font-weight:700;
    color:#ff5722;
}

/* ===== FOOTER ===== */
.cart-footer{
    display:flex;
    justify-content:space-between;
    align-items:center;
    margin-top:12px;
}

/* ===== QTY FORM ===== */
.qty-form{
    display:flex;
    align-items:center;
    gap:6px;
}

.qty-form input{
    width:50px;
    padding:6px;
    border-radius:8px;
    border:1px solid #ccc;
    text-align:center;
}

.qty-form button{
    background:#4caf50;
    color:white;
    border:none;
    padding:6px 10px;
    border-radius:8px;
    cursor:pointer;
}

/* ===== REMOVE BTN ===== */
.remove-btn{
    background:#f44336;
    color:white;
    border:none;
    padding:7px 12px;
    border-radius:14px;
    cursor:pointer;
}

.remove-btn:hover{
    background:#d32f2f;
}

/* ===== TOTAL ===== */
.total-bar{
    margin-top:30px;
    background:linear-gradient(135deg,#ff5722,#ff7043);
    color:white;
    padding:20px;
    border-radius:20px;
    display:flex;
    justify-content:space-between;
    align-items:center;
    box-shadow:0 20px 50px rgba(255,87,34,.6);
}

.checkout-btn{
    background:white;
    color:#ff5722;
    border:none;
    padding:12px 26px;
    border-radius:24px;
    font-weight:700;
    cursor:pointer;
}

.checkout-btn:hover{
    transform:scale(1.1);
}

/* ===== EMPTY ===== */
.empty{
    text-align:center;
    font-size:22px;
    color:#777;
    margin-top:50px;
}

/* ===== RESPONSIVE ===== */
@media(max-width:600px){
    .cart-header{
        flex-direction:column;
        gap:15px;
    }
}

/* =========================
   TOTAL BAR - MODERN DESIGN
========================= */
.total-bar{
    margin-top:30px;
    padding:25px 30px;
    border-radius:24px;
    background:linear-gradient(135deg,#ff5722,#ff7043);
    color:white;
    display:flex;
    justify-content:space-between;
    align-items:center;
    flex-wrap:wrap;
    gap:20px;
    box-shadow:0 18px 45px rgba(255,87,34,.6);
    animation:floatTotal 2.8s infinite ease-in-out;
}

@keyframes floatTotal{
    0%{transform:translateY(0);}
    50%{transform:translateY(-6px);}
    100%{transform:translateY(0);}
}

/* LEFT TOTAL */
.total-left{
    display:flex;
    flex-direction:column;
}

.total-label{
    font-size:14px;
    opacity:.9;
}

.total-left h2{
    font-size:32px;
    font-weight:800;
    margin-top:6px;
    text-shadow:0 6px 20px rgba(0,0,0,.25);
}

/* FORM */
.checkout-form{
    display:flex;
    align-items:center;
    gap:16px;
    flex-wrap:wrap;
}

/* PAYMENT DROPDOWN */
.payment-wrapper select{
    padding:12px 18px;
    border-radius:22px;
    border:none;
    outline:none;
    font-size:15px;
    font-weight:600;
    cursor:pointer;
    background:white;
    color:#ff5722;
    box-shadow:0 8px 20px rgba(0,0,0,.25);
    transition:.35s ease;
}

.payment-wrapper select:hover{
    transform:scale(1.08);
}

/* CHECKOUT BUTTON */
.checkout-btn{
    border:none;
    padding:14px 32px;
    border-radius:30px;
    background:linear-gradient(135deg,#00c853,#64dd17);
    color:white;
    font-size:16px;
    font-weight:800;
    cursor:pointer;
    box-shadow:0 10px 30px rgba(0,200,83,.6);
    transition:all .4s cubic-bezier(.23,1,.32,1);
    position:relative;
    overflow:hidden;
}

/* BUTTON SHINE */
.checkout-btn::before{
    content:"";
    position:absolute;
    width:60%;
    height:200%;
    background:linear-gradient(
        120deg,
        transparent,
        rgba(255,255,255,.8),
        transparent
    );
    top:-50%;
    left:-100%;
    transform:rotate(25deg);
}

.checkout-btn:hover::before{
    animation:shine 1s ease;
}

@keyframes shine{
    to{ left:140%; }
}

.checkout-btn:hover{
    transform:translateY(-4px) scale(1.08);
    box-shadow:0 18px 45px rgba(0,200,83,.9);
}

/* MOBILE */
@media(max-width:600px){
    .total-bar{
        flex-direction:column;
        text-align:center;
    }

    .checkout-form{
        justify-content:center;
    }

    .total-left h2{
        font-size:28px;
    }
}

</style>
</head>

<body>

<!-- ===== NAVBAR ===== -->
<%@ include file="navbar.jsp" %>

<!-- ===== CART ===== -->
<div class="cart-container">

<%
   
Integer restaurantId = (Integer) session.getAttribute("oldRestaurantId");

    if (cart == null || cart.getItems().isEmpty()) {
%>
    <p class="empty">Your cart is empty 😔</p>
    <div class="cart-header">
    <h1>🛒 Your Cart</h1>
    <a href="restaurantss">⬅ Continue Shopping</a>
</div>
<%
    } else {
        double total = 0;
%>

<div class="cart-header">
    <h1>🛒 Your Cart</h1>
    <a href="menu?restaurantId=<%= session.getAttribute("oldRestaurantId") %>">⬅ Continue Shopping</a>
</div>

<div class="cart-grid">

<%
   if(cart !=null && !cart.getItems().isEmpty()){
    for (CartItem item : cart.getItems()) {
    total += item.getPrice() * item.getQuantity();
%>

<div class="cart-card">
    <img src="<%= item.getImageUrl() %>" alt="<%= item.getName() %>">

    <div class="cart-body">
        <div class="cart-title"><%= item.getName() %></div>

        <div class="cart-footer">
            <div class="price">₹ <%= item.getPrice() %></div>

            <!-- UPDATE QTY -->
            <form action="cart" method="post" class="qty-form">
                <input type="hidden" name="action" value="update">
                <input type="hidden" name="menuItemId" value="<%= item.getMenuItemId() %>">
                <input type="hidden" name="restaurantId"
                       value="<%= session.getAttribute("oldRestaurantId") %>">
                <input type="number" name="quantity" value="<%= item.getQuantity() %>" min="1">
                <button>✔</button>
            </form>

            <!-- REMOVE -->
            <form action="cart" method="post">
                <input type="hidden" name="action" value="delete">
                <input type="hidden" name="menuItemId" value="<%= item.getMenuItemId() %>">
                <input type="hidden" name="restaurantId"
                       value="<%= session.getAttribute("oldRestaurantId") %>">
                <button class="remove-btn">✖</button>
            </form>
        </div>
    </div>
</div>

<%
    }}
%>

</div>

<div class="total-bar">
    <div class="total-left">
        <span class="total-label">Grand Total</span>
        <h2>₹ <%= total %></h2>
    </div>

    <form action="checkout.jsp" method="get">
    <input type="hidden" name="restaurantId"
           value="<%= session.getAttribute("oldRestaurantId") %>">
          
            <input type="hidden" name="address"
           value="<%= session.getAttribute("address") %>">
         <button type="submit" class="checkout-btn">
        🚀 Proceed to Checkout
    </button>
</form>

</div>


<%
    }
%>

</div>
</body>
</html>

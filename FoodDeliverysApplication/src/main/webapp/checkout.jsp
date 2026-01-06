<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.rau.model.Cart"%>
<%@ page import="com.rau.model.CartItem"%>
<%@ page import="java.util.List"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Checkout</title>

<style>
body{
    margin:0;
    font-family: 'Segoe UI', sans-serif;
    background: linear-gradient(135deg,#ff6a00,#ee0979);
    min-height:100vh;
}

/* NAVBAR FIXED */
.navbar{
    position:fixed;
    top:0;
    left:0;
    right:0;
    z-index:1000;
}

/* MAIN CONTAINER */
.checkout-container{
    margin-top:90px;
    max-width:900px;
    background:#fff;
    margin-left:auto;
    margin-right:auto;
    padding:30px;
    border-radius:16px;
    box-shadow:0 15px 40px rgba(0,0,0,.25);
    animation:fadeIn 0.7s ease;
}

@keyframes fadeIn{
    from{opacity:0; transform:translateY(30px);}
    to{opacity:1; transform:translateY(0);}
}

h1{
    text-align:center;
    margin-bottom:25px;
    color:#ff5722;
}

/* CART ITEMS */
.cart-item{
    display:flex;
    align-items:center;
    justify-content:space-between;
    padding:15px;
    border-bottom:1px solid #eee;
}

.cart-item img{
    width:90px;
    height:70px;
    object-fit:cover;
    border-radius:10px;
}

.cart-info{
    flex:1;
    margin-left:15px;
}

.cart-info h3{
    margin:0;
    font-size:18px;
}

.cart-info p{
    margin:5px 0;
    color:#777;
}

.price{
    font-weight:bold;
    color:#2e7d32;
}

/* TOTAL */
.total-box{
    margin-top:0px;
    text-align:right;
    font-size:20px;
    font-weight:bold;
}

/* FORM */
form{
    margin-top:60px;
}

label{
    font-weight:600;
}

textarea{
    width:100%;
    padding:12px;
    margin-top:6px;
    margin-bottom:18px;
    border-radius:8px;
    border:1px solid #ccc;
    font-size:15px;
}

.place-btn{
    width:100%;
    background:#ff5722;
    color:#fff;
    padding:15px;
    margin-top:40px;
    border:none;
    font-size:18px;
    border-radius:10px;
    cursor:pointer;
    transition:0.3s;
}

.place-btn:hover{
    background:#e64a19;
    transform:scale(1.03);
}

/* EMPTY CART */
.empty{
    text-align:center;
    color:#fff;
    font-size:22px;
    margin-top:150px;
}
label{
    display:block;
    margin-top:18px;
    margin-bottom:6px;
    font-weight:600;
    color:#333;
}

/* TEXTAREA */
textarea{
    width:100%;
    min-height:120px;
    padding:12px;
    font-size:15px;
    border-radius:8px;
    border:1px solid #ccc;
    outline:none;
}

textarea:focus{
    border-color:#ff5722;
}

/* SELECT */
select{
    width:100%;
    min-height:60px;
    padding:12px;
    font-size:15px;
    border-radius:8px;
    border:1px solid #ccc;
    background:#fff;
    cursor:pointer;
    margin-down:30px;
}

select:focus{
    border-color:#ff5722;
}

</style>
</head>

<body>

<%@ include file="navbar.jsp" %>

<%

    if (cart == null || cart.getItems().isEmpty()) {
%>
    <p class="empty">🛒 Your cart is empty</p>
<%
        return;
    }
%>

<div class="checkout-container">

    <h1>🧾 Checkout</h1>

    <!-- CART ITEMS -->
    <%
        for (CartItem item : cart.getItems()) {
    %>
        <div class="cart-item">
            <img src="<%= item.getImageUrl() %>" alt="<%= item.getName() %>">

            <div class="cart-info">
                <h3><%= item.getName() %></h3>
                <p>Qty: <%= item.getQuantity() %></p>
            </div>

            <div class="price">
                ₹ <%= item.getPrice() * item.getQuantity() %>
            </div>
        </div>
    <%
        }
    %>

    <!-- TOTAL -->
    <%
    String userAddress = (String) session.getAttribute("lastDeliveryAddress");
    if (userAddress == null) userAddress = "";
%>

<div class="total-box">
    Total: ₹ <%= cart.getTotal() %>
</div>

<form action="checkout" method="post">
<input type="hidden" name="totalAmount" value="<%= cart.getTotal() %>">
        <input type="hidden" name="restaurantId" value="<%= session.getAttribute("oldRestaurantId") %>">
       
    <label>Delivery Address</label>
    <textarea 
        name="Address"
        required
        placeholder="Enter delivery address"><%= userAddress %>
</textarea>

    <label>Payment Mode</label>
    <select name="paymentMode" required>
        <option value="">-- Select Payment Mode --</option>
        <option value="COD">Cash on Delivery</option>
        <option value="UPI">UPI</option>
        <option value="CARD">Debit / Credit Card</option>
    </select>

    <button type="submit" class="place-btn">✅ Place Order</button>

</form>

</body>
</html>

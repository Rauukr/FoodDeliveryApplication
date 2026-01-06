<%@ page import="java.util.List"%>
<%@ page import="com.rau.model.Order"%>
<%@ page import="java.util.*, com.rau.model.*" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
<title>My Orders</title>

<style>
/* ===== RESET ===== */
* {
    margin: 0;
    padding: 0;
    box-sizing: border-box;
    font-family: "Segoe UI", sans-serif;
}

/* ===== PAGE ===== */
main{
    background: linear-gradient(135deg,#fff3e0,#ffe0b2);
    padding: 20px;
}

/* ===== CONTAINER ===== */
.orders-container {
    max-width: 900px;
    margin: auto;
}

/* ===== TITLE ===== */
.page-title {
    text-align: center;
    font-size: 28px;
    margin-bottom: 25px;
    color: #333;
}

/* ===== EMPTY ===== */
.empty-msg {
    text-align: center;
    font-size: 18px;
    color: #777;
}

/* ===== ORDER CARD ===== */
.order-card {
    background: #ffffff;
    border-radius: 14px;
    padding: 18px 20px;
    margin-bottom: 20px;
    box-shadow: 0 10px 25px rgba(0,0,0,0.08);
    transition: transform 0.3s ease, box-shadow 0.3s ease;
}

.order-card:hover {
    transform: translateY(-4px);
    box-shadow: 0 15px 35px rgba(0,0,0,0.12);
}

/* ===== HEADER ===== */
.order-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 10px;
}

.order-header h3 {
    font-size: 18px;
    color: #222;
}

/* ===== STATUS ===== */
.status {
    padding: 6px 14px;
    border-radius: 20px;
    font-size: 13px;
    font-weight: 600;
    text-transform: uppercase;
}

.status.pending {
    background: #fff4cc;
    color: #b58100;
}

.status.completed {
    background: #e6f8ee;
    color: #0f9d58;
}

.status.cancelled {
    background: #fdeaea;
    color: #d93025;
}

/* ===== TOTAL ===== */
.order-total {
    font-size: 16px;
    font-weight: 600;
    margin-bottom: 12px;
    color: #444;
}

/* ===== ITEMS ===== */
.items-list {
    border-top: 1px dashed #ddd;
    padding-top: 12px;
}

/* ===== ITEM ROW ===== */
.item-row {
    display: flex;
    justify-content: space-between;
    align-items: center;
    padding: 10px 0;
    border-bottom: 1px solid #f0f0f0;
}

.item-row:last-child {
    border-bottom: none;
}

/* ===== ITEM INFO ===== */
.item-info h4 {
    font-size: 15px;
    font-weight: 600;
    color: #333;
}

.item-info p {
    font-size: 13px;
    color: #777;
    margin-top: 3px;
}

/* ===== PRICE ===== */
.item-price {
    font-size: 15px;
    font-weight: 600;
    color: #ff5722;
}

/* ===== RESPONSIVE ===== */
@media (max-width: 600px) {
    .order-header {
        flex-direction: column;
        align-items: flex-start;
        gap: 6px;
    }

    .item-row {
        flex-direction: column;
        align-items: flex-start;
        gap: 6px;
    }

    .item-price {
        align-self: flex-end;
    }
}

</style>
</head>

<body>

<%@ include file="navbar.jsp" %>
<main>
<div class="orders-container">
    <h1 class="page-title">📦 My Orders</h1>

<%
List<Order> orders = (List<Order>) request.getAttribute("orders");

if (orders == null || orders.isEmpty()) {
%>
    <p class="empty-msg">No orders found 😔</p>
<%
} else {
    for (Order order : orders) {
%>
    <div class="order-card">

        <!-- Header -->
        <div class="order-header">
            <h3>Order No- #<%= order.getOrderId() %></h3>
            <span class="status <%= order.getStatus().toLowerCase() %>">
                <%= order.getStatus() %>
            </span>
        </div>

        <p class="order-total">Total: ₹ <%= order.getTotalAmount() %></p>

        <!-- Items -->
        <div class="items-list">
        <%
            for (OrderItem item : order.getItems()) {
        %>
            <div class="item-row">
                <div class="item-info">
                    <h4><%= item.getItemName() %></h4>
                    <p>Qty: <%= item.getQuantity() %></p>
                </div>

                <div class="item-price">
                    ₹ <%= item.getTotalPrice() %>
                </div>
            </div>
        <%
            }
        %>
        </div>

    </div>
<%
    }
}
%>
</div>
</main>
</body>
</html>

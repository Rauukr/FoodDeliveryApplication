package com.rau.controller;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.rau.dao.OrderDAO;
import com.rau.dao.OrderItemDao;
import com.rau.daoimpl.OrderDaoImpl;
import com.rau.daoimpl.OrderItemDaoImpl;
import com.rau.model.Cart;
import com.rau.model.CartItem;
import com.rau.model.Order;
import com.rau.model.OrderItem;
import com.rau.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkout")
public class PlaceOrderServlet extends HttpServlet {

	private OrderDAO orderDao = new OrderDaoImpl();
    private OrderItemDao orderItemDao = new OrderItemDaoImpl();

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();

        Integer userId = (Integer) session.getAttribute("userId");
        Cart cart = (Cart) session.getAttribute("cart");
        User user=(User)session.getAttribute("user");

        if (user == null  && userId==null) {
            req.getRequestDispatcher("login.jsp").forward(req, resp);
        }
        
        if(cart != null && user!=null && !cart.getItems().isEmpty()) {
        String paymentMode = req.getParameter("paymentMode");
        String address = req.getParameter("Address"); // ✅ FIXED
        Integer restaurantId = (Integer) session.getAttribute("oldRestaurantId");
        Order order = new Order();
        order.setUserId(userId);
        order.setRestaurantId(restaurantId);
        order.setTotalAmount(cart.getTotal());
        order.setPaymentMode(paymentMode);
        order.setStatus("PENDING");
        order.setAddress(address);
        order.setCreatedDate(new Timestamp(System.currentTimeMillis()));
       
             int orderId= orderDao.saveOrder(order);
        if (orderId == 0) {
            throw new RuntimeException("Order not created. Check DB constraints.");
        }
   
        List<OrderItem> orderItems = new ArrayList<>();

        for (CartItem ci : cart.getItems()) {
            OrderItem oi = new OrderItem();
            oi.setOrderId(orderId);
            oi.setMenuItemId(ci.getMenuItemId());
            oi.setItemName(ci.getName());
            oi.setPrice(ci.getPrice());
            oi.setQuantity(ci.getQuantity());
            orderItems.add(oi);
        }
        orderItemDao.addOrderItems(orderItems);
        

        session.removeAttribute("cart");
        session.removeAttribute("oldRestaurantId");

        resp.sendRedirect("order-success.jsp");
        }else {
        	resp.sendRedirect("cart.jsp");
        }
    }
}
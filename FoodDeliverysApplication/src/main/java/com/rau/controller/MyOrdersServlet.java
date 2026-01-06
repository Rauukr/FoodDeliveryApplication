package com.rau.controller;

import java.io.IOException;
import java.util.List;

import com.rau.dao.OrderDAO;
import com.rau.dao.OrderItemDao;
import com.rau.daoimpl.OrderDaoImpl;
import com.rau.daoimpl.OrderItemDaoImpl;
import com.rau.model.Order;
import com.rau.model.OrderItem;
import com.rau.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/my-orders")
public class MyOrdersServlet extends HttpServlet {
	private OrderDAO orderDao = new OrderDaoImpl();
    private OrderItemDao orderItemDao = new OrderItemDaoImpl();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        OrderDAO orderDao = new OrderDaoImpl();
        OrderItemDao itemDao = new OrderItemDaoImpl();

        List<Order> orders = orderDao.getOrdersByUserId(user.getUserId());

        for (Order order : orders) {
            List<OrderItem> items = itemDao.getItemsByOrderId(order.getOrderId());
            order.setItems(items);
        }

        request.setAttribute("orders", orders);
        request.getRequestDispatcher("my-orders.jsp").forward(request, response);
    }
}
package com.rau.controller;

import java.io.IOException;
import java.util.List;

import com.rau.dao.MenuItemDAO;
import com.rau.daoimpl.MenuItemDaoImpl;
import com.rau.model.MenuItem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/menu")
public class MenuItemServlet extends HttpServlet {
     @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    	// TODO Auto-generated method stub
    	 String reqId=req.getParameter("restaurantId");
    	 int restaurantId=Integer.parseInt(reqId);
    	 MenuItemDAO menuItemDaoImpl = new MenuItemDaoImpl();
    	 List<MenuItem> menuItemsByRestaurantId = menuItemDaoImpl.getMenuItemsByRestaurantId(restaurantId);
   
    	 req.setAttribute("menuItemsByRestaurantId", menuItemsByRestaurantId);
    	 req.getRequestDispatcher("menu.jsp").forward(req, resp);
    }
}

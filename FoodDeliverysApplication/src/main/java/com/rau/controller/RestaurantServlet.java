package com.rau.controller;

import java.io.IOException;
import java.util.List;

import com.rau.dao.RestaurantDAO;
import com.rau.daoimpl.RestaurantDaoImpl;
import com.rau.model.Restaurant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/restaurantss")
public class RestaurantServlet extends HttpServlet {
	
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        RestaurantDAO dao = new RestaurantDaoImpl();
        List<Restaurant> allRestaurants = dao.getAllRestaurants();

        req.setAttribute("allRestaurants", allRestaurants);
        req.getRequestDispatcher("restaurantss.jsp").forward(req, resp);
    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    	 RestaurantDAO dao = new RestaurantDaoImpl();
         List<Restaurant> allRestaurants = dao.getAllRestaurants();

         req.setAttribute("allRestaurants", allRestaurants);
         req.getRequestDispatcher("restaurantss.jsp").forward(req, resp);
    }
}

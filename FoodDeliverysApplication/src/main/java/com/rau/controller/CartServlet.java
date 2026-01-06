package com.rau.controller;

import java.io.IOException;
import java.util.Map;

import com.rau.dao.MenuItemDAO;
import com.rau.daoimpl.MenuItemDaoImpl;
import com.rau.model.Cart;
import com.rau.model.CartItem;
import com.rau.model.MenuItem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {
	
	@Override
	
	
	
	protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        Cart cart = (Cart) session.getAttribute("cart");
        Integer oldRestaurantId=(Integer) session.getAttribute("oldRestaurantId");
        int retaurantId = Integer.parseInt(req.getParameter("restaurantId"));
        if (cart == null || oldRestaurantId!=retaurantId) {
            cart = new Cart();
            session.setAttribute("cart", cart);
            session.setAttribute("oldRestaurantId",retaurantId);
        }
        
      
        
        
        String action=req.getParameter("action");
        if ("add".equals(action)) {
        	addItemToCart(req,cart);	
        }else if("update".equals(action)) {
        	updateItemToCart(req,cart);
        }else if("delete".equals(action)) {
        	 deleteItemFromCart(req,cart);
        }	
        resp.sendRedirect("cart.jsp");
	}
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		 resp.sendRedirect("cart.jsp");
	}
        
        private void addItemToCart(HttpServletRequest req, Cart cart) {
    		 int menuId = Integer.parseInt(req.getParameter("menuItemId"));
    		 int quantity = Integer.parseInt(req.getParameter("quantity"));
    		   MenuItemDAO menuItemDaoImpl = new MenuItemDaoImpl();
    		   MenuItem menuItemByIds = menuItemDaoImpl.getMenuItemById(menuId);
    		   String itemName=menuItemByIds.getName();
    		   double itemPrice = menuItemByIds.getPrice();
    		   String imageUrls = menuItemByIds.getImageUrl();
    		   CartItem cartItem = new CartItem(menuId, itemName, itemPrice, imageUrls, quantity);
    		   cart.addItem(cartItem);
    		   
    	}


        private void updateItemToCart(HttpServletRequest req, Cart cart) {
		
        	

            int menuId = Integer.parseInt(req.getParameter("menuItemId"));
            int quantity = Integer.parseInt(req.getParameter("quantity"));

            cart.updateItem(menuId, quantity);
		
     	}
        private void deleteItemFromCart(HttpServletRequest req, Cart cart) {
        	 int menuId = Integer.parseInt(req.getParameter("menuItemId"));
             cart.removeItem(menuId);
	
        }
}

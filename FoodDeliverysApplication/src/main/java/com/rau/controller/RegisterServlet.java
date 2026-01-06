package com.rau.controller;

import java.io.IOException;

import com.rau.dao.UserDao;
import com.rau.daoimpl.UserDaoImpl;
import com.rau.model.User;
import com.rau.util.PasswordUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

	 @Override
	    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
	            throws ServletException, IOException {

	        String username = req.getParameter("username");
	        String email = req.getParameter("email");
	        String password = req.getParameter("password");
	        String phone = req.getParameter("phone");
	        String address = req.getParameter("address");
              System.out.println("reg"+ password );
	        // Hash password
	        String hashedPassword = PasswordUtil.hash(password);
	        System.out.println("reg"+"" + hashedPassword);
	        User user = new User();
	        user.setUsername(username);
	        user.setEmail(email);
	        user.setPassword(hashedPassword);
	        user.setPhoneNumber(phone);
	        user.setAddress(address);
	        HttpSession session = req.getSession();
    	   
    	    session.setAttribute("Address", user.getAddress()); // optional

	        UserDao userDAO = new UserDaoImpl();
	        boolean success = userDAO.registerUser(user);

	        if (success) {
	            resp.sendRedirect("login.jsp?msg=registered");
	        } else {
	            resp.sendRedirect("register.jsp?error=failed");
	        }
	    }
}



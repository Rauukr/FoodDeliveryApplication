package com.rau.controller;

import java.io.IOException;

import com.mysql.cj.Session;
import com.rau.dao.UserDao;
import com.rau.daoimpl.UserDaoImpl;
import com.rau.model.User;
import com.rau.util.PasswordUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

	protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
		
		
	


        String email = req.getParameter("email");
        String password = req.getParameter("password");

        // 🔥 HASH LOGIN PASSWORD
        String hashedPassword = PasswordUtil.hash(password);

        UserDao userDAO = new UserDaoImpl();
        User user = userDAO.loginUser(email, hashedPassword);

        System.out.println("EMAIL: " + email);
        System.out.println("HASHED PASS: " + password);
        System.out.println("HASHED PASS: " + hashedPassword);
        if (user != null) {
        	 HttpSession session = req.getSession();
        	    session.setAttribute("userId", user.getUserId()); // 🔥 REQUIRED
        	    session.setAttribute("user", user);
        	    session.setAttribute("Address", user.getAddress()); // optional
        	    System.out.println("SESSION USER ID = " + session.getAttribute("userId"));

            resp.sendRedirect("restaurantss"); // or restaurant.jsp
        } else {
        	req.setAttribute("error", "Invalid email or password");
            req.getRequestDispatcher("login.jsp").forward(req, resp);
        }
    }
}

package com.rau.controller;

import java.io.IOException;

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

@WebServlet("/change-password")
public class ChangePasswordServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    HttpSession session = request.getSession(false);
	    User user = (User) session.getAttribute("user");

	    if (user == null) {
	        response.sendRedirect("login.jsp");
	        return;
	    }

	    String oldPassword = request.getParameter("oldPassword");
	    String newPassword = request.getParameter("newPassword");
	    String confirmPassword = request.getParameter("confirmPassword");

	    UserDao userDAO = new UserDaoImpl();

	    // 1️⃣ Get stored hashed password
	    String storedHash = userDAO.getPasswordHash(user.getUserId());

	    // 2️⃣ Hash entered old password
	    String oldPasswordHash = PasswordUtil.hash(oldPassword);

	    // 3️⃣ Validate old password
	    if (storedHash == null || !storedHash.equals(oldPasswordHash)) {
	        request.setAttribute("error", "Old password is incorrect");
	        request.getRequestDispatcher("change-password.jsp").forward(request, response);
	        return;
	    }

	    // 4️⃣ Match new passwords
	    if (!newPassword.equals(confirmPassword)) {
	        request.setAttribute("error", "New passwords do not match");
	        request.getRequestDispatcher("change-password.jsp").forward(request, response);
	        return;
	    }

	    // 5️⃣ Prevent same password reuse (OPTIONAL but good)
	    if (storedHash.equals(PasswordUtil.hash(newPassword))) {
	        request.setAttribute("error", "New password cannot be same as old password");
	        request.getRequestDispatcher("change-password.jsp").forward(request, response);
	        return;
	    }

	    // 6️⃣ Hash and update new password
	    String newHashedPassword = PasswordUtil.hash(newPassword);
	    userDAO.updatePassword(user.getUserId(), newHashedPassword);

	    // 7️⃣ OPTIONAL: logout user after password change
	    session.invalidate();

	    request.setAttribute("success", "Password updated successfully. Please login again.");
	    request.getRequestDispatcher("login.jsp").forward(request, response);
	}

}
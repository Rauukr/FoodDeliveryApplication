package com.rau.controller;

import java.io.IOException;

import com.rau.dao.UserDao;
import com.rau.daoimpl.UserDaoImpl;
import com.rau.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/edit-profile")
public class EditProfileServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String name = request.getParameter("name");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");

        UserDao userDAO = new UserDaoImpl();
        userDAO.updateProfile(user.getUserId(), name, phone, address);

        // Update session
        user.setUsername(name);
        user.setPhoneNumber(phone);
        user.setAddress(address);
        session.setAttribute("user", user);

        response.sendRedirect("profile.jsp");
    }
}
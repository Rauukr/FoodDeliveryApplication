package com.rau.controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;

import com.rau.dao.UserDao;
import com.rau.daoimpl.UserDaoImpl;
import com.rau.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;

@WebServlet("/uploadProfileImage")
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024,
    maxFileSize = 1024 * 1024 * 5,   // 5MB
    maxRequestSize = 1024 * 1024 * 10
)
public class UploadProfileImageServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        Part filePart = request.getPart("profileImage");
        String fileName = Paths.get(filePart.getSubmittedFileName())
                               .getFileName().toString();

        // Upload folder
        String uploadPath = getServletContext().getRealPath("/uploads");

        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) {
            uploadDir.mkdir();
        }

        // Save file
        String filePath = uploadPath + File.separator + fileName;
        filePart.write(filePath);

        // Update DB
        UserDao userDAO = new UserDaoImpl();
        userDAO.updateProfileImage(user.getUserId(), fileName);

        // Update session
        user.setProfileImage(fileName);
        session.setAttribute("user", user);

        response.sendRedirect("profile.jsp");
    }
}
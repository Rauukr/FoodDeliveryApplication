package com.rau.dao;

import java.util.List;

import com.rau.model.User;
public interface UserDao {
	
    

 // ========== REGISTER ==========
    boolean registerUser(User user);

    // ========== LOGIN ==========
    User loginUser(String email, String password);

    // ========== FETCH USER ==========
    User getUserByEmail(String email);

    // ========== UPDATE LAST LOGIN ==========
    void updateLastLogin(int userId);
    void updateProfileImage(int userId, String imageName);
    void updateProfile(int userId, String name, String phone, String address);
    String getPasswordHash(int userId);
    void updatePassword(int userId, String hashedPassword);

   
}

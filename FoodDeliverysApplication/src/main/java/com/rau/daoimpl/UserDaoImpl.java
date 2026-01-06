package com.rau.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.List;

import com.rau.dao.UserDao;
import com.rau.model.User;
import com.rau.util.DbConnection;
import com.rau.util.PasswordUtil;

public class UserDaoImpl implements UserDao  {

    private static final String INSERT_USER =
        "INSERT INTO user (username, email, password, phone_number, address, role, profile_pic) " +
        "VALUES (?, ?, ?, ?, ?, 'CUSTOMER', ?)";

    private static final String SELECT_BY_EMAIL =
        "SELECT * FROM user WHERE email = ? ";

    private static final String UPDATE_LAST_LOGIN =
        "UPDATE user SET last_login_date = CURRENT_TIMESTAMP WHERE user_id = ? ";

    // ================= REGISTER =================
    
    @Override
    public boolean registerUser(User user) {

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_USER)) {

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getPhoneNumber());
            ps.setString(5, user.getAddress());
            ps.setString(6,
                    user.getProfileImage() != null ? user.getProfileImage() : "default.png");

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // ================= LOGIN =================
    @Override
    public User loginUser(String email, String password) {

        User user = null;
        String sql = "SELECT * FROM user WHERE email=? AND password=? ";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password); // hashed password

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                user = new User();
                user.setUserId(rs.getInt("user_id"));
                user.setUsername(rs.getString("username"));
                user.setEmail(rs.getString("email"));
                user.setRole(rs.getString("role"));
                user.setProfileImage(rs.getString("profile_pic"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return user;
    }
    // ================= GET USER BY EMAIL =================
    @Override
    public User getUserByEmail(String email) {

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_BY_EMAIL)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapUser(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // ================= UPDATE LAST LOGIN =================
    @Override
    public void updateLastLogin(int userId) {

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE_LAST_LOGIN)) {

            ps.setInt(1, userId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void updateProfileImage(int userId, String imageName) {

        String sql = "UPDATE user SET profile_pic=? WHERE user_id=? ";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, imageName);
            ps.setInt(2, userId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @Override
    public void updateProfile(int userId, String name, String phone, String address) {

        String sql = "UPDATE user SET name=?, phone_number=?, address=? WHERE user_id=? ";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setString(3, address);
            ps.setInt(4, userId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @Override
    public String getPasswordHash(int userId) {

        String sql = "SELECT password FROM user WHERE user_id=? ";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getString("password");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    @Override
    public void updatePassword(int userId, String hashedPassword) {

        String sql = "UPDATE user SET password=? WHERE user_id=? ";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, hashedPassword);
            ps.setInt(2, userId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Password update failed");
        }
    }

    // ================= MAP RESULTSET TO USER =================
    private User mapUser(ResultSet rs) throws Exception {

        User user = new User();
        user.setUserId(rs.getInt("user_id"));
        user.setUsername(rs.getString("username"));
        user.setEmail(rs.getString("email"));
        user.setPassword(rs.getString("password"));
        user.setPhoneNumber(rs.getString("phone_number"));
        user.setAddress(rs.getString("address"));
        user.setRole(rs.getString("role"));
        user.setProfileImage(rs.getString("profile_image"));
        user.setLastLoginDate(rs.getTimestamp("last_login_date"));
        user.setCreatedDate(rs.getTimestamp("created_date"));

        return user;
    }
}

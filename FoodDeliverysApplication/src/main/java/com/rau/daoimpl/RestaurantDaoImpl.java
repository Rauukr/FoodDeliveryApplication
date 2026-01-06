package com.rau.daoimpl;




import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.rau.dao.RestaurantDAO;
import com.rau.model.Restaurant;
import com.rau.util.DbConnection;


public class RestaurantDaoImpl implements RestaurantDAO {

    // ➕ ADD RESTAURANT
    @Override
    public void addRestaurant(Restaurant restaurant) {

        String sql = "INSERT INTO restaurants "
                   + "(name, admin_id, address, cuisine_type, rating, eta, image_url, is_available) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, restaurant.getName());
            ps.setInt(2, restaurant.getAdminId());
            ps.setString(3, restaurant.getAddress());
            ps.setString(4, restaurant.getCuisineType());
            ps.setDouble(5, restaurant.getRating());
            ps.setString(6, restaurant.getEta());
            ps.setString(7, restaurant.getImageUrl());
            ps.setBoolean(8, restaurant.isAvailable());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✏ UPDATE RESTAURANT
    @Override
    public void updateRestaurant(Restaurant restaurant) {

        String sql = "UPDATE restaurants SET "
                   + "name=?, address=?, cuisine_type=?, rating=?, eta=?, image_url=?, is_available=? "
                   + "WHERE restaurant_id=?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, restaurant.getName());
            ps.setString(2, restaurant.getAddress());
            ps.setString(3, restaurant.getCuisineType());
            ps.setDouble(4, restaurant.getRating());
            ps.setString(5, restaurant.getEta());
            ps.setString(6, restaurant.getImageUrl());
            ps.setBoolean(7, restaurant.isAvailable());
            ps.setInt(8, restaurant.getRestaurantId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ❌ DELETE RESTAURANT
    @Override
    public void deleteRestaurant(int restaurantId) {

        String sql = "DELETE FROM restaurants WHERE restaurant_id=?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, restaurantId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔍 GET RESTAURANT BY ID
    @Override
    public Restaurant getRestaurantById(int restaurantId) {

        Restaurant restaurant = null;
        String sql = "SELECT * FROM restaurants WHERE restaurant_id=?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, restaurantId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                restaurant = mapRestaurant(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return restaurant;
    }

    // 📋 GET ALL RESTAURANTS
    @Override
    public List<Restaurant> getAllRestaurants() {

        List<Restaurant> restaurants = new ArrayList<>();

        String sql = "SELECT * FROM restaurants"; // ✅ FIXED TABLE NAME

        try (
            Connection con = DbConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
        ) {

            while (rs.next()) {
                Restaurant r = new Restaurant();

                r.setRestaurantId(rs.getInt("restaurant_id"));
                r.setName(rs.getString("name"));
                r.setAdminId(rs.getInt("admin_id"));
                r.setAddress(rs.getString("address"));
                r.setCuisineType(rs.getString("cuisine_type"));
                r.setRating(rs.getDouble("rating"));
                r.setEta(rs.getString("eta"));
                r.setImageUrl(rs.getString("image_url"));
                r.setAvailable(rs.getBoolean("is_available")); // ✅ FIXED
                r.setDescription(rs.getString("description")); // nullable OK

                restaurants.add(r);
            }

        } catch (Exception e) {
            e.printStackTrace(); // VERY GOOD
        }

        return restaurants; // NEVER NULL
    }
    // 📋 GET RESTAURANTS BY ADMIN
    @Override
    public List<Restaurant> getRestaurantsByAdminId(int adminId) {

        List<Restaurant> list = new ArrayList<>();
        String sql = "SELECT * FROM restaurants WHERE admin_id=?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, adminId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapRestaurant(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // 🔎 SEARCH RESTAURANTS
    @Override
    public List<Restaurant> searchRestaurants(String keyword) {

        List<Restaurant> list = new ArrayList<>();
        String sql = "SELECT * FROM restaurants WHERE name LIKE ? OR cuisine_type LIKE ?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String search = "%" + keyword + "%";
            ps.setString(1, search);
            ps.setString(2, search);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapRestaurant(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ✅ UPDATE AVAILABILITY
    @Override
    public void updateAvailability(int restaurantId, boolean isAvailable) {

        String sql = "UPDATE restaurants SET is_available=? WHERE restaurant_id=?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setBoolean(1, isAvailable);
            ps.setInt(2, restaurantId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    

    // 🔁 COMMON MAPPER METHOD
    private Restaurant mapRestaurant(ResultSet rs) throws Exception {

        Restaurant r = new Restaurant();
        r.setRestaurantId(rs.getInt("restaurant_id"));
        r.setName(rs.getString("name"));
        r.setAdminId(rs.getInt("admin_id"));
        r.setAddress(rs.getString("address"));
        r.setCuisineType(rs.getString("cuisine_type"));
        r.setRating(rs.getDouble("rating"));
        r.setEta(rs.getString("eta"));
        r.setImageUrl(rs.getString("image_url"));
        r.setAvailable(rs.getBoolean("is_available"));
        r.setDescription(rs.getString("description"));

        return r;
    }
}

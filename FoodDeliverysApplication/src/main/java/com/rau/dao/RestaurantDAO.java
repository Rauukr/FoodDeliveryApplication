package com.rau.dao;


import java.util.List;

import com.rau.model.Restaurant;

public interface RestaurantDAO {

    // ➕ Add restaurant (RESTAURANT_ADMIN)
    void addRestaurant(Restaurant restaurant);

    // ✏ Update restaurant
    void updateRestaurant(Restaurant restaurant);

    // ❌ Delete restaurant
    void deleteRestaurant(int restaurantId);

    // 🔍 Get restaurant by ID
    Restaurant getRestaurantById(int restaurantId);

    // 📋 Get all restaurants (CUSTOMER / ADMIN)
    List<Restaurant> getAllRestaurants();

    // 📋 Get restaurants created by a specific admin
    List<Restaurant> getRestaurantsByAdminId(int adminId);

    // 🔎 Search restaurants by name or cuisine
    List<Restaurant> searchRestaurants(String keyword);

    // ✅ Enable / Disable restaurant
    void updateAvailability(int restaurantId, boolean isAvailable);
    
}
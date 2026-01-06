package com.rau.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.rau.model.*;
import com.rau.dao.MenuItemDAO;
import com.rau.util.DbConnection;

public class MenuItemDaoImpl implements MenuItemDAO {

    @Override
    public List<MenuItem> getMenuItemsByRestaurantId(int restaurantId) {

        List<MenuItem> list = new ArrayList<>();
        String sql = "SELECT * FROM menu_items WHERE restaurant_id= ? ";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, restaurantId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                MenuItem item = new MenuItem();
                item.setMenuItemId(rs.getInt("menu_item_id"));
                item.setRestaurantId(rs.getInt("restaurant_id"));
                item.setName(rs.getString("name"));
                item.setDescription(rs.getString("description"));
                item.setPrice(rs.getDouble("price"));
                item.setRating(rs.getDouble("rating"));
                item.setImageUrl(rs.getString("image_url"));
                item.setType(rs.getString("type"));
                item.setAvailable(rs.getBoolean("is_available"));

                list.add(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    
    @Override
    public MenuItem getMenuItemById(int menuItemId) {

        String sql = "SELECT * FROM menu_items WHERE menu_item_id=? ";
        MenuItem item = null;

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, menuItemId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                item = mapResultSetToMenuItem(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return item;
    }

    // ==============================
    // ADD MENU ITEM
    // ==============================
    @Override
    public boolean addMenuItem(MenuItem item) {

        String sql = """
            INSERT INTO menu_items
            (restaurant_id, name, description, price, rating, image_url, type, is_available)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
        """;

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, item.getRestaurantId());
            ps.setString(2, item.getName());
            ps.setString(3, item.getDescription());
            ps.setDouble(4, item.getPrice());
            ps.setDouble(5, item.getRating());
            ps.setString(6, item.getImageUrl());
            ps.setString(7, item.getType());
            ps.setInt(8, item.isAvailable() ? 1 : 0);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // ==============================
    // UPDATE MENU ITEM
    // ==============================
    @Override
    public boolean updateMenuItem(MenuItem item) {

        String sql = """
            UPDATE menu_items SET
            name=?, description=?, price=?, rating=?, image_url=?, type=?, is_available=?
            WHERE menu_item_id=?
        """;

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, item.getName());
            ps.setString(2, item.getDescription());
            ps.setDouble(3, item.getPrice());
            ps.setDouble(4, item.getRating());
            ps.setString(5, item.getImageUrl());
            ps.setString(6, item.getType());
            ps.setInt(7, item.isAvailable() ? 1 : 0);
            ps.setInt(8, item.getMenuItemId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // ==============================
    // DELETE MENU ITEM
    // ==============================
    @Override
    public boolean deleteMenuItem(int menuItemId) {

        String sql = "DELETE FROM menu_items WHERE menu_item_id=?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, menuItemId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // ==============================
    // COMMON MAPPER METHOD
    // ==============================
    private MenuItem mapResultSetToMenuItem(ResultSet rs) throws SQLException {

        MenuItem item = new MenuItem();

        item.setMenuItemId(rs.getInt("menu_item_id"));
        item.setRestaurantId(rs.getInt("restaurant_id"));
        item.setName(rs.getString("name"));
        item.setDescription(rs.getString("description"));
        item.setPrice(rs.getDouble("price"));
        item.setRating(rs.getDouble("rating"));
        item.setImageUrl(rs.getString("image_url"));
        item.setType(rs.getString("type"));
        item.setAvailable(rs.getInt("is_available") == 1);

        return item;
    }
}

package com.rau.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.rau.dao.OrderDAO;
import com.rau.model.Order;
import com.rau.util.DbConnection;

public class OrderDaoImpl implements OrderDAO {
       
	public int saveOrder(Order order) {
	    int orderId = 0;
	    //int a=0;
	    String sql = "INSERT INTO `orders` (user_id, restaurant_id, total_amount, payment_mode, status, address) VALUES (?, ?, ?, ?, ?, ?)";

	    try (Connection con = DbConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
             
	        ps.setInt(1, order.getUserId());
	        ps.setInt(2, order.getRestaurantId());
	        ps.setDouble(3, order.getTotalAmount());
	        ps.setString(4, order.getPaymentMode()); // must match DB
	        ps.setString(5, order.getStatus());
	        ps.setString(6, order.getAddress());

	        System.out.println("Payment Mode: " + order.getPaymentMode());
	        System.out.println("Restaurant ID: " + order.getRestaurantId());

	           ps.executeUpdate();

	        ResultSet rs = ps.getGeneratedKeys();
	        if (rs.next()) {
	            orderId = rs.getInt(1);
	            System.out.println("Payment Mode: " + order.getPaymentMode()+" "+ rs.getInt(1));

	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return orderId;
	}
	    @Override
	    public List<Order> getOrdersByUserId(int userId) {
	        List<Order> orders = new ArrayList<>();
	        try (Connection conn = DbConnection.getConnection()) {
	            String sql = "SELECT * FROM orders WHERE user_id = ? ORDER BY order_date DESC";
	            PreparedStatement ps = conn.prepareStatement(sql);
	            ps.setInt(1, userId);
	            ResultSet rs = ps.executeQuery();

	            while (rs.next()) {
	                Order order = new Order();
	                order.setOrderId(rs.getInt("order_id"));
	                order.setUserId(rs.getInt("user_id"));
	                order.setTotalAmount(rs.getDouble("total_amount"));
	                order.setPaymentMode(rs.getString("payment_mode"));
	                order.setStatus(rs.getString("status"));
	                order.setAddress(rs.getString("address"));
	                order.setCreatedDate(rs.getTimestamp("order_date"));

	                orders.add(order);
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return orders;
	    }
	
}

package com.rau.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.rau.dao.OrderItemDao;
import com.rau.model.OrderItem;
import com.rau.util.DbConnection;


public class OrderItemDaoImpl implements OrderItemDao {
	
	public void addOrderItems(List<OrderItem> items) {

	    String sql = "INSERT INTO order_items(order_id, order_item_id , item_name, total_price, quantity) VALUES (?, ?, ?, ?, ?)";

	    try (Connection con = DbConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        for (OrderItem item : items) {
	            ps.setInt(1, item.getOrderId());
	            ps.setInt(2, item.getMenuItemId()); // menu_id
	            ps.setString(3, item.getItemName());
	            ps.setDouble(4, item.getPrice());
	            ps.setInt(5, item.getQuantity());
	            ps.addBatch();
	        }

	        ps.executeBatch();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	public List<OrderItem> getItemsByOrderId(int orderId) {

	    List<OrderItem> items = new ArrayList<>();

	    String sql = """
	        SELECT order_item_id, order_id, item_name, quantity, total_price
	        FROM order_items
	        WHERE order_id = ?
	    """;

	    try (Connection con = DbConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setInt(1, orderId);
	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {
	            OrderItem item = new OrderItem();
	            item.setOrderItemId(rs.getInt("order_item_id"));
	            item.setOrderId(rs.getInt("order_id"));
	            item.setItemName(rs.getString("item_name"));
	            item.setQuantity(rs.getInt("quantity"));
	            item.setTotalPrice(rs.getDouble("total_price"));

	            items.add(item);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return items;
	}
}

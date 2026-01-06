package com.rau.dao;

import java.util.List;

import com.rau.model.OrderItem;

public interface OrderItemDao {
	 void addOrderItems(List<OrderItem> items);
	    List<OrderItem> getItemsByOrderId(int orderId);
}

package com.rau.dao;

import java.util.List;

import com.rau.model.Order;

public interface OrderDAO {
	int saveOrder(Order order);

	  List<Order> getOrdersByUserId(int userId);
}

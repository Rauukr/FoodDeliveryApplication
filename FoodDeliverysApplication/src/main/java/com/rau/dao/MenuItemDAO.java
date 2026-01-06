package com.rau.dao;


import java.util.List;

import com.rau.model.*;
public interface MenuItemDAO {
	List<MenuItem> getMenuItemsByRestaurantId(int restaurantId);
	MenuItem getMenuItemById(int menuItemId);
	boolean deleteMenuItem(int menuItemId);

	boolean updateMenuItem(MenuItem item);

	boolean addMenuItem(MenuItem item);

	
} 

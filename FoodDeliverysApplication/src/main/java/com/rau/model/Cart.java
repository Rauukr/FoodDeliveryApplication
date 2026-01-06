package com.rau.model;


import java.util.*;
public class Cart {
	
    // Map<MenuItemId, CartItem>
	    private Map<Integer, CartItem> items;

	    public Cart() {
	        items = new HashMap<>();
	    }

	    // =======================
	    // ADD ITEM
	    // =======================
	    public void addItem(CartItem item) {
	        int id = item.getMenuItemId();

	        if (items.containsKey(id)) {
	            // Item exists → increment quantity
	            CartItem existing = items.get(id);
	            existing.setQuantity(existing.getQuantity() + item.getQuantity());
	        } else {
	            // New item → add to map
	            items.put(id, item);
	        }
	    }

	    // =======================
	    // UPDATE ITEM
	    // =======================
	    public void updateItem(int menuItemId, int quantity) {
	        if (items.containsKey(menuItemId)) {
	            if (quantity <= 0) {
	                // remove item if quantity <= 0
	                items.remove(menuItemId);
	            } else {
	                items.get(menuItemId).setQuantity(quantity);
	            }
	        }
	    }

	    // =======================
	    // REMOVE ITEM
	    // =======================
	    public void removeItem(int menuItemId) {
	        items.remove(menuItemId);
	    }

	    // =======================
	    // GET ALL ITEMS
	    // =======================
	    public List<CartItem> getItems() {
	        return new ArrayList<>(items.values());
	    }

	    // =======================
	    // GET TOTAL PRICE
	    // =======================
	    public double getTotal() {
	        double total = 0;
	        for (CartItem item : items.values()) {
	            total += item.getPrice() * item.getQuantity();
	        }
	        return total;
	    }

	    // =======================
	    // CLEAR CART
	    // =======================
	    public void clear() {
	        items.clear();
	    }

	    // =======================
	    // CHECK IF EMPTY
	    // =======================
	    public boolean isEmpty() {
	        return items.isEmpty();
	    } 
	    
	    public int getTotalQuantity() {
	        int totalQuantity = 0;

	        for (CartItem item : items.values()) {
	            totalQuantity += item.getQuantity();
	        }

	        return totalQuantity;
	    }
	    
	    
	    
	    
	    
}

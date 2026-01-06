package com.rau.model;

public class CartItem {
	    private int menuItemId;
	    private String name;
	    private double price;
	    private String imageUrl;
	    private int quantity;
	    
	    
	        public CartItem(){
	        	
	        }
		public CartItem(int menuItemId, String name, double price, String imageUrl) {
			super();
			this.menuItemId = menuItemId;
			this.name = name;
			this.price = price;
			this.imageUrl = imageUrl;
		}


		public CartItem(int menuItemId, String name, double price, String imageUrl, int quantity) {
			super();
			this.menuItemId = menuItemId;
			this.name = name;
			this.price = price;
			this.imageUrl = imageUrl;
			this.quantity = quantity;
		}


		public int getMenuItemId() {
			return menuItemId;
		}


		public void setMenuItemId(int menuItemId) {
			this.menuItemId = menuItemId;
		}


		public String getName() {
			return name;
		}


		public void setName(String name) {
			this.name = name;
		}


		public double getPrice() {
			return price;
		}


		public void setPrice(double price) {
			this.price = price;
		}


		public String getImageUrl() {
			return imageUrl;
		}


		public void setImageUrl(String imageUrl) {
			this.imageUrl = imageUrl;
		}


		public int getQuantity() {
			return quantity;
		}


		public void setQuantity(int quantity) {
			this.quantity = quantity;
		}


		@Override
		public String toString() {
			return "Cart [menuItemId=" + menuItemId + ", name=" + name + ", price=" + price + ", imageUrl=" + imageUrl
					+ ", quantity=" + quantity + "]";
		}
	    
		
}

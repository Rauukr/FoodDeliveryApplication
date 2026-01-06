package com.rau.model;

public class MenuItem {

    private int menuItemId;
    private int restaurantId; // FK → restaurants.restaurant_id
    private String name;
    private String description;
    private double price;
    private double rating;
    private String imageUrl;
    private String type; // Veg / Non-Veg
    private boolean available;

    // Constructors
    public MenuItem() {}

    public MenuItem(int menuItemId, String name, double price) {
        this.menuItemId = menuItemId;
        this.name = name;
        this.price = price;
    }



    public MenuItem(int menuItemId, int restaurantId, String name, String description, double price, double rating,
			String imageUrl, String type, boolean available) {
		super();
		this.menuItemId = menuItemId;
		this.restaurantId = restaurantId;
		this.name = name;
		this.description = description;
		this.price = price;
		this.rating = rating;
		this.imageUrl = imageUrl;
		this.type = type;
		this.available = available;
	}

	// Getters and Setters
    public int getMenuItemId() {
        return menuItemId;
    }

    public void setMenuItemId(int menuItemId) {
        this.menuItemId = menuItemId;
    }

    public int getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(int restaurantId) {
        this.restaurantId = restaurantId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

	@Override
	public String toString() {
		return "MenuItem [menuItemId=" + menuItemId + ", restaurantId=" + restaurantId + ", name=" + name
				+ ", description=" + description + ", price=" + price + ", rating=" + rating + ", imageUrl=" + imageUrl
				+ ", type=" + type + ", available=" + available + "]";
	}


}
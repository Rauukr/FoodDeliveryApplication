package com.rau.model;

public class Restaurant {
	private int restaurantId;
    private String name;
    private int adminId; // FK → users.user_id
    private String address;
    private String cuisineType;
    private double rating;
    private String eta;
    private String imageUrl;
    private boolean available;
    private String description;

    // Constructors
    public Restaurant() {}

    public Restaurant(int restaurantId, String name, double rating, String eta) {
        this.restaurantId = restaurantId;
        this.name = name;
        this.rating = rating;
        this.eta = eta;
    }


	public Restaurant(int restaurantId, String name, int adminId, String address, String cuisineType, double rating,
			String eta, String imageUrl, boolean available, String description) {
		super();
		this.restaurantId = restaurantId;
		this.name = name;
		this.adminId = adminId;
		this.address = address;
		this.cuisineType = cuisineType;
		this.rating = rating;
		this.eta = eta;
		this.imageUrl = imageUrl;
		this.available = available;
		this.description = description;
	}

	// Getters and Setters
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

    public int getAdminId() {
        return adminId;
    }

    public void setAdminId(int adminId) {
        this.adminId = adminId;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCuisineType() {
        return cuisineType;
    }

    public void setCuisineType(String cuisineType) {
        this.cuisineType = cuisineType;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public String getEta() {
        return eta;
    }

    public void setEta(String eta) {
        this.eta = eta;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public String getDescription() {
        return description;
    }

    

	@Override
	public String toString() {
		return "Restaurant [restaurantId=" + restaurantId + ", name=" + name + ", adminId=" + adminId + ", address="
				+ address + ", cuisineType=" + cuisineType + ", rating=" + rating + ", eta=" + eta + ", imageUrl="
				+ imageUrl + ", available=" + available + ", description=" + description + "]";
	}



}

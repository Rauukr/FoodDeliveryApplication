package com.rau.model;

import java.sql.Timestamp;
import java.time.LocalDateTime;

import java.util.Date;
import java.util.List;

public class Order {

	 private int orderId;
	    private int userId;
	    private int restaurantId;
	    private double totalAmount;
	    private String paymentMode;
	    private String status;
	    private String address;
	    private Timestamp createdDate;
	    private List<OrderItem> items;
	public Order() {
		super();
	}

	public Order(int orderId, int userId, int restaurantId, double totalAmount, String paymentMode, String status,
			String address, Timestamp createdDate) {
		super();
		this.orderId = orderId;
		this.userId = userId;
		this.restaurantId = restaurantId;
		this.totalAmount = totalAmount;
		this.paymentMode = paymentMode;
		this.status = status;
		this.address = address;
		this.createdDate = createdDate;
	}

	public Order(int orderId, int userId, int restaurantId, double totalAmount, String paymentMode, String status,
			String address, Timestamp createdDate, List<OrderItem> items) {
		super();
		this.orderId = orderId;
		this.userId = userId;
		this.restaurantId = restaurantId;
		this.totalAmount = totalAmount;
		this.paymentMode = paymentMode;
		this.status = status;
		this.address = address;
		this.createdDate = createdDate;
		this.items = items;
	}

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public int getRestaurantId() {
		return restaurantId;
	}

	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public Timestamp getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Timestamp createdDate) {
		this.createdDate = createdDate;
	}

	
	
	
	
	public List<OrderItem> getItems() {
		return items;
	}

	public void setItems(List<OrderItem> items) {
		this.items = items;
	}

	@Override
	public String toString() {
		return "Order [orderId=" + orderId + ", userId=" + userId + ", restaurantId=" + restaurantId + ", totalAmount="
				+ totalAmount + ", paymentMode=" + paymentMode + ", status=" + status + ", address=" + address
				+ ", createdDate=" + createdDate + ", items=" + items + "]";
	}

  
}
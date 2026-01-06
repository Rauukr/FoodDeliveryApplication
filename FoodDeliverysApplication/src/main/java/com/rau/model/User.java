package com.rau.model;



import java.sql.Timestamp;

public class User {

    private int userId;
    private String username;
    private String email;
    private String password;
    private String phoneNumber;
    private String address;
    private String role;
    private String profileImage;
    private Timestamp lastLoginDate;
    private Timestamp createdDate;

    // ===== Getters & Setters =====

    public User() {
		
	}
    
    
   
    public User(int userId, String username, String email, String password, String phoneNumber, String address,
			String role) {
		super();
		this.userId = userId;
		this.username = username;
		this.email = email;
		this.password = password;
		this.phoneNumber = phoneNumber;
		this.address = address;
		this.role = role;
	}



	public User(int userId, String username, String email, String password, String phoneNumber, String address,
			String role, String profileImage, Timestamp lastLoginDate, Timestamp createdDate) {
		super();
		this.userId = userId;
		this.username = username;
		this.email = email;
		this.password = password;
		this.phoneNumber = phoneNumber;
		this.address = address;
		this.role = role;
		this.profileImage = profileImage;
		this.lastLoginDate = lastLoginDate;
		this.createdDate = createdDate;
	}
 
	public int getUserId() {
        return userId;
    }
	public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }

    public String getRole() {
        return role;
    }
    public void setRole(String role) {
        this.role = role;
    }

    public String getProfileImage() {
        return profileImage;
    }
    public void setProfileImage(String profileImage) {
        this.profileImage = profileImage;
    }

    public Timestamp getLastLoginDate() {
        return lastLoginDate;
    }
    public void setLastLoginDate(Timestamp lastLoginDate) {
        this.lastLoginDate = lastLoginDate;
    }

    public Timestamp getCreatedDate() {
        return createdDate;
    }
    public void setCreatedDate(Timestamp createdDate) {
        this.createdDate = createdDate;
    }
	@Override
	public String toString() {
		return "User [userId=" + userId + ", username=" + username + ", email=" + email + ", password=" + password
				+ ", phoneNumber=" + phoneNumber + ", address=" + address + ", role=" + role + ", profileImage="
				+ profileImage + ", lastLoginDate=" + lastLoginDate + ", createdDate=" + createdDate + "]";
	}
    
    
}

package com.fashionstore.model;

import java.sql.Timestamp;

public class Wishlist {

	private int wishlistId;
	private int userId;
	private int productId;
	private Timestamp addedAt;

	// Default Constructor
	public Wishlist() {

	}

	// Parameterized Constructor
	public Wishlist(int wishlistId, int userId, int productId, Timestamp addedAt) {
		this.wishlistId = wishlistId;
		this.userId = userId;
		this.productId = productId;
		this.addedAt = addedAt;
	}

	// Getters and Setters

	public int getWishlistId() {
		return wishlistId;
	}

	public void setWishlistId(int wishlistId) {
		this.wishlistId = wishlistId;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public Timestamp getAddedAt() {
		return addedAt;
	}

	public void setAddedAt(Timestamp addedAt) {
		this.addedAt = addedAt;
	}

	@Override
	public String toString() {
		return "Wishlist [wishlistId=" + wishlistId + ", userId=" + userId + ", productId=" + productId + ", addedAt="
				+ addedAt + "]";
	}
}
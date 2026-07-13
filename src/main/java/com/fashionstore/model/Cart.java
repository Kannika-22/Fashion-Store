package com.fashionstore.model;

import java.sql.Timestamp;

public class Cart {

	private int cartId;
	private int userId;
	private int productId;
	private int quantity;
	private Timestamp addedAt;

	// Default Constructor
	public Cart() {

	}

	// Parameterized Constructor
	public Cart(int cartId, int userId, int productId, int quantity, Timestamp addedAt) {
		this.cartId = cartId;
		this.userId = userId;
		this.productId = productId;
		this.quantity = quantity;
		this.addedAt = addedAt;
	}

	// Getters and Setters

	public int getCartId() {
		return cartId;
	}

	public void setCartId(int cartId) {
		this.cartId = cartId;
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

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public Timestamp getAddedAt() {
		return addedAt;
	}

	public void setAddedAt(Timestamp addedAt) {
		this.addedAt = addedAt;
	}

	@Override
	public String toString() {
		return "Cart [cartId=" + cartId + ", userId=" + userId + ", productId=" + productId + ", quantity=" + quantity
				+ ", addedAt=" + addedAt + "]";
	}
}
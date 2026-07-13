package com.fashionstore.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class Product {

	private int productId;
	private int categoryId;
	private String productName;
	private String brand;
	private String description;
	private BigDecimal price;
	private BigDecimal discount;
	private int stockQuantity;
	private String gender;
	private String size;
	private String color;
	private String imageUrl;
	private Timestamp createdAt;

	// Default Constructor
	public Product() {

	}

	// Parameterized Constructor
	public Product(int productId, int categoryId, String productName, String brand, String description,
			BigDecimal price, BigDecimal discount, int stockQuantity, String gender, String size, String color,
			String imageUrl, Timestamp createdAt) {

		this.productId = productId;
		this.categoryId = categoryId;
		this.productName = productName;
		this.brand = brand;
		this.description = description;
		this.price = price;
		this.discount = discount;
		this.stockQuantity = stockQuantity;
		this.gender = gender;
		this.size = size;
		this.color = color;
		this.imageUrl = imageUrl;
		this.createdAt = createdAt;
	}

	// Getters and Setters

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public int getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(int categoryId) {
		this.categoryId = categoryId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public BigDecimal getDiscount() {
		return discount;
	}

	public void setDiscount(BigDecimal discount) {
		this.discount = discount;
	}

	public int getStockQuantity() {
		return stockQuantity;
	}

	public void setStockQuantity(int stockQuantity) {
		this.stockQuantity = stockQuantity;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getSize() {
		return size;
	}

	public void setSize(String size) {
		this.size = size;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	public Timestamp getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Timestamp createdAt) {
		this.createdAt = createdAt;
	}

	@Override
	public String toString() {
		return "Product [productId=" + productId + ", categoryId=" + categoryId + ", productName=" + productName
				+ ", brand=" + brand + ", description=" + description + ", price=" + price + ", discount=" + discount
				+ ", stockQuantity=" + stockQuantity + ", gender=" + gender + ", size=" + size + ", color=" + color
				+ ", imageUrl=" + imageUrl + ", createdAt=" + createdAt + "]";
	}
}
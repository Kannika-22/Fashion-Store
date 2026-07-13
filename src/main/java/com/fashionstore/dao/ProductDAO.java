package com.fashionstore.dao;

import java.math.BigDecimal;
import java.util.List;

import com.fashionstore.model.Product;

public interface ProductDAO {

	// Add Product
	boolean addProduct(Product product);

	// Update Product
	boolean updateProduct(Product product);

	// Delete Product
	boolean deleteProduct(int productId);

	// Get Product by ID
	Product getProductById(int productId);

	// Get All Products
	List<Product> getAllProducts();

	// Get Products by Category
	List<Product> getProductsByCategory(int categoryId);

	// Get Products by Gender
	List<Product> getProductsByGender(String gender);

	// Get Products by Brand
	List<Product> getProductsByBrand(String brand);

	// Search Products
	List<Product> searchProducts(String keyword);

	// Filter Products by Price Range
	List<Product> getProductsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice);

	// Get Products by Size
	List<Product> getProductsBySize(String size);

	// Get Products by Color
	List<Product> getProductsByColor(String color);

	// Get Latest Products
	List<Product> getLatestProducts();
	
	// Get Trending Products
	List<Product> getTrendingProducts();

	// Update Product Stock
	boolean updateStock(int productId, int stockQuantity);

}
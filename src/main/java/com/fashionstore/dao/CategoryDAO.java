package com.fashionstore.dao;

import java.util.List;

import com.fashionstore.model.Category;

public interface CategoryDAO {

	// Add Category
	boolean addCategory(Category category);

	// Update Category
	boolean updateCategory(Category category);

	// Delete Category
	boolean deleteCategory(int categoryId);

	// Get Category by ID
	Category getCategoryById(int categoryId);

	// Get Category by Name
	Category getCategoryByName(String categoryName);

	// Get All Categories
	List<Category> getAllCategories();

}
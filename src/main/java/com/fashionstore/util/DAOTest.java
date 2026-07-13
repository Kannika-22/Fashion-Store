package com.fashionstore.util;

import java.util.List;

import com.fashionstore.dao.CategoryDAO;
import com.fashionstore.dao.ProductDAO;
import com.fashionstore.dao.impl.CategoryDAOImpl;
import com.fashionstore.dao.impl.ProductDAOImpl;
import com.fashionstore.model.Category;
import com.fashionstore.model.Product;

public class DAOTest {

	public static void main(String[] args) {

		System.out.println("==========================================");
		System.out.println("      FASHION STORE DAO TEST");
		System.out.println("==========================================");

		// Uncomment only one test at a time

		// testCategories();

		testProducts();

	}

	// ================= CATEGORY TEST =================

	public static void testCategories() {

		CategoryDAO categoryDAO = new CategoryDAOImpl();

		List<Category> categories = categoryDAO.getAllCategories();

		System.out.println("\n----- CATEGORY LIST -----");

		for (Category category : categories) {
			System.out.println(category);
		}

	}

	// ================= PRODUCT TEST =================

	public static void testProducts() {

		ProductDAO productDAO = new ProductDAOImpl();

		List<Product> products = productDAO.getAllProducts();

		System.out.println("\n----- PRODUCT LIST -----");

		for (Product product : products) {
			System.out.println(product);
		}

	}

}
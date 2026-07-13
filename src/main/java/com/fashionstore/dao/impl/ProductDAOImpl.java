package com.fashionstore.dao.impl;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.fashionstore.dao.ProductDAO;
import com.fashionstore.model.Product;
import com.fashionstore.util.DBConnection;

public class ProductDAOImpl implements ProductDAO {

	// ========================= SQL QUERIES =========================

	private static final String INSERT_PRODUCT = "INSERT INTO products(category_id, product_name, brand, description, price, discount, stock_quantity, gender, size, color, image_url) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

	private static final String UPDATE_PRODUCT = "UPDATE products SET category_id=?, product_name=?, brand=?, description=?, price=?, discount=?, stock_quantity=?, gender=?, size=?, color=?, image_url=? WHERE product_id=?";

	private static final String DELETE_PRODUCT = "DELETE FROM products WHERE product_id=?";

	private static final String GET_PRODUCT_BY_ID = "SELECT * FROM products WHERE product_id=?";

	private static final String GET_ALL_PRODUCTS = "SELECT * FROM products";

	private static final String GET_PRODUCTS_BY_CATEGORY = "SELECT * FROM products WHERE category_id=?";

	private static final String GET_PRODUCTS_BY_GENDER = "SELECT * FROM products WHERE gender=?";

	private static final String GET_PRODUCTS_BY_BRAND = "SELECT * FROM products WHERE brand=?";

	private static final String SEARCH_PRODUCTS = "SELECT * FROM products WHERE product_name LIKE ?";

	private static final String GET_PRODUCTS_BY_PRICE_RANGE = "SELECT * FROM products WHERE price BETWEEN ? AND ?";

	private static final String GET_PRODUCTS_BY_SIZE = "SELECT * FROM products WHERE size=?";

	private static final String GET_PRODUCTS_BY_COLOR = "SELECT * FROM products WHERE color=?";

	private static final String GET_LATEST_PRODUCTS = "SELECT * FROM products ORDER BY created_at DESC";

	private static final String GET_TRENDING_PRODUCTS = "SELECT * FROM products ORDER BY discount DESC LIMIT 4";

	private static final String UPDATE_STOCK = "UPDATE products SET stock_quantity=? WHERE product_id=?";

	// ========================= ADD PRODUCT =========================

	@Override
	public boolean addProduct(Product product) {

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(INSERT_PRODUCT)) {

			preparedStatement.setInt(1, product.getCategoryId());
			preparedStatement.setString(2, product.getProductName());
			preparedStatement.setString(3, product.getBrand());
			preparedStatement.setString(4, product.getDescription());
			preparedStatement.setBigDecimal(5, product.getPrice());
			preparedStatement.setBigDecimal(6, product.getDiscount());
			preparedStatement.setInt(7, product.getStockQuantity());
			preparedStatement.setString(8, product.getGender());
			preparedStatement.setString(9, product.getSize());
			preparedStatement.setString(10, product.getColor());
			preparedStatement.setString(11, product.getImageUrl());

			return preparedStatement.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	// ========================= UPDATE PRODUCT =========================

	@Override
	public boolean updateProduct(Product product) {

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_PRODUCT)) {

			preparedStatement.setInt(1, product.getCategoryId());
			preparedStatement.setString(2, product.getProductName());
			preparedStatement.setString(3, product.getBrand());
			preparedStatement.setString(4, product.getDescription());
			preparedStatement.setBigDecimal(5, product.getPrice());
			preparedStatement.setBigDecimal(6, product.getDiscount());
			preparedStatement.setInt(7, product.getStockQuantity());
			preparedStatement.setString(8, product.getGender());
			preparedStatement.setString(9, product.getSize());
			preparedStatement.setString(10, product.getColor());
			preparedStatement.setString(11, product.getImageUrl());
			preparedStatement.setInt(12, product.getProductId());

			return preparedStatement.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	// ========================= DELETE PRODUCT =========================

	@Override
	public boolean deleteProduct(int productId) {

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(DELETE_PRODUCT)) {

			preparedStatement.setInt(1, productId);

			return preparedStatement.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	// ========================= GET PRODUCT BY ID =========================

	@Override
	public Product getProductById(int productId) {

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(GET_PRODUCT_BY_ID)) {

			preparedStatement.setInt(1, productId);

			ResultSet resultSet = preparedStatement.executeQuery();

			if (resultSet.next()) {
				return mapResultSetToProduct(resultSet);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return null;
	}

	// ========================= GET ALL PRODUCTS =========================

	@Override
	public List<Product> getAllProducts() {

		List<Product> products = new ArrayList<>();

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(GET_ALL_PRODUCTS);
				ResultSet resultSet = preparedStatement.executeQuery()) {

			while (resultSet.next()) {
				products.add(mapResultSetToProduct(resultSet));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return products;
	}

	// ========================= GET PRODUCTS BY CATEGORY =========================

	@Override
	public List<Product> getProductsByCategory(int categoryId) {

		List<Product> products = new ArrayList<>();

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(GET_PRODUCTS_BY_CATEGORY)) {

			preparedStatement.setInt(1, categoryId);

			ResultSet resultSet = preparedStatement.executeQuery();

			while (resultSet.next()) {
				products.add(mapResultSetToProduct(resultSet));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return products;
	}

	// ========================= GET PRODUCTS BY GENDER =========================

	@Override
	public List<Product> getProductsByGender(String gender) {

		List<Product> products = new ArrayList<>();

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(GET_PRODUCTS_BY_GENDER)) {

			preparedStatement.setString(1, gender);

			ResultSet resultSet = preparedStatement.executeQuery();

			while (resultSet.next()) {
				products.add(mapResultSetToProduct(resultSet));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return products;
	}

	// ========================= GET PRODUCTS BY BRAND =========================

	@Override
	public List<Product> getProductsByBrand(String brand) {

		List<Product> products = new ArrayList<>();

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(GET_PRODUCTS_BY_BRAND)) {

			preparedStatement.setString(1, brand);

			ResultSet resultSet = preparedStatement.executeQuery();

			while (resultSet.next()) {
				products.add(mapResultSetToProduct(resultSet));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return products;
	}

	// ========================= SEARCH PRODUCTS =========================

	@Override
	public List<Product> searchProducts(String keyword) {

		List<Product> products = new ArrayList<>();

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(SEARCH_PRODUCTS)) {

			preparedStatement.setString(1, "%" + keyword + "%");

			ResultSet resultSet = preparedStatement.executeQuery();

			while (resultSet.next()) {
				products.add(mapResultSetToProduct(resultSet));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return products;
	}

	// ========================= GET PRODUCTS BY PRICE RANGE
	// =========================

	@Override
	public List<Product> getProductsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {

		List<Product> products = new ArrayList<>();

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(GET_PRODUCTS_BY_PRICE_RANGE)) {

			preparedStatement.setBigDecimal(1, minPrice);
			preparedStatement.setBigDecimal(2, maxPrice);

			ResultSet resultSet = preparedStatement.executeQuery();

			while (resultSet.next()) {
				products.add(mapResultSetToProduct(resultSet));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return products;
	}

	// ========================= GET PRODUCTS BY SIZE =========================

	@Override
	public List<Product> getProductsBySize(String size) {

		List<Product> products = new ArrayList<>();

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(GET_PRODUCTS_BY_SIZE)) {

			preparedStatement.setString(1, size);

			ResultSet resultSet = preparedStatement.executeQuery();

			while (resultSet.next()) {
				products.add(mapResultSetToProduct(resultSet));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return products;
	}

	// ========================= GET PRODUCTS BY COLOR =========================

	@Override
	public List<Product> getProductsByColor(String color) {

		List<Product> products = new ArrayList<>();

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(GET_PRODUCTS_BY_COLOR)) {

			preparedStatement.setString(1, color);

			ResultSet resultSet = preparedStatement.executeQuery();

			while (resultSet.next()) {
				products.add(mapResultSetToProduct(resultSet));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return products;
	}

	// ========================= GET LATEST PRODUCTS =========================

	@Override
	public List<Product> getLatestProducts() {

		List<Product> products = new ArrayList<>();

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(GET_LATEST_PRODUCTS);
				ResultSet resultSet = preparedStatement.executeQuery()) {

			while (resultSet.next()) {
				products.add(mapResultSetToProduct(resultSet));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return products;
	}

	// ========================= GET TRENDING PRODUCTS =========================

	@Override
	public List<Product> getTrendingProducts() {

		List<Product> products = new ArrayList<>();

		try (Connection connection = DBConnection.getConnection();

				PreparedStatement preparedStatement = connection.prepareStatement(GET_TRENDING_PRODUCTS);

				ResultSet resultSet = preparedStatement.executeQuery()) {

			while (resultSet.next()) {

				products.add(mapResultSetToProduct(resultSet));

			}

		}

		catch (SQLException e) {

			e.printStackTrace();

		}

		return products;

	}

	// ========================= UPDATE STOCK =========================

	@Override
	public boolean updateStock(int productId, int stockQuantity) {

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_STOCK)) {

			preparedStatement.setInt(1, stockQuantity);
			preparedStatement.setInt(2, productId);

			return preparedStatement.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	// ========================= HELPER METHOD =========================

	private Product mapResultSetToProduct(ResultSet resultSet) throws SQLException {

		Product product = new Product();

		product.setProductId(resultSet.getInt("product_id"));
		product.setCategoryId(resultSet.getInt("category_id"));
		product.setProductName(resultSet.getString("product_name"));
		product.setBrand(resultSet.getString("brand"));
		product.setDescription(resultSet.getString("description"));
		product.setPrice(resultSet.getBigDecimal("price"));
		product.setDiscount(resultSet.getBigDecimal("discount"));
		product.setStockQuantity(resultSet.getInt("stock_quantity"));
		product.setGender(resultSet.getString("gender"));
		product.setSize(resultSet.getString("size"));
		product.setColor(resultSet.getString("color"));
		product.setImageUrl(resultSet.getString("image_url"));
		product.setCreatedAt(resultSet.getTimestamp("created_at"));

		return product;
	}

}
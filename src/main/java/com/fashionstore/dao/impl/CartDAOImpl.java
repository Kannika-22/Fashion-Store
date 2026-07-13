package com.fashionstore.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.fashionstore.dao.CartDAO;
import com.fashionstore.model.Cart;
import com.fashionstore.model.CartItem;
import com.fashionstore.util.DBConnection;

public class CartDAOImpl implements CartDAO {

	// ========================= SQL QUERIES =========================

	private static final String ADD_TO_CART = "INSERT INTO cart(user_id, product_id, quantity) VALUES(?, ?, ?)";

	private static final String UPDATE_CART_QUANTITY = "UPDATE cart SET quantity=? WHERE cart_id=?";

	private static final String REMOVE_FROM_CART = "DELETE FROM cart WHERE cart_id=?";

	private static final String GET_CART_BY_ID = "SELECT * FROM cart WHERE cart_id=?";

	private static final String GET_CART_BY_USER_ID = "SELECT * FROM cart WHERE user_id=?";

	private static final String CLEAR_CART = "DELETE FROM cart WHERE user_id=?";

	private static final String GET_CART_ITEMS = "SELECT c.cart_id, c.user_id, c.product_id, c.quantity, "
			+ "p.product_name, p.brand, p.price, p.discount, p.image_url " + "FROM cart c " + "INNER JOIN products p "
			+ "ON c.product_id = p.product_id " + "WHERE c.user_id = ?";

	// ========================= ADD TO CART =========================

	@Override
	public boolean addToCart(Cart cart) {

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(ADD_TO_CART)) {

			preparedStatement.setInt(1, cart.getUserId());
			preparedStatement.setInt(2, cart.getProductId());
			preparedStatement.setInt(3, cart.getQuantity());

			return preparedStatement.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	// ========================= UPDATE CART QUANTITY =========================

	@Override
	public boolean updateCartQuantity(int cartId, int quantity) {

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_CART_QUANTITY)) {

			preparedStatement.setInt(1, quantity);
			preparedStatement.setInt(2, cartId);

			return preparedStatement.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	// ========================= REMOVE FROM CART =========================

	@Override
	public boolean removeFromCart(int cartId) {

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(REMOVE_FROM_CART)) {

			preparedStatement.setInt(1, cartId);

			return preparedStatement.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	// ========================= GET CART BY ID =========================

	@Override
	public Cart getCartById(int cartId) {

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(GET_CART_BY_ID)) {

			preparedStatement.setInt(1, cartId);

			ResultSet resultSet = preparedStatement.executeQuery();

			if (resultSet.next()) {
				return mapResultSetToCart(resultSet);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return null;
	}

	// ========================= GET CART BY USER ID =========================

	@Override
	public List<Cart> getCartByUserId(int userId) {

		List<Cart> cartList = new ArrayList<>();

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(GET_CART_BY_USER_ID)) {

			preparedStatement.setInt(1, userId);

			ResultSet resultSet = preparedStatement.executeQuery();

			while (resultSet.next()) {
				cartList.add(mapResultSetToCart(resultSet));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return cartList;
	}

	// ========================= CLEAR CART =========================

	@Override
	public boolean clearCart(int userId) {

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(CLEAR_CART)) {

			preparedStatement.setInt(1, userId);

			return preparedStatement.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	@Override
	public List<CartItem> getCartItems(int userId) {

		List<CartItem> cartItems = new ArrayList<>();

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(GET_CART_ITEMS)) {

			preparedStatement.setInt(1, userId);

			ResultSet resultSet = preparedStatement.executeQuery();

			while (resultSet.next()) {

				CartItem cartItem = new CartItem();

				cartItem.setCartId(resultSet.getInt("cart_id"));
				cartItem.setUserId(resultSet.getInt("user_id"));
				cartItem.setProductId(resultSet.getInt("product_id"));
				cartItem.setProductName(resultSet.getString("product_name"));
				cartItem.setBrand(resultSet.getString("brand"));
				cartItem.setPrice(resultSet.getBigDecimal("price"));
				cartItem.setDiscount(resultSet.getBigDecimal("discount"));
				cartItem.setImageUrl(resultSet.getString("image_url"));
				cartItem.setQuantity(resultSet.getInt("quantity"));

				cartItems.add(cartItem);

			}

		} catch (SQLException e) {

			e.printStackTrace();

		}

		return cartItems;

	}

	// ========================= HELPER METHOD =========================

	private Cart mapResultSetToCart(ResultSet resultSet) throws SQLException {

		Cart cart = new Cart();

		cart.setCartId(resultSet.getInt("cart_id"));
		cart.setUserId(resultSet.getInt("user_id"));
		cart.setProductId(resultSet.getInt("product_id"));
		cart.setQuantity(resultSet.getInt("quantity"));
		cart.setAddedAt(resultSet.getTimestamp("added_at"));

		return cart;
	}

}
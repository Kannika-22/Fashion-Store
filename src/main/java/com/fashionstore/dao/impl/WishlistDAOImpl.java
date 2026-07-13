package com.fashionstore.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.fashionstore.dao.WishlistDAO;
import com.fashionstore.model.Wishlist;
import com.fashionstore.model.WishlistItem;
import com.fashionstore.util.DBConnection;

public class WishlistDAOImpl implements WishlistDAO {

	// ========================= SQL QUERIES =========================

	private static final String ADD_TO_WISHLIST = "INSERT INTO wishlist(user_id, product_id) VALUES(?, ?)";

	private static final String REMOVE_FROM_WISHLIST = "DELETE FROM wishlist WHERE wishlist_id=?";

	private static final String GET_WISHLIST_BY_ID = "SELECT * FROM wishlist WHERE wishlist_id=?";

	private static final String GET_WISHLIST_BY_USER_ID = "SELECT * FROM wishlist WHERE user_id=?";

	private static final String CHECK_PRODUCT_IN_WISHLIST = "SELECT * FROM wishlist WHERE user_id=? AND product_id=?";

	private static final String CLEAR_WISHLIST = "DELETE FROM wishlist WHERE user_id=?";

	private static final String GET_WISHLIST_ITEMS = "SELECT w.wishlist_id,w.user_id,w.product_id,"
			+ "p.product_name,p.brand,p.price,p.discount,p.image_url " + "FROM wishlist w " + "INNER JOIN products p "
			+ "ON w.product_id=p.product_id " + "WHERE w.user_id=?";

	// ========================= ADD TO WISHLIST =========================

	@Override
	public boolean addToWishlist(Wishlist wishlist) {

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(ADD_TO_WISHLIST)) {

			preparedStatement.setInt(1, wishlist.getUserId());
			preparedStatement.setInt(2, wishlist.getProductId());

			return preparedStatement.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	// ========================= REMOVE FROM WISHLIST =========================

	@Override
	public boolean removeFromWishlist(int wishlistId) {

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(REMOVE_FROM_WISHLIST)) {

			preparedStatement.setInt(1, wishlistId);

			return preparedStatement.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	// ========================= GET WISHLIST BY ID =========================

	@Override
	public Wishlist getWishlistById(int wishlistId) {

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(GET_WISHLIST_BY_ID)) {

			preparedStatement.setInt(1, wishlistId);

			ResultSet resultSet = preparedStatement.executeQuery();

			if (resultSet.next()) {
				return mapResultSetToWishlist(resultSet);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return null;
	}

	// ========================= GET WISHLIST BY USER ID =========================

	@Override
	public List<Wishlist> getWishlistByUserId(int userId) {

		List<Wishlist> wishlist = new ArrayList<>();

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(GET_WISHLIST_BY_USER_ID)) {

			preparedStatement.setInt(1, userId);

			ResultSet resultSet = preparedStatement.executeQuery();

			while (resultSet.next()) {
				wishlist.add(mapResultSetToWishlist(resultSet));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return wishlist;
	}

	// ========================= CHECK PRODUCT EXISTS =========================

	@Override
	public boolean isProductInWishlist(int userId, int productId) {

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(CHECK_PRODUCT_IN_WISHLIST)) {

			preparedStatement.setInt(1, userId);
			preparedStatement.setInt(2, productId);

			ResultSet resultSet = preparedStatement.executeQuery();

			return resultSet.next();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	// ========================= CLEAR WISHLIST =========================

	@Override
	public boolean clearWishlist(int userId) {

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(CLEAR_WISHLIST)) {

			preparedStatement.setInt(1, userId);

			return preparedStatement.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	@Override
	public List<WishlistItem> getWishlistItems(int userId) {

		List<WishlistItem> wishlistItems = new ArrayList<>();

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(GET_WISHLIST_ITEMS)) {

			preparedStatement.setInt(1, userId);

			ResultSet resultSet = preparedStatement.executeQuery();

			while (resultSet.next()) {

				WishlistItem item = new WishlistItem();

				item.setWishlistId(resultSet.getInt("wishlist_id"));
				item.setUserId(resultSet.getInt("user_id"));
				item.setProductId(resultSet.getInt("product_id"));
				item.setProductName(resultSet.getString("product_name"));
				item.setBrand(resultSet.getString("brand"));
				item.setPrice(resultSet.getBigDecimal("price"));
				item.setDiscount(resultSet.getBigDecimal("discount"));
				item.setImageUrl(resultSet.getString("image_url"));

				wishlistItems.add(item);

			}

		} catch (SQLException e) {

			e.printStackTrace();

		}

		return wishlistItems;

	}
	// ========================= HELPER METHOD =========================

	private Wishlist mapResultSetToWishlist(ResultSet resultSet) throws SQLException {

		Wishlist wishlist = new Wishlist();

		wishlist.setWishlistId(resultSet.getInt("wishlist_id"));
		wishlist.setUserId(resultSet.getInt("user_id"));
		wishlist.setProductId(resultSet.getInt("product_id"));
		wishlist.setAddedAt(resultSet.getTimestamp("added_at"));

		return wishlist;
	}

}
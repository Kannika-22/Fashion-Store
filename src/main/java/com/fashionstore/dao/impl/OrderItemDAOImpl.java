package com.fashionstore.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.fashionstore.dao.OrderItemDAO;
import com.fashionstore.model.OrderItem;
import com.fashionstore.util.DBConnection;

public class OrderItemDAOImpl implements OrderItemDAO {

	// ========================= SQL QUERIES =========================

	private static final String ADD_ORDER_ITEM = "INSERT INTO order_items(order_id, product_id, quantity, price) VALUES(?, ?, ?, ?)";

	private static final String GET_ORDER_ITEM_BY_ID = "SELECT * FROM order_items WHERE order_item_id=?";

	private static final String GET_ORDER_ITEMS_BY_ORDER_ID = "SELECT * FROM order_items WHERE order_id=?";

	private static final String UPDATE_ORDER_ITEM = "UPDATE order_items SET quantity=?, price=? WHERE order_item_id=?";

	private static final String DELETE_ORDER_ITEM = "DELETE FROM order_items WHERE order_item_id=?";

	// ========================= ADD ORDER ITEM =========================

	@Override
	public boolean addOrderItem(OrderItem orderItem) {

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(ADD_ORDER_ITEM)) {

			preparedStatement.setInt(1, orderItem.getOrderId());
			preparedStatement.setInt(2, orderItem.getProductId());
			preparedStatement.setInt(3, orderItem.getQuantity());
			preparedStatement.setBigDecimal(4, orderItem.getPrice());

			return preparedStatement.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	// ========================= GET ORDER ITEM BY ID =========================

	@Override
	public OrderItem getOrderItemById(int orderItemId) {

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(GET_ORDER_ITEM_BY_ID)) {

			preparedStatement.setInt(1, orderItemId);

			ResultSet resultSet = preparedStatement.executeQuery();

			if (resultSet.next()) {
				return mapResultSetToOrderItem(resultSet);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return null;
	}

	// ========================= GET ORDER ITEMS BY ORDER ID
	// =========================

	@Override
	public List<OrderItem> getOrderItemsByOrderId(int orderId) {

		List<OrderItem> orderItems = new ArrayList<>();

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(GET_ORDER_ITEMS_BY_ORDER_ID)) {

			preparedStatement.setInt(1, orderId);

			ResultSet resultSet = preparedStatement.executeQuery();

			while (resultSet.next()) {
				orderItems.add(mapResultSetToOrderItem(resultSet));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return orderItems;
	}

	// ========================= UPDATE ORDER ITEM =========================

	@Override
	public boolean updateOrderItem(OrderItem orderItem) {

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_ORDER_ITEM)) {

			preparedStatement.setInt(1, orderItem.getQuantity());
			preparedStatement.setBigDecimal(2, orderItem.getPrice());
			preparedStatement.setInt(3, orderItem.getOrderItemId());

			return preparedStatement.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	// ========================= DELETE ORDER ITEM =========================

	@Override
	public boolean deleteOrderItem(int orderItemId) {

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(DELETE_ORDER_ITEM)) {

			preparedStatement.setInt(1, orderItemId);

			return preparedStatement.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	// ========================= HELPER METHOD =========================

	private OrderItem mapResultSetToOrderItem(ResultSet resultSet) throws SQLException {

		OrderItem orderItem = new OrderItem();

		orderItem.setOrderItemId(resultSet.getInt("order_item_id"));
		orderItem.setOrderId(resultSet.getInt("order_id"));
		orderItem.setProductId(resultSet.getInt("product_id"));
		orderItem.setQuantity(resultSet.getInt("quantity"));
		orderItem.setPrice(resultSet.getBigDecimal("price"));

		return orderItem;
	}

}
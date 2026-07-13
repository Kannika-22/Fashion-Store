package com.fashionstore.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.fashionstore.dao.OrderDAO;
import com.fashionstore.model.Order;
import com.fashionstore.util.DBConnection;

public class OrderDAOImpl implements OrderDAO {

	// ========================= SQL QUERIES =========================

	private static final String PLACE_ORDER = "INSERT INTO orders(user_id, full_name, phone, address, city, state, pincode, total_amount, payment_method, payment_status, order_status) VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

	private static final String GET_ORDER_BY_ID = "SELECT * FROM orders WHERE order_id=?";

	private static final String GET_ORDERS_BY_USER_ID = "SELECT * FROM orders WHERE user_id=? ORDER BY order_date DESC";

	private static final String GET_ALL_ORDERS = "SELECT * FROM orders ORDER BY order_date DESC";

	private static final String UPDATE_ORDER = "UPDATE orders SET full_name=?, phone=?, address=?, city=?, state=?, pincode=?, total_amount=?, payment_method=?, payment_status=?, order_status=? WHERE order_id=?";

	private static final String UPDATE_ORDER_STATUS = "UPDATE orders SET order_status=? WHERE order_id=?";

	private static final String CANCEL_ORDER = "UPDATE orders SET order_status='Cancelled' WHERE order_id=?";

	private static final String DELETE_ORDER = "DELETE FROM orders WHERE order_id=?";

	// ========================= PLACE ORDER =========================

	@Override
	public int placeOrder(Order order) {

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(PLACE_ORDER,
						Statement.RETURN_GENERATED_KEYS)) {

			preparedStatement.setInt(1, order.getUserId());
			preparedStatement.setString(2, order.getFullName());
			preparedStatement.setString(3, order.getPhone());
			preparedStatement.setString(4, order.getAddress());
			preparedStatement.setString(5, order.getCity());
			preparedStatement.setString(6, order.getState());
			preparedStatement.setString(7, order.getPincode());
			preparedStatement.setBigDecimal(8, order.getTotalAmount());
			preparedStatement.setString(9, order.getPaymentMethod());
			preparedStatement.setString(10, order.getPaymentStatus());
			preparedStatement.setString(11, order.getOrderStatus());

			// IMPORTANT
			int rows = preparedStatement.executeUpdate();

			if (rows > 0) {

				ResultSet generatedKeys = preparedStatement.getGeneratedKeys();

				if (generatedKeys.next()) {

					return generatedKeys.getInt(1);

				}

			}

		} catch (SQLException e) {

			e.printStackTrace();

		}

		return 0;

	}

	// ========================= GET ORDER BY ID =========================

	@Override
	public Order getOrderById(int orderId) {

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(GET_ORDER_BY_ID)) {

			preparedStatement.setInt(1, orderId);

			ResultSet resultSet = preparedStatement.executeQuery();

			if (resultSet.next()) {
				return mapResultSetToOrder(resultSet);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return null;
	}

	// ========================= GET ORDERS BY USER ID =========================

	@Override
	public List<Order> getOrdersByUserId(int userId) {

		List<Order> orders = new ArrayList<>();

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(GET_ORDERS_BY_USER_ID)) {

			preparedStatement.setInt(1, userId);

			ResultSet resultSet = preparedStatement.executeQuery();

			while (resultSet.next()) {
				orders.add(mapResultSetToOrder(resultSet));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return orders;
	}

	// ========================= GET ALL ORDERS =========================

	@Override
	public List<Order> getAllOrders() {

		List<Order> orders = new ArrayList<>();

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(GET_ALL_ORDERS);
				ResultSet resultSet = preparedStatement.executeQuery()) {

			while (resultSet.next()) {
				orders.add(mapResultSetToOrder(resultSet));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return orders;
	}

	// ========================= UPDATE ORDER =========================

	@Override
	public boolean updateOrder(Order order) {

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_ORDER)) {

			preparedStatement.setString(1, order.getFullName());
			preparedStatement.setString(2, order.getPhone());
			preparedStatement.setString(3, order.getAddress());
			preparedStatement.setString(4, order.getCity());
			preparedStatement.setString(5, order.getState());
			preparedStatement.setString(6, order.getPincode());
			preparedStatement.setBigDecimal(7, order.getTotalAmount());
			preparedStatement.setString(8, order.getPaymentMethod());
			preparedStatement.setString(9, order.getPaymentStatus());
			preparedStatement.setString(10, order.getOrderStatus());
			preparedStatement.setInt(11, order.getOrderId());

			return preparedStatement.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	// ========================= UPDATE ORDER STATUS =========================

	@Override
	public boolean updateOrderStatus(int orderId, String orderStatus) {

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_ORDER_STATUS)) {

			preparedStatement.setString(1, orderStatus);
			preparedStatement.setInt(2, orderId);

			return preparedStatement.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	// ========================= CANCEL ORDER =========================

	@Override
	public boolean cancelOrder(int orderId) {

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(CANCEL_ORDER)) {

			preparedStatement.setInt(1, orderId);

			return preparedStatement.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	// ========================= DELETE ORDER =========================

	@Override
	public boolean deleteOrder(int orderId) {

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(DELETE_ORDER)) {

			preparedStatement.setInt(1, orderId);

			return preparedStatement.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	// ========================= HELPER METHOD =========================

	private Order mapResultSetToOrder(ResultSet resultSet) throws SQLException {

		Order order = new Order();

		order.setOrderId(resultSet.getInt("order_id"));
		order.setUserId(resultSet.getInt("user_id"));
		order.setFullName(resultSet.getString("full_name"));
		order.setPhone(resultSet.getString("phone"));
		order.setAddress(resultSet.getString("address"));
		order.setCity(resultSet.getString("city"));
		order.setState(resultSet.getString("state"));
		order.setPincode(resultSet.getString("pincode"));
		order.setTotalAmount(resultSet.getBigDecimal("total_amount"));
		order.setPaymentMethod(resultSet.getString("payment_method"));
		order.setPaymentStatus(resultSet.getString("payment_status"));
		order.setOrderStatus(resultSet.getString("order_status"));
		order.setOrderDate(resultSet.getTimestamp("order_date"));

		return order;
	}

}
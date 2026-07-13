package com.fashionstore.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.fashionstore.dao.UserDAO;
import com.fashionstore.model.User;
import com.fashionstore.util.DBConnection;

public class UserDAOImpl implements UserDAO {

	// ========================= SQL QUERIES =========================

	private static final String INSERT_USER = "INSERT INTO users(first_name, last_name, email, phone, password) VALUES (?, ?, ?, ?, ?)";

	private static final String LOGIN_USER = "SELECT * FROM users WHERE email = ? AND password = ?";

	private static final String GET_USER_BY_ID = "SELECT * FROM users WHERE user_id = ?";

	private static final String GET_USER_BY_EMAIL = "SELECT * FROM users WHERE email = ?";

	private static final String GET_ALL_USERS = "SELECT * FROM users";

	private static final String UPDATE_USER = "UPDATE users SET first_name = ?, last_name = ?, email = ?, phone = ? WHERE user_id = ?";

	private static final String UPDATE_PASSWORD = "UPDATE users SET password = ? WHERE user_id = ?";

	private static final String DELETE_USER = "DELETE FROM users WHERE user_id = ?";

	// ========================= REGISTER USER =========================

	@Override
	public boolean registerUser(User user) {

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(INSERT_USER)) {

			preparedStatement.setString(1, user.getFirstName());
			preparedStatement.setString(2, user.getLastName());
			preparedStatement.setString(3, user.getEmail());
			preparedStatement.setString(4, user.getPhone());
			preparedStatement.setString(5, user.getPassword());

			int result = preparedStatement.executeUpdate();

			return result > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	// ========================= LOGIN USER =========================

	@Override
	public User loginUser(String email, String password) {

		User user = null;

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(LOGIN_USER)) {

			preparedStatement.setString(1, email);
			preparedStatement.setString(2, password);

			ResultSet resultSet = preparedStatement.executeQuery();

			if (resultSet.next()) {

				user = new User();

				user.setUserId(resultSet.getInt("user_id"));
				user.setFirstName(resultSet.getString("first_name"));
				user.setLastName(resultSet.getString("last_name"));
				user.setEmail(resultSet.getString("email"));
				user.setPhone(resultSet.getString("phone"));
				user.setPassword(resultSet.getString("password"));
				user.setCreatedAt(resultSet.getTimestamp("created_at"));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return user;
	}

	// ========================= GET USER BY ID =========================

	@Override
	public User getUserById(int userId) {

		User user = null;

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(GET_USER_BY_ID)) {

			preparedStatement.setInt(1, userId);

			ResultSet resultSet = preparedStatement.executeQuery();

			if (resultSet.next()) {

				user = new User();

				user.setUserId(resultSet.getInt("user_id"));
				user.setFirstName(resultSet.getString("first_name"));
				user.setLastName(resultSet.getString("last_name"));
				user.setEmail(resultSet.getString("email"));
				user.setPhone(resultSet.getString("phone"));
				user.setPassword(resultSet.getString("password"));
				user.setCreatedAt(resultSet.getTimestamp("created_at"));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return user;
	}

	// ========================= GET USER BY EMAIL =========================

	@Override
	public User getUserByEmail(String email) {

		User user = null;

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(GET_USER_BY_EMAIL)) {

			preparedStatement.setString(1, email);

			ResultSet resultSet = preparedStatement.executeQuery();

			if (resultSet.next()) {

				user = new User();

				user.setUserId(resultSet.getInt("user_id"));
				user.setFirstName(resultSet.getString("first_name"));
				user.setLastName(resultSet.getString("last_name"));
				user.setEmail(resultSet.getString("email"));
				user.setPhone(resultSet.getString("phone"));
				user.setPassword(resultSet.getString("password"));
				user.setCreatedAt(resultSet.getTimestamp("created_at"));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return user;
	}

	// ========================= GET ALL USERS =========================

	@Override
	public List<User> getAllUsers() {

		List<User> users = new ArrayList<>();

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(GET_ALL_USERS);
				ResultSet resultSet = preparedStatement.executeQuery()) {

			while (resultSet.next()) {

				User user = new User();

				user.setUserId(resultSet.getInt("user_id"));
				user.setFirstName(resultSet.getString("first_name"));
				user.setLastName(resultSet.getString("last_name"));
				user.setEmail(resultSet.getString("email"));
				user.setPhone(resultSet.getString("phone"));
				user.setPassword(resultSet.getString("password"));
				user.setCreatedAt(resultSet.getTimestamp("created_at"));

				users.add(user);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return users;
	}

	// ========================= UPDATE USER =========================

	@Override
	public boolean updateUser(User user) {

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_USER)) {

			preparedStatement.setString(1, user.getFirstName());
			preparedStatement.setString(2, user.getLastName());
			preparedStatement.setString(3, user.getEmail());
			preparedStatement.setString(4, user.getPhone());
			preparedStatement.setInt(5, user.getUserId());

			int result = preparedStatement.executeUpdate();

			return result > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	// ========================= UPDATE PASSWORD =========================

	@Override
	public boolean updatePassword(int userId, String newPassword) {

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_PASSWORD)) {

			preparedStatement.setString(1, newPassword);
			preparedStatement.setInt(2, userId);

			int result = preparedStatement.executeUpdate();

			return result > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	// ========================= DELETE USER =========================

	@Override
	public boolean deleteUser(int userId) {

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(DELETE_USER)) {

			preparedStatement.setInt(1, userId);

			int result = preparedStatement.executeUpdate();

			return result > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

}
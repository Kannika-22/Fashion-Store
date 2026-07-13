package com.fashionstore.dao;

import java.util.List;

import com.fashionstore.model.User;

public interface UserDAO {

	// Register User
	boolean registerUser(User user);

	// Login User
	User loginUser(String email, String password);

	// Get User by ID
	User getUserById(int userId);

	// Get User by Email
	User getUserByEmail(String email);

	// Get All Users
	List<User> getAllUsers();

	// Update User
	boolean updateUser(User user);

	// Update Password
	boolean updatePassword(int userId, String newPassword);

	// Delete User
	boolean deleteUser(int userId);

}
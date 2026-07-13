package com.fashionstore.dao;

import java.util.List;

import com.fashionstore.model.Order;

public interface OrderDAO {

	// Place Order
	int placeOrder(Order order);

	// Get Order by ID
	Order getOrderById(int orderId);

	// Get All Orders of a User
	List<Order> getOrdersByUserId(int userId);

	// Get All Orders
	List<Order> getAllOrders();

	// Update Order
	boolean updateOrder(Order order);

	// Update Order Status
	boolean updateOrderStatus(int orderId, String orderStatus);

	// Cancel Order
	boolean cancelOrder(int orderId);

	// Delete Order
	boolean deleteOrder(int orderId);

}
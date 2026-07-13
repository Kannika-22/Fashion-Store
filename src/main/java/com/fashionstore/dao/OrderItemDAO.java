package com.fashionstore.dao;

import java.util.List;

import com.fashionstore.model.OrderItem;

public interface OrderItemDAO {

	// Add Order Item
	boolean addOrderItem(OrderItem orderItem);

	// Get Order Item by ID
	OrderItem getOrderItemById(int orderItemId);

	// Get All Items of an Order
	List<OrderItem> getOrderItemsByOrderId(int orderId);

	// Update Order Item
	boolean updateOrderItem(OrderItem orderItem);

	// Delete Order Item
	boolean deleteOrderItem(int orderItemId);

}
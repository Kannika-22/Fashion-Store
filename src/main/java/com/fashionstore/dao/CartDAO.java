package com.fashionstore.dao;

import java.util.List;

import com.fashionstore.model.Cart;
import com.fashionstore.model.CartItem;

public interface CartDAO {

	// Add Product to Cart
	boolean addToCart(Cart cart);

	// Update Product Quantity
	boolean updateCartQuantity(int cartId, int quantity);

	// Remove Product from Cart
	boolean removeFromCart(int cartId);

	// Get Cart Item by ID
	Cart getCartById(int cartId);

	// Get All Cart Items of a User
	List<Cart> getCartByUserId(int userId);

	// Clear Cart
	boolean clearCart(int userId);

	List<CartItem> getCartItems(int userId);

}
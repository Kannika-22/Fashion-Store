package com.fashionstore.dao;

import java.util.List;

import com.fashionstore.model.Wishlist;
import com.fashionstore.model.WishlistItem;

public interface WishlistDAO {

	// Add Product to Wishlist
	boolean addToWishlist(Wishlist wishlist);

	// Remove Product from Wishlist
	boolean removeFromWishlist(int wishlistId);

	// Get Wishlist Item by ID
	Wishlist getWishlistById(int wishlistId);

	// Get All Wishlist Items of a User
	List<Wishlist> getWishlistByUserId(int userId);

	// Check Product Exists in Wishlist
	boolean isProductInWishlist(int userId, int productId);

	// Clear Wishlist
	boolean clearWishlist(int userId);

	List<WishlistItem> getWishlistItems(int userId);

}
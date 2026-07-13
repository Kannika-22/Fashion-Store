package com.fashionstore.controller;

import java.io.IOException;
import java.util.List;

import com.fashionstore.dao.WishlistDAO;
import com.fashionstore.dao.impl.WishlistDAOImpl;
import com.fashionstore.model.User;
import com.fashionstore.model.Wishlist;
import com.fashionstore.model.WishlistItem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/wishlist")
public class WishlistServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private WishlistDAO wishlistDAO;

	@Override
	public void init() throws ServletException {

		wishlistDAO = new WishlistDAOImpl();

	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		if (session == null || session.getAttribute("loggedInUser") == null) {

			response.sendRedirect(request.getContextPath() + "/pages/login.jsp");

			return;

		}

		User user = (User) session.getAttribute("loggedInUser");

		List<WishlistItem> wishlistItems = wishlistDAO.getWishlistItems(user.getUserId());

		request.setAttribute("wishlistItems", wishlistItems);

		request.getRequestDispatcher("/pages/wishlist.jsp").forward(request, response);

	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		if (session == null || session.getAttribute("loggedInUser") == null) {

			response.sendRedirect(request.getContextPath() + "/pages/login.jsp");

			return;

		}

		User user = (User) session.getAttribute("loggedInUser");

		String action = request.getParameter("action");

		try {

			if ("add".equals(action)) {

				int productId = Integer.parseInt(request.getParameter("productId"));

				if (!wishlistDAO.isProductInWishlist(user.getUserId(), productId)) {

					Wishlist wishlist = new Wishlist();

					wishlist.setUserId(user.getUserId());
					wishlist.setProductId(productId);

					wishlistDAO.addToWishlist(wishlist);

				}

			}

			else if ("remove".equals(action)) {

				int wishlistId = Integer.parseInt(request.getParameter("wishlistId"));

				wishlistDAO.removeFromWishlist(wishlistId);

			}

			response.sendRedirect(request.getContextPath() + "/wishlist");

		}

		catch (Exception e) {

			e.printStackTrace();

			throw new ServletException(e);

		}

	}

}
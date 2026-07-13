package com.fashionstore.controller;

import java.io.IOException;
import java.util.List;

import com.fashionstore.dao.CartDAO;
import com.fashionstore.dao.impl.CartDAOImpl;
import com.fashionstore.model.Cart;
import com.fashionstore.model.CartItem;
import com.fashionstore.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private CartDAO cartDAO;

	@Override
	public void init() throws ServletException {

		cartDAO = new CartDAOImpl();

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

		List<CartItem> cartItems = cartDAO.getCartItems(user.getUserId());

		request.setAttribute("cartItems", cartItems);

		request.getRequestDispatcher("/pages/cart.jsp").forward(request, response);

	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String action = request.getParameter("action");

		HttpSession session = request.getSession(false);

		if (session == null || session.getAttribute("loggedInUser") == null) {

			response.sendRedirect(request.getContextPath() + "/pages/login.jsp");

			return;

		}

		User user = (User) session.getAttribute("loggedInUser");

		try {

			if ("add".equals(action)) {

				int productId = Integer.parseInt(request.getParameter("productId"));
				int quantity = Integer.parseInt(request.getParameter("quantity"));

				Cart cart = new Cart();

				cart.setUserId(user.getUserId());
				cart.setProductId(productId);
				cart.setQuantity(quantity);

				cartDAO.addToCart(cart);

			}

			else if ("update".equals(action)) {

				int cartId = Integer.parseInt(request.getParameter("cartId"));
				int quantity = Integer.parseInt(request.getParameter("quantity"));

				cartDAO.updateCartQuantity(cartId, quantity);

			}

			else if ("remove".equals(action)) {

				int cartId = Integer.parseInt(request.getParameter("cartId"));

				cartDAO.removeFromCart(cartId);

			}

			response.sendRedirect(request.getContextPath() + "/cart");

		}

		catch (Exception e) {

			e.printStackTrace();

			throw new ServletException(e);

		}

	}

}
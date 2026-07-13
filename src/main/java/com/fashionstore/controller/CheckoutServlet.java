package com.fashionstore.controller;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

import com.fashionstore.dao.CartDAO;
import com.fashionstore.dao.impl.CartDAOImpl;
import com.fashionstore.model.CartItem;
import com.fashionstore.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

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

		BigDecimal grandTotal = BigDecimal.ZERO;

		for (CartItem item : cartItems) {

			BigDecimal subTotal = item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity()));

			grandTotal = grandTotal.add(subTotal);

		}

		request.setAttribute("cartItems", cartItems);

		request.setAttribute("grandTotal", grandTotal);

		request.getRequestDispatcher("/pages/checkout.jsp").forward(request, response);

	}

}
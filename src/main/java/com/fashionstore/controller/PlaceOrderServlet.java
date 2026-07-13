package com.fashionstore.controller;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

import com.fashionstore.dao.CartDAO;
import com.fashionstore.dao.OrderDAO;
import com.fashionstore.dao.OrderItemDAO;
import com.fashionstore.dao.impl.CartDAOImpl;
import com.fashionstore.dao.impl.OrderDAOImpl;
import com.fashionstore.dao.impl.OrderItemDAOImpl;
import com.fashionstore.model.CartItem;
import com.fashionstore.model.Order;
import com.fashionstore.model.OrderItem;
import com.fashionstore.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/placeOrder")
public class PlaceOrderServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private OrderDAO orderDAO;
	private OrderItemDAO orderItemDAO;
	private CartDAO cartDAO;

	@Override
	public void init() throws ServletException {

		orderDAO = new OrderDAOImpl();
		orderItemDAO = new OrderItemDAOImpl();
		cartDAO = new CartDAOImpl();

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

		try {

			List<CartItem> cartItems = cartDAO.getCartItems(user.getUserId());

			BigDecimal grandTotal = BigDecimal.ZERO;

			for (CartItem item : cartItems) {

				grandTotal = grandTotal.add(item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())));

			}

			Order order = new Order();

			order.setUserId(user.getUserId());
			order.setFullName(request.getParameter("fullName"));
			order.setPhone(request.getParameter("phone"));
			order.setAddress(request.getParameter("address"));
			order.setCity(request.getParameter("city"));
			order.setState(request.getParameter("state"));
			order.setPincode(request.getParameter("pincode"));
			order.setTotalAmount(grandTotal);
			order.setPaymentMethod(request.getParameter("paymentMethod"));
			order.setPaymentStatus("Pending");
			order.setOrderStatus("Pending");

			int orderId = orderDAO.placeOrder(order);

			if (orderId > 0) {

				for (CartItem item : cartItems) {

					OrderItem orderItem = new OrderItem();

					orderItem.setOrderId(orderId);
					orderItem.setProductId(item.getProductId());
					orderItem.setQuantity(item.getQuantity());
					orderItem.setPrice(item.getPrice());

					orderItemDAO.addOrderItem(orderItem);

				}

				cartDAO.clearCart(user.getUserId());

				response.sendRedirect(request.getContextPath() + "/pages/order-success.jsp");

			} else {

				response.sendRedirect(request.getContextPath() + "/checkout");

			}

		} catch (Exception e) {

			e.printStackTrace();

			throw new ServletException(e);

		}

	}

}
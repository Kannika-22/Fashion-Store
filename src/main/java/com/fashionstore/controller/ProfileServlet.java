package com.fashionstore.controller;

import java.io.IOException;

import com.fashionstore.dao.UserDAO;
import com.fashionstore.dao.impl.UserDAOImpl;
import com.fashionstore.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private UserDAO userDAO;

	@Override
	public void init() throws ServletException {

		userDAO = new UserDAOImpl();

	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		if (session == null || session.getAttribute("loggedInUser") == null) {

			response.sendRedirect(request.getContextPath() + "/pages/login.jsp");

			return;

		}

		User sessionUser = (User) session.getAttribute("loggedInUser");

		User user = userDAO.getUserById(sessionUser.getUserId());

		request.setAttribute("user", user);

		request.getRequestDispatcher("/pages/profile.jsp").forward(request, response);

	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		if (session == null || session.getAttribute("loggedInUser") == null) {

			response.sendRedirect(request.getContextPath() + "/pages/login.jsp");

			return;

		}

		User sessionUser = (User) session.getAttribute("loggedInUser");

		User user = new User();

		user.setUserId(sessionUser.getUserId());
		user.setFirstName(request.getParameter("firstName"));
		user.setLastName(request.getParameter("lastName"));
		user.setEmail(request.getParameter("email"));
		user.setPhone(request.getParameter("phone"));

		user.setPassword(sessionUser.getPassword());
		user.setCreatedAt(sessionUser.getCreatedAt());

		boolean status = userDAO.updateUser(user);

		if (status) {

			session.setAttribute("loggedInUser", user);

			response.sendRedirect(request.getContextPath() + "/profile?success=true");

		} else {

			response.sendRedirect(request.getContextPath() + "/profile?error=true");

		}

	}

}
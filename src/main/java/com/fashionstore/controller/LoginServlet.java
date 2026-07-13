package com.fashionstore.controller;

import java.io.IOException;

import com.fashionstore.dao.UserDAO;
import com.fashionstore.dao.impl.UserDAOImpl;
import com.fashionstore.model.User;
import com.fashionstore.util.PasswordUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private UserDAO userDAO;

	@Override
	public void init() throws ServletException {

		userDAO = new UserDAOImpl();

	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String email = request.getParameter("email");
		String password = request.getParameter("password");

		try {

			String encryptedPassword = PasswordUtil.encryptPassword(password);

			User user = userDAO.loginUser(email, encryptedPassword);

			if (user != null) {

				HttpSession session = request.getSession();

				session.setAttribute("loggedInUser", user);

				response.sendRedirect(request.getContextPath() + "/home");

			} else {

				response.sendRedirect(request.getContextPath() + "/pages/login.jsp?error=invalid");

			}

		} catch (Exception e) {

			e.printStackTrace();

			response.sendRedirect(request.getContextPath() + "/pages/login.jsp?error=exception");

		}

	}

}
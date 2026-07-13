package com.fashionstore.controller;

import java.io.IOException;
import java.util.List;

import com.fashionstore.dao.ProductDAO;
import com.fashionstore.dao.impl.ProductDAOImpl;
import com.fashionstore.model.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/products")
public class ProductServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private ProductDAO productDAO;

	@Override
	public void init() throws ServletException {

		productDAO = new ProductDAOImpl();

	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String categoryId = request.getParameter("categoryId");
		String gender = request.getParameter("gender");
		String category = request.getParameter("category");

		try {

			List<Product> products;

			if (gender != null && !gender.isEmpty()) {

				products = productDAO.getProductsByGender(gender);

			}

			else if (category != null && !category.isEmpty()) {

				products = productDAO.searchProducts(category);

			}

			else if (categoryId != null && !categoryId.isEmpty()) {

				products = productDAO.getProductsByCategory(Integer.parseInt(categoryId));

			}

			else {

				products = productDAO.getAllProducts();

			}

			request.setAttribute("products", products);

			request.getRequestDispatcher("/pages/shop.jsp").forward(request, response);

		}

		catch (Exception e) {

			e.printStackTrace();

			throw new ServletException(e);

		}

	}

}
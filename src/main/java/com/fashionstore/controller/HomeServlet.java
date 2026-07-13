package com.fashionstore.controller;

import java.io.IOException;
import java.util.List;

import com.fashionstore.dao.CategoryDAO;
import com.fashionstore.dao.ProductDAO;
import com.fashionstore.dao.impl.CategoryDAOImpl;
import com.fashionstore.dao.impl.ProductDAOImpl;
import com.fashionstore.model.Category;
import com.fashionstore.model.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private CategoryDAO categoryDAO;
	private ProductDAO productDAO;

	@Override
	public void init() throws ServletException {

		categoryDAO = new CategoryDAOImpl();
		productDAO = new ProductDAOImpl();

	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {

			List<Category> categories = categoryDAO.getAllCategories();
			
			List<Product> trendingProducts = productDAO.getTrendingProducts();

			List<Product> latestProducts = productDAO.getLatestProducts();
			
			request.setAttribute("categories", categories);

			request.setAttribute("trendingProducts", trendingProducts);

			request.setAttribute("latestProducts", latestProducts);

			request.getRequestDispatcher("/index.jsp").forward(request, response);

		} catch (Exception e) {

			e.printStackTrace();

			throw new ServletException(e);

		}

	}

}
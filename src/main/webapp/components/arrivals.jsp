<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.fashionstore.model.Product"%>

<%
List<Product> latestProducts = (List<Product>) request.getAttribute("latestProducts");
%>

<section class="arrivals">

	<div class="container">

		<div class="section-header">

			<h2 class="section-title">Latest Products</h2>

			<p class="section-subtitle">Check out our latest fashion
				collection.</p>

		</div>

		<div class="product-grid">

			<%
			if (latestProducts != null && !latestProducts.isEmpty()) {

				for (Product product : latestProducts) {
			%>

			<div class="product-card">

				<div class="product-image">

					<img
						src="<%=request.getContextPath()%>/<%=product.getImageUrl().replace("\\", "/")%>"
						alt="<%=product.getProductName()%>"> <span class="new-badge">

						New </span>

				</div>

				<div class="product-details">

					<p class="brand">

						<%=product.getBrand()%>

					</p>

					<h3>

						<%=product.getProductName()%>

					</h3>

					<p class="description">

						<%=product.getDescription()%>

					</p>

					<div class="price">

						₹<%=product.getPrice()%>

					</div>

					<a
						href="<%=request.getContextPath()%>/product?productId=<%=product.getProductId()%>"
						class="primary-btn"> View Details </a>

				</div>

			</div>

			<%
			}
			} else {
			%>

			<h2>No Products Available</h2>

			<%
			}
			%>

		</div>

	</div>

</section>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.fashionstore.model.Product"%>

<%
List<Product> trendingProducts = (List<Product>) request.getAttribute("trendingProducts");
%>

<section class="trending">

	<div class="container">

		<div class="section-header">

			<h2 class="section-title">Trending Collection</h2>

			<p class="section-subtitle">Discover our most loved fashion
				products.</p>

		</div>

		<div class="product-grid">

			<%
			if (trendingProducts != null && !trendingProducts.isEmpty()) {

				for (Product product : trendingProducts) {
			%>

			<div class="product-card">

				<div class="product-image">

					<img
						src="<%=request.getContextPath()%>/<%=product.getImageUrl().replace("\\", "/")%>"
						alt="<%=product.getProductName()%>"> <span
						class="discount-badge"> -<%=product.getDiscount().intValue()%>%

					</span>

					<form action="<%=request.getContextPath()%>/wishlist" method="post">

						<input type="hidden" name="action" value="add"> <input
							type="hidden" name="productId"
							value="<%=product.getProductId()%>">

						<button type="submit" class="wishlist-btn">

							<i class="fa-regular fa-heart"></i>

						</button>

					</form>

				</div>

				<div class="product-details">

					<p class="brand">

						<%=product.getBrand()%>

					</p>

					<h3>

						<%=product.getProductName()%>

					</h3>

					<div class="rating">

						<i class="fa-solid fa-star"></i> <i class="fa-solid fa-star"></i>

						<i class="fa-solid fa-star"></i> <i class="fa-solid fa-star"></i>

						<i class="fa-solid fa-star-half-stroke"></i> <span>(4.8)</span>

					</div>

					<div class="price">

						₹<%=product.getPrice()%>

					</div>

					<form action="<%=request.getContextPath()%>/cart" method="post">

						<input type="hidden" name="action" value="add"> <input
							type="hidden" name="productId"
							value="<%=product.getProductId()%>"> <input type="hidden"
							name="quantity" value="1">

						<button type="submit" class="cart-btn">Add to Cart</button>

					</form>

				</div>

			</div>

			<%
			}
			} else {
			%>

			<h2>No Trending Products Available</h2>

			<%
			}
			%>

		</div>

	</div>

</section>
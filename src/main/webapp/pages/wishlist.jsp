<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.fashionstore.model.WishlistItem"%>

<%
List<WishlistItem> wishlistItems = (List<WishlistItem>) request.getAttribute("wishlistItems");
%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Wishlist | Fashion Store</title>

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/style.css">

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/navbar.css">

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/wishlist.css">

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/footer.css">

<link rel="preconnect" href="https://fonts.googleapis.com">

<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>

<link
	href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&display=swap"
	rel="stylesheet">

<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.7.2/css/all.min.css">
	
</head>

<body>

	<jsp:include page="../components/navbar.jsp" />

	<section class="wishlist-page">

		<div class="container">

			<h2 class="section-title">My Wishlist</h2>

			<%
			if (wishlistItems != null && !wishlistItems.isEmpty()) {
			%>

			<div class="wishlist-grid">

				<%
				for (WishlistItem item : wishlistItems) {
				%>

				<div class="wishlist-card">

					<div class="wishlist-image">

						<img
							src="<%=request.getContextPath()%>/<%=item.getImageUrl().replace("\\", "/")%>"
							alt="<%=item.getProductName()%>">

					</div>

					<div class="wishlist-details">

						<h3>

							<%=item.getProductName()%>

						</h3>

						<p>

							<%=item.getBrand()%>

						</p>

						<h4>

							₹
							<%=item.getPrice()%>

						</h4>

						<div class="wishlist-buttons">

							<form action="<%=request.getContextPath()%>/cart" method="post">

								<input type="hidden" name="action" value="add"> <input
									type="hidden" name="productId" value="<%=item.getProductId()%>">

								<input type="hidden" name="quantity" value="1">

								<button type="submit" class="primary-btn">Add To Cart</button>

							</form>

							<form action="<%=request.getContextPath()%>/wishlist"
								method="post">

								<input type="hidden" name="action" value="remove"> <input
									type="hidden" name="wishlistId"
									value="<%=item.getWishlistId()%>">

								<button type="submit" class="remove-btn">Remove</button>

							</form>

						</div>

					</div>

				</div>

				<%
				}
				%>

			</div>

			<%
			} else {
			%>

			<div class="empty-wishlist">

				<h3>Your Wishlist is Empty</h3>

				<p>Add your favourite products to your wishlist.</p>

				<a href="<%=request.getContextPath()%>/products" class="primary-btn">

					Continue Shopping </a>

			</div>

			<%
			}
			%>

		</div>

	</section>

	<jsp:include page="../components/footer.jsp" />

</body>

</html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="com.fashionstore.model.Product"%>

<%
Product product = (Product) request.getAttribute("product");
%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Product Details | Fashion Store</title>

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/style.css">

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/navbar.css">

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/product.css">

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

	<section class="product-details-page">

		<div class="container">

			<%
			if (product != null) {
			%>

			<div class="product-details-container">

				<div class="product-image-section">

					<img
						src="<%=request.getContextPath()%>/<%=product.getImageUrl().replace("\\", "/")%>"
						alt="<%=product.getProductName()%>">

				</div>

				<div class="product-info-section">

					<h2><%=product.getProductName()%></h2>

					<h4><%=product.getBrand()%></h4>

					<p class="description">

						<%=product.getDescription()%>

					</p>

					<h3 class="price">

						₹
						<%=product.getPrice()%>

					</h3>

					<p>

						<strong>Discount :</strong>

						<%=product.getDiscount()%>

					</p>

					<p>

						<strong>Gender :</strong>

						<%=product.getGender()%>

					</p>

					<p>

						<strong>Size :</strong>

						<%=product.getSize()%>

					</p>

					<p>

						<strong>Color :</strong>

						<%=product.getColor()%>

					</p>

					<p>

						<strong>Available Stock :</strong>

						<%=product.getStockQuantity()%>

					</p>

					<div class="quantity-box">

						<label> Quantity </label> <input type="number" name="quantity"
							value="1" min="1" max="<%=product.getStockQuantity()%>">

					</div>

					<div class="button-group">

						<form action="<%=request.getContextPath()%>/cart" method="post">

							<input type="hidden" name="action" value="add"> <input
								type="hidden" name="productId"
								value="<%=product.getProductId()%>"> <input
								type="hidden" name="quantity" value="1">

							<button type="submit" class="primary-btn">Add To Cart</button>

						</form>

						<form action="<%=request.getContextPath()%>/wishlist"
							method="post">

							<input type="hidden" name="action" value="add"> <input
								type="hidden" name="productId"
								value="<%=product.getProductId()%>">

							<button type="submit" class="secondary-btn">Add To
								Wishlist</button>

						</form>

					</div>

				</div>

			</div>

			<%
			} else {
			%>

			<h2>Product Not Found</h2>

			<%
			}
			%>

		</div>

	</section>

	<jsp:include page="../components/footer.jsp" />

</body>

</html>
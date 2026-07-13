<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.fashionstore.model.Product"%>

<%
List<Product> products = (List<Product>) request.getAttribute("products");
%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Shop | Fashion Store</title>

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/style.css">

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/navbar.css">

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/shop.css">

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

	<section class="shop">

		<div class="container">

			<div class="section-header">

				<h2 class="section-title">Our Products</h2>

				<p class="section-subtitle">Discover premium fashion
					collections.</p>

			</div>

			<div class="product-grid">

				<%
				if (products != null && !products.isEmpty()) {

					for (Product product : products) {
				%>

				<div class="product-card">

					<div class="product-image">

						<img
							src="<%=request.getContextPath()%>/<%=product.getImageUrl().replace("\\", "/")%>"
							alt="<%=product.getProductName()%>">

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

							₹
							<%=product.getPrice()%>

						</div>

						<a href="product?productId=<%=product.getProductId()%>"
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

	<jsp:include page="../components/footer.jsp" />

</body>

</html>
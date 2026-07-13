<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="java.math.BigDecimal"%>
<%@ page import="com.fashionstore.model.CartItem"%>

<%
List<CartItem> cartItems = (List<CartItem>) request.getAttribute("cartItems");

BigDecimal grandTotal = BigDecimal.ZERO;
%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Shopping Cart | Fashion Store</title>

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/style.css">

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/navbar.css">

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/cart.css">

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

	<section class="cart-page">

		<div class="container">

			<h2 class="section-title">Shopping Cart</h2>

			<%
			if (cartItems != null && !cartItems.isEmpty()) {
			%>

			<table class="cart-table">

				<thead>

					<tr>

						<th>Image</th>

						<th>Product</th>

						<th>Brand</th>

						<th>Price</th>

						<th>Quantity</th>

						<th>Subtotal</th>

						<th>Action</th>

					</tr>

				</thead>

				<tbody>

					<%
					for (CartItem item : cartItems) {

						BigDecimal subtotal = item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity()));

						grandTotal = grandTotal.add(subtotal);
					%>

					<tr>

						<td><img
							src="<%=request.getContextPath()%>/<%=item.getImageUrl().replace("\\", "/")%>"
							alt="<%=item.getProductName()%>"></td>

						<td><%=item.getProductName()%></td>

						<td><%=item.getBrand()%></td>

						<td>₹ <%=item.getPrice()%>

						</td>

						<td>

							<form action="<%=request.getContextPath()%>/cart" method="post">

								<input type="hidden" name="action" value="update"> <input
									type="hidden" name="cartId" value="<%=item.getCartId()%>">

								<input type="number" name="quantity"
									value="<%=item.getQuantity()%>" min="1">

								<button type="submit">Update</button>

							</form>

						</td>

						<td>₹ <%=subtotal%>

						</td>

						<td>

							<form action="<%=request.getContextPath()%>/cart" method="post">

								<input type="hidden" name="action" value="remove"> <input
									type="hidden" name="cartId" value="<%=item.getCartId()%>">

								<button type="submit" class="remove-btn">Remove</button>

							</form>

						</td>

					</tr>

					<%
					}
					%>

				</tbody>

			</table>

			<div class="cart-summary">

				<h3>Grand Total</h3>

				<h2>

					₹
					<%=grandTotal%>

				</h2>

				<a href="<%=request.getContextPath()%>/checkout" class="primary-btn">
					Proceed To Checkout </a> Proceed To Checkout </a>

			</div>

			<%
			} else {
			%>

			<div class="empty-cart">

				<h3>Your Cart is Empty</h3>

				<p>Looks like you haven't added any products yet.</p>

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
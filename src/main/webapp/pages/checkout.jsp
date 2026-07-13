<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="java.math.BigDecimal"%>
<%@ page import="com.fashionstore.model.CartItem"%>

<%
List<CartItem> cartItems = (List<CartItem>) request.getAttribute("cartItems");

BigDecimal grandTotal = (BigDecimal) request.getAttribute("grandTotal");
%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Checkout | Fashion Store</title>

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/style.css">

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/navbar.css">

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/checkout.css">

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

	<section class="checkout-page">

		<div class="container">

			<h2 class="section-title">Checkout</h2>

			<div class="checkout-container">

				<div class="billing-section">

					<form action="<%=request.getContextPath()%>/placeOrder"
						method="post">

						<h3>Delivery Address</h3>

						<input type="text" name="fullName" placeholder="Full Name"
							required> <input type="text" name="phone"
							placeholder="Phone Number" required>

						<textarea name="address" placeholder="Address" required></textarea>

						<input type="text" name="city" placeholder="City" required>

						<input type="text" name="state" placeholder="State" required>

						<input type="text" name="pincode" placeholder="Pincode" required>

						<h3>Payment Method</h3>

						<select name="paymentMethod">

							<option value="COD">Cash On Delivery</option>

							<option value="UPI">UPI</option>

							<option value="Card">Card</option>

						</select>

						<button type="submit" class="primary-btn">Place Order</button>

					</form>

				</div>

				<div class="summary-section">

					<h3>Order Summary</h3>

					<%
					if (cartItems != null) {

						for (CartItem item : cartItems) {

							BigDecimal subtotal = item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity()));
					%>

					<div class="summary-item">

						<p>

							<%=item.getProductName()%>

							x

							<%=item.getQuantity()%>

						</p>

						<p>

							₹
							<%=subtotal%>

						</p>

					</div>

					<%
					}

					}
					%>

					<hr>

					<h2>Grand Total</h2>

					<h1>

						₹
						<%=grandTotal%>

					</h1>

				</div>

			</div>

		</div>

	</section>

	<jsp:include page="../components/footer.jsp" />

</body>

</html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.fashionstore.model.Order"%>

<%
List<Order> orders = (List<Order>) request.getAttribute("orders");
%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>My Orders | Fashion Store</title>

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/style.css">

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/navbar.css">

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/orders.css">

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

	<section class="orders-page">

		<div class="container">

			<h2 class="section-title">My Orders</h2>

			<%
			if (orders != null && !orders.isEmpty()) {
			%>

			<table class="orders-table">

				<thead>

					<tr>

						<th>Order ID</th>

						<th>Date</th>

						<th>Total</th>

						<th>Payment</th>

						<th>Payment Status</th>

						<th>Order Status</th>

						<th>Address</th>

					</tr>

				</thead>

				<tbody>

					<%
					for (Order order : orders) {
					%>

					<tr>

						<td>#<%=order.getOrderId()%>

						</td>

						<td><%=order.getOrderDate()%></td>

						<td>₹ <%=order.getTotalAmount()%>

						</td>

						<td><%=order.getPaymentMethod()%></td>

						<td><%=order.getPaymentStatus()%></td>

						<td><%=order.getOrderStatus()%></td>

						<td><%=order.getAddress()%>, <%=order.getCity()%>, <%=order.getState()%>
							- <%=order.getPincode()%></td>

					</tr>

					<%
					}
					%>

				</tbody>

			</table>

			<%
			} else {
			%>

			<div class="empty-orders">

				<h3>No Orders Found</h3>

				<p>You haven't placed any orders yet.</p>

				<a href="<%=request.getContextPath()%>/products" class="primary-btn">

					Start Shopping </a>

			</div>

			<%
			}
			%>

		</div>

	</section>

	<jsp:include page="../components/footer.jsp" />

</body>

</html>
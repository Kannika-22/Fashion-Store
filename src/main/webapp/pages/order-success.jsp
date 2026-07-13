<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Order Placed | Fashion Store</title>

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/style.css">

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/navbar.css">

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/order-success.css">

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

	<section class="success-page">

		<div class="container">

			<div class="success-card">

				<div class="success-icon">

					<i class="fa-solid fa-circle-check"></i>

				</div>

				<h1>Order Placed Successfully</h1>

				<p>

					Thank you for shopping with <strong>Fashion Store</strong>.

				</p>

				<p>Your order has been placed successfully.</p>

				<div class="success-buttons">

					<a href="<%=request.getContextPath()%>/products"
						class="primary-btn"> Continue Shopping </a> <a
						href="<%=request.getContextPath()%>/orders" class="secondary-btn">

						View Orders </a>

				</div>

			</div>

		</div>

	</section>

	<jsp:include page="../components/footer.jsp" />

</body>

</html>
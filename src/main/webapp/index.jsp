<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html lang="en">

<head>

<meta charset="UTF-8">

<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Fashion Store</title>

<!-- Google Font -->

<link rel="preconnect" href="https://fonts.googleapis.com">

<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>

<link
	href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700;800&display=swap"
	rel="stylesheet">

<!-- Font Awesome -->

<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.7.2/css/all.min.css">

<!-- CSS -->

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/style.css">

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/navbar.css">

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/home.css">

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/footer.css">

</head>

<body>

	<!-- ==========================
	         NAVBAR
	=========================== -->

	<jsp:include page="components/navbar.jsp" />

	<!-- ==========================
	         HERO SECTION
	=========================== -->

	<jsp:include page="components/hero.jsp" />

	<!-- ==========================
	        CATEGORY SECTION
	=========================== -->

	<jsp:include page="components/categories.jsp" />

	<!-- ==========================
	      TRENDING PRODUCTS
	=========================== -->

	<jsp:include page="components/trending.jsp" />

	<!-- ==========================
	       NEW ARRIVALS
	=========================== -->

	<jsp:include page="components/arrivals.jsp" />

	<!-- ==========================
	        NEWSLETTER
	=========================== -->

	<jsp:include page="components/newsletter.jsp" />

	<!-- ==========================
	           FOOTER
	=========================== -->

	<jsp:include page="components/footer.jsp" />
	
	<script>
window.onload = function () {
    window.scrollTo(0, 0);
};
</script>

</body>

</html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="com.fashionstore.model.User"%>

<%
User user = (User) request.getAttribute("user");
%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>My Profile | Fashion Store</title>

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/style.css">

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/navbar.css">

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/profile.css">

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

	<section class="profile-page">

		<div class="container">

			<div class="profile-card">

				<h2>My Profile</h2>

				<%
				if (request.getParameter("success") != null) {
				%>

				<div class="success-message">Profile Updated Successfully.</div>

				<%
				}

				if (request.getParameter("error") != null) {
				%>

				<div class="error-message">Unable to Update Profile.</div>

				<%
				}
				%>

				<form action="<%=request.getContextPath()%>/profile" method="post">

					<div class="input-group">

						<label> First Name </label> <input type="text" name="firstName"
							value="<%=user.getFirstName()%>" required>

					</div>

					<div class="input-group">

						<label> Last Name </label> <input type="text" name="lastName"
							value="<%=user.getLastName()%>" required>

					</div>

					<div class="input-group">

						<label> Email </label> <input type="email" name="email"
							value="<%=user.getEmail()%>" required>

					</div>

					<div class="input-group">

						<label> Phone Number </label> <input type="text" name="phone"
							value="<%=user.getPhone()%>" required>

					</div>

					<button type="submit" class="primary-btn">Update Profile</button>

				</form>

			</div>

		</div>

	</section>

	<jsp:include page="../components/footer.jsp" />

</body>

</html>
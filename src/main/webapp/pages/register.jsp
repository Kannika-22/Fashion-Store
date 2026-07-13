<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html lang="en">

<head>

<meta charset="UTF-8">

<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Register | Fashion Store</title>

<link rel="preconnect" href="https://fonts.googleapis.com">

<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>

<link
	href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&display=swap"
	rel="stylesheet">

<link rel="stylesheet" href="../assets/css/auth.css">

</head>

<body>

	<div class="auth-container">

		<div class="auth-card">

			<h2>Create Account</h2>

			<p>Register to continue shopping.</p>

			<%
			String error = request.getParameter("error");

			if ("registrationFailed".equals(error)) {
			%>

			<div class="error-message">Registration Failed!</div>

			<%
			}
			%>

			<form action="<%=request.getContextPath()%>/register" method="post">

				<div class="input-group">

					<label> First Name </label> <input type="text" name="firstName"
						required>

				</div>

				<div class="input-group">

					<label> Last Name </label> <input type="text" name="lastName"
						required>

				</div>

				<div class="input-group">

					<label> Email </label> <input type="email" name="email" required>

				</div>

				<div class="input-group">

					<label> Phone </label> <input type="text" name="phone" required>

				</div>

				<div class="input-group">

					<label> Password </label> <input type="password" name="password"
						required>

				</div>

				<button type="submit" class="auth-btn">Register</button>

			</form>

			<div class="auth-footer">

				Already have an account? <a href="login.jsp"> Login </a>

			</div>

		</div>

	</div>

</body>

</html>
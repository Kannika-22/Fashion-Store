<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html lang="en">

<head>

<meta charset="UTF-8">

<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Login | Fashion Store</title>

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

			<h2>Welcome Back</h2>

			<p>Login to your Fashion Store account.</p>

			<%
			String success = request.getParameter("success");
			String error = request.getParameter("error");

			if ("registered".equals(success)) {
			%>

			<div class="success-message">Registration Successful. Please
				Login.</div>

			<%
			}

			if ("invalid".equals(error)) {
			%>

			<div class="error-message">Invalid Email or Password.</div>

			<%
			}

			if ("exception".equals(error)) {
			%>

			<div class="error-message">Something went wrong. Please try
				again.</div>

			<%
			}
			%>

			<form action="<%=request.getContextPath()%>/login" method="post">

				<div class="input-group">

					<label>Email</label> <input type="email" name="email" required>

				</div>

				<div class="input-group">

					<label>Password</label> <input type="password" name="password"
						required>

				</div>

				<button type="submit" class="auth-btn">Login</button>

			</form>

			<div class="auth-footer">

				Don't have an account? <a href="register.jsp"> Register </a>

			</div>

		</div>

	</div>

</body>

</html>
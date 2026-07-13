<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="com.fashionstore.model.User"%>

<%
User user = (User) session.getAttribute("loggedInUser");
%>

<header>

	<nav class="navbar">

		<div class="container nav-container">

			<!-- Logo -->

			<div class="logo">

				<a href="<%=request.getContextPath()%>/home"> Fashion<span>Store</span>
				</a>

			</div>

			<!-- Navigation -->

			<ul class="nav-links">

				<li><a href="<%=request.getContextPath()%>/home"> Home </a></li>

				<li><a href="<%=request.getContextPath()%>/products"> Shop
				</a></li>

				<li><a href="<%=request.getContextPath()%>/products?gender=Men">
						Men </a></li>

				<li><a
					href="<%=request.getContextPath()%>/products?gender=Women">
						Women </a></li>

				<li><a
					href="<%=request.getContextPath()%>/products?gender=Kids"> Kids
				</a></li>

				<li><a
					href="<%=request.getContextPath()%>/products?categoryId=5">
						Accessories </a></li>

				<%
				if (user != null) {
				%>

				<li><a href="<%=request.getContextPath()%>/orders"> Orders
				</a></li>

				<%
				}
				%>
			</ul>

			<!-- Right -->

			<%@ page import="com.fashionstore.model.User"%>

			<div class="nav-right">

				<a href="<%=request.getContextPath()%>/wishlist" class="icon"> <i
					class="fa-solid fa-heart"></i>
				</a> <a href="<%=request.getContextPath()%>/cart" class="icon"> <i
					class="fa-solid fa-cart-shopping"></i>
				</a>

				<%
				if (user != null) {
				%>

				<a href="<%=request.getContextPath()%>/profile" class="profile-btn">
					<i class="fa-solid fa-user"></i> <%=user.getFirstName()%>
				</a> <a href="<%=request.getContextPath()%>/logout" class="login-btn">
					Logout </a>

				<%
				} else {
				%>

				<a href="<%=request.getContextPath()%>/pages/login.jsp"
					class="login-btn"> Login </a>

				<%
				}
				%>

			</div>

		</div>

	</nav>

</header>
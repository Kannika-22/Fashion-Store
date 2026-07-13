<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.fashionstore.model.Category"%>

<%
List<Category> categories = (List<Category>) request.getAttribute("categories");
%>

<section class="categories">

	<div class="container">

		<div class="section-header">

			<h2 class="section-title">Shop By Category</h2>

			<p class="section-subtitle">Choose your favourite category</p>

		</div>

		<div class="category-grid">

			<%
			if (categories != null && !categories.isEmpty()) {

				for (Category category : categories) {
			%>

			<div class="category-card">

				<div class="category-image">

					<img
						src="<%=request.getContextPath()%>/assets/images/banners/<%=category.getCategoryName().toLowerCase()%>-banner.png"
						alt="<%=category.getCategoryName()%>">

				</div>

				<div class="category-content">

					<h3><%=category.getCategoryName()%></h3>

					<a href="products?categoryId=<%=category.getCategoryId()%>"
						class="primary-btn"> Explore </a>

				</div>

			</div>

			<%
			}
			} else {
			%>

			<h2>No Categories Available</h2>

			<%
			}
			%>

		</div>

	</div>

</section>
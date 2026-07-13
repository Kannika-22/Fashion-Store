# FashionStore - Frontend Documentation

## Overview
The frontend of the FashionStore application is built using Java Server Pages (JSP) to provide a dynamic and interactive user interface. The UI is modularized into reusable components and full-page views, styled with custom CSS.

## Directory Structure
The frontend resources are located under the `src/main/webapp/` directory:
- `/assets/`: Contains static resources.
  - `/css/`: Cascading Style Sheets for styling the application.
  - `/images/`: Image assets used across the web pages.
- `/components/`: Reusable JSP fragments that form the building blocks of the UI.
  - `navbar.jsp`: The top navigation bar.
  - `footer.jsp`: The site footer.
  - `hero.jsp`: The main banner or hero section on the homepage.
  - `categories.jsp`: Component displaying product categories.
  - `trending.jsp`: Component displaying trending products.
  - `arrivals.jsp`: Component displaying new arrivals.
  - `newsletter.jsp`: Component for newsletter subscription.
- `/pages/`: Full-page views for specific functionalities.
  - `cart.jsp`: Shopping cart view.
  - `checkout.jsp`: Checkout process view.
  - `login.jsp` & `register.jsp`: User authentication pages.
  - `product.jsp` & `shop.jsp`: Product catalog and individual product detail views.
  - `profile.jsp`, `orders.jsp`, `order-success.jsp`: User account and order management.
  - `wishlist.jsp`: User's wishlist view.
- `index.jsp`: The entry point of the application.

## Technologies Used
- **HTML5 & CSS3**: For structuring and styling the web pages.
- **Java Server Pages (JSP)**: For server-side rendering of dynamic content.
- **JSTL (JSP Standard Tag Library)**: Used for logical operations (loops, conditionals) within the JSP files.

## Design Patterns & Best Practices
- **Component-Based UI**: The interface is broken down into reusable JSP fragments (`/components/`) which are included in the main pages using JSP directives (`<%@ include file="..." %>` or `<jsp:include page="..." />`). This promotes reusability and maintainability.
- **Separation of Concerns**: Static assets (CSS, images) are kept separate from the structural (JSP/HTML) code.
- **Responsive Design**: Custom CSS in the `assets/css` directory ensures that the application is accessible across different device sizes.

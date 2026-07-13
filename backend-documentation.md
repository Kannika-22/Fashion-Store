# FashionStore - Backend Documentation

## Overview
The backend of the FashionStore application is a monolithic Java-based web application. It follows the classic Model-View-Controller (MVC) architectural pattern, utilizing Jakarta Servlet API for handling HTTP requests and responses.

## Architecture
The backend code is located in `src/main/java/com/fashionstore/` and is divided into the following packages:

### 1. Controllers (`com.fashionstore.controller`)
Servlets act as controllers, handling incoming HTTP requests, interacting with the DAO layer, and forwarding the request to the appropriate JSP view.
- **Authentication**: `LoginServlet`, `RegisterServlet`, `LogoutServlet`
- **Product Management**: `HomeServlet`, `ProductServlet`, `ProductDetailsServlet`
- **User Actions**: `CartServlet`, `WishlistServlet`, `ProfileServlet`
- **Order Management**: `CheckoutServlet`, `OrderServlet`, `PlaceOrderServlet`

### 2. Data Access Object Layer (`com.fashionstore.dao` & `com.fashionstore.dao.impl`)
The DAO layer abstracts the database interactions. It defines interfaces and their concrete implementations for CRUD operations.
- **Interfaces**: `CartDAO`, `CategoryDAO`, `OrderDAO`, `OrderItemDAO`, `ProductDAO`, `UserDAO`, `WishlistDAO`.
- **Implementations**: E.g., `UserDAOImpl`, `ProductDAOImpl` - these classes contain the actual SQL queries and JDBC logic.

### 3. Models (`com.fashionstore.model`)
Plain Old Java Objects (POJOs) representing the domain entities of the application.
- `User`, `Product`, `Category`, `Cart`, `CartItem`, `Order`, `OrderItem`, `Wishlist`, `WishlistItem`.

### 4. Utilities (`com.fashionstore.util`)
Helper classes used across the application.
- `DBConnection.java`: Manages the database connections using JDBC.
- `PasswordUtil.java`: Handles password hashing and verification.
- `DAOTest.java`, `TestConnection.java`: Utility classes for testing database connectivity and DAO operations.

## Technologies Used
- **Java 21**: The core programming language.
- **Jakarta Servlet API 6.0**: For building web components (Servlets, Filters).
- **Maven**: Dependency management and build tool (creates a WAR file).
- **JDBC**: Java Database Connectivity for database operations.
- **Spring & Hibernate**: Included in `pom.xml` dependencies for potential future integration.

## Request Lifecycle
1. The user interacts with the frontend, triggering an HTTP request.
2. The relevant Servlet intercepts the request.
3. The Servlet parses request parameters and delegates the business logic to the appropriate DAO implementation.
4. The DAO interacts with the MySQL database via `DBConnection`.
5. The DAO returns a Model object (or a collection of objects) to the Servlet.
6. The Servlet attaches the data to the request scope and forwards it to a JSP page for rendering.

# FashionStore - Overall Project Documentation

## Executive Summary
FashionStore is a monolithic web-based e-commerce platform designed to facilitate online shopping for fashion apparel. The application allows users to browse products, manage shopping carts, maintain wishlists, and place orders. 

## Technical Stack Overview
- **Backend**: Java 21, Jakarta Servlet API, JSTL.
- **Frontend**: JSP, HTML5, CSS3.
- **Database**: MySQL.
- **Build Tool**: Apache Maven (Packaging: WAR).
- **Architecture**: Model-View-Controller (MVC) and Data Access Object (DAO) pattern.

## Directory and Workspace Structure
The workspace is organized as a standard Maven project:
- **`/src/main/java/com/fashionstore/`**: Contains all Java source code.
  - `controller/`: Servlets for handling HTTP requests.
  - `dao/` & `dao/impl/`: Database interaction layer.
  - `model/`: Domain entities.
  - `util/`: Helper utilities (e.g., DBConnection, PasswordUtil).
- **`/src/main/webapp/`**: Contains web resources.
  - `assets/`: Static files like CSS and Images.
  - `components/`: Reusable JSP fragments.
  - `pages/`: Full JSP views.
  - `index.jsp`: Entry point.
- **`/pom.xml`**: Maven configuration file detailing dependencies and build plugins.

## Key Features
1. **User Authentication & Authorization**: Secure login, registration, and session management.
2. **Product Catalog**: Browsing products by categories, viewing new arrivals, and trending items.
3. **Shopping Cart Management**: Adding/removing items to a persistent cart.
4. **Order Processing**: Checkout workflow and order history tracking.
5. **Wishlist**: Saving products for future consideration.

## Deployment & Build
The project is built using Maven. The standard build process (`mvn clean install`) compiles the Java code, processes resources, and packages the application into a `FashionStore.war` file. This WAR file can be deployed to any standard Jakarta EE compatible servlet container (e.g., Apache Tomcat).

## Future Roadmap & Scalability
While currently built using Servlets and JDBC, the `pom.xml` already includes dependencies for Spring Context and Hibernate Core. This indicates a planned migration or capability to scale towards the Spring Framework and Object-Relational Mapping (ORM), which will significantly improve maintainability and developer velocity in future iterations.

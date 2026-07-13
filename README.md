# FashionStore

Welcome to the **FashionStore** repository! FashionStore is a comprehensive, Java-based web application for an e-commerce platform specializing in fashion apparel.

## Overview
This repository contains the complete source code for the FashionStore application. The system is built on a robust Model-View-Controller (MVC) architecture, utilizing Jakarta Servlets on the backend and Java Server Pages (JSP) on the frontend, with a MySQL relational database handling data persistence.

With FashionStore, users can browse categorized products, add items to their shopping cart and wishlist, and securely checkout to place orders.

## Project Structure

The project is structured as a standard Maven application. Below is a high-level overview of the workspace:

```text
FashionStore/
├── src/
│   └── main/
│       ├── java/com/fashionstore/
│       │   ├── controller/      # Servlets handling HTTP requests & business logic routing
│       │   ├── dao/             # Data Access Object interfaces and implementations for DB ops
│       │   ├── model/           # Plain Old Java Objects (POJOs) representing DB entities
│       │   └── util/            # Utility classes (DB Connections, Password Hashing, etc.)
│       └── webapp/
│           ├── assets/          # Static frontend resources (CSS, Images)
│           ├── components/      # Reusable JSP UI fragments (Navbar, Footer, Hero, etc.)
│           ├── pages/           # Main JSP views (Cart, Checkout, Shop, Login, etc.)
│           ├── WEB-INF/         # Web application configuration
│           └── index.jsp        # The landing page of the application
├── pom.xml                      # Maven configuration and dependencies
└── *.md                         # Detailed Documentation Files (See below)
```

## Detailed Documentation

To maintain clarity and modularity (similar to architectural blueprints), the documentation has been split into specific domains. Please refer to the following files for in-depth information about different parts of the project:

- 🎨 **[Frontend Documentation](frontend-documentation.md)**: Details the UI structure, JSP components, styling approaches, and frontend assets.
- ⚙️ **[Backend Documentation](backend-documentation.md)**: Explains the Servlet-based MVC architecture, controller responsibilities, and request lifecycle.
- 🗄️ **[Database Documentation](database-documentation.md)**: Outlines the MySQL database schema, entity relationships, and DAO layer interactions.
- 📊 **[Diagrams](diagrams-documentation.md)**: Contains Mermaid diagrams visualizing system architecture, ER diagrams, and user flow sequences.
- 📝 **[Overall Project Documentation](overall-documentation.md)**: Provides an executive summary, tech stack details, and future scalability plans.

## Technology Stack

### Backend
- **Java 21**: Core programming language.
- **Jakarta Servlet API 6.0**: Web component framework.
- **JDBC**: For database interactions.

### Frontend
- **HTML5 & CSS3**: Structure and styling.
- **Java Server Pages (JSP)**: Dynamic view rendering.
- **JSTL**: Tag library for JSP logic.

### Database & Tooling
- **MySQL (9.4.0)**: Relational Database.
- **Maven**: Build automation and dependency management.

## Setup and Installation

### Prerequisites
- Java Development Kit (JDK) 21 or higher.
- Apache Maven.
- A Servlet Container (e.g., Apache Tomcat 10+).
- MySQL Server.

### Steps to Run
1. **Clone the repository** to your local workspace.
2. **Configure Database**: 
   - Create a MySQL database for the store.
   - Update the database credentials in `src/main/java/com/fashionstore/util/DBConnection.java`.
3. **Build the Project**:
   - Navigate to the project root directory in your terminal.
   - Run `mvn clean install` to resolve dependencies and build the `FashionStore.war` file.
4. **Deploy**:
   - Copy the generated WAR file from the `target/` directory to your Servlet Container's `webapps` folder (e.g., Tomcat).
   - Start the server.
5. **Access**:
   - Open your browser and navigate to `http://localhost:8080/FashionStore`.

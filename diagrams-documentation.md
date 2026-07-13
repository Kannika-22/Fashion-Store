# FashionStore - Diagrams

This document contains visual representations of the FashionStore application's architecture and database schema using Mermaid diagrams.

## 1. System Architecture

```mermaid
graph TD
    Client[Web Browser / Client]
    
    subgraph "Presentation Layer (src/main/webapp)"
        JSP[JSP Pages & Components]
        CSS[CSS & Assets]
    end
    
    subgraph "Controller Layer (src/main/java/com/fashionstore/controller)"
        Servlets[Servlets]
    end
    
    subgraph "Data Access Layer (src/main/java/com/fashionstore/dao)"
        DAO[DAO Interfaces]
        DAOImpl[DAO Implementations]
    end
    
    subgraph "Database"
        MySQL[(MySQL Database)]
    end
    
    Client -->|HTTP Requests| Servlets
    Client -->|Static Requests| CSS
    Servlets -->|Forwards to| JSP
    JSP -->|HTML Response| Client
    
    Servlets -->|Method Calls| DAO
    DAO --> DAOImpl
    DAOImpl -->|JDBC / SQL| MySQL
```

## 2. Entity Relationship Diagram (ERD)

```mermaid
erDiagram
    USER ||--o{ ORDER : places
    USER ||--o| CART : has
    USER ||--o| WISHLIST : has
    
    CATEGORY ||--o{ PRODUCT : contains
    
    PRODUCT ||--o{ CART_ITEM : included_in
    PRODUCT ||--o{ WISHLIST_ITEM : included_in
    PRODUCT ||--o{ ORDER_ITEM : included_in
    
    CART ||--o{ CART_ITEM : contains
    WISHLIST ||--o{ WISHLIST_ITEM : contains
    ORDER ||--o{ ORDER_ITEM : contains
    
    USER {
        int user_id PK
        string username
        string password
        string email
    }
    
    PRODUCT {
        int product_id PK
        string name
        float price
        int category_id FK
    }
    
    CATEGORY {
        int category_id PK
        string name
    }
    
    ORDER {
        int order_id PK
        int user_id FK
        float total_amount
        string status
    }
    
    ORDER_ITEM {
        int order_item_id PK
        int order_id FK
        int product_id FK
        int quantity
    }
```

## 3. User Login Flow

```mermaid
sequenceDiagram
    participant User
    participant Browser
    participant LoginServlet
    participant UserDAOImpl
    participant Database
    
    User->>Browser: Enters credentials & clicks Login
    Browser->>LoginServlet: POST /login (username, password)
    LoginServlet->>UserDAOImpl: validateUser(username, password)
    UserDAOImpl->>Database: SELECT * FROM users WHERE username = ?
    Database-->>UserDAOImpl: ResultSet
    UserDAOImpl-->>LoginServlet: User Object (or null)
    
    alt Validation Successful
        LoginServlet->>Browser: Create Session & Redirect to Home
    else Validation Failed
        LoginServlet->>Browser: Forward to login.jsp with Error
    end
```

# FashionStore - Database Documentation

## Overview
The FashionStore application relies on a relational database management system (RDBMS), specifically MySQL, to persist and manage data. The database schema is designed to support an e-commerce platform, including user management, product catalogs, shopping carts, and order processing.

## Entities and Relationships

Based on the application's domain model, the database schema encompasses the following primary entities:

### 1. Users
Stores user account information.
- Attributes: `user_id` (PK), `username`, `password_hash`, `email`, `role`, `created_at`, etc.

### 2. Categories
Classifies products into different sections.
- Attributes: `category_id` (PK), `name`, `description`.

### 3. Products
Stores information about the items available for sale.
- Attributes: `product_id` (PK), `name`, `description`, `price`, `stock_quantity`, `category_id` (FK referencing Categories), `image_url`.

### 4. Cart & Cart Items
Manages a user's temporary shopping cart.
- **Cart**: `cart_id` (PK), `user_id` (FK referencing Users).
- **CartItem**: `cart_item_id` (PK), `cart_id` (FK), `product_id` (FK), `quantity`.

### 5. Wishlist & Wishlist Items
Manages a user's saved items for later.
- **Wishlist**: `wishlist_id` (PK), `user_id` (FK referencing Users).
- **WishlistItem**: `wishlist_item_id` (PK), `wishlist_id` (FK), `product_id` (FK).

### 6. Orders & Order Items
Records completed purchases.
- **Order**: `order_id` (PK), `user_id` (FK referencing Users), `total_amount`, `status`, `shipping_address`, `created_at`.
- **OrderItem**: `order_item_id` (PK), `order_id` (FK), `product_id` (FK), `quantity`, `price_at_purchase`.

## Database Connection
The application connects to the MySQL database using the MySQL JDBC Driver (`mysql-connector-j` version `9.4.0`). The connection configuration and lifecycle management are centralized in the `com.fashionstore.util.DBConnection` utility class.

## Database Operations
Database operations are handled using pure JDBC (PreparedStatements and ResultSets) within the DAO Implementation classes (`com.fashionstore.dao.impl.*`). This approach provides fine-grained control over the SQL queries execution.

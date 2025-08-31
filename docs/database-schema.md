# Database Schema Documentation

## Overview
This document describes the database schema for the e-commerce application. The application uses PostgreSQL as the primary database with JPA/Hibernate for object-relational mapping.

## Database Tables

### 1. Users Table
Stores user account information and authentication details.

```sql
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    phone_number VARCHAR(20),
    role VARCHAR(20) DEFAULT 'USER',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    is_enabled BOOLEAN DEFAULT TRUE
);
```

**Fields:**
- `id`: Unique identifier (auto-increment)
- `username`: Unique username for login
- `email`: Unique email address
- `password`: Encrypted password (BCrypt)
- `first_name`: User's first name
- `last_name`: User's last name
- `phone_number`: Optional phone number
- `role`: User role (USER/ADMIN)
- `created_at`: Account creation timestamp
- `updated_at`: Last update timestamp
- `is_enabled`: Account status

### 2. Products Table
Stores product information and inventory details.

```sql
CREATE TABLE products (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    description TEXT,
    price DECIMAL(10,2) NOT NULL,
    stock_quantity INTEGER NOT NULL,
    image_url VARCHAR(500),
    category VARCHAR(20) NOT NULL,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

**Fields:**
- `id`: Unique identifier (auto-increment)
- `name`: Product name
- `description`: Product description
- `price`: Product price (decimal with 2 places)
- `stock_quantity`: Available stock quantity
- `image_url`: Product image URL
- `category`: Product category (ELECTRONICS, CLOTHING, etc.)
- `is_active`: Product availability status
- `created_at`: Product creation timestamp
- `updated_at`: Last update timestamp

### 3. Carts Table
Stores user shopping cart information.

```sql
CREATE TABLE carts (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL REFERENCES users(id),
    total_amount DECIMAL(10,2) DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

**Fields:**
- `id`: Unique identifier (auto-increment)
- `user_id`: Reference to user (one-to-one relationship)
- `total_amount`: Total cart value
- `created_at`: Cart creation timestamp
- `updated_at`: Last update timestamp

### 4. Cart Items Table
Stores individual items in shopping carts.

```sql
CREATE TABLE cart_items (
    id BIGSERIAL PRIMARY KEY,
    cart_id BIGINT NOT NULL REFERENCES carts(id),
    product_id BIGINT NOT NULL REFERENCES products(id),
    quantity INTEGER NOT NULL,
    unit_price DECIMAL(10,2),
    total_price DECIMAL(10,2),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

**Fields:**
- `id`: Unique identifier (auto-increment)
- `cart_id`: Reference to cart
- `product_id`: Reference to product
- `quantity`: Item quantity
- `unit_price`: Price per unit (snapshot)
- `total_price`: Total price for this item
- `created_at`: Item addition timestamp
- `updated_at`: Last update timestamp

### 5. Orders Table
Stores order information and status.

```sql
CREATE TABLE orders (
    id BIGSERIAL PRIMARY KEY,
    order_number VARCHAR(50) UNIQUE NOT NULL,
    user_id BIGINT NOT NULL REFERENCES users(id),
    total_amount DECIMAL(10,2) NOT NULL,
    status VARCHAR(20) DEFAULT 'PENDING',
    payment_status VARCHAR(20) DEFAULT 'PENDING',
    shipping_address TEXT,
    billing_address TEXT,
    payment_intent_id VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

**Fields:**
- `id`: Unique identifier (auto-increment)
- `order_number`: Unique order number (e.g., ORD-1234567890)
- `user_id`: Reference to user
- `total_amount`: Order total amount
- `status`: Order status (PENDING, CONFIRMED, SHIPPED, DELIVERED, CANCELLED)
- `payment_status`: Payment status (PENDING, COMPLETED, FAILED, REFUNDED)
- `shipping_address`: Delivery address
- `billing_address`: Billing address
- `payment_intent_id`: Stripe payment intent ID
- `created_at`: Order creation timestamp
- `updated_at`: Last update timestamp

### 6. Order Items Table
Stores individual items in orders.

```sql
CREATE TABLE order_items (
    id BIGSERIAL PRIMARY KEY,
    order_id BIGINT NOT NULL REFERENCES orders(id),
    product_id BIGINT NOT NULL REFERENCES products(id),
    quantity INTEGER NOT NULL,
    unit_price DECIMAL(10,2) NOT NULL,
    total_price DECIMAL(10,2) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

**Fields:**
- `id`: Unique identifier (auto-increment)
- `order_id`: Reference to order
- `product_id`: Reference to product
- `quantity`: Item quantity
- `unit_price`: Price per unit at time of order
- `total_price`: Total price for this item
- `created_at`: Item creation timestamp

## Relationships

### One-to-One Relationships
- **User ↔ Cart**: Each user has exactly one cart
- **User ↔ Order**: Each order belongs to exactly one user

### One-to-Many Relationships
- **Cart → Cart Items**: One cart can have multiple items
- **Order → Order Items**: One order can have multiple items
- **User → Orders**: One user can have multiple orders
- **Product → Cart Items**: One product can be in multiple carts
- **Product → Order Items**: One product can be in multiple orders

### Many-to-One Relationships
- **Cart Items → Cart**: Multiple cart items belong to one cart
- **Cart Items → Product**: Multiple cart items can reference one product
- **Order Items → Order**: Multiple order items belong to one order
- **Order Items → Product**: Multiple order items can reference one product

## Indexes

For optimal performance, the following indexes are recommended:

```sql
-- Users table indexes
CREATE INDEX idx_users_username ON users(username);
CREATE INDEX idx_users_email ON users(email);

-- Products table indexes
CREATE INDEX idx_products_category ON products(category);
CREATE INDEX idx_products_active ON products(is_active);
CREATE INDEX idx_products_price ON products(price);

-- Cart items indexes
CREATE INDEX idx_cart_items_cart_id ON cart_items(cart_id);
CREATE INDEX idx_cart_items_product_id ON cart_items(product_id);

-- Order indexes
CREATE INDEX idx_orders_user_id ON orders(user_id);
CREATE INDEX idx_orders_status ON orders(status);
CREATE INDEX idx_orders_created_at ON orders(created_at);

-- Order items indexes
CREATE INDEX idx_order_items_order_id ON order_items(order_id);
CREATE INDEX idx_order_items_product_id ON order_items(product_id);
```

## Data Types

### String Types
- **VARCHAR(n)**: Variable-length strings with maximum length
- **TEXT**: Unlimited length text
- **CHAR(n)**: Fixed-length strings

### Numeric Types
- **BIGSERIAL**: Auto-incrementing 64-bit integer
- **BIGINT**: 64-bit integer
- **INTEGER**: 32-bit integer
- **DECIMAL(p,s)**: Exact decimal with precision and scale

### Date/Time Types
- **TIMESTAMP**: Date and time with timezone
- **DATE**: Date only
- **TIME**: Time only

### Boolean Types
- **BOOLEAN**: True/false values

## Constraints

### Primary Keys
- All tables have auto-incrementing primary keys
- Primary keys are immutable and unique

### Foreign Keys
- All foreign key relationships are properly defined
- Referential integrity is maintained
- Cascade operations are configured where appropriate

### Unique Constraints
- Username and email in users table
- Order number in orders table

### Check Constraints
- Price values must be positive
- Quantity values must be positive
- Stock quantity cannot be negative

## Sample Data

### Insert Sample User
```sql
INSERT INTO users (username, email, password, first_name, last_name, role)
VALUES ('admin', 'admin@example.com', '$2a$10$...', 'Admin', 'User', 'ADMIN');
```

### Insert Sample Product
```sql
INSERT INTO products (name, description, price, stock_quantity, category)
VALUES ('iPhone 15 Pro', 'Latest iPhone with advanced features', 999.99, 50, 'ELECTRONICS');
```

## Database Maintenance

### Regular Tasks
1. **Backup**: Daily automated backups
2. **Vacuum**: Weekly VACUUM operations
3. **Analyze**: Weekly ANALYZE operations
4. **Index Maintenance**: Monthly index rebuilds

### Performance Monitoring
1. **Query Performance**: Monitor slow queries
2. **Index Usage**: Track index effectiveness
3. **Table Statistics**: Keep statistics updated
4. **Connection Pooling**: Monitor connection usage

## Security Considerations

1. **Password Encryption**: All passwords are encrypted using BCrypt
2. **SQL Injection Prevention**: Use parameterized queries
3. **Access Control**: Implement proper user roles and permissions
4. **Data Validation**: Validate all input data
5. **Audit Logging**: Log all critical operations

## Backup and Recovery

### Backup Strategy
- **Full Backup**: Daily complete database backup
- **Incremental Backup**: Hourly transaction log backups
- **Point-in-Time Recovery**: Support for specific time recovery

### Recovery Procedures
1. Stop application services
2. Restore from latest backup
3. Apply transaction logs if needed
4. Verify data integrity
5. Restart application services

---

This schema provides a solid foundation for the e-commerce application with proper relationships, constraints, and performance optimizations.

# Smart Retail Store Management System

A Java 8+ console application using JDBC and MySQL. The project is organized into `model`, `interfaces`, `dao`, `service`, `payment`, and `util` packages. It supports product/customer maintenance, a shopping cart and checkout, inventory history, and sales reports.

## Requirements

- JDK 8 or newer
- Maven 3.6+
- MySQL 8.0.16+ (for enforced `CHECK` constraints)

## Setup

1. Run `sql/schema.sql` in MySQL to create the `retail_store` database and its tables.
2. Set connection values as environment variables if the defaults are not appropriate:

   - `RETAIL_DB_URL` (default: `jdbc:mysql://localhost:3306/retail_store`)
   - `RETAIL_DB_USER` (default: `root`)
   - `RETAIL_DB_PASSWORD` (default: empty)

3. From this directory, compile and launch:

   ```text
   mvn clean package
   mvn exec:java
   ```

The JDBC driver is supplied by Maven. Database schema changes are intentionally managed through `sql/schema.sql`; the application does not silently create or modify tables.

## Behavior notes

- Generated IDs are assigned by MySQL.
- Deleting products with sale or stock-history records and customers with sales is rejected by foreign-key constraints.
- Checkout locks products, rechecks available stock and current prices, then writes the sale, sale items, stock changes, and stock history in one transaction. Failures roll back the transaction.
- Payment implementations are console simulations; they do not contact banks or payment providers.
- Products added with initial inventory and subsequent restocks are recorded as `STOCK_IN`; checkout records `SALE` stock movements.

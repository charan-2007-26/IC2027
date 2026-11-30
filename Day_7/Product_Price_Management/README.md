# Product Price Management

This example loads products into an `ArrayList<Product>` and their prices into a `HashMap<Integer, Double>`. It searches prices by ID, displays products priced above INR 5,000, updates a product's price in MySQL, and synchronizes both collections. The `products` table is created on startup. Create the database first:

```sql
CREATE DATABASE shop_db;
```

By default, the application connects to `jdbc:mysql://localhost:3306/shop_db` as `root` with an empty password. Configure `PRODUCT_PRICE_DB_URL`, `PRODUCT_PRICE_DB_USER`, and `PRODUCT_PRICE_DB_PASSWORD` environment variables to use different connection settings.

Add MySQL Connector/J to the classpath when compiling and running. For example, from the repository root in PowerShell:

```powershell
$env:PRODUCT_PRICE_DB_USER = "root"
$env:PRODUCT_PRICE_DB_PASSWORD = "your_password"
javac -cp "path\to\mysql-connector-j.jar" Day_7\Product_Price_Management\*.java
java -cp ".;path\to\mysql-connector-j.jar" Day_7.Product_Price_Management.ProductPriceManager
```

Add product rows to the `products` table before running to see records and update a price.

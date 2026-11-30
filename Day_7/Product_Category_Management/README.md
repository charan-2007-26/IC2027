# Product Category HashSet Management

This example loads distinct product categories from MySQL into a `HashSet<String>`, searches the set, inserts a product for a new category, and removes a category from the in-memory set. The `products` table is created on startup. Create the database first:

```sql
CREATE DATABASE ecommerce_db;
```

By default, the application connects to `jdbc:mysql://localhost:3306/ecommerce_db` as `root` with an empty password. Configure `PRODUCT_CATEGORY_DB_URL`, `PRODUCT_CATEGORY_DB_USER`, and `PRODUCT_CATEGORY_DB_PASSWORD` environment variables to use different connection settings.

Add MySQL Connector/J to the classpath when compiling and running. For example, from the repository root in PowerShell:

```powershell
$env:PRODUCT_CATEGORY_DB_USER = "root"
$env:PRODUCT_CATEGORY_DB_PASSWORD = "your_password"
javac -cp "path\to\mysql-connector-j.jar" Day_7\Product_Category_Management\*.java
java -cp ".;path\to\mysql-connector-j.jar" Day_7.Product_Category_Management.ProductCategoryManager
```

Removing a category only removes it from the in-memory `HashSet`; it does not delete products from MySQL, so that category can appear again on the next run. `HashSet` membership is case-sensitive.

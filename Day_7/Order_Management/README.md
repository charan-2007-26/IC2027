# Order Management Collections

This example demonstrates JDBC with a `LinkedHashMap<Integer, Order>` and a `LinkedList<Order>` pending queue. It inserts a sample pending order, fetches and displays all orders in ID order, builds a queue of pending orders, and processes the first pending order by updating its status in MySQL.

The app creates the `orders` table on startup. Create the database first:

```sql
CREATE DATABASE order_db;
```

By default, the application connects to `jdbc:mysql://localhost:3306/order_db` as `root` with an empty password. Configure `ORDER_MGMT_DB_URL`, `ORDER_MGMT_DB_USER`, and `ORDER_MGMT_DB_PASSWORD` environment variables to use different connection settings.

Add MySQL Connector/J to the classpath when compiling and running. For example, from the repository root in PowerShell:

```powershell
$env:ORDER_MGMT_DB_USER = "root"
$env:ORDER_MGMT_DB_PASSWORD = "your_password"
javac -cp "path\to\mysql-connector-j.jar" -d Day_7\Order_Management Day_7\Order_Management\ordermgmt\*.java
java -cp "Day_7\Order_Management;path\to\mysql-connector-j.jar" ordermgmt.OrderManagementApp
```

Each run inserts a new sample order. `LinkedHashMap` preserves the insertion order of its entries, and the query uses `ORDER BY order_id` to restore that order when loading records.

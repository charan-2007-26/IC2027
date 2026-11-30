# Customer Directory

This example stores customers in a `TreeMap<Integer, Customer>` and MySQL. The `customers` table is created on startup. Create the database first:

```sql
CREATE DATABASE directory_db;
```

By default, the application connects to `jdbc:mysql://localhost:3306/directory_db` as `root` with an empty password. Configure `CUSTOMER_DIRECTORY_DB_URL`, `CUSTOMER_DIRECTORY_DB_USER`, and `CUSTOMER_DIRECTORY_DB_PASSWORD` environment variables to use different connection settings.

Add MySQL Connector/J to the classpath when compiling and running. For example, from the repository root in PowerShell:

```powershell
$env:CUSTOMER_DIRECTORY_DB_USER = "root"
$env:CUSTOMER_DIRECTORY_DB_PASSWORD = "your_password"
javac -cp "path\to\mysql-connector-j.jar" Day_7\Customer_Directory_Management\*.java
java -cp ".;path\to\mysql-connector-j.jar" Day_7.Customer_Directory_Management.CustomerDirectoryApp
```

Each run inserts the sample customer with ID 104 only if that ID is not already present, loads records in ID order, searches ID 102, displays the first and last customers, updates ID 103's phone number, and prints the total.

# Employee HashMap Management

This console application demonstrates employee CRUD operations with a `HashMap<Integer, Employee>` and MySQL. It creates the `employees` table on startup. Create the database first:

```sql
CREATE DATABASE company_db;
```

By default, the application connects to `jdbc:mysql://localhost:3306/company_db` as `root` with an empty password. Configure `EMPLOYEE_HASHMAP_DB_URL`, `EMPLOYEE_HASHMAP_DB_USER`, and `EMPLOYEE_HASHMAP_DB_PASSWORD` environment variables to use different connection settings.

Add MySQL Connector/J to the classpath when compiling and running. For example, from the repository root in PowerShell:

```powershell
$env:EMPLOYEE_HASHMAP_DB_USER = "root"
$env:EMPLOYEE_HASHMAP_DB_PASSWORD = "your_password"
javac -cp "path\to\mysql-connector-j.jar" Day_7\Employee_HashMap_Management\*.java
java -cp ".;path\to\mysql-connector-j.jar" Day_7.Employee_HashMap_Management.EmployeeDepartmentManager
```

The menu supports inserting, listing, searching, checking IDs, changing salaries, removing employees, filtering by department, and reloading the map from the database.

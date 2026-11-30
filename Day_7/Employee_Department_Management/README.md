# Employee Department Management

This console application uses JDBC and MySQL to manage departments and employees. It creates the `departments` and `employees` tables on startup. Create the database first:

```sql
CREATE DATABASE emp_dept_db;
```

By default, the application connects to `jdbc:mysql://localhost:3306/emp_dept_db` as `root` with an empty password. Override these settings with the `EMP_DB_URL`, `EMP_DB_USER`, and `EMP_DB_PASSWORD` environment variables.

Add MySQL Connector/J to the classpath when compiling and running. For example, from the repository root in PowerShell:

```powershell
$env:EMP_DB_USER = "root"
$env:EMP_DB_PASSWORD = "your_password"
javac -cp ".;path\to\mysql-connector-j.jar" Day_7\Employee_Department_Management\*.java
java -cp ".;path\to\mysql-connector-j.jar" Day_7.Employee_Department_Management.Main
```

Add at least one department before adding employees. The menu supports department-wise listing, employee lookup, department joins, and polymorphic bonus calculations.

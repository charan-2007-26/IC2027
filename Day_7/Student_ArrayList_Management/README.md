# Student ArrayList Management

This console application manages student records with JDBC and an in-memory `ArrayList`. It creates the `students` table on startup. Create the database first:

```sql
CREATE DATABASE college_db;
```

By default, the application connects to `jdbc:mysql://localhost:3306/college_db` as `root` with an empty password. Configure `STUDENT_ARRAY_DB_URL`, `STUDENT_ARRAY_DB_USER`, and `STUDENT_ARRAY_DB_PASSWORD` environment variables to use different connection settings.

Add MySQL Connector/J to the classpath when compiling and running. For example, from the repository root in PowerShell:

```powershell
$env:STUDENT_ARRAY_DB_USER = "root"
$env:STUDENT_ARRAY_DB_PASSWORD = "your_password"
javac -cp "path\to\mysql-connector-j.jar" Day_7\Student_ArrayList_Management\*.java
java -cp ".;path\to\mysql-connector-j.jar" Day_7.Student_ArrayList_Management.StudentManagementApp
```

The menu supports inserting, listing, searching, filtering by department, updating marks, deleting, and counting students. Changes are written to MySQL and reflected in the in-memory list.

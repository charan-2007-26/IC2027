# Student Result Management

This console application manages student exam results using JDBC and MySQL. It creates the `exam_results` table on startup. Create the database first:

```sql
CREATE DATABASE college_db;
```

By default, the application connects to `jdbc:mysql://localhost:3306/college_db` as `root` with an empty password. Configure `STUDENT_RESULT_DB_URL`, `STUDENT_RESULT_DB_USER`, and `STUDENT_RESULT_DB_PASSWORD` environment variables to use different connection settings.

Add MySQL Connector/J to the classpath when compiling and running. For example, from the repository root in PowerShell:

```powershell
$env:STUDENT_RESULT_DB_USER = "root"
$env:STUDENT_RESULT_DB_PASSWORD = "your_password"
javac -cp ".;path\to\mysql-connector-j.jar" Day_7\Student_Result_Management\*.java
java -cp ".;path\to\mysql-connector-j.jar" Day_7.Student_Result_Management.MainApp
```

The menu supports inserting results, looking up a student's results, updating marks and result text, listing marks above 80, and calculating average and highest marks. Marks are restricted to the range 0-100.

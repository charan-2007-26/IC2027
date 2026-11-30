# Student Name LinkedHashSet

This example loads student names into a `LinkedHashSet<String>`, preserving their first-seen database order while avoiding duplicates in memory. It creates a separate `student_name_records` table in `college_db` so it does not conflict with the other student examples' `students` table.

Create the database first:

```sql
CREATE DATABASE college_db;
```

By default, the application connects to `jdbc:mysql://localhost:3306/college_db` as `root` with an empty password. Configure `STUDENT_NAME_DB_URL`, `STUDENT_NAME_DB_USER`, and `STUDENT_NAME_DB_PASSWORD` environment variables to use different connection settings.

Add MySQL Connector/J to the classpath when compiling and running. For example, from the repository root in PowerShell:

```powershell
$env:STUDENT_NAME_DB_USER = "root"
$env:STUDENT_NAME_DB_PASSWORD = "your_password"
javac -cp "path\to\mysql-connector-j.jar" Day_7\Student_Name_Management\*.java
java -cp ".;path\to\mysql-connector-j.jar" Day_7.Student_Name_Management.StudentNameManagement
```

The workflow searches, adds a sample student name and department, removes a name from the in-memory set, and displays the ordered set and its size. Removing a name does not delete its database record, so it can reappear when loaded on the next run. Name matching in the set is case-sensitive.

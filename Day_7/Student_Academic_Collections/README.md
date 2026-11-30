# Student Academic Collections

This example demonstrates JDBC with an `ArrayList<Student>`, `ArrayList<StudentMarks>`, `HashMap<Integer, String>`, `HashSet<String>`, and `TreeSet<Integer>`. It displays records and collection summaries, updates one mark, deletes one student, and generates a per-student report.

The app creates the `students` and `marks` tables on startup in a dedicated `student_academic_db` database. The marks table has a foreign key with cascading deletion and allows one record per student and subject. Create the database first:

```sql
CREATE DATABASE student_academic_db;
```

By default, the application connects to `jdbc:mysql://localhost:3306/student_academic_db` as `root` with an empty password. Configure `STUDENT_ACADEMIC_DB_URL`, `STUDENT_ACADEMIC_DB_USER`, and `STUDENT_ACADEMIC_DB_PASSWORD` environment variables to use different connection settings.

Add MySQL Connector/J to the classpath when compiling and running. For example, from the repository root in PowerShell:

```powershell
$env:STUDENT_ACADEMIC_DB_USER = "root"
$env:STUDENT_ACADEMIC_DB_PASSWORD = "your_password"
javac -cp "path\to\mysql-connector-j.jar" -d Day_7\Student_Academic_Collections Day_7\Student_Academic_Collections\Main.java Day_7\Student_Academic_Collections\dao\*.java Day_7\Student_Academic_Collections\model\*.java Day_7\Student_Academic_Collections\util\*.java
java -cp "Day_7\Student_Academic_Collections;path\to\mysql-connector-j.jar" Main
```

Add student and mark rows to the tables before running. The demonstration uses student IDs 101 and 103 and updates the Java mark for ID 101.

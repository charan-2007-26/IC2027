# Employee Salary Ranking

This example loads employee salaries into a `TreeMap<Integer, Double>` to keep them ordered by employee ID. It searches salaries, reports the highest, lowest, and average values, displays employees earning above 50,000, and updates a salary in MySQL and the map.

The app creates the `employees` table on startup. Create the database first:

```sql
CREATE DATABASE company_db;
```

The table shape is compatible with the `Employee_HashMap_Management` example. By default, the app connects to `jdbc:mysql://localhost:3306/company_db` as `root` with an empty password. Configure `EMPLOYEE_RANKING_DB_URL`, `EMPLOYEE_RANKING_DB_USER`, and `EMPLOYEE_RANKING_DB_PASSWORD` environment variables for different connection settings.

Add MySQL Connector/J to the classpath when compiling and running. For example, from the repository root in PowerShell:

```powershell
$env:EMPLOYEE_RANKING_DB_USER = "root"
$env:EMPLOYEE_RANKING_DB_PASSWORD = "your_password"
javac -cp "path\to\mysql-connector-j.jar" Day_7\Employee_Salary_Ranking\*.java
java -cp ".;path\to\mysql-connector-j.jar" Day_7.Employee_Salary_Ranking.EmployeeSalaryRanking
```

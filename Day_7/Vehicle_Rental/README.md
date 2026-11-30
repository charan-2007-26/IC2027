# Vehicle Rental

This console application demonstrates abstraction, inheritance, polymorphic rent calculation, and JDBC-based vehicle management. It creates the `vehicles` table on startup. Create the database first:

```sql
CREATE DATABASE vehicle_rental;
```

By default, it connects to `jdbc:mysql://localhost:3306/vehicle_rental` as `root` with an empty password. Configure `VEHICLE_DB_URL`, `VEHICLE_DB_USER`, and `VEHICLE_DB_PASSWORD` environment variables to use different connection settings.

Add MySQL Connector/J to the classpath when compiling and running. For example, from the repository root in PowerShell:

```powershell
$env:VEHICLE_DB_USER = "root"
$env:VEHICLE_DB_PASSWORD = "your_password"
javac -cp "path\to\mysql-connector-j.jar" Day_7\Vehicle_Rental\rental\*.java
java -cp "Day_7\Vehicle_Rental;path\to\mysql-connector-j.jar" rental.Main
```

Input validation rejects invalid vehicle types, availability values, IDs, daily rates, and rental periods. `VehicleRentalException` reports missing or unavailable vehicles during rentals. Car, bike, and truck rent formulas follow the example behavior.

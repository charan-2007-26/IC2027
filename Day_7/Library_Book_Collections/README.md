# Library Book Collections

This console example manages books with an `ArrayList<Book>` and tracks distinct authors in a `HashSet<String>`. It supports adding, listing, searching, filtering by category, updating copy counts, deleting, and reloading books. Author tracking is rebuilt after deletions.

The app creates a `books` table on startup in a dedicated `library_collection_db` database to avoid conflicting with the existing `Library_Management_System` schema. Create the database first:

```sql
CREATE DATABASE library_collection_db;
```

By default, the application connects to `jdbc:mysql://localhost:3306/library_collection_db` as `root` with an empty password. Configure `LIBRARY_BOOKS_DB_URL`, `LIBRARY_BOOKS_DB_USER`, and `LIBRARY_BOOKS_DB_PASSWORD` environment variables to use different connection settings.

Add MySQL Connector/J to the classpath when compiling and running. For example, from the repository root in PowerShell:

```powershell
$env:LIBRARY_BOOKS_DB_USER = "root"
$env:LIBRARY_BOOKS_DB_PASSWORD = "your_password"
javac -cp "path\to\mysql-connector-j.jar" -d Day_7\Library_Book_Collections Day_7\Library_Book_Collections\library\*.java
java -cp "Day_7\Library_Book_Collections;path\to\mysql-connector-j.jar" library.LibraryBookManagement
```

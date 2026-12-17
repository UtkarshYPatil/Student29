# Student 29 - FSD-II Practical Exam

## Program 1 (E01): JDBC Connection and Database Verification

Folder: `Student29_P1`

Develop a Java console application that connects to a MySQL database using JDBC. Keep the database URL, username and password in a separate configuration class. Establish the connection, display a clear success/failure message, verify the connection by retrieving the database product name or executing SELECT 1, and close all resources safely. Handle connection errors without terminating unexpectedly.

Console app: open the folder in IntelliJ as a Maven project and run the class that has `main()`.

## Program 2 (H01): Menu-Driven Student CRUD Application Using JDBC

Folder: `Student29_P2`

Develop a menu-driven Java application to manage Student records in MySQL. Provide options to add, view all, search by ID or roll number, update course/city and delete a student. Use PreparedStatement for all parameterised SQL operations and ResultSet for retrieval. Validate input, handle duplicate roll numbers and missing records, and separate database connection logic from the menu/presentation code.

Console app: open the folder in IntelliJ as a Maven project and run the class that has `main()`.

Database: MySQL `fsd2` (user `root`, password `root@123`, change in `DBConnection.java`). Create the tables with `src/main/resources/schema.sql` if present, otherwise the program creates them.

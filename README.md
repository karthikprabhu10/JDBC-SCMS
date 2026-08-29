# Student Course Management System (SCMS)

A Java-based Student Course Management System built using JDBC, PostgreSQL, and connection pooling with HikariCP. The project demonstrates CRUD operations for students, courses, and enrollments using a console-based menu interface.

## Project Overview

This application allows a user to manage:

- Students
- Courses
- Enrollments
- Student course records
- Database metadata

It is designed as a console application with menu-driven navigation in the `menu` package and SQL logic in the `com.jsp.crud` package.

## Technology Stack

- Java 8+
- JDBC
- PostgreSQL
- HikariCP for connection pooling
- Maven

## Architecture

The project follows a simple layered design:

- `menu/` – user interface and navigation
- `com.jsp.connection/` – database connection and pooling setup
- `com.jsp.crud/` – CRUD logic for all entities
- `MetaData/` – metadata display utilities

## Main Components

### 1. Database Connection

The database connection is configured in:

- `src/main/java/com/jsp/connection/Resources.java`
- `src/main/java/com/jsp/connection/Resource.java`

`Resources` initializes a `HikariDataSource` and sets the JDBC URL for PostgreSQL. `Resource.connection()` returns a live database connection from the pool.

This approach is useful because it:

- avoids opening a new connection for every query
- reduces overhead
- improves performance for multi-user applications

### 2. CRUD Operations

The database logic is separated into dedicated classes:

- `CrudStudent` – create, update, delete, fetch, and batch insert students
- `CrudCourse` – create, update, delete, and fetch courses
- `CrudEnrollment` – create enrollments, delete records, and fetch enrollment details

Each class uses:

- `Connection`
- `PreparedStatement`
- `ResultSet`

This prevents SQL injection and keeps queries safer than using string concatenation.

### 3. Console Menu

The menu classes provide the UI flow:

- `Driver.java` – main entry point
- `StudentCrudMenu.java` – student operations
- `CourseCrudMenu.java` – course operations
- `EnrollmentMenu.java` – enrollment operations

The program runs in a loop and lets the user choose actions from the console.

### 4. Metadata Demo

The `MetaData` package includes:

- `DriverMetaData.java`

This class fetches and displays metadata such as:

- database product name
- version
- driver name
- JDBC URL
- username

This is useful for learning how JDBC metadata works.

## Example Flow

A typical flow is:

1. User opens the app from `Driver.main()`
2. Selects an operation from the menu
3. The menu calls the relevant CRUD method
4. The CRUD method opens a database connection from `Resource.connection()`
5. A `PreparedStatement` executes the SQL query
6. Results are displayed in the console

## Database Design Concept

This application expects a PostgreSQL database with tables like:

- `students`
- `courses`
- `enrollments`

The SQL queries are built around these tables, for example:

- student record insert/update/delete
- course insert/update/delete
- enrollment creation and lookup by student

## Setup Instructions

### Prerequisites

- JDK 8 or above
- Maven
- PostgreSQL database installed and running

### 1. Clone the project

```bash
git clone <your-repository-url>
cd SCMS
```

### 2. Configure database connection

Update the JDBC configuration in:

- `src/main/java/com/jsp/connection/Resources.java`

Set your local PostgreSQL database URL, username, and password.

### 3. Build the project

```bash
mvn clean compile
```

### 4. Run the application

```bash
mvn exec:java -Dexec.mainClass=menu.Driver
```

If `exec-maven-plugin` is not configured, run the project from your IDE by starting `menu.Driver`.

## Notes for GitHub Publishing

Before publishing this project publicly, remove any hardcoded database credentials from the source code and use environment variables or a configuration file that is not committed to Git.

The project currently contains a database URL with credentials in the connection setup, so public publishing should only happen after that is cleaned up.

## Summary

This project is a practical JDBC-based application demonstrating:

- database connectivity
- connection pooling
- CRUD operations
- console-based interaction
- metadata access
- Java + PostgreSQL integration

It is a strong beginner-to-intermediate project for understanding how Java applications interact with relational databases.

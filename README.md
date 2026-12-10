# Emergency and Disaster Relief Management System

## About the Project

The Emergency and Disaster Relief Management System is a Java desktop application developed to manage disaster relief operations. It maintains records of disasters, victims, volunteers, shelters, donations, resources and relief distribution in a centralized MySQL database.

The project was initially developed as a collaborative academic project and later enhanced with secure authentication, role-based access control, automated testing and Maven integration.

## Application Screenshots

### Login Screen

![Login Screen](screenshots/login.png)

### Administrator Dashboard

![Administrator Dashboard](screenshots/admin-dashboard.png)

### Relief Coordinator Dashboard

![Relief Coordinator Dashboard](screenshots/coordinator-dashboard.png)

### Shelter Staff Dashboard

![Shelter Staff Dashboard](screenshots/shelter-dashboard.png)

### Resource Management

![Resource Management](screenshots/resource-management.png)

### Disaster Reports

![Disaster Reports](screenshots/disaster-reports.png)

## Technologies Used

- Java 21
- Java Swing
- MySQL 8.0
- JDBC
- Maven
- BCrypt
- JUnit 5
- GitHub Actions

## Features

- Secure login with BCrypt password hashing.
- Role-based access for administrators, relief coordinators and shelter staff.
- Disaster and victim record management.
- Volunteer registration and assignment.
- Shelter management.
- Resource inventory and stock monitoring.
- Donation management.
- Relief request management.
- Relief distribution tracking.
- Disaster reports using stored procedures and cursors.
- Database validation using constraints and triggers.
- Environment-based database configuration.

## Database

The MySQL database consists of 12 tables, 2 views, 3 stored procedures and 6 triggers.

Primary keys, foreign keys and CHECK constraints are used to maintain data integrity. Triggers prevent negative resource quantities, invalid relief requests and individual distribution quantities exceeding the requested amount.

## Project Structure

- config - Database connection and configuration.
- dao - Database operations using JDBC.
- gui - Application screens developed using Java Swing.
- model - Java classes representing database entities.
- security - Role-based access control.
- database - SQL scripts for database installation.
- screenshots - Application screenshots.
- src/test/java - Unit tests and database integration tests.
- pom.xml - Maven dependencies and build configuration.
- .github/workflows - Continuous integration configuration.

## Installation

### Requirements

- JDK 21
- MySQL Server 8.0.18 or later
- Apache Maven
- Eclipse IDE

Clone or download the repository and import it into Eclipse as an existing Maven project.

### Database Setup

For a fresh installation, use the SQL scripts available in the database folder in the following order:

1. 01_schema.sql - Creates the database structure.
2. 02_sample_data.sql - Inserts optional fictional sample records.
3. 03_database_user.sql - Creates the database application account.
4. 04_application_users.sql - Template for creating application login accounts.

Use an authorized MySQL administrator account and execute the scripts using the MySQL command-line client without the --force option. Stop if any errors occur.

Save the randomly generated database password securely.

Before executing the application user template, generate BCrypt password hashes using PasswordHashGenerator.java in src/test/java/test and replace the placeholders in a private copy of the SQL file.

Do not execute these installation scripts against an existing application database.

### Database Configuration

Configure the following environment variables in Eclipse under Run Configurations > Environment.

- DB_USER - MySQL application username.
- DB_PASSWORD - MySQL application password.
- DB_URL - JDBC connection URL (optional).

The default database URL is:

    jdbc:mysql://localhost:3306/emergency_relief_management

The recommended database username is relief_app.

Database credentials are not hardcoded in the Java source files. Do not commit passwords or private account setup files to the repository.

### Running the Application

Build the project using:

    mvn clean verify

Open LoginFrame.java in the gui package and run it as a Java Application in Eclipse.

## Testing

The project includes 20 automated Java test cases:

- 4 password security tests.
- 9 access control tests.
- 7 database integration tests.

All 20 tests passed across separate test runs.

The default Maven build executes 13 unit tests and skips the 7 database integration tests.

To enable integration testing, configure the database connection, an active admin1 test account and the following environment variables:

- RUN_DB_TESTS=true
- TEST_ADMIN_PASSWORD

Database testing was performed using a separate test database.

The following database components were verified:

- Fresh database schema installation.
- All 12 tables.
- Both database views.
- All 3 stored procedures.
- Cursor-based report generation.
- Six trigger validation scenarios.
- Record integrity after rejected SQL operations.

The final Maven build completed successfully with zero failures and zero errors.

## Security

Passwords are stored as BCrypt hashes rather than plain text. Authentication queries use prepared statements, and database credentials are configured through environment variables.

The application uses a dedicated MySQL account instead of the root account. Dashboard modules are restricted according to the logged-in user's role.

Logging out closes open application windows and returns the user to the login screen.

## Continuous Integration

GitHub Actions is configured to build the project and run the enabled automated tests using Java 21 and Maven.

The workflow runs automatically on pushes and pull requests targeting the main branch.

## Limitations

- The application is a desktop-based prototype.
- Role-based access restrictions are implemented at the application interface level.
- Cumulative distribution quantity validation requires further improvement.
- Linux database compatibility has not been fully tested.
- The complete fresh-installation account setup workflow requires further testing.

## Future Improvements

- REST API development using Spring Boot.
- Web-based user interface.
- Improved backend authorization.
- Advanced reporting and analytics.
- Docker-based deployment.
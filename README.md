# Library Management System

A full-stack web application built using Java (Spring Boot), MySQL, and HTML/CSS/JavaScript.

## Features
- **User Authentication:** Login system storing users in the database.
- **Book Management:** Add, update, delete, and view all books.
- **Search Functionality:** Search for books by title or author.
- **Issue Book:** Issue a book to a user, record dates, and reduce quantity.
- **Return Book:** Return an issued book and increase quantity.

## Prerequisites
- Java 17
- Maven
- MySQL Server

## Setup Instructions

1. **Database Setup**
   - Open your MySQL client (e.g., MySQL Workbench or Command Line).
   - Run the provided `schema.sql` script to create the database, tables, and insert sample data.
     ```sql
     SOURCE schema.sql;
     ```
   - *Note: You can also just create an empty database `library_db` and Spring Boot will auto-create tables via Hibernate.*

2. **Configure Database Connection**
   - Open `src/main/resources/application.properties`.
   - Update `spring.datasource.username` and `spring.datasource.password` to match your MySQL credentials. By default, they are set to `root` and `root`.

3. **Run the Backend**
   - Open a terminal in the project root directory.
   - Run the following Maven command to start the Spring Boot application:
     ```sh
     mvn spring-boot:run
     ```
   - The server will start on `http://localhost:8080`.

4. **Access the Frontend**
   - Open your web browser and go to `http://localhost:8080`.
   - The application will automatically redirect you to the login page.
   
5. **Sample Credentials**
   - **Admin User:** `admin` / `admin`
   - **Student User:** `student` / `password`

## Project Structure
- `src/main/java/.../model/`: JPA Entities (User, Book, IssuedBook)
- `src/main/java/.../repository/`: Spring Data JPA Repositories
- `src/main/java/.../service/`: Business logic
- `src/main/java/.../controller/`: REST API Endpoints
- `src/main/resources/static/`: Frontend HTML, CSS, and JS files

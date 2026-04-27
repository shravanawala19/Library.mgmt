CREATE DATABASE IF NOT EXISTS library_db;
USE library_db;

-- Users table
CREATE TABLE IF NOT EXISTS users (
    user_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL
);

-- Books table
CREATE TABLE IF NOT EXISTS books (
    book_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255),
    available INT DEFAULT 0
);

-- Issued Books table
CREATE TABLE IF NOT EXISTS issued_books (
    issue_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    book_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    issue_date DATE,
    return_date DATE,
    FOREIGN KEY (book_id) REFERENCES books(book_id),
    FOREIGN KEY (user_id) REFERENCES users(user_id)
);

-- Insert Sample User (admin/admin)
INSERT INTO users (username, password) VALUES ('admin', 'admin') ON DUPLICATE KEY UPDATE username='admin';
INSERT INTO users (username, password) VALUES ('student', 'password') ON DUPLICATE KEY UPDATE username='student';

-- Insert Sample Books
INSERT INTO books (title, author, available) VALUES ('Introduction to Algorithms', 'Thomas H. Cormen', 5);
INSERT INTO books (title, author, available) VALUES ('Clean Code', 'Robert C. Martin', 3);
INSERT INTO books (title, author, available) VALUES ('Design Patterns', 'Erich Gamma', 2);

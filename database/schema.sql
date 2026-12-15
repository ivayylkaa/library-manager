USE master;
GO

DROP DATABASE IF EXISTS library_manager;
CREATE DATABASE library_manager;
GO
USE library_manager;

CREATE TABLE members (
    id INT IDENTITY(1,1) PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE items (
    id INT IDENTITY(1,1) PRIMARY KEY,
    title VARCHAR(50) NOT NULL,
    author VARCHAR(50) NOT NULL,
    type VARCHAR(20) CHECK (type='Book' OR type='Magazine') NOT NULL,
    genre VARCHAR(50),
    issue_number INT
);

CREATE TABLE loans(
id INT IDENTITY(1,1) PRIMARY KEY,
item_id INT NOT NULL,
member_id INT NOT NULL,
borrow_date DATE NOT NULL,
due_date DATE NOT NULL,
return_date DATE,
FOREIGN KEY(item_id) REFERENCES items(id),
FOREIGN KEY(member_id) REFERENCES members(id)
);

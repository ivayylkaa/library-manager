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


-- Таблица items

-- id: първичен ключ, автоматично увеличаване
-- title, author: текст, задължителни
-- type: дали е книга или списание
-- genre: текст, само за книги (може да е празно)
-- issue_number: число, само за списания (може да е празно)



-- Таблица loans (заемания)

-- id: първичен ключ
-- item_id: външен ключ към items
-- member_id: външен ключ към members
-- borrow_date: дата, задължителна
-- due_date: до кога трябва да се върне
-- return_date: кога е върната. Ако е празно, книгата още е заета.
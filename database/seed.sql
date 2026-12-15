USE library_manager;

INSERT INTO members(first_name,last_name,email)
VALUES ('Maria','Petrova','mariap1@gmail.com'),
       ('Georgi','Georgiev','georgig33@gmail.com'),
       ('Kristiyan','Petkov','krisp@gmail.com'),
       ('Petar','Milev','pesho321@gmail.com');

INSERT INTO items(title,author,type,genre,issue_number)
VALUES ('The Girl on the Train','Paula Hawkins','Book','Thriller',NULL),
       ('Frankenstein','Mary Shelley','Book','Horror',NULL),
       ('The Book Thief','Markus Zusak','Book','Historical Fiction',NULL),
       ('The Jungle Book','Rudyard Kipling','Book','Children''s Fiction',NULL),
       ('The Alchemist','Paulo Coelho','Book','Fantasy',NULL),
       ('Scientific American','Dr. Julian Thorne','Magazine',NULL,4912);

INSERT INTO loans(item_id,member_id,borrow_date,due_date,return_date)
VALUES (1,3,'2026-12-01','2026-12-30','2026-12-10'),
       (2,4,'2026-12-03','2026-12-20','2026-12-12'),
       (3,2,'2026-12-08','2026-12-30',NULL),
       (4,1,'2026-12-10','2026-12-20',NULL),
       (5,3,'2026-12-02','2026-12-14',NULL);

CREATE
DATABASE IF NOT EXISTS library_db;
USE
library_db;

CREATE TABLE books
(
    serial_no        INT PRIMARY KEY,
    name             VARCHAR(255),
    author           VARCHAR(255),
    total_copies     INT,
    available_copies INT
);

CREATE TABLE issued_books
(
    student_reg_id INT,
    student_name   VARCHAR(255),
    serial_no      INT,
    book_name      VARCHAR(255),
    issue_date     DATE,
    duration_days  INT,
    FOREIGN KEY (serial_no) REFERENCES books (serial_no)
);

-- Insert sample books
INSERT INTO books (serial_no, name, author, total_copies, available_copies)
VALUES (201, 'Java Programming', 'James Gosling', 5, 5),
       (202, 'Data Structures', 'Mark Allen', 4, 4),
       (203, 'Operating Systems', 'Abraham Silberschatz', 6, 6),
       (204, 'Database Systems', 'Korth', 5, 5),
       (205, 'Computer Networks', 'Andrew Tanenbaum', 4, 4),
       (206, 'Software Engineering', 'Ian Sommerville', 6, 6),
       (207, 'Discrete Mathematics', 'Rosen', 5, 5),
       (208, 'Artificial Intelligence', 'Stuart Russell', 4, 4),
       (209, 'Machine Learning', 'Tom Mitchell', 5, 5),
       (210, 'Deep Learning', 'Ian Goodfellow', 3, 3),

       (211, 'Python Basics', 'Guido van Rossum', 7, 7),
       (212, 'C Programming', 'Dennis Ritchie', 5, 5),
       (213, 'C++ Programming', 'Bjarne Stroustrup', 6, 6),
       (214, 'Web Development', 'Jon Duckett', 8, 8),
       (215, 'HTML & CSS', 'Jon Duckett', 7, 7),
       (216, 'JavaScript Guide', 'Douglas Crockford', 6, 6),
       (217, 'ReactJS', 'Dan Abramov', 5, 5),
       (218, 'NodeJS', 'Ryan Dahl', 4, 4),
       (219, 'Angular', 'Misko Hevery', 4, 4),
       (220, 'VueJS', 'Evan You', 3, 3),

       (221, 'Cloud Computing', 'Rajkumar Buyya', 6, 6),
       (222, 'AWS Fundamentals', 'Jeff Barr', 5, 5),
       (223, 'Azure Basics', 'Satya Nadella', 4, 4),
       (224, 'DevOps', 'Gene Kim', 6, 6),
       (225, 'Docker', 'Solomon Hykes', 5, 5),
       (226, 'Kubernetes', 'Brendan Burns', 4, 4),
       (227, 'Linux Administration', 'Linus Torvalds', 6, 6),
       (228, 'Unix Concepts', 'Brian Kernighan', 5, 5),
       (229, 'Shell Scripting', 'Arnold Robbins', 4, 4),
       (230, 'System Design', 'Alex Xu', 7, 7),

       (231, 'Cyber Security', 'William Stallings', 6, 6),
       (232, 'Ethical Hacking', 'Kevin Mitnick', 5, 5),
       (233, 'Cryptography', 'Bruce Schneier', 4, 4),
       (234, 'Network Security', 'Charlie Kaufman', 5, 5),
       (235, 'Blockchain Basics', 'Satoshi Nakamoto', 3, 3),
       (236, 'Internet of Things', 'Arshdeep Bahga', 4, 4),
       (237, 'Big Data Analytics', 'Viktor Mayer', 6, 6),
       (238, 'Hadoop', 'Doug Cutting', 5, 5),
       (239, 'Spark', 'Matei Zaharia', 4, 4),
       (240, 'Data Science', 'Joel Grus', 6, 6),

       (241, 'Mobile App Development', 'Google', 7, 7),
       (242, 'Android Programming', 'Reto Meier', 6, 6),
       (243, 'iOS Development', 'Apple Inc.', 4, 4),
       (244, 'Game Development', 'Unity', 5, 5),
       (245, 'Computer Graphics', 'Donald Hearn', 4, 4),
       (246, 'Compiler Design', 'Aho Ullman', 5, 5),
       (247, 'Theory of Computation', 'Michael Sipser', 4, 4),
       (248, 'Digital Electronics', 'Morris Mano', 6, 6),
       (249, 'Microprocessors', 'Ramesh Gaonkar', 5, 5),
       (250, 'Embedded Systems', 'Raj Kamal', 4, 4);
-- Insert sample issued book
INSERT INTO issued_books (student_reg_id, student_name, serial_no, book_name, issue_date, duration_days)
VALUES (1001, 'John Doe', 102, 'Clean Code', CURDATE(), 14);

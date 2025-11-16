DROP TABLE IF EXISTS review;
DROP TABLE IF EXISTS course_student;
DROP TABLE IF EXISTS course;
DROP TABLE IF EXISTS instructor;
DROP TABLE IF EXISTS instructor_detail;
DROP TABLE IF EXISTS student;


CREATE TABLE student (
    id INT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    email VARCHAR(150) UNIQUE NOT NULL
);


CREATE TABLE instructor_detail (
    id INT AUTO_INCREMENT PRIMARY KEY,
    youtube_channel VARCHAR(255),
    hobby VARCHAR(100)
);


CREATE TABLE instructor (
    id INT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    email VARCHAR(150) UNIQUE NOT NULL,
    instructor_detail_id INT UNIQUE,
    CONSTRAINT fk_instructor_detail
        FOREIGN KEY (instructor_detail_id)
        REFERENCES instructor_detail(id)
        ON DELETE SET NULL
        ON UPDATE CASCADE
);


CREATE TABLE course (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    instructor_id INT,
    CONSTRAINT fk_course_instructor
        FOREIGN KEY (instructor_id)
        REFERENCES instructor(id)
        ON DELETE SET NULL
        ON UPDATE CASCADE
);


CREATE TABLE course_student (
    id INT AUTO_INCREMENT PRIMARY KEY,
    course_id INT NOT NULL,
    student_id INT NOT NULL,
    CONSTRAINT fk_cs_course
        FOREIGN KEY (course_id)
        REFERENCES course(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    CONSTRAINT fk_cs_student
        FOREIGN KEY (student_id)
        REFERENCES student(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    CONSTRAINT uq_course_student UNIQUE (course_id, student_id)
);


CREATE TABLE review (
    id INT AUTO_INCREMENT PRIMARY KEY,
    comment TEXT,
    course_id INT,
    CONSTRAINT fk_review_course
        FOREIGN KEY (course_id)
        REFERENCES course(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);


INSERT INTO instructor_detail (youtube_channel, hobby)
VALUES
('https://youtube.com/techguru', 'Coding'),
('https://youtube.com/designpro', 'Graphic Design'),
('https://youtube.com/mathworld', 'Math Tutorials');


INSERT INTO instructor (first_name, last_name, email, instructor_detail_id)
VALUES
('John', 'Doe', 'john.doe@example.com', 1),
('Alice', 'Smith', 'alice.smith@example.com', 2),
('David', 'Brown', 'david.brown@example.com', 3);


INSERT INTO student (first_name, last_name, email)
VALUES
('Michael', 'Green', 'michael.green@example.com'),
('Sarah', 'White', 'sarah.white@example.com'),
('Tom', 'Black', 'tom.black@example.com'),
('Emma', 'Johnson', 'emma.johnson@example.com');


INSERT INTO course (title, instructor_id)
VALUES
('Java Programming Basics', 1),
('Advanced Graphic Design', 2),
('Calculus Made Easy', 3);


INSERT INTO course_student (course_id, student_id)
VALUES
(1, 1), -- Michael in Java
(1, 2), -- Sarah in Java
(2, 3), -- Tom in Design
(2, 4), -- Emma in Design
(3, 1), -- Michael in Math
(3, 4); -- Emma in Math


INSERT INTO review (comment, course_id)
VALUES
('Great course, learned a lot!', 1),
('Instructor explained concepts very clearly.', 1),
('Fun and creative lessons.', 2),
('Challenging but rewarding.', 3);
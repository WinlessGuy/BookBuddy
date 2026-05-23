use `Study Space`;
SELECT * FROM `semester table`;
ALTER TABLE `semester table` 
ADD COLUMN Semester_ID INT NOT NULL AUTO_INCREMENT PRIMARY KEY;

SELECT * FROM `semester table`;
SELECT * FROM `subject table`;
SELECT * FROM degree;
SELECT * FROM `semester table`;
SELECT * FROM notes;
SELECT * FROM faculty;

SELECT * FROM notes;
SELECT * FROM `comments_for_subjects`;

SELECT * FROM comments_for_subjects;
ALTER TABLE comments_for_subjects
ADD COLUMN Parent_Comment_ID INT;

CREATE TABLE DiscussionTable(
id INT AUTO_INCREMENT PRIMARY KEY,
userName TEXT NOT NULL,
content TEXT NOT NULL,
parent_ID INT DEFAULT NULL,
created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
SELECT * FROM DiscussionTable;
SELECT * FROM faculty;
SELECT * FROM `subject table`;
desc faculty;
ALTER TABLE `faculty`
MODIFY `AVG rating` INT DEFAULT 0,
MODIFY `Total Rating` INT DEFAULT 0,
MODIFY `ST count` INT DEFAULT 0;
SELECT *  FROM degree;
SELECT * FROM comments_for_subjects;
ALTER TABLE comments_for_subjects
modify `Comment_ID` INT PRIMARY KEY auto_increment;

SELECT * FROM users;


SELECT * FROM users;
desc DiscussionTable
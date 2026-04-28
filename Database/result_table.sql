CREATE TABLE results (
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    exam_id INT,
    score INT,

    CONSTRAINT fk_result_user
    FOREIGN KEY (user_id)
    REFERENCES users(id)
    ON DELETE CASCADE,

    CONSTRAINT fk_result_exam
    FOREIGN KEY (exam_id)
    REFERENCES exams(id)
    ON DELETE CASCADE
);

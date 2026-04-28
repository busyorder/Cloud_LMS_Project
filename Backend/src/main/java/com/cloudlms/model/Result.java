package com.cloudlms.model;

public class Result {

    private int id;
    private int userId;
    private int examId;
    private int score;

    // ---- Getters ----
    public int getId() { return id; }
    public int getUserId() { return userId; }
    public int getExamId() { return examId; }
    public int getScore() { return score; }

    // ---- Setters ----
    public void setId(int id) { this.id = id; }
    public void setUserId(int userId) { this.userId = userId; }
    public void setExamId(int examId) { this.examId = examId; }
    public void setScore(int score) { this.score = score; }
}

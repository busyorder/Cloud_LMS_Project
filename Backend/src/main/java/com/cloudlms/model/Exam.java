package com.cloudlms.model;

public class Exam {

    private Long id;
    private Long courseId;
    private String name;
    private String date;
    private String duration;
    
    // ---- Getters ----
     public Long getId() { return id; }

    public String getName() {
        return name;
    }

    public String getDate() {
        return date;
    }

     public String getDuration() {      // 🔥 THIS WAS MISSING
        return duration;
    }

    public void setDuration(String duration) {   // 🔥 THIS TOO
        this.duration = duration;
    }

    public Long getCourseId() { return courseId; }

    // ---- Setters ----
  
    public void setId(Long id) { this.id = id; }

    public void setName(String name) {
        this.name = name;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setCourseId(Long courseId) { this.courseId = courseId; }
}

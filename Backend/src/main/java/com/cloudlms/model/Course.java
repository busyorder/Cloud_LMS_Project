package com.cloudlms.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length = 1000)
    private String description;

    private String teacher;

    private String category;
    private String duration;
    private String level;
    private String rating;
    private String students;
    private String startDate;
    private String fileUrl;

    // 🔹 PERSIST LESSONS PROPERLY
    @ElementCollection
    @CollectionTable(
        name = "course_lessons",
        joinColumns = @JoinColumn(name = "course_id")
    )
    @Column(name = "lesson")
    private List<String> lessons = new ArrayList<>();

    // ---- Getters ----
    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getTeacher() {
        return teacher;
    }

    public String getCategory() {
        return category;
    }

    public String getDuration() {
        return duration;
    }

    public String getLevel() {
        return level;
    }

    public String getRating() {
        return rating;
    }

    public String getStudents() {
        return students;
    }

    public String getStartDate() {
        return startDate;
    }

    public List<String> getLessons() {
        return lessons;
    }


    public String getFileUrl() {
        return fileUrl;
    }

    // ---- Setters ----
    public void setId(Long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setTeacher(String teacher) {
        this.teacher = teacher;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    public void setStudents(String students) {
        this.students = students;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public void setLessons(List<String> lessons) {
        this.lessons = lessons;
    }

 public void setFileUrl(String fileUrl) {
    this.fileUrl = fileUrl;
}
}

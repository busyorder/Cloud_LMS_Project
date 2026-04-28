package com.cloudlms.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cloudlms.model.Course;
import com.cloudlms.service.CourseService;

@RestController
@RequestMapping("/api/courses")
@CrossOrigin(origins = "*")
public class CourseController {

    private final CourseService service;

    public CourseController(CourseService service) {
        this.service = service;
    }

    // 🔹 GET ALL COURSES
    @GetMapping
    public List<Course> getCourses() {
        return service.getAllCourses();
    }

    // 🔹 ADD COURSE
    @PostMapping
    public ResponseEntity<Course> addCourse(@RequestBody Course course) {
        Course saved = service.saveCourse(course);
        return ResponseEntity.ok(saved);
    }

    // 🔹 UPDATE COURSE
    @PutMapping("/{id}")
    public ResponseEntity<Course> updateCourse(
            @PathVariable Long id,
            @RequestBody Course course) {

        Course updated = service.updateCourse(id, course);
        return ResponseEntity.ok(updated);
    }

    // 🔹 DELETE COURSE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCourse(@PathVariable Long id) {
        service.deleteCourse(id);
        return ResponseEntity.ok("Course deleted");
    }

    // 🔹 ADD LESSON TO COURSE
    @PostMapping("/{id}/lessons")
    public ResponseEntity<String> addLesson(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {

        String lessonTitle = body.get("title");

        if (lessonTitle == null || lessonTitle.trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Lesson title required");
        }

        service.addLesson(id, lessonTitle);
        return ResponseEntity.ok("Lesson added");
    }

    // 🔹 ATTACH FILE URL TO COURSE
    @PostMapping("/{id}/attach-file")
    public ResponseEntity<Void> attachFile(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {

        String fileUrl = body.get("fileUrl");

        if (fileUrl == null || fileUrl.trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        service.attachFile(id, fileUrl);
        return ResponseEntity.ok().build();
    }

}

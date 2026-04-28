package com.cloudlms.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cloudlms.model.Course;
import com.cloudlms.repository.CourseRepository;

@Service
public class CourseService {

    private final CourseRepository repo;

    public CourseService(CourseRepository repo) {
        this.repo = repo;
    }

    // 🔹 GET ALL COURSES
    public List<Course> getAllCourses() {
        return repo.findAll();
    }

    // 🔹 SAVE COURSE
    public Course saveCourse(Course course) {
        return repo.save(course);
    }

    // 🔹 UPDATE COURSE
    public Course updateCourse(Long id, Course updated) {

        Course c = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        c.setTitle(updated.getTitle());
        c.setDescription(updated.getDescription());
        c.setTeacher(updated.getTeacher());
        c.setCategory(updated.getCategory());
        c.setDuration(updated.getDuration());
        c.setLevel(updated.getLevel());
        c.setRating(updated.getRating());
        c.setStudents(updated.getStudents());
        c.setStartDate(updated.getStartDate());

        return repo.save(c);
    }

    // 🔹 DELETE COURSE
    public void deleteCourse(Long id) {
        repo.deleteById(id);
    }

    // 🔹 ADD LESSON
    public void addLesson(Long id, String lessonTitle) {

        Course c = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        c.getLessons().add(lessonTitle);
        repo.save(c);
    }

    // 🔹 ATTACH FILE TO COURSE
 public void attachFile(Long id, String fileUrl) {

    Course c = repo.findById(id)
            .orElseThrow(() -> new RuntimeException("Course not found"));

    c.setFileUrl(fileUrl);
    repo.save(c);
}
public long countCourses() {
        return repo.count();
    }

}

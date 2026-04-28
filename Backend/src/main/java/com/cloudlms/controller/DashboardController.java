package com.cloudlms.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.cloudlms.service.CourseService;
import com.cloudlms.service.ExamService;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {

    private final CourseService courseService;
    private final ExamService examService;

    public DashboardController(CourseService courseService,
                               ExamService examService) {
        this.courseService = courseService;
        this.examService = examService;
    }

 @GetMapping("/counts")
public ResponseEntity<Map<String, Long>> getCounts() {
    long courseCount = courseService.countCourses();
    long examCount = examService.countExams();

    Map<String, Long> response = new HashMap<>();
    response.put("courses", courseCount);
    response.put("exams", examCount);

    return ResponseEntity.ok(response);
}
}
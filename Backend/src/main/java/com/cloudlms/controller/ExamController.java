package com.cloudlms.controller;

import com.cloudlms.model.Exam;
import com.cloudlms.service.ExamService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exams")
@CrossOrigin(origins = "*")
public class ExamController {

    private final ExamService service;

    public ExamController(ExamService service) {
        this.service = service;
    }

    @GetMapping
    public List<Exam> getExams() {
        return service.getAllExams();
    }

    @PostMapping
    public void addExam(@RequestBody Exam exam) {
        service.saveExam(exam);
    }

    @PutMapping("/{id}")
    public void updateExam(@PathVariable int id, @RequestBody Exam exam) {
        service.updateExam(id, exam);
    }

    @DeleteMapping("/{id}")
    public void deleteExam(@PathVariable int id) {
        service.deleteExam(id);
    }
}
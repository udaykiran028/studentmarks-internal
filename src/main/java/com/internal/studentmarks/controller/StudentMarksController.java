package com.internal.studentmarks.controller;
import com.internal.studentmarks.model.StudentMarks;
import com.internal.studentmarks.service.StudentMarksService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentMarksController {

    @Autowired
    private StudentMarksService service;

    @GetMapping
    public List<StudentMarks> getAllStudents() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public StudentMarks getStudent(@PathVariable int id) {
        return service.getById(id);
    }

    @PostMapping
    public StudentMarks addStudent(@RequestBody StudentMarks student) {
        return service.add(student);
    }

    @PutMapping("/{id}")
    public StudentMarks updateStudent(@PathVariable int id, @RequestBody StudentMarks student) {
        return service.update(id, student);
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        service.delete(id);
        return "Student deleted successfully!";
    }
}

package com.example.spring_demo;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public String addStudent(@RequestBody StudentEntity student) {
        return service.add(student);
    }

    @GetMapping("/all")
    public List<StudentEntity> getAllStudents() {
        return service.getAllStudents();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<StudentEntity> getStudentById(@PathVariable long id) {

        StudentEntity student = service.getStudentById(id);

        return ResponseEntity.ok(student);
    }
    
}

package com.example.spring_demo;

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

    // CREATE
    @PostMapping("/add")
    public String addStudent(@RequestBody StudentEntity student) {
        return service.add(student);
    }

    // GET ALL
    @GetMapping("/all")
    public List<StudentEntity> getAllStudents() {
        return service.getAllStudents();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<StudentEntity> getStudentById(@PathVariable long id) {
        return ResponseEntity.ok(service.getStudentById(id));
    }

    // UPDATE
    @PutMapping("/update/{id}")
    public ResponseEntity<StudentEntity> updateStudent(
            @PathVariable long id,
            @RequestBody StudentEntity student) {

        return ResponseEntity.ok(service.updateStudent(id, student));
    }

    // DELETE
    @DeleteMapping("/delete/{id}")
    public String deleteStudent(@PathVariable long id) {
        return service.deleteStudent(id);
    }
}
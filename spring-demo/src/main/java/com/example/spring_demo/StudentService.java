package com.example.spring_demo;

import java.util.List;

import org.springframework.cache.annotation.*;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final StudentRepo repo;

    public StudentService(StudentRepo repo) {
        this.repo = repo;
    }

    // CREATE
    @CacheEvict(value = "studentList", allEntries = true)
    public String add(StudentEntity stud) {
        repo.save(stud);
        return "Student added successfully";
    }

    // GET ALL
    @Cacheable(value = "studentList", key = "'all'")
    public List<StudentEntity> getAllStudents() {
        System.out.println("Fetching from Database");
        return repo.findAll();
    }

    // GET BY ID
    @Cacheable(value = "students", key = "#id")
    public StudentEntity getStudentById(long id) {
        System.out.println("Fetching from Database");
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    // UPDATE
    @Caching(evict = {
        @CacheEvict(value = "students", key = "#id"),
        @CacheEvict(value = "studentList", allEntries = true)
    })
    public StudentEntity updateStudent(long id, StudentEntity stud) {

        StudentEntity existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        existing.setName(stud.getName());
        existing.setEmail(stud.getEmail());

        return repo.save(existing);
    }

    // DELETE
    @Caching(evict = {
        @CacheEvict(value = "students", key = "#id"),
        @CacheEvict(value = "studentList", allEntries = true)
    })
    public String deleteStudent(long id) {

        StudentEntity student = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        repo.delete(student);

        return "Student deleted successfully";
    }
}
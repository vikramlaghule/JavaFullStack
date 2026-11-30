package com.example.spring_demo;

import java.util.List;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

	private StudentRepo repo;
	
	public StudentService(StudentRepo repo)
	{
		this.repo=repo;
		
	}
	
	public String add(StudentEntity stud) {

	    repo.save(stud);

	    return "Student added successfully";
	}
	
	public List<StudentEntity> getAllStudents() {
	    return repo.findAll();
	}
	
	  // Get student by ID
    @Cacheable(value = "students", key = "#id")
    public StudentEntity getStudentById(long id) {

        System.out.println("Fetching from Database");

        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }
}

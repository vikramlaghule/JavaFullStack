package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/try")
public class TryController {

	@GetMapping("/show")
	public String getAll()
	{
		return "hii my name is vicky";
	}
	
	@PostMapping("/add")
	public String addStudent()
	{
		return "add succesfully.....";
	}
	
}

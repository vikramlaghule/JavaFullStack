package com.vikram.userservice.Cotroller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vikram.userservice.Entity.User;

@RestController
@RequestMapping("/users")
public class UserController {

	@GetMapping("/get-user-by-id/{id}")
	
	
	public User getbyId(@PathVariable int id)
	{
		User user=new User();
		user.setUserid(1);
		user.setUsername("vikram");
		user.setUseremmail("vikram@gmai.com");
		return user;
	}
	
}

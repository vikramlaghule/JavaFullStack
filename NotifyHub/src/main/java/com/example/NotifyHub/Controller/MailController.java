package com.example.NotifyHub.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.NotifyHub.Service.MailSenderService;

@RestController
public class MailController {

	@Autowired
	private MailSenderService service;
	
	@PostMapping("/add-email")
	public String sendOtp(@RequestParam("email") String email)
	{
		return service.SendOtp(email);
	}
	@PostMapping("/verify-email")
	public String verify(@RequestParam("otp") int otp)
	{
		if(service.verify(otp))
		{
			return "email verified successfully";
		}
		else
		{
			return "email verification failed";
		}
	}
	
}

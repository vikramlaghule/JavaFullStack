package com.example.NotifyHub.Service;

import java.util.Random;

import org.springframework.stereotype.Component;

@Component
public class OtpService {

	public static  int createOtp()
	{
		 
		Random ran =new Random();
		return ran.nextInt(1000,9999);
	}
}

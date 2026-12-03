package com.example.NotifyHub.Service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class MailSenderService {
	private int sendminute;
	private int expiretime;
	private int otp;
	@Autowired JavaMailSender sender;
	
	 
	public String SendOtp(String email)
	{
		sendminute=LocalDateTime.now().getMinute();
		SimpleMailMessage message=new SimpleMailMessage();
		message.setTo(email);
		
		message.setFrom("vikramlaghule1@gmail.com");
		
		message.setSubject("OTP_VERIFICATION_MAIL");
		this.otp=OtpService.createOtp();
		message.setText("Test_email_body" );
		
		sender.send(message);
		
		return "sent mail to :"+ email+" successfully";
		
	}
	public boolean verify(int otp)
	{
		expiretime=
		
		if(this.otp==otp)
		{
			return true;
		}
		else
		{
			return false;
		}
	} 
	
	
}
class outoftimeException extends Exception
{
	
}
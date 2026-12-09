package com.vikram.orderservice;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class Config {

	@Bean
	public RestTemplate getrest()
	{
		
		RestTemplate rest=new RestTemplate();
		
		return rest;
	}
}

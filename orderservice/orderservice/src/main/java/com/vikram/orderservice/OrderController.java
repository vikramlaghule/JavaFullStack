package com.vikram.orderservice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/orders")
public class OrderController {

	
	private RestTemplate rest;
	
	public OrderController(RestTemplate rest)
	{
		this.rest=rest;
	}
	
	@GetMapping("/get-order-by-id/{id}")
	public Order getorder(@PathVariable int id)
	{
		Order order=new Order();
		order.setOrderid(101);
		order.setOrdername("box");
		order.setOrderprice("54"); 
	User user=rest.getForObject("http://localhost:8081/users/get-user-by-id/{id}", User.class);
		return order;	
	}
	
}
class userOrderDto{
	String username;
	String useremail;
	String ordername;
	String orderprice;
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getUseremail() {
		return useremail;
	}
	public void setUseremail(String useremail) {
		this.useremail = useremail;
	}
	public String getOrdername() {
		return ordername;
	}
	public void setOrdername(String ordername) {
		this.ordername = ordername;
	}
	public String getOrderprice() {
		return orderprice;
	}
	public void setOrderprice(String orderprice) {
		this.orderprice = orderprice;
	}	
	
}

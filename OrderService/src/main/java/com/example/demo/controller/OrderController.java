package com.example.demo.controller;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/order")
public class OrderController {

	@Autowired
	RestTemplate restTemplate;
	
	@GetMapping("/place/{orderId}")
	public String placeOrder(@PathVariable ("orderId") int orderId) {
		
		String url="http://localhost:8081/payment/pay/"+orderId;
		
		
		String response = this.restTemplate.getForObject(url, String.class);
		if(response.equals("Payment successful"))
			return "Order-Placed";
		
		else
			return "Order Not Placed-Payment Failed";
	}
}

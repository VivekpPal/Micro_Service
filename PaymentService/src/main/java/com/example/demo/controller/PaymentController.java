package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payment")
public class PaymentController {

	@GetMapping("/pay/{orderId}")
	public String doPayment(@PathVariable("orderId") int orderId) {
		
		if(orderId%2==0)
		return "Payment successful";

		else
			return "Payment-Failed";
	
	}
}

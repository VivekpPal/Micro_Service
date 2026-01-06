package com.example.demo;

import com.example.demo.controller.PaymentController;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PaymentServiceApplication {

    private final PaymentController paymentController;

    PaymentServiceApplication(PaymentController paymentController) {
        this.paymentController = paymentController;
    }

	public static void main(String[] args) {
		SpringApplication.run(PaymentServiceApplication.class, args);
		System.out.println("PaymentService is running");
	}

}

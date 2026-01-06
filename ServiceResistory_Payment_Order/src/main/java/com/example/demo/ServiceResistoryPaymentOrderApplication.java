package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class ServiceResistoryPaymentOrderApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServiceResistoryPaymentOrderApplication.class, args);
		System.out.println("service is running");
	}

}

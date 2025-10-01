package com.example.ThucHanhConstructorInjection;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ThucHanhConstructorInjectionApplication {

	public static void main(String[] args) {
		SpringApplication.run(ThucHanhConstructorInjectionApplication.class, args);
		NotificationController notificationController = new NotificationController(new sSMSService());
		System.out.println(notificationController.sendMessage());
	}
}

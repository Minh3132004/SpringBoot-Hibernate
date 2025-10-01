package com.example.ThucHanhConstructorInjection.application;

import com.example.ThucHanhConstructorInjection.rest.NotificationController;
import com.example.ThucHanhConstructorInjection.service.EmailService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(
		scanBasePackages = {
				"com.example.ThucHanhConstructorInjection",
				"com.example.ThucHanhConstructorInjection.rest",
				"com.example.ThucHanhConstructorInjection.application",
				"com.example.ThucHanhConstructorInjection.service",


		}
)
public class ThucHanhConstructorInjectionApplication {

	public static void main(String[] args) {
		SpringApplication.run(ThucHanhConstructorInjectionApplication.class, args);
		NotificationController notificationController = new NotificationController(new EmailService());
		System.out.println(notificationController.sendEmail());
	}
}

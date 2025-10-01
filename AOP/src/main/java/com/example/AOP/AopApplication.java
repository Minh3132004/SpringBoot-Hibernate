package com.example.AOP;

import com.example.AOP.Service.CalculatorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class AopApplication {

	@Autowired
	private CalculatorService calculatorService;

	public static void main(String[] args) {
		var context = SpringApplication.run(AopApplication.class, args);
		AopApplication app = context.getBean(AopApplication.class);
		app.run();
	}

	public void run() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter two numbers to perform operation");
		int a = sc.nextInt();
		int b = sc.nextInt();
		System.out.println("ADD is " + calculatorService.add(a, b));
	}

}

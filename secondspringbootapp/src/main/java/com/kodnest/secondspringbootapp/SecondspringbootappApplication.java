package com.kodnest.secondspringbootapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SecondspringbootappApplication {

	public static void main(String[] args) {

		ApplicationContext ac = SpringApplication.run(SecondspringbootappApplication.class, args);
		Laptop laptop = ac.getBean(Laptop.class);
		laptop.build();
	}
}

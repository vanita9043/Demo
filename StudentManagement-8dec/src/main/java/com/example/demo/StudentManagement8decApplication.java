package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class StudentManagement8decApplication {

	public static void main(String[] args) {
		SpringApplication.run(StudentManagement8decApplication.class, args);
	}

}

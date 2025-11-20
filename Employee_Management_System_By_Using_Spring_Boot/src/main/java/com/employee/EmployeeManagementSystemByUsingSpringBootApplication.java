package com.employee;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
//it is a combination of @EnableAutoConfiguration , @ComponentScan , @SpringbootConfiguration
//it is used to run Spring boot application
//it is used to enable AutoConfiguration
//it is used to Scan Component classes
//it is used to enable the Spring Boot Configuration
//@EnableAutoConfiguration
//@ComponentScan(basePackages = "com.employee")
//@SpringBootConfiguration
@SpringBootApplication

public class EmployeeManagementSystemByUsingSpringBootApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmployeeManagementSystemByUsingSpringBootApplication.class, args);
	}

}

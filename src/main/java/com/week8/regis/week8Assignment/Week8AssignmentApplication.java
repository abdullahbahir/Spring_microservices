package com.week8.regis.week8Assignment;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.scheduling.annotation.EnableAsync;

@EnableAsync
@SpringBootApplication
public class Week8AssignmentApplication {


	public static void main(String[] args) {
		SpringApplication.run(Week8AssignmentApplication.class, args);

	}

}

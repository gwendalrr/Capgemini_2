package com.polytech.polytech;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Main de l'appli Spring Boot
// Architecture comme en cours : base -> entity -> repository -> service -> controller
// @SpringBootApplication scanne les sous packages pour trouver les @Entity, @Service, @RestController...

@SpringBootApplication
public class PolytechApplication {

	public static void main(String[] args) {
		SpringApplication.run(PolytechApplication.class, args);
	}

}

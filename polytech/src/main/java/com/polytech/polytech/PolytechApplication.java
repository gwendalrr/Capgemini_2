package com.polytech.polytech;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Point d'entrée de l'application Spring Boot.
 *
 * @SpringBootApplication regroupe trois annotations :
 *  - @Configuration : cette classe peut déclarer de la configuration Spring ;
 *  - @EnableAutoConfiguration : Spring configure tout seul ce qu'il trouve dans le pom.xml
 *    (serveur web Tomcat, connexion à la base MariaDB, JPA/Hibernate...) ;
 *  - @ComponentScan : Spring scanne ce package et ses sous-packages (entity, repository,
 *    service...) pour trouver les classes annotées (@Entity, @Service, @Repository...).
 */
@SpringBootApplication
public class PolytechApplication {
	// Méthode main : lance Spring, qui démarre le serveur web (port 8080 par défaut)
	// et se connecte à la base de données définie dans application.yaml.
	public static void main(String[] args) {
		SpringApplication.run(PolytechApplication.class, args);
	}

}

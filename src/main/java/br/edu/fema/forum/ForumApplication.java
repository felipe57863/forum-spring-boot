package br.edu.fema.forum;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.web.config.EnableSpringDataWebSupport;

/**
 * Classe principal da aplicação Fórum.
 *
 * É a partir dessa classe que o Spring Boot inicia o projeto.
 */
@SpringBootApplication
@EnableSpringDataWebSupport
public class ForumApplication {

	/**
	 * Método principal do Java.
	 *
	 * Quando executamos o projeto, este método chama o Spring Boot
	 * para iniciar a aplicação web.
	 */
	public static void main(String[] args) {
		SpringApplication.run(ForumApplication.class, args);
	}
}
package me.alessandropetrozzelli.truelayer.pokedex;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * The entry point for the TrueLayer Pokedex Spring Boot application.
 * <p>
 * This class bootstraps the application using {@link SpringApplication}.
 * </p>
 *
 * Usage:
 * <pre>
 *     java -jar pokedex.jar
 * </pre>
 */
@SpringBootApplication
public class PokedexApplication {

	public static void main(String[] args) {
		SpringApplication.run(PokedexApplication.class, args);
	}

}

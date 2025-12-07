package me.alessandropetrozzelli.truelayer.pokedex;

import java.util.concurrent.atomic.AtomicLong;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import me.alessandropetrozzelli.truelayer.pokedex.api.PokemonApi;
import me.alessandropetrozzelli.truelayer.pokedex.model.Pokemon;

@RestController
public class GreetingController implements PokemonApi {

	private static final String template = "Hello, %s!";
	private final AtomicLong counter = new AtomicLong();

	@GetMapping("/greeting")
	public Greeting greeting(@RequestParam(defaultValue = "World") String name) {
		return new Greeting(counter.incrementAndGet(), template.formatted(name));
	}

	@Override
	public ResponseEntity<Pokemon> getPokemon(@PathVariable("name") String name) {
		// TODO: Implement logic to fetch Pokemon by name from external API
		return ResponseEntity.ok(new Pokemon(name, "Not implemented yet", "Unknown", false));
	}

	@Override
	public ResponseEntity<Pokemon> getTranslatedPokemon(@PathVariable("name") String name) {
		// TODO: Implement logic to fetch Pokemon by name and translate description
		return ResponseEntity.ok(new Pokemon(name, "Not implemented yet (translated)", "Unknown", false));
	}
}
package me.alessandropetrozzelli.truelayer.pokedex;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import me.alessandropetrozzelli.truelayer.pokedex.api.PokemonApi;
import me.alessandropetrozzelli.truelayer.pokedex.model.Pokemon;

/**
 * REST controller that handles Pokemon-related API endpoints.
 * 
 * Implements the {@link PokemonApi} interface and provides endpoints for retrieving
 * Pokemon information, including regular and translated Pokemon descriptions.
 * 
 * @see PokemonApi
 */
@RestController
public class PokedexController implements PokemonApi {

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
package me.alessandropetrozzelli.truelayer.pokedex.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import me.alessandropetrozzelli.truelayer.pokedex.api.PokemonApi;
import me.alessandropetrozzelli.truelayer.pokedex.model.Pokemon;
import me.alessandropetrozzelli.truelayer.pokedex.pokeapiclient.PokemonNotFoundException;
import me.alessandropetrozzelli.truelayer.pokedex.pokeapiclient.PokemonServiceException;
import me.alessandropetrozzelli.truelayer.pokedex.service.PokemonService;

/**
 * REST controller that handles Pokemon-related API endpoints.
 * 
 * Implements the {@link PokemonApi} interface and provides endpoints for
 * retrieving
 * Pokemon information, including regular and translated Pokemon descriptions.
 * 
 * @see PokemonApi
 */
@RestController
public class PokedexController implements PokemonApi {

	private final PokemonService pokemonService;

	private static final Logger logger = LoggerFactory.getLogger(PokedexController.class);

	public PokedexController(PokemonService pokemonService) {
		this.pokemonService = pokemonService;
	}

	@Override
	public ResponseEntity<Pokemon> getPokemon(@PathVariable("name") String name) {
		logger.debug("getPokemon - request received: {}", name);

		try {
			Pokemon pokemon = pokemonService.getPokemon(name);

			logger.debug("getPokemon - returning: {}", pokemon);

			return ResponseEntity.ok(pokemon);
		} catch (PokemonNotFoundException e) {
			logger.debug("getPokemon - not found: {}", name);
			return ResponseEntity.notFound().build();
		} catch (Exception e) {
			//catches everything to not expose internal exception details
			logger.debug("getPokemon - returning internal server error: {}", e.getMessage());
			return ResponseEntity.internalServerError().build();
		}
	}

	@Override
	public ResponseEntity<Pokemon> getTranslatedPokemon(@PathVariable("name") String name) {
		logger.debug("getTranslatedPokemon -  request received: {}", name);

		try {
			Pokemon pokemon = pokemonService.getTranslatedPokemon(name);

			logger.debug("getTranslatedPokemon -  returning: {}", pokemon);

			return ResponseEntity.ok(pokemon);
		} catch (PokemonNotFoundException e) {
			logger.debug("getTranslatedPokemon -  returning not found: {}", name);
			return ResponseEntity.notFound().build();
		} catch (Exception e) {
			//catches everything to not expose internal exception details
			logger.debug("getTranslatedPokemon -  returning internal server error: {}", e.getMessage());
			return ResponseEntity.internalServerError().build();
		}
	}
}
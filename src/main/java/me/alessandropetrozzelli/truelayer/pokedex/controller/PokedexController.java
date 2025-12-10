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
		logger.trace("Received request for Pokemon: {}", name);

		try {
			Pokemon pokemon = pokemonService.getPokemon(name);

			logger.trace("Returning Pokemon: {}", pokemon);

			return ResponseEntity.ok(pokemon);
		} catch (PokemonNotFoundException e) {
			logger.trace("Returning Pokemon not found: {}", name);
			return ResponseEntity.notFound().build();
		} catch (PokemonServiceException e) {
			logger.trace("Returning Pokemon internal server error: {}", name);
			return ResponseEntity.internalServerError().build();
		}
	}

	@Override
	public ResponseEntity<Pokemon> getTranslatedPokemon(@PathVariable("name") String name) {
		logger.trace("Received request for translated Pokemon: {}", name);

		try {
			Pokemon pokemon = pokemonService.getTranslatedPokemon(name);

			logger.trace("Returning Pokemon translated: {}", pokemon);

			return ResponseEntity.ok(pokemon);
		} catch (PokemonNotFoundException e) {
			logger.trace("Returning Pokemon not found: {}", name);
			return ResponseEntity.notFound().build();
		} catch (PokemonServiceException e) {
			logger.trace("Returning Pokemon internal server error: {}", name);
			return ResponseEntity.internalServerError().build();
		}
	}
}
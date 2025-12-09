package me.alessandropetrozzelli.truelayer.pokedex.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import me.alessandropetrozzelli.truelayer.pokedex.model.Pokemon;
import me.alessandropetrozzelli.truelayer.pokedex.pokeapiclient.PokemonApiClient;
import me.alessandropetrozzelli.truelayer.pokedex.pokeapiclient.PokemonNotFoundException;
import me.alessandropetrozzelli.truelayer.pokedex.pokeapiclient.PokemonServiceException;

/**
 * Service for fetching Pokemon data from pokeapi.co.
 * 
 * This service handles all interactions with the PokéAPI REST endpoints,
 * including fetching Pokemon information and species data.
 */
@Service
public class PokemonService {
    
    private static final Logger logger = LoggerFactory.getLogger(PokemonService.class);

    private PokemonApiClient pokemonApiClient;
    
    public PokemonService(PokemonApiClient pokemonApiClient) {
        this.pokemonApiClient = pokemonApiClient;
    }
    
    /**
     * Fetches Pokemon information from the PokéAPI by name.
     * 
     * @param name The Pokemon name
     * @return Pokemon object with basic information and description
     * @throws Exception 
     * @throws PokemonNotFoundException if the Pokemon is not found
     * @throws PokemonServiceException if there's an error calling the API
     */
    public Pokemon getPokemon(String name) throws PokemonNotFoundException, PokemonServiceException {
        try {
            return pokemonApiClient.getPokemon(name);
        } catch (WebClientResponseException.NotFound e) {
            logger.debug("Could not find Pokemon by name: {}", name);
            throw e;
        } catch (WebClientResponseException e) {
            logger.error("Error calling PokéAPI for Pokemon: {}", name, e);
            throw e;
        }
    }
    
}

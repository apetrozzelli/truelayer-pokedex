package me.alessandropetrozzelli.truelayer.pokedex.pokeapiclient;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import me.alessandropetrozzelli.truelayer.pokedex.model.Pokemon;

/**
 * Service for fetching Pokemon data from pokeapi.co.
 * 
 * This service handles all interactions with the PokéAPI REST endpoints,
 * including fetching Pokemon information and species data.
 */
@Component
public class PokemonApiClient {
    
    private static final String PREFERRED_LANGUAGE_EN = "en";
    private static final String POKEAPI_BASE_URL = "https://pokeapi.co/api/v2";

    private static final Logger logger = LoggerFactory.getLogger(PokemonApiClient.class);

    private final WebClient webClient;
    
    public PokemonApiClient(WebClient webClient) {
        this.webClient = webClient;
    }
    
    /**
     * Fetches Pokemon information from the PokéAPI by name.
     * 
     * @param name The Pokemon name
     * @return Pokemon object with basic information and description
     * @throws PokemonNotFoundException if the Pokemon is not found
     * @throws PokemonServiceException if there's an error calling the API
     */
    public Pokemon getPokemon(String name) throws PokemonNotFoundException, PokemonServiceException {
        try {
            logger.debug("getPokemon - fetching Pokemon: {}", name);
            
            final String speciesUrl = POKEAPI_BASE_URL + "/pokemon-species/" + name.toLowerCase();
            PokemonSpeciesResponse species = webClient.get()
                .uri(speciesUrl)
                .retrieve()
                .bodyToMono(PokemonSpeciesResponse.class)
                .block();
            
            if (species == null) {
                logger.debug("getPokemon - could not find Pokemon: {}", name);
                throw new PokemonNotFoundException("Pokemon not found: " + name);
            }
            
            final String habitat = species.getHabitat() != null ? species.getHabitat().getName() : null;
            final boolean isLegendary = species.getIsLegendary() != null ? species.getIsLegendary() : false;
            final String description = extractEnglishFlavorText(species.getFlavorTextEntries());

            // Build and return Pokemon object
            Pokemon pokemon = new Pokemon(
                species.getName(),
                Optional.ofNullable(description).orElse(""),
                Optional.ofNullable(habitat).orElse(""),
                isLegendary
            );
            
            logger.debug("getPokemon - successfully fetched Pokemon: {}", pokemon);
            return pokemon;
            
        } catch (WebClientResponseException.NotFound e) {
            throw new PokemonNotFoundException("Pokemon not found: " + name, e);
        } catch (WebClientResponseException e) {
            throw new PokemonServiceException("Error fetching Pokemon data: " + name, e);
        } catch (Exception e) {
            throw new PokemonServiceException("Unexpected error fetching Pokemon data: " + name, e);
        }
    }
    
    /**
     * Extracts the first English flavor text entry from the list.
     * Flavor text is the Pokedex description.
     * 
     * @param flavorTextEntries List of flavor text entries
     * @return The first English flavor text, or null if not found
     */
    private String extractEnglishFlavorText(java.util.List<PokemonFlavorTextEntry> flavorTextEntries) {
        if (flavorTextEntries == null || flavorTextEntries.isEmpty()) {
            return null;
        }
        
        return flavorTextEntries.stream()
            .filter(entry -> entry.getLanguage() != null && PREFERRED_LANGUAGE_EN.equals(entry.getLanguage().getName()))
            .map(PokemonFlavorTextEntry::getFlavorText)
            .filter(text -> text != null && !text.isBlank())
            .findFirst()
            // sometimes the text contains newlines or form feeds, replace them with spaces
            .map(text -> text.replace("\n", " ").replace("\f", " "))
            .orElse(null);
    }
}

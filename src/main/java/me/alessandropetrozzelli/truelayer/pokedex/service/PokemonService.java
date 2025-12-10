package me.alessandropetrozzelli.truelayer.pokedex.service;

import java.util.Optional;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import me.alessandropetrozzelli.truelayer.pokedex.model.Pokemon;
import me.alessandropetrozzelli.truelayer.pokedex.pokeapiclient.PokemonApiClient;
import me.alessandropetrozzelli.truelayer.pokedex.pokeapiclient.PokemonNotFoundException;
import me.alessandropetrozzelli.truelayer.pokedex.pokeapiclient.PokemonServiceException;

import me.alessandropetrozzelli.truelayer.pokedex.funtranslationsapiclient.FunTranslationsInterface;
import me.alessandropetrozzelli.truelayer.pokedex.funtranslationsapiclient.YodaTranslationsApiClient;
import me.alessandropetrozzelli.truelayer.pokedex.funtranslationsapiclient.ShakespeareTranslationsApiClient;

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
    private FunTranslationsInterface yodaTranslationsApiClient;
    private FunTranslationsInterface shakespeareTranslationsApiClient;
    private Predicate<Pokemon> requiresYodaTranslationPolicy;

    public PokemonService(PokemonApiClient pokemonApiClient,
            YodaTranslationsApiClient yodaTranslationsApiClient,
            ShakespeareTranslationsApiClient shakespeareTranslationsApiClient,
            Predicate<Pokemon> requiresYodaTranslationPolicy) {
        this.pokemonApiClient = pokemonApiClient;
        this.yodaTranslationsApiClient = yodaTranslationsApiClient;
        this.shakespeareTranslationsApiClient = shakespeareTranslationsApiClient;
        this.requiresYodaTranslationPolicy = requiresYodaTranslationPolicy;
    }

    /**
     * Fetches Pokemon information from the PokéAPI by name.
     * 
     * @param name The Pokemon name
     * @return Pokemon object with basic information and description
     * @throws Exception
     * @throws PokemonNotFoundException if the Pokemon is not found
     * @throws PokemonServiceException  if there's an error calling the API
     */
    public Pokemon getPokemon(String name) throws PokemonNotFoundException, PokemonServiceException {
        try {
            return pokemonApiClient.getPokemon(name);
        } catch (PokemonNotFoundException e) {
            logger.debug("Could not find Pokemon by name: {}", name);
            throw e;
        } catch (PokemonServiceException e) {
            logger.error("Error calling PokéAPI for Pokemon: {}", name, e);
            throw e;
        }
    }

    private UnaryOperator<Pokemon> tryTranslateToYoda() {
        UnaryOperator<Pokemon> translateToYodaOperator = (pokemon) -> {
            Optional<String> translatedDescription = yodaTranslationsApiClient
                    .getTranslation(pokemon.getDescription());
            if (translatedDescription.isPresent()) {
                pokemon.setDescription(translatedDescription.get());
            }
            return pokemon;
        };
        return translateToYodaOperator;
    }

    private UnaryOperator<Pokemon> tryTranslateToShakespeare() {
        UnaryOperator<Pokemon> translateToYodaOperator = (pokemon) -> {
            Optional<String> translatedDescription = shakespeareTranslationsApiClient
                    .getTranslation(pokemon.getDescription());
            if (translatedDescription.isPresent()) {
                pokemon.setDescription(translatedDescription.get());
            }
            return pokemon;
        };
        return translateToYodaOperator;
    }

    /**
     * Retrieves a Pokemon by name and translates its description based on its
     * characteristics.
     * If a translation is successfully retrieved, the Pokemon's description is
     * updated with the translated text.
     * If a translation request fails or returns an empty result, the original
     * description is preserved.
     *
     * @param name the name of the Pokemon to retrieve and translate
     * @return a {@link Pokemon} object with a translated description
     * @throws PokemonNotFoundException if the Pokemon with the specified name is
     *                                  not found
     * @throws PokemonServiceException  if an error occurs while retrieving the
     *                                  Pokemon or translating its description
     */
    public Pokemon getTranslatedPokemon(String name) throws PokemonNotFoundException, PokemonServiceException {
        try {
            Pokemon pokemon = pokemonApiClient.getPokemon(name);

            if (requiresYodaTranslationPolicy.test(pokemon)) {
                logger.debug("Translating description to Yoda for Pokemon: {}", name);
                return tryTranslateToYoda().apply(pokemon);
            } else {
                logger.debug("Translating description to Shakespeare for Pokemon: {}", name);
                return tryTranslateToShakespeare().apply(pokemon);
            }
        } catch (PokemonNotFoundException e) {
            logger.debug("Could not find Pokemon by name: {}", name);
            throw e;
        } catch (PokemonServiceException e) {
            logger.error("Error calling PokéAPI for Pokemon: {}", name, e);
            throw e;
        }
    }
}

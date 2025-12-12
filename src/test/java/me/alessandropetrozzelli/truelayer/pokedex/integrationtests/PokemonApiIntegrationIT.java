package me.alessandropetrozzelli.truelayer.pokedex.integrationtests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import me.alessandropetrozzelli.truelayer.pokedex.model.Pokemon;
import me.alessandropetrozzelli.truelayer.pokedex.pokeapiclient.PokemonNotFoundException;
import me.alessandropetrozzelli.truelayer.pokedex.pokeapiclient.PokemonServiceException;
import me.alessandropetrozzelli.truelayer.pokedex.service.PokemonService;

/**
 * Integration tests for the Pokemon Service.
 * These tests verify that the service correctly fetches Pokemon data
 * from the pokeapi.co service.
 */
@SpringBootTest
class PokemonApiIntegrationIT {

    @Autowired
    private PokemonService pokemonService;

    @Test
    @DisplayName("Should fetch mewtwo by name and return correct Pokemon data")
    void testGetPokemonByName() throws PokemonNotFoundException, PokemonServiceException {
        // When: fetching mewtwo by name
        Pokemon pokemon = pokemonService.getPokemon("mewtwo");

        // Assert Pokemon properties
        assertNotNull(pokemon, "Pokemon object should not be null");
        assertEquals("mewtwo", pokemon.getName(), "Pokemon name should be mewtwo");
        assertNotNull(pokemon.getDescription(), "Pokemon description should not be null");
        assertFalse(pokemon.getDescription().isBlank(), "Pokemon description should not be blank");
        assertNotNull(pokemon.getHabitat(), "Pokemon habitat should not be null");
        assertTrue(pokemon.getIsLegendary(), "Mewtwo should be legendary");
    }

    @Test
    @DisplayName("Should handle case-insensitive Pokemon names")
    void testGetPokemonCaseInsensitive() throws PokemonNotFoundException, PokemonServiceException {
        // When: fetching with uppercase name
        Pokemon pokemon = pokemonService.getPokemon("MEWTWO");

        // Assert should work case-insensitively
        assertNotNull(pokemon, "Pokemon object should not be null");
        assertEquals("mewtwo", pokemon.getName(), "Pokemon name should be mewtwo (lowercase)");
        assertNotNull(pokemon.getDescription(), "Pokemon description should not be null");
        assertFalse(pokemon.getDescription().isBlank(), "Pokemon description should not be blank");
        assertNotNull(pokemon.getHabitat(), "Pokemon habitat should not be null");
        assertTrue(pokemon.getIsLegendary(), "Mewtwo should be legendary");
    }

    @Test
    @DisplayName("Should throw PokemonNotFoundException for non-existent Pokemon")
    void testGetPokemonNotFound() {
        // When: fetching a non-existent Pokemon
        // Then: should throw PokemonNotFoundException
        assertThrows(
            PokemonNotFoundException.class,
            () -> pokemonService.getPokemon("nonexistentpokemon"),
            "Should throw PokemonNotFoundException for non-existent Pokemon"
        );
    }

    @Test
    @DisplayName("Should return translated description for legendary Pokemon (Yoda)")
    void testGetTranslatedPokemonLegendary() throws PokemonNotFoundException, PokemonServiceException {
        Pokemon translated = pokemonService.getTranslatedPokemon("mewtwo");

        assertNotNull(translated, "Translated Pokemon should not be null");
        assertEquals("mewtwo", translated.getName(), "Pokemon name should be mewtwo");
        assertNotNull(translated.getDescription(), "Translated description should not be null");
        assertFalse(translated.getDescription().isBlank(), "Translated description should not be blank");
        assertTrue(translated.getIsLegendary(), "Mewtwo should be legendary");
    }

    @Test
    @DisplayName("Should return translated description for non-legendary Pokemon (Shakespeare)")
    void testGetTranslatedPokemonNonLegendary() throws PokemonNotFoundException, PokemonServiceException {
        // Pikachu is typically non-legendary; this exercises the Shakespeare branch
        Pokemon translated = pokemonService.getTranslatedPokemon("pikachu");

        assertNotNull(translated, "Translated Pokemon should not be null");
        assertEquals("pikachu", translated.getName(), "Pokemon name should be pikachu");
        assertNotNull(translated.getDescription(), "Translated description should not be null");
        assertFalse(translated.getDescription().isBlank(), "Translated description should not be blank");
    }

}

package me.alessandropetrozzelli.truelayer.pokedex.service;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;

import java.util.function.Predicate;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import me.alessandropetrozzelli.truelayer.pokedex.funtranslationsapiclient.ShakespeareTranslationsApiClient;
import me.alessandropetrozzelli.truelayer.pokedex.funtranslationsapiclient.YodaTranslationsApiClient;
import me.alessandropetrozzelli.truelayer.pokedex.model.Pokemon;
import me.alessandropetrozzelli.truelayer.pokedex.pokeapiclient.PokemonApiClient;
import me.alessandropetrozzelli.truelayer.pokedex.pokeapiclient.PokemonNotFoundException;
import me.alessandropetrozzelli.truelayer.pokedex.pokeapiclient.PokemonServiceException;

@ExtendWith(MockitoExtension.class)
public class PokemonServiceTest {
    @Mock
    public PokemonApiClient pokemonApiClient;

    @Mock
    public YodaTranslationsApiClient yodaTranslationsApiClient;

    @Mock
    private ShakespeareTranslationsApiClient shakespeareTranslationsApiClient;

    @Mock
    private Predicate<Pokemon> requiresYodaTranslationPolicy;

    @Test
    void whenPokemonIsNotFoundThrowsPokemonNotFoundException()
            throws PokemonNotFoundException, PokemonServiceException {
        Mockito.when(pokemonApiClient.getPokemon(anyString()))
                .thenThrow(new PokemonNotFoundException("Simulating a not existing pokemon"));

        var sut = new PokemonService(pokemonApiClient, yodaTranslationsApiClient, shakespeareTranslationsApiClient,
                requiresYodaTranslationPolicy);

        assertThrows(PokemonNotFoundException.class, () -> sut.getPokemon("anyname"));
    }
}

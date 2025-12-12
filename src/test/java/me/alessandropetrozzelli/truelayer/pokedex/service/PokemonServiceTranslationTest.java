package me.alessandropetrozzelli.truelayer.pokedex.service;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.times;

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
public class PokemonServiceTranslationTest {
        @Mock
        public PokemonApiClient pokemonApiClient;

        @Mock
        public YodaTranslationsApiClient yodaTranslationsApiClient;

        @Mock
        private ShakespeareTranslationsApiClient shakespeareTranslationsApiClient;

        @Mock
        private Predicate<Pokemon> requiresYodaTranslationPolicy;

        @Test
        void whenLookUpPokemonFirst()
                        throws PokemonNotFoundException, PokemonServiceException {
                Mockito.when(pokemonApiClient.getPokemon(anyString()))
                                .thenReturn(new Pokemon("a", "None", "unknown", true));

                var sut = new PokemonService(pokemonApiClient, yodaTranslationsApiClient,
                                shakespeareTranslationsApiClient,
                                requiresYodaTranslationPolicy);

                sut.getTranslatedPokemon("Alessandro");

                Mockito.verify(pokemonApiClient).getPokemon("Alessandro");
        }

        @Test
        void whenPokemonIsNotFoundThrowsPokemonNotFoundException()
                        throws PokemonNotFoundException, PokemonServiceException {
                Mockito.when(pokemonApiClient.getPokemon(anyString()))
                                .thenThrow(new PokemonNotFoundException("Simulating a not existing pokemon"));

                var sut = new PokemonService(pokemonApiClient, yodaTranslationsApiClient,
                                shakespeareTranslationsApiClient,
                                requiresYodaTranslationPolicy);

                assertThrows(PokemonNotFoundException.class, () -> sut.getTranslatedPokemon("anyname"));
        }

        @Test
        void whenPolicyReturnsTrueAskForYodaTranslation()
                        throws PokemonNotFoundException, PokemonServiceException {
                Mockito.when(pokemonApiClient.getPokemon(anyString()))
                                .thenReturn(new Pokemon("Alessandro", "Software Engineer", "cave", true));
                Mockito.when(requiresYodaTranslationPolicy.test(Mockito.any(Pokemon.class))).thenReturn(true);

                var sut = new PokemonService(pokemonApiClient, yodaTranslationsApiClient,
                                shakespeareTranslationsApiClient,
                                requiresYodaTranslationPolicy);

                sut.getTranslatedPokemon("any");

                Mockito.verify(yodaTranslationsApiClient).getTranslation("Software Engineer");
                Mockito.verify(shakespeareTranslationsApiClient, times(0)).getTranslation("Software Engineer");
        }

        @Test
        void whenPolicyReturnsFalseAskForShakespeareTranslation()
                        throws PokemonNotFoundException, PokemonServiceException {
                Mockito.when(pokemonApiClient.getPokemon(anyString()))
                                .thenReturn(new Pokemon("Alessandro", "Software Engineer", "cave", true));
                Mockito.when(requiresYodaTranslationPolicy.test(Mockito.any(Pokemon.class))).thenReturn(false);

                var sut = new PokemonService(pokemonApiClient, yodaTranslationsApiClient,
                                shakespeareTranslationsApiClient,
                                requiresYodaTranslationPolicy);

                sut.getTranslatedPokemon("any");

                Mockito.verify(yodaTranslationsApiClient, times(0)).getTranslation("Software Engineer");
                Mockito.verify(shakespeareTranslationsApiClient).getTranslation("Software Engineer");
        }
}

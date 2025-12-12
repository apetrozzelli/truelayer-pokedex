package me.alessandropetrozzelli.truelayer.pokedex.service;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import me.alessandropetrozzelli.truelayer.pokedex.model.Pokemon;

public class DefaultYodaTranslationPolicyTest {

    @Test
    void whenIsLegendaryReturnsTrue() {
        var defaultPolicy = new DefaultYodaTranslationPolicy();

        var legendaryPokemon = new Pokemon("Alessandro", "Software Engineer", "seaside", true);
        assertTrue(defaultPolicy.test(legendaryPokemon));
    }

    @Test
    void whenHabitatIsCaveReturnsTrue() {
        var defaultPolicy = new DefaultYodaTranslationPolicy();

        var legendaryPokemon = new Pokemon("Alessandro", "Software Engineer", "cave", false);
        assertTrue(defaultPolicy.test(legendaryPokemon));
    }

    @Test
    void whenHabitatIsCaveMixedCaseReturnsTrue() {
        var defaultPolicy = new DefaultYodaTranslationPolicy();

        var legendaryPokemon = new Pokemon("Alessandro", "Software Engineer", "cAvE", false);
        assertTrue(defaultPolicy.test(legendaryPokemon));
    }

    @Test
    void whenLegendaryStatusIsNotDefinedReturnsFalse() {
        var defaultPolicy = new DefaultYodaTranslationPolicy();

        var legendaryPokemon = new Pokemon("Alessandro", "Software Engineer", "seaside", null);
        assertFalse(defaultPolicy.test(legendaryPokemon));
    }
}

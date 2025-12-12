package me.alessandropetrozzelli.truelayer.pokedex.service;

import java.util.function.Predicate;

import me.alessandropetrozzelli.truelayer.pokedex.model.Pokemon;

public class DefaultYodaTranslationPolicy implements Predicate<Pokemon> {

    /**
     * Determines if a Pokemon should have the Yoda translation policy applied.
     * 
     * Returns true if the Pokemon either resides in a cave habitat
     * (case-insensitive) or is classified as a legendary Pokemon.
     * 
     * @param p the Pokemon to evaluate
     * @return true if the Pokemon meets the Yoda translation criteria, false
     *         otherwise
     */
    @Override
    public boolean test(Pokemon p) {
        return "cave".equals(p.getHabitat().toLowerCase())
                || Boolean.TRUE.equals(p.getIsLegendary());
    }
}
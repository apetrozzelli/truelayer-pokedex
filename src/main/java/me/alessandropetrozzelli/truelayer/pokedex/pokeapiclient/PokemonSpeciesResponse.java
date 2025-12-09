package me.alessandropetrozzelli.truelayer.pokedex.pokeapiclient;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Represents the response from the Pokemon Species API endpoint.
 * The API provides detailed information about a Pokemon species but this class only includes a few attributes:
 * name, habitat, legendary status and flavor-text.
 */
public class PokemonSpeciesResponse {
    
    private String name;
    
    @JsonProperty("flavor_text_entries")
    private List<PokemonFlavorTextEntry> flavorTextEntries;
    
    private Habitat habitat;
    
    @JsonProperty("is_legendary")
    private Boolean isLegendary;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<PokemonFlavorTextEntry> getFlavorTextEntries() {
        return flavorTextEntries;
    }

    public void setFlavorTextEntries(List<PokemonFlavorTextEntry> flavorTextEntries) {
        this.flavorTextEntries = flavorTextEntries;
    }

    public Habitat getHabitat() {
        return habitat;
    }

    public void setHabitat(Habitat habitat) {
        this.habitat = habitat;
    }

    public Boolean getIsLegendary() {
        return isLegendary;
    }

    public void setIsLegendary(Boolean isLegendary) {
        this.isLegendary = isLegendary;
    }

    /**
     * Habitat information for the Pokemon.
     */
    public static class Habitat {
        private String name;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }
}

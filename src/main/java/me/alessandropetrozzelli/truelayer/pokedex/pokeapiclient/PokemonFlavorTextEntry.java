package me.alessandropetrozzelli.truelayer.pokedex.pokeapiclient;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Represents a flavor text entry from the Pokemon species API response.
 * Flavor text is the description/Pokedex entry for a Pokemon.
 */
public class PokemonFlavorTextEntry {
    
    @JsonProperty("flavor_text")
    private String flavorText;
    
    @JsonProperty("language")
    private Language language;
    
    @JsonProperty("version")
    private Version version;

    public String getFlavorText() {
        return flavorText;
    }

    public void setFlavorText(String flavorText) {
        this.flavorText = flavorText;
    }

    public Language getLanguage() {
        return language;
    }

    public void setLanguage(Language language) {
        this.language = language;
    }

    public Version getVersion() {
        return version;
    }

    public void setVersion(Version version) {
        this.version = version;
    }

    /**
     * Language information for the flavor text.
     */
    public static class Language {
        private String name;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

    /**
     * Version information for the flavor text.
     */
    public static class Version {
        private String name;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }
}

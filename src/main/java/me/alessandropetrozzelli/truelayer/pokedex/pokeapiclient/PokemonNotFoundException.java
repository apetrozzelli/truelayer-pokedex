package me.alessandropetrozzelli.truelayer.pokedex.pokeapiclient;

/**
 * Exception thrown when a Pokemon is not found.
 */
public class PokemonNotFoundException extends Exception {
    public PokemonNotFoundException(String message) {
        super(message);
    }
    
    public PokemonNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
package me.alessandropetrozzelli.truelayer.pokedex.pokeapiclient;

/**
 * Custom exception for Pokemon-specific service errors.
 */
public class PokemonServiceException extends Exception {
    public PokemonServiceException(String message) {
        super(message);
    }
    
    public PokemonServiceException(String message, Throwable cause) {
        super(message, cause);
    }
}
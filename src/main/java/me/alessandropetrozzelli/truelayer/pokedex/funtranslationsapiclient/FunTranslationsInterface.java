package me.alessandropetrozzelli.truelayer.pokedex.funtranslationsapiclient;

import java.util.Optional;

/**
 * Interface for interacting with the Fun Translations API.
 * Provides methods to translate text using fun and creative translation styles.
 */
public interface FunTranslationsInterface {

    /**
     * Retrieves a fun translation of the provided text.
     *
     * @param text the text to be translated
     * @return the translated text in a fun translation style or an empty Optional
     *         if translation fails
     */
    Optional<String> getTranslation(String text);

}
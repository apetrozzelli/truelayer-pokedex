package me.alessandropetrozzelli.truelayer.pokedex.funtranslationsapiclient;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * Spring component that provides API client functionality for the Shakespeare
 * translation service.
 * 
 * This client extends {@link FunTranslationsApiClient} and is specifically
 * configured
 * to interact with the Fun Translations API using the Shakespeare translation
 * language
 * option.
 * 
 * The class is automatically registered as a Spring bean and can be injected
 * into other
 * components that require Shakespeare translation capabilities.
 * 
 * @see FunTranslationsApiClient
 * @see SupportedTranslationLanguages#SHAKESPEARE
 */
@Component
public class ShakespeareTranslationsApiClient extends FunTranslationsApiClient {
    public ShakespeareTranslationsApiClient(WebClient webClient) {
        super(webClient, SupportedTranslationLanguages.SHAKESPEARE);
    }
}
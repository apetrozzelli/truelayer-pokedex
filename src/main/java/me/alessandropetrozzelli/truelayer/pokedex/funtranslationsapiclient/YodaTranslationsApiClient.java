package me.alessandropetrozzelli.truelayer.pokedex.funtranslationsapiclient;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * Spring component that provides API client functionality for the Yoda
 * translation service.
 * 
 * This client extends {@link FunTranslationsApiClient} and is specifically
 * configured
 * to interact with the Fun Translations API using the Yoda translation language
 * option.
 * 
 * The class is automatically registered as a Spring bean and can be injected
 * into other
 * components that require Yoda translation capabilities.
 * 
 * @see FunTranslationsApiClient
 * @see SupportedTranslationLanguages#YODA
 */
@Component
public class YodaTranslationsApiClient extends FunTranslationsApiClient {
    public YodaTranslationsApiClient(WebClient webClient) {
        super(webClient, SupportedTranslationLanguages.YODA);
    }
}
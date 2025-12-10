package me.alessandropetrozzelli.truelayer.pokedex.funtranslationsapiclient;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class ShakespeareTranslationsApiClient extends FunTranslationsApiClient {
    public ShakespeareTranslationsApiClient(WebClient webClient) {
        super(webClient, SupportedTranslationLanguages.SHAKESPEARE);
    }
}
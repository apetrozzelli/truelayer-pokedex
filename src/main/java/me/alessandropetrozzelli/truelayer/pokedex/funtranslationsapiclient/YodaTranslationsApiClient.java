package me.alessandropetrozzelli.truelayer.pokedex.funtranslationsapiclient;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class YodaTranslationsApiClient extends FunTranslationsApiClient {
    public YodaTranslationsApiClient(WebClient webClient) {
        super(webClient, SupportedTranslationLanguages.YODA);
    }
}
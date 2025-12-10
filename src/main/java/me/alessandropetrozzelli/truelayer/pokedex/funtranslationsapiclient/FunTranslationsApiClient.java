package me.alessandropetrozzelli.truelayer.pokedex.funtranslationsapiclient;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * Component responsible for translating english text to either Shakespeare or Yoda.
 * 
 * This component handles all interactions with the FunTranslations API endpoints.
  */
abstract class FunTranslationsApiClient implements FunTranslationsInterface {

    private static final String FUNTRANSLATIONS_BASE_URL = "https://api.funtranslations.com/translate";

    private static final Logger logger = LoggerFactory.getLogger(FunTranslationsApiClient.class);

    private final WebClient webClient;
    private final SupportedTranslationLanguages translationType;

    protected enum SupportedTranslationLanguages {
        SHAKESPEARE,
        YODA
    }

    protected FunTranslationsApiClient(WebClient webClient, final SupportedTranslationLanguages translationType) {
        this.webClient = webClient;
        this.translationType = translationType;
    }

    @Override
    public Optional<String> getTranslation(final String text) {
        try {
            logger.debug("Translating text: {}", text);

            final String translationURL = FUNTRANSLATIONS_BASE_URL + "/" + translationType.toString().toLowerCase();

            final FunTranslationsResponse translationResponse = webClient.post()
                    .uri(translationURL)
                    .bodyValue(text)
                    .retrieve()
                    .bodyToMono(FunTranslationsResponse.class)
                    .block();

            final Optional<String> maybeTranslatedText = Optional.ofNullable(translationResponse)
                    .flatMap(FunTranslationsResponse::getContents)
                    .flatMap(FunTranslationsResponse.Contents::getTranslated);

            logger.debug("Returning translation: {}", maybeTranslatedText.orElse("NOT TRANSLATED"));

            return maybeTranslatedText;

        } catch (Exception e) {
            return Optional.empty();
        }
    }

}

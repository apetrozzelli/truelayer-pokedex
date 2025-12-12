package me.alessandropetrozzelli.truelayer.pokedex.funtranslationsapiclient;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * Component responsible for translating english text to either Shakespeare or
 * Yoda.
 * 
 * This component handles all interactions with the FunTranslations API
 * endpoints.
 */
class FunTranslationsApiClient implements FunTranslationsInterface {

    private static final String FUNTRANSLATIONS_BASE_URL = "https://api.funtranslations.com/translate/%s.json";

    private static final Logger logger = LoggerFactory.getLogger(FunTranslationsApiClient.class);

    private final WebClient webClient;
    private final SupportedTranslationLanguages translationType;
    private final String translationURL;

    protected enum SupportedTranslationLanguages {
        SHAKESPEARE,
        YODA
    }

    protected FunTranslationsApiClient(WebClient webClient, final SupportedTranslationLanguages translationType) {
        this.webClient = webClient;
        this.translationType = translationType;
        this.translationURL = String.format(FUNTRANSLATIONS_BASE_URL, translationType.toString().toLowerCase());
    }

    @Override
    public Optional<String> getTranslation(final String text) {
        try {
            logger.debug("Translating text to {}: {}", translationType, text);

            var map = new LinkedMultiValueMap<String, String>();
            map.add("text", text);

            final FunTranslationsResponse translationResponse = webClient.post()
                    .uri(translationURL)
                    .body(BodyInserters.fromMultipartData(map))
                    .retrieve()
                    .bodyToMono(FunTranslationsResponse.class)
                    .block();

            final Optional<String> maybeTranslatedText = getTranslatedTextWhenSuccessfull(translationResponse);

            logger.debug("Succesfully translated text to {}: {}", translationType,
                    maybeTranslatedText.orElse("NOT TRANSLATED"));

            return maybeTranslatedText;

        } catch (Exception e) {
            logger.error("Error translating text to {}, returning untranslated text, reason: {}", translationType,
                    e.getMessage());
            return Optional.empty();
        }
    }

    Optional<String> getTranslatedTextWhenSuccessfull(final FunTranslationsResponse translationResponse) {
        final Optional<String> maybeTranslatedText = Optional.ofNullable(translationResponse)
                .filter((r) -> r.getSuccess().isPresent())
                .filter((r) -> r.getSuccess().get().getTotal().isPresent())
                .filter((r) -> r.getSuccess().get().getTotal().get() == 1)
                .flatMap(FunTranslationsResponse::getContents)
                .flatMap(FunTranslationsResponse.Contents::getTranslated);
        return maybeTranslatedText;
    }

}

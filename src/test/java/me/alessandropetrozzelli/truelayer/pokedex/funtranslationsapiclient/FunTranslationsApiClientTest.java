package me.alessandropetrozzelli.truelayer.pokedex.funtranslationsapiclient;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.web.reactive.function.client.WebClient;

import me.alessandropetrozzelli.truelayer.pokedex.funtranslationsapiclient.FunTranslationsApiClient.SupportedTranslationLanguages;

public class FunTranslationsApiClientTest {

    @Mock
    private WebClient webClient;

    @Test
    void testWhenEmptyResponse() {
        var sut = new FunTranslationsApiClient(null, SupportedTranslationLanguages.YODA);
        FunTranslationsResponse response = new FunTranslationsResponse();

        Optional<String> translatedText = sut.getTranslatedTextWhenSuccessfull(response);

        assertTrue(translatedText.isEmpty());
    }

    @Test
    void testWhenResponseContainsEmptySuccess() {
        var sut = new FunTranslationsApiClient(null, SupportedTranslationLanguages.YODA);
        FunTranslationsResponse response = new FunTranslationsResponse();

        Optional<String> translatedText = sut.getTranslatedTextWhenSuccessfull(response);

        assertTrue(translatedText.isEmpty());
    }

    @Test
    void testWhenResponseSuccessContainsEmptyTotal() {
        var sut = new FunTranslationsApiClient(null, SupportedTranslationLanguages.YODA);
        FunTranslationsResponse response = new FunTranslationsResponse();
        response.setSuccess(new FunTranslationsResponse.Success());

        Optional<String> translatedText = sut.getTranslatedTextWhenSuccessfull(response);

        assertTrue(translatedText.isEmpty());
    }

    @Test
    void testWhenContentIsNotAvailableResponseSuccessTotalIsNotRelevant() {
        var sut = new FunTranslationsApiClient(null, SupportedTranslationLanguages.YODA);
        FunTranslationsResponse response = new FunTranslationsResponse();

        var success = new FunTranslationsResponse.Success();
        response.setSuccess(success);

        success.setTotal(-1);
        Optional<String> translatedText = sut.getTranslatedTextWhenSuccessfull(response);
        assertTrue(translatedText.isEmpty());

        success.setTotal(0);
        translatedText = sut.getTranslatedTextWhenSuccessfull(response);
        assertTrue(translatedText.isEmpty());

        success.setTotal(1);
        translatedText = sut.getTranslatedTextWhenSuccessfull(response);
        assertTrue(translatedText.isEmpty());

        success.setTotal(2);
        translatedText = sut.getTranslatedTextWhenSuccessfull(response);
        assertTrue(translatedText.isEmpty());
    }

    @Test
    void testWhenResponseSuccessTotalIsExactlyOneAndContentIsAvailable() {
        var sut = new FunTranslationsApiClient(null, SupportedTranslationLanguages.YODA);
        FunTranslationsResponse response = new FunTranslationsResponse();
        var contents = new FunTranslationsResponse.Contents();
        response.setContents(contents);
        contents.setTranslated("translated text");

        var success = new FunTranslationsResponse.Success();
        response.setSuccess(success);

        success.setTotal(-1);
        Optional<String> translatedText = sut.getTranslatedTextWhenSuccessfull(response);
        assertTrue(translatedText.isEmpty());

        success.setTotal(0);
        translatedText = sut.getTranslatedTextWhenSuccessfull(response);
        assertTrue(translatedText.isEmpty());

        success.setTotal(1);
        translatedText = sut.getTranslatedTextWhenSuccessfull(response);
        assertTrue(translatedText.isPresent());

        success.setTotal(2);
        translatedText = sut.getTranslatedTextWhenSuccessfull(response);
        assertTrue(translatedText.isEmpty());
    }
}

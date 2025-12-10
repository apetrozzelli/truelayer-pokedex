package me.alessandropetrozzelli.truelayer.pokedex.funtranslationsapiclient;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Optional;

/**
 * Represents the response from the Fun Translations API endpoint.
 */
public class FunTranslationsResponse {

    @JsonProperty("success")
    private Success success;

    @JsonProperty("contents")
    private Contents contents;

    @JsonProperty("error")
    private ErrorInfo error;

    public Optional<Success> getSuccess() {
        return Optional.of(success);
    }

    public void setSuccess(Success success) {
        this.success = success;
    }

    public Optional<Contents> getContents() {
        return Optional.of(contents);
    }

    public void setContents(Contents contents) {
        this.contents = contents;
    }

    public Optional<ErrorInfo> getError() {
        return Optional.of(error);
    }

    public void setError(ErrorInfo error) {
        this.error = error;
    }

    /**
     * Represents the success object in the API response.
     */
    public static class Success {
        @JsonProperty("total")
        private Integer total;

        public Integer getTotal() {
            return total;
        }

        public void setTotal(Integer total) {
            this.total = total;
        }
    }

    /**
     * Represents the contents object containing the translation results.
     */
    public class Contents {
        @JsonProperty("translated")
        private String translated;

        @JsonProperty("text")
        private String text;

        @JsonProperty("translation")
        private String translation;

        public Optional<String> getTranslated() {
            return Optional.ofNullable(translated);
        }

        public void setTranslated(String translated) {
            this.translated = translated;
        }

        public Optional<String> getText() {
            return Optional.ofNullable(text);
        }

        public void setText(String text) {
            this.text = text;
        }

        public Optional<String> getTranslation() {
            return Optional.ofNullable(translation);
        }

        public void setTranslation(String translation) {
            this.translation = translation;
        }
    }

    /**
     * Represents error information in the API response.
     * This is included when the API call encounters an error.
     */
    public static class ErrorInfo {
        @JsonProperty("code")
        private Integer code;

        @JsonProperty("message")
        private String message;

        public Integer getCode() {
            return code;
        }

        public void setCode(Integer code) {
            this.code = code;
        }

        public Optional<String> getMessage() {
            return Optional.ofNullable(message);
        }

        public void setMessage(String message) {
            this.message = message;
        }
    }
}

package me.alessandropetrozzelli.truelayer.pokedex.config;

import java.util.function.Predicate;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

import me.alessandropetrozzelli.truelayer.pokedex.model.Pokemon;

/**
 * Configuration for WebClient bean.
 */
@Configuration
public class WebClientConfig {

    @Bean
    public WebClient webClient() {
        return WebClient.create();
    }

    @Bean
    public Predicate<Pokemon> requiresYodaTranslationPolicy() {
        return (p) -> "cave".equals(p.getHabitat().toLowerCase())
                || p.getIsLegendary();
    }

}

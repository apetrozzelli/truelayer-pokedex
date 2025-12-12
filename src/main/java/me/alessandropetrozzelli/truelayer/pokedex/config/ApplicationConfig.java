package me.alessandropetrozzelli.truelayer.pokedex.config;

import java.util.function.Predicate;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import me.alessandropetrozzelli.truelayer.pokedex.model.Pokemon;
import me.alessandropetrozzelli.truelayer.pokedex.service.DefaultYodaTranslationPolicy;

/**
 * General configuration for the application.
 */
@Configuration
public class ApplicationConfig {

    @Bean
    public Predicate<Pokemon> requiresYodaTranslationPolicy() {
        return new DefaultYodaTranslationPolicy();
    }

}

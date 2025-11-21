package com.ufv.pokemon.service;

import com.ufv.pokemon.model.PokemonFrontendModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Service
public class PokemonApiService {

    private static final Logger logger = LoggerFactory.getLogger(PokemonApiService.class);

    private final RestTemplate restTemplate;
    private final String apiBaseUrl;

    public PokemonApiService(RestTemplateBuilder restTemplateBuilder,
                             @Value("${pokemon.api.url:http://localhost:8081/api/pokemon}") String apiBaseUrl) {

        this.restTemplate = restTemplateBuilder
                .setConnectTimeout(Duration.ofSeconds(3))   // warning, pero compila
                .setReadTimeout(Duration.ofSeconds(5))
                .build();

        this.apiBaseUrl = apiBaseUrl;
    }

    public List<PokemonFrontendModel> getAllPokemon() {
        try {
            ResponseEntity<PokemonFrontendModel[]> response =
                    restTemplate.getForEntity(apiBaseUrl, PokemonFrontendModel[].class);

            PokemonFrontendModel[] body = response.getBody();
            return body != null ? Arrays.asList(body) : Collections.emptyList();

        } catch (Exception e) {
            logger.error("Error al recuperar todos los Pokémon desde {}", apiBaseUrl, e);
            return Collections.emptyList();
        }
    }

    public PokemonFrontendModel getPokemonById(Long id) {
        try {
            return restTemplate.getForObject(apiBaseUrl + "/" + id, PokemonFrontendModel.class);
        } catch (Exception e) {
            logger.warn("No se pudo recuperar el Pokémon con id {}", id, e);
            return null;
        }
    }
}

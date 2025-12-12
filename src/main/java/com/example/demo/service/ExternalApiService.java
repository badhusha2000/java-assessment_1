package com.example.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class ExternalApiService {

    private final WebClient webClient;

    public ExternalApiService(WebClient.Builder builder) {
        this.webClient = builder.build();
    }

    public Mono<String> fetchGoogleHomepage() {
        return webClient
                .get()
                .uri("https://www.google.com")
                .retrieve()
                .bodyToMono(String.class);
    }
}


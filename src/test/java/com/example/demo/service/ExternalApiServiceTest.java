package com.example.demo.service;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.reactive.function.client.ClientResponse;
import org.springframework.web.reactive.function.client.ExchangeFunction;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import static org.assertj.core.api.Assertions.assertThat;

class ExternalApiServiceTest {

    @Test
    void shouldReturnBodyFromExternalApi() {
        ExchangeFunction exchangeFunction = request -> Mono.just(
                ClientResponse.create(HttpStatus.OK)
                        .body("hello")
                        .build()
        );

        WebClient.Builder builder = WebClient.builder().exchangeFunction(exchangeFunction);
        ExternalApiService service = new ExternalApiService(builder);

        String body = service.fetchGoogleHomepage().block();

        assertThat(body).isEqualTo("hello");
    }
}


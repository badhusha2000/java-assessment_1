package com.example.demo.config;

import com.example.demo.exception.ExternalApiException;
import com.example.demo.exception.ResourceNotFoundException;
import feign.Response;
import feign.codec.ErrorDecoder;

public class JsonPlaceholderErrorDecoder implements ErrorDecoder {

    @Override
    public Exception decode(String methodKey, Response response) {
        switch (response.status()) {
            case 404:
                return new ResourceNotFoundException("Resource not found in external API");
            case 400:
                return new ExternalApiException("Bad Request to external API");
            default:
                if (response.status() >= 500) {
                    return new ExternalApiException("External API Unavailable");
                }
                return new ExternalApiException("Unknown External API Error: " + response.status());
        }
    }
}

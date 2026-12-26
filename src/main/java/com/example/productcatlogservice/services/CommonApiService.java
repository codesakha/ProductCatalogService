package com.example.productcatlogservice.services;
import java.net.URI;
import java.util.Map;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class CommonApiService {

    @LoadBalanced
    private final WebClient webClient;

    public CommonApiService(WebClient webClient) {
        this.webClient = webClient;
    }

    public <T> Mono<T> callApi(
            String url,
            HttpMethod method,
            Object requestBody,
            Map<String, String> headers,
            Class<T> responseType) {

        WebClient.RequestBodySpec request = webClient
                .method(method)
                .uri(URI.create(url))
                .headers(httpHeaders -> {
                    if (headers != null) {
                        headers.forEach(httpHeaders::set);
                    }
                });

        WebClient.ResponseSpec response;

        if (requestBody != null) {
            response = request.bodyValue(requestBody).retrieve();
        } else {
            response = request.retrieve();
        }

        return response.bodyToMono(responseType);
    }

    // Generic response support for List, Map and other
    // parameterized response types.
    public <T> Mono<T> callApi(
            String url,
            HttpMethod method,
            Object requestBody,
            Map<String, String> headers,
            ParameterizedTypeReference<T> responseType) {

        WebClient.RequestBodySpec request = webClient
                .method(method)
                .uri(URI.create(url))
                .headers(httpHeaders -> {
                    if (headers != null) {
                        headers.forEach(httpHeaders::set);
                    }
                });

        WebClient.ResponseSpec response;

        if (requestBody != null) {
            response = request.bodyValue(requestBody).retrieve();
        } else {
            response = request.retrieve();
        }

        return response.bodyToMono(responseType);
    }

    public <T> Mono<ResponseEntity<T>> callApiWithResponse(
            String url,
            HttpMethod method,
            Object requestBody,
            Map<String, String> headers,
            Class<T> responseType) {

        return webClient.method(method)
                .uri(url)
                .headers(httpHeaders -> {
                    if (headers != null) {
                        headers.forEach(httpHeaders::set);
                    }
                })
                .body(requestBody != null
                        ? org.springframework.web.reactive.function.BodyInserters.fromValue(requestBody)
                        : org.springframework.web.reactive.function.BodyInserters.empty())
                .exchangeToMono(response -> {
                    HttpStatusCode status = response.statusCode();

                    HttpHeaders responseHeaders = response.headers().asHttpHeaders();

                    return response.toEntity(responseType);
                });
    }
}

package com.pe.bcp.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClient.Builder;

import com.bcp.model.CurrencyApiResponse;

import reactor.core.publisher.Mono;

@Service
public class CurrencyConversionService {

	private final WebClient webClient;

	// Endpoint real de Fixer a través de API Layer
	private static final String BASE_URL = "https://api.apilayer.com/fixer";

	// API Key para apilayer (configurable en application.properties)
	@Value("${fixer.api.key:}")
	private String apiKey;

	public CurrencyConversionService(Builder webClientBuilder) {
		this.webClient = webClientBuilder.baseUrl(BASE_URL).build();
	}

	/**
	 * Llama de forma reactiva al endpoint fixer y devuelve TODO el JSON de respuesta:
	 * {
	 *   "success": true,
	 *   "timestamp": ...,
	 *   "base": "...",
	 *   "date": "...",
	 *   "rates": { ... }
	 * }
	 */
	public Mono<CurrencyApiResponse> getLatestRates(String base, String symbols) {
		return webClient.get()
				.uri(uriBuilder -> uriBuilder
						.path("/latest")
						.queryParam("base", base)
						.queryParam("symbols", symbols)
						.build())
				.headers(headers -> {
					// Si configuraste fixer.api.key, se envía en el header "apiKey"
					if (apiKey != null && !apiKey.isBlank()) {
						headers.set("apiKey", apiKey);
					}
				})
				.retrieve()
				.bodyToMono(CurrencyApiResponse.class);
	}

}

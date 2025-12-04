package com.pe.bcp.application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.reactive.function.client.WebClient;

@SpringBootApplication(scanBasePackages = { "com.pe.bcp", "com.bcp" })
public class PrjBcpTest2Application {

	public static void main(String[] args) {
		SpringApplication.run(PrjBcpTest2Application.class, args);
	}

	/**
	 * Bean de WebClient.Builder necesario para inyectarlo en CurrencyConversionService.
	 */
	@Bean
	public WebClient.Builder webClientBuilder() {
		return WebClient.builder();
	}
}

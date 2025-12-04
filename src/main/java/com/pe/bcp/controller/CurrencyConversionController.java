package com.pe.bcp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bcp.model.CurrencyApiResponse;
import com.pe.bcp.service.CurrencyConversionService;

import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/fixer")
public class CurrencyConversionController {

	private final CurrencyConversionService currencyConversionService;

	public CurrencyConversionController(CurrencyConversionService currencyConversionService) {
		this.currencyConversionService = currencyConversionService;
	}

	/**
	 * Endpoint reactivo que consume el API real de Fixer (API Layer):
	 * https://api.apilayer.com/fixer/latest?base={base}&symbols={symbols}
	 *
	 * Ejemplo de uso:
	 * GET /api/currency/latest?base=USD&symbols=EUR,PEN
	 *
	 * La respuesta es el mismo JSON completo que devuelve Fixer.
	 */
	@GetMapping("/latest")
	public Mono<CurrencyApiResponse> getLatest(
			@RequestParam String base,
			@RequestParam("symbols") java.util.List<String> symbols) {
		
		// Unimos los símbolos sin espacios, p.ej. ["EUR","PEN"] -> "EUR,PEN"
		String symbolsParam = String.join(",", symbols);
		
		return currencyConversionService.getLatestRates(base, symbolsParam);
	}
}


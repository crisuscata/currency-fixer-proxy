package com.bcp.model;

import java.util.Map;

public class CurrencyApiResponse {

	private boolean success;
	private long timestamp;
	private String base;
	private String date;

	// "rates" es un mapa dinámico: clave = código de moneda (PEN, EUR, etc.)
	private Map<String, Double> rates;

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public long getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(long timestamp) {
		this.timestamp = timestamp;
	}

	public String getBase() {
		return base;
	}

	public void setBase(String base) {
		this.base = base;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public Map<String, Double> getRates() {
		return rates;
	}

	public void setRates(Map<String, Double> rates) {
		this.rates = rates;
	}
}



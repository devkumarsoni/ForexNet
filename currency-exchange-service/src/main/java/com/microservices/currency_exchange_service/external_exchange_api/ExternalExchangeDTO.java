package com.microservices.currency_exchange_service.external_exchange_api;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

public class ExternalExchangeDTO {
	
	private double amount;
	private String base;
	private LocalDate date;
	private Map<String, BigDecimal> rates;
	
	public ExternalExchangeDTO() {};
	
	public ExternalExchangeDTO(double amount, String base, LocalDate date, Map<String, BigDecimal> rates) {
		super();
		this.amount = amount;
		this.base = base;
		this.date = date;
		this.rates = rates;
	}
	
	public double getAmount() {
		return amount;
	}
	
	public void setAmount(double amount) {
		this.amount = amount;
	}
	
	public String getBase() {
		return base;
	}
	
	public void setBase(String base) {
		this.base = base;
	}
	
	public LocalDate getDate() {
		return date;
	}
	
	public void setDate(LocalDate date) {
		this.date = date;
	}
	
	public Map<String, BigDecimal> getRates() {
		return rates;
	}
	
	public void setRates(Map<String, BigDecimal> rates) {
		this.rates = rates;
	}

}

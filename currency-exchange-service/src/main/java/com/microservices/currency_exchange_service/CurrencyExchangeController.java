package com.microservices.currency_exchange_service;

import java.math.BigDecimal;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.microservices.currency_exchange_service.external_exchange_api.ApiExchangeProxy;
import com.microservices.currency_exchange_service.external_exchange_api.ExternalExchangeDTO;

import io.github.resilience4j.retry.annotation.Retry;

@RestController
public class CurrencyExchangeController {
	
	@Autowired
	private ApiExchangeProxy proxy;
	
	@Autowired
	private Environment environment;
	
	@Autowired
	private CurrencyExchangeRepository repository;
	
//	@GetMapping(path = "/currency-exchange/from/{from}/to/{to}")
//	public CurrencyExchange retrieveCurrencyExchangeValue (
//			@PathVariable String from,
//			@PathVariable String to) {
//		
////		CurrencyExchange currencyExchange = new CurrencyExchange(1000L, from, to, BigDecimal.valueOf(50));
//		CurrencyExchange currencyExchange = repository.findByFromAndTo(from, to);
//		
//		if(currencyExchange == null) {
//			throw new RuntimeException("Invalid From And To Params Passed");
//		}
//		String port = environment.getProperty("local.server.port");
//		
//		currencyExchange.setEnvironment(port);
//		return currencyExchange;
//	}
	
	@GetMapping(path = "/currency-exchange/from/{from}/to/{to}")
	public CurrencyExchange retrieveCurrencyExchangeValueFromExternalApi (
			@PathVariable String from,
			@PathVariable String to) {
		

		ExternalExchangeDTO dto = proxy.getExchangeResponse(from, to);
		
		CurrencyExchange exchange = new CurrencyExchange(new Random().nextLong(1000,  2000), from, to, dto.getRates().get(to));
		String port = environment.getProperty("local.server.port");
		exchange.setEnvironment(port);
		
		
		return exchange;
	}
	
}

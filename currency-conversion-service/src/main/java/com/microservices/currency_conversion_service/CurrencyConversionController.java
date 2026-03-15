package com.microservices.currency_conversion_service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import javax.print.attribute.HashAttributeSet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class CurrencyConversionController {
	
	@Autowired
	private CurrencyExchangeProxy proxy;
	
	@Autowired
	private RestTemplate restTemplate;
	
	@GetMapping(path = "/currency-conversion/from/{from}/to/{to}/quantity/{quantity}")
	public CurrencyConversion calculateCurrencyConversionValue(
			@PathVariable String from,
			@PathVariable String to,
			@PathVariable BigDecimal quantity ) {
		
		Map<String, String> uriMap = new HashMap<>();
		uriMap.put("from", from);
		uriMap.put("to", to);
		
		ResponseEntity<CurrencyConversion> response = restTemplate.getForEntity("http://localhost:8000/currency-exchange/from/{from}/to/{to}", CurrencyConversion.class, uriMap);
		CurrencyConversion conversion = response.getBody();
		
		return new CurrencyConversion(conversion.getId(), from, to, quantity, conversion.getConversionMultiple(), quantity.multiply(conversion.getConversionMultiple()), conversion.getEnvironment() + " rest template");
	}
	
	@GetMapping(path = "/currency-conversion-feign/from/{from}/to/{to}/quantity/{quantity}")
	public CurrencyConversion calculateCurrencyConversionValueFeign(
			@PathVariable String from,
			@PathVariable String to,
			@PathVariable BigDecimal quantity ) {
		
		CurrencyConversion conversion = proxy.retrieveCurrencyExchangeValue(from, to);
		
		return new CurrencyConversion(conversion.getId(), from, to, quantity, conversion.getConversionMultiple(), quantity.multiply(conversion.getConversionMultiple()), conversion.getEnvironment() + " feign");
	}

}

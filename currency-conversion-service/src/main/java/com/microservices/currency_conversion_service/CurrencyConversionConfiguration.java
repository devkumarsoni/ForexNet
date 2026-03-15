package com.microservices.currency_conversion_service;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class CurrencyConversionConfiguration {
	
	
	@Bean
	public RestTemplate restTemplate() {
		return new RestTemplate();
	}

}

package com.microservices.currency_exchange_service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.env.Environment;

import com.microservices.currency_exchange_service.external_exchange_api.ApiExchangeProxy;
import com.microservices.currency_exchange_service.external_exchange_api.ExternalExchangeDTO;

@SpringBootTest
class CurrencyExchangeServiceApplicationTests {
	
	@Mock
	private ApiExchangeProxy proxy;
	
	@Mock
	private Environment environment;
	
	@InjectMocks
	private CurrencyExchangeController controller;
	
	@Test
	void testRetrieveCurrencyExchangeValueFromExternalApi() {
		
		String from = "USD";
		String to = "INR";
		
		ExternalExchangeDTO dto = new ExternalExchangeDTO();
		dto.setBase(from);
		dto.setDate(LocalDate.now());
		
		Map<String, BigDecimal> rates = new HashMap<>();
		rates.put(to, BigDecimal.valueOf(83.20));
		dto.setRates(rates);
		
		when(proxy.getExchangeResponse(from, to)).thenReturn(dto);
		when(environment.getProperty("local.server.port")).thenReturn("8000");
		
		CurrencyExchange result = controller.retrieveCurrencyExchangeValueFromExternalApi(from, to);
		
		assertNotNull(result);
		assertEquals(result.getFrom(), from);
		assertEquals(result.getTo(), to);
		assertEquals(result.getConversionMultiple(), BigDecimal.valueOf(83.20));
		assertEquals(result.getEnvironment(), "8000");
		
		
	}

}

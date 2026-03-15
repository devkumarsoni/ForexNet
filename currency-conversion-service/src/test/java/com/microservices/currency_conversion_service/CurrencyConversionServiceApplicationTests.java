package com.microservices.currency_conversion_service;

import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

public class CurrencyConversionServiceApplicationTests {

    @InjectMocks
    private CurrencyConversionController controller;

    @Mock
    private CurrencyExchangeProxy proxy;

    @Mock
    private RestTemplate restTemplate;

    private CurrencyConversion mockResponse;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);

        mockResponse = new CurrencyConversion(
            1001L, "USD", "INR",
            BigDecimal.ONE, new BigDecimal("75.0"),
            BigDecimal.ZERO, "mock-env"
        );
    }

    @Test
    public void testCalculateCurrencyConversionValue() {
        // Arrange
        Map<String, String> uriMap = new HashMap<>();
        uriMap.put("from", "USD");
        uriMap.put("to", "INR");
        String uri = "http://localhost:8000/currency-exchange/from/{from}/to/{to}";

        ResponseEntity<CurrencyConversion> responseEntity = new ResponseEntity<>(mockResponse, HttpStatus.OK);
        
        when(restTemplate.getForEntity(uri, CurrencyConversion.class, uriMap)).thenReturn(responseEntity);
        
        CurrencyConversion result = controller.calculateCurrencyConversionValue("USD", "INR", BigDecimal.valueOf(10));

        // Assert
        assertThat(result.getFrom()).isEqualTo("USD");
        assertThat(result.getTo()).isEqualTo("INR");
        assertThat(result.getQuantity()).isEqualTo(new BigDecimal("10"));
        assertThat(result.getTotalCalculatedAmount()).isEqualTo(new BigDecimal("750.0"));
        assertThat(result.getEnvironment()).contains("rest template");
    }

    @Test
    public void testCalculateCurrencyConversionValueFeign() {
        // Arrange
        when(proxy.retrieveCurrencyExchangeValue("USD", "INR")).thenReturn(mockResponse);

        // Act
        CurrencyConversion result = controller.calculateCurrencyConversionValueFeign("USD", "INR", new BigDecimal("10"));

        // Assert
        assertThat(result.getFrom()).isEqualTo("USD");
        assertThat(result.getTo()).isEqualTo("INR");
        assertThat(result.getQuantity()).isEqualTo(new BigDecimal("10"));
        assertThat(result.getTotalCalculatedAmount()).isEqualTo(new BigDecimal("750.0"));
        assertThat(result.getEnvironment()).contains("feign");
    }
}

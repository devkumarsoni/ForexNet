package com.microservices.currency_exchange_service.external_exchange_api;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "exchange-api", url = "https://api.frankfurter.app")
public interface ApiExchangeProxy {
	
	@GetMapping("/latest")
	public ExternalExchangeDTO getExchangeResponse(@RequestParam String from, @RequestParam String to);
	
	

}

package com.forexnet.tradeservice.proxy;

import com.forexnet.tradeservice.dto.CurrencyExchangeDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "currency-exchange", url = "http://localhost:8000")
public interface CurrencyExchangeProxy {

    @GetMapping(path = "/currency-exchange/from/{from}/to/{to}")
    public CurrencyExchangeDTO retrieveCurrencyExchangeValue (
            @PathVariable String from,
            @PathVariable String to);

}

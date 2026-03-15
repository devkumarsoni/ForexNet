package com.forexnet.tradeservice.controller;

import com.forexnet.tradeservice.dto.CurrencyExchangeDTO;
import com.forexnet.tradeservice.entities.Trade;
import com.forexnet.tradeservice.proxy.CurrencyExchangeProxy;
import com.forexnet.tradeservice.service.TradeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/trade")
public class TradeController {

    private final TradeService tradeService;
    private final CurrencyExchangeProxy currencyExchangeProxy;

    public TradeController(TradeService tradeService, CurrencyExchangeProxy currencyExchangeProxy) {
        this.tradeService = tradeService;
        this.currencyExchangeProxy = currencyExchangeProxy;
    }

    @GetMapping("/all-trades")
    public ResponseEntity<List<Trade>> getAllTrades() {
        return tradeService.getAllTrades();
    }

    @GetMapping("/register-trade/{trnId}")
    public ResponseEntity<Trade> getTradeById(@PathVariable String trnId) {
        return tradeService.getTradeById(trnId);
    }

    @DeleteMapping("/remove-trade/{trnId}")
    public ResponseEntity<Trade> deleteTradeById(@PathVariable String trnId) {
        return tradeService.deleteTradeById(trnId);
    }

    @PostMapping("/register-trade")
    public ResponseEntity<Trade> saveTrade(@RequestBody Trade trade) {
        CurrencyExchangeDTO dto = currencyExchangeProxy.retrieveCurrencyExchangeValue(trade.getFromCurrency(), trade.getToCurrency());

        trade.setTradeDate(new Date());
        trade.setCurrencyExchangeRate(dto.getConversionMultiple());
        trade.setCurrencyConversionValue(dto.getConversionMultiple().multiply(BigDecimal.valueOf(trade.getQuantity())));

        return tradeService.saveTrade(trade);
    }
}

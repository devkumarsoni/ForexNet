package com.forexnet.settlementservice.controllers;

import com.forexnet.settlementservice.entities.Settle;
import com.forexnet.settlementservice.entities.TradeSettlement;
import com.forexnet.settlementservice.proxy.TradeProxy;
import com.forexnet.settlementservice.services.TradeSettlementService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/settle")
public class SettlementController {

    private final TradeProxy tradeProxy;
    private final TradeSettlementService tradeService;

    public SettlementController(TradeProxy tradeProxy, TradeSettlementService tradeService) {
        this.tradeProxy = tradeProxy;
        this.tradeService = tradeService;
    }

    @PostMapping("/settle-trades")
    public ResponseEntity<TradeSettlement> settle (@RequestBody Settle settle) {

        if(settle.isSettled()) {
            List<TradeSettlement> tradeSettlement = tradeProxy.getAllTrades();
            return tradeService.saveAllTrades(tradeSettlement);
        }

        return ResponseEntity.ok().build();
    }

    @GetMapping("/get-all-settled-trades")
    public ResponseEntity<List<TradeSettlement>> getAllTrades() {
        return tradeService.getAllTradeSettlements();
    }

    @DeleteMapping("/delete-settlements")
    public ResponseEntity<TradeSettlement> deleteAllTrades() {
        tradeService.deleteAllTrades();
        return ResponseEntity.ok().build();
    }
}

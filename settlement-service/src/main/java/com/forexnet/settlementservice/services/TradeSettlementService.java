package com.forexnet.settlementservice.services;

import com.forexnet.settlementservice.entities.TradeSettlement;
import com.forexnet.settlementservice.repository.TradeSettlementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@Service
public class TradeSettlementService {

    @Autowired
    private TradeSettlementRepository tradeSettlementRepository;

    public ResponseEntity<TradeSettlement> saveAllTrades(List<TradeSettlement> tradeSettlements) {
        tradeSettlementRepository.saveAll(tradeSettlements);

        URI location = URI.create("http://localhost:8700/settle/settle-trades");
        return ResponseEntity.created(location).build();
    }

    public ResponseEntity<List<TradeSettlement>> getAllTradeSettlements() {
        List<TradeSettlement> tradeSettlements = tradeSettlementRepository.findAll();
        return ResponseEntity.ok(tradeSettlements);
    }

    public void deleteAllTrades() {
        tradeSettlementRepository.deleteAll();
    }
}

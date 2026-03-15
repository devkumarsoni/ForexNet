package com.forexnet.tradeservice.service;

import com.forexnet.tradeservice.entities.Trade;
import com.forexnet.tradeservice.repository.TradeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@Service
public class TradeService {

    private TradeRepository tradeRepository;

    public TradeService(TradeRepository tradeRepository) {
        this.tradeRepository = tradeRepository;
    }

    public ResponseEntity<List<Trade>> getAllTrades() {
        List<Trade> allTrades = tradeRepository.findAll();

        return ResponseEntity.ok(allTrades);
    }

    public ResponseEntity<Trade> getTradeById(String trn_id) {
        Optional<Trade> trade = tradeRepository.findById(trn_id);

        return ResponseEntity.ok(trade.orElse(null));
    }

    public ResponseEntity<Trade> deleteTradeById(String trnId) {
        if (!tradeRepository.existsById(trnId)) {
            return ResponseEntity.notFound().build();
        }

        tradeRepository.deleteById(trnId);
        return ResponseEntity.noContent().build();
    }

    public ResponseEntity<Trade> saveTrade(Trade trade) {
        Trade savedTrade = tradeRepository.save(trade);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{trn_id}")
                .buildAndExpand(trade.getTrnId())
                .toUri();

        return ResponseEntity.created(location).build();
    }
}

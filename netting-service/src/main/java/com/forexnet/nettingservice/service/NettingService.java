package com.forexnet.nettingservice.service;

import com.forexnet.nettingservice.dto.TradeSettlementDTO;
import com.forexnet.nettingservice.entity.CurrencyPair;
import com.forexnet.nettingservice.entity.NetTrades;
import com.forexnet.nettingservice.repository.NettingRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;

@Slf4j
@Service
public class NettingService {

    @Autowired
    private NettingRepository nettingRepository;

    public List<NetTrades> netTrades(List<TradeSettlementDTO> tradeSettlements) {
        Map<CurrencyPair, BigDecimal> netTrades = sumSimilarTrades(tradeSettlements);
        List<NetTrades> netTradesList = new ArrayList<>();

        netTrades.forEach((currencyPair, amount) -> {
            String groupId = UUID.randomUUID().toString();
            NetTrades netTrade = new NetTrades(groupId, new Date(), currencyPair.fromCurrency(), currencyPair.toCurrency(), amount, "BUY");
            netTradesList.add(netTrade);
        });

        return nettingRepository.saveAll(netTradesList);
    }

    public NetTrades getNetTrades(String groupId) {
        return nettingRepository.findById(groupId).orElse(null);
    }

    private Map<CurrencyPair, BigDecimal> sumSimilarTrades(List<TradeSettlementDTO> tradeSettlements) {

        Map<CurrencyPair, BigDecimal> netTrades = new HashMap<>();

        tradeSettlements.forEach(dto -> {
            CurrencyPair pair =
                    new CurrencyPair(dto.getFromCurrency(), dto.getToCurrency());

            netTrades.merge(
                    pair,
                    dto.getCurrencyConversionValue(),
                    BigDecimal::add
            );
        });

        return netTrades;
    }
}

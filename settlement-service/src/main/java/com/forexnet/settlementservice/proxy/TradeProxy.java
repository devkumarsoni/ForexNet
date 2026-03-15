package com.forexnet.settlementservice.proxy;

import com.forexnet.settlementservice.entities.TradeSettlement;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "trade-service", url = "http://localhost:9200")
public interface TradeProxy {

    @GetMapping(path = "/trade/all-trades")
    List<TradeSettlement> getAllTrades ();
}


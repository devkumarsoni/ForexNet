package com.forexnet.nettingservice.proxy;

import com.forexnet.nettingservice.dto.TradeSettlementDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "settlement-service", url = "http://localhost:8700")
public interface SettlementProxy {

    @GetMapping(path = "/settle/get-all-settled-trades")
    List<TradeSettlementDTO> getAllSettlements();

    @DeleteMapping(path = "/settle/delete-settlements")
    void deleteAllSettlements();
}
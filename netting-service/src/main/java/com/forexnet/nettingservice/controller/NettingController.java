package com.forexnet.nettingservice.controller;

import com.forexnet.nettingservice.dto.TradeSettlementDTO;
import com.forexnet.nettingservice.entity.NetTrades;
import com.forexnet.nettingservice.proxy.SettlementProxy;
import com.forexnet.nettingservice.service.NettingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/netting")
public class NettingController {

    @Autowired
    private SettlementProxy settlementProxy;

    @Autowired
    private NettingService nettingService;

    @PostMapping("/net-trades")
    public ResponseEntity<List<NetTrades>> netTrades(@RequestParam boolean doNet) {
        List<NetTrades> result = null;

        if (doNet) {
            List<TradeSettlementDTO> settlementDTOS = settlementProxy.getAllSettlements();
            result = nettingService.netTrades(settlementDTOS);
            settlementProxy.deleteAllSettlements();
        }

        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }

    @GetMapping("/net-trades/{groupId}")
    public ResponseEntity<NetTrades> getNetTrades(@PathVariable String groupId) {
        return new ResponseEntity<>(nettingService.getNetTrades(groupId), HttpStatus.OK);
    }
}

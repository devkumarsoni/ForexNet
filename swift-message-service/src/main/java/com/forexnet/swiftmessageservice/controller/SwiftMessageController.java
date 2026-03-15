package com.forexnet.swiftmessageservice.controller;

import com.forexnet.swiftmessageservice.dto.NettedTrade;
import com.forexnet.swiftmessageservice.entity.MT202;
import com.forexnet.swiftmessageservice.entity.SwiftMessageEntity;
import com.forexnet.swiftmessageservice.proxy.NettingProxy;
import com.forexnet.swiftmessageservice.repository.SwiftMessageRepository;
import com.forexnet.swiftmessageservice.service.SwiftMessageFormatter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/swift")
public class SwiftMessageController {

    @Autowired
    private NettingProxy proxy;

    @Autowired
    private SwiftMessageFormatter formatter;

    @Autowired
    private SwiftMessageRepository swiftMessageRepository;

    @PostMapping("/swift-messages/{groupId}")
    public ResponseEntity<SwiftMessageEntity> createSwiftMessage(@PathVariable String groupId) {

        ResponseEntity<NettedTrade> response = proxy.getNetTrades(groupId);

        if (!response.getStatusCode().is2xxSuccessful() || response.getBody() == null) {
            throw new RuntimeException("Netted trade not found for groupId: " + groupId);
        }

        NettedTrade nettedTrade = response.getBody();

        MT202 mt202 = new MT202();
        mt202.setGroupId(nettedTrade.getGroupId());
        mt202.setFromCurrency(nettedTrade.getFromCurrency());
        mt202.setToCurrency(nettedTrade.getToCurrency());
        mt202.setNetAmt(nettedTrade.getNetAmt());
        mt202.setTransactionType(nettedTrade.getTransactionType());

        String formattedMsg = formatter.format(mt202);

        SwiftMessageEntity entity = new SwiftMessageEntity(
                "SWIFT-" + UUID.randomUUID(),
                groupId,
                nettedTrade.getTransactionType(),
                nettedTrade.getNetDate(),
                nettedTrade.getToCurrency(),
                nettedTrade.getNetAmt(),
                "BUY",
                formattedMsg,
                "NETTED",
                LocalDateTime.now(),
                LocalDateTime.now()
        );

        swiftMessageRepository.save(entity);

        return ResponseEntity.ok(entity);
    }
}

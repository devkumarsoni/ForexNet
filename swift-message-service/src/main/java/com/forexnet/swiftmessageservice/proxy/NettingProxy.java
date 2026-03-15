package com.forexnet.swiftmessageservice.proxy;

import com.forexnet.swiftmessageservice.dto.NettedTrade;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "netting-service", url = "http://localhost:6600")
public interface NettingProxy {

    @GetMapping("/netting/net-trades/{groupId}")
    public ResponseEntity<NettedTrade> getNetTrades(@PathVariable String groupId);
}

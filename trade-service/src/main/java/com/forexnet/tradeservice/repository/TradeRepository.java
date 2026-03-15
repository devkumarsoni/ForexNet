package com.forexnet.tradeservice.repository;

import com.forexnet.tradeservice.entities.Trade;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TradeRepository extends JpaRepository<Trade, String> {
}

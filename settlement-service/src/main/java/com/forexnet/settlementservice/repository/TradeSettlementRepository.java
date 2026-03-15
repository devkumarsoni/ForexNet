package com.forexnet.settlementservice.repository;

import com.forexnet.settlementservice.entities.TradeSettlement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TradeSettlementRepository extends JpaRepository<TradeSettlement, Long> {

}
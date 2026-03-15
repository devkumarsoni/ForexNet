package com.forexnet.nettingservice.repository;

import com.forexnet.nettingservice.entity.NetTrades;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NettingRepository extends JpaRepository<NetTrades, String> {
}

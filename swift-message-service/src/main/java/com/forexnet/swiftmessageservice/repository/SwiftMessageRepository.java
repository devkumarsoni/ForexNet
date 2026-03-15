package com.forexnet.swiftmessageservice.repository;

import com.forexnet.swiftmessageservice.entity.SwiftMessageEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SwiftMessageRepository extends JpaRepository<SwiftMessageEntity, String> {
}

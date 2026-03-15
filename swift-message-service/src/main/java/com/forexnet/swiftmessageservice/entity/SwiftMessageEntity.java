package com.forexnet.swiftmessageservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Table(
        name = "swift_message",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"net_settlement_id", "message_type"})
        }
)
@AllArgsConstructor
@NoArgsConstructor
public class SwiftMessageEntity {

    @Id
    private String swiftMessageId;
    private String netSettlementId;

    private String messageType;
    private Date valueDate;
    private String currency;
    private BigDecimal amount;
    private String direction;

    @Lob
    private String messageText;

    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime sentAt;
}


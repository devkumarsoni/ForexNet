package com.forexnet.swiftmessageservice.dto;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "netted_trades")
public class NettedTrade {
    @Id
    private String groupId;
    private Date netDate;
    private String fromCurrency;
    private String toCurrency;

    @Column(name = "netted_amt")
    private BigDecimal netAmt;
    private String transactionType;
}

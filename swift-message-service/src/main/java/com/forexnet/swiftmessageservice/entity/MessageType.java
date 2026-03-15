package com.forexnet.swiftmessageservice.entity;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MessageType {

    public String groupId;
    public Date netDate;
    public String fromCurrency;
    public String toCurrency;
    public BigDecimal netAmt;
    public String transactionType;
}

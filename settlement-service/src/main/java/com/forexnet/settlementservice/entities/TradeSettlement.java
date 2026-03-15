package com.forexnet.settlementservice.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
@Entity
@Table(name = "trade_settlement")
public class TradeSettlement {

    @Id
    private String trnId;
    private Date tradeDate;
    private String fromCurrency;
    private String toCurrency;
    private BigDecimal currencyExchangeRate;
    private BigDecimal currencyConversionValue;
    private long quantity;
    private String is_settled = "No";
}

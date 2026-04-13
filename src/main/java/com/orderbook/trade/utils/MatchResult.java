package com.orderbook.trade.utils;

import java.math.BigDecimal;

public class MatchResult {
    private String status;
    private BigDecimal filledQuantity;
    private BigDecimal remainingQuantity;

    public MatchResult(String status, BigDecimal filledQuantity, BigDecimal remainingQuantity) {
        this.status = status;
        this.filledQuantity = filledQuantity;
        this.remainingQuantity = remainingQuantity;
    }

    public String getStatus() { return status; }
    public BigDecimal getFilledQuantity() { return filledQuantity; }
    public BigDecimal getRemainingQuantity() { return remainingQuantity; }
}
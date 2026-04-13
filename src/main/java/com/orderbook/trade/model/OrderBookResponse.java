package com.orderbook.trade.model;

import java.util.List;

public class OrderBookResponse {

    private List<OrderBookLevel> bids;
    private List<OrderBookLevel> asks;

    // =========================
    // Getters & Setters
    // =========================

    public List<OrderBookLevel> getBids() {
        return bids;
    }

    public void setBids(List<OrderBookLevel> bids) {
        this.bids = bids;
    }

    public List<OrderBookLevel> getAsks() {
        return asks;
    }

    public void setAsks(List<OrderBookLevel> asks) {
        this.asks = asks;
    }
}
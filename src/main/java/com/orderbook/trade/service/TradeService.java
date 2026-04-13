package com.orderbook.trade.service;

import java.util.List;

import com.orderbook.trade.dto.Trade;
import com.orderbook.trade.engine.MatchingEngine;

public class TradeService {

    private final MatchingEngine engine;

    public TradeService(MatchingEngine engine) {
        this.engine = engine;
    }

    public List<Trade> getAllTrades() {
        return engine.getTrades();
    }
    
    public List<Trade> getTradeHistory(String symbol) {
        return engine.getTrades()
                     .stream()
                     .filter(t -> symbol.equalsIgnoreCase(t.getSymbol()))
                     .toList();
    }
}

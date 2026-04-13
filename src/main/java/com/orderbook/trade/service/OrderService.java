package com.orderbook.trade.service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import com.orderbook.trade.dto.Trade;
import com.orderbook.trade.engine.MatchingEngine;
import com.orderbook.trade.model.Order;
import com.orderbook.trade.model.OrderRequest;
import com.orderbook.trade.model.OrderResponse;
import com.orderbook.trade.model.OrderSide;
import com.orderbook.trade.utils.CurrencySymbolRegistry;
import com.orderbook.trade.utils.MatchResult;

public class OrderService {

    private final MatchingEngine engine;

    private final Map<String, Object> locks = new ConcurrentHashMap<>();

    public OrderService(MatchingEngine engine) {
        this.engine = engine;
    }

    private Object getLock(String symbol) {
        return locks.computeIfAbsent(symbol, k -> new Object());
    }

    // ================= PLACE ORDER =================
    public OrderResponse placeOrder(OrderRequest req) {

        //  VALIDATION
        if (req == null) {
            throw new IllegalArgumentException("Order request cannot be null");
        }

        if (req.getSymbol() == null || req.getSymbol().isBlank()) {
            throw new IllegalArgumentException("Symbol cannot be null or empty");
        }

        if (!CurrencySymbolRegistry.isValid(req.getSymbol())) {
            throw new IllegalArgumentException("Invalid symbol: " + req.getSymbol());
        }

        if (req.getPrice() == null || req.getQuantity() == null) {
            throw new IllegalArgumentException("Price and Quantity cannot be null");
        }

        if (req.getOrderSide() == null) {
            throw new IllegalArgumentException("OrderSide cannot be null");
        }

        synchronized (getLock(req.getSymbol())) {

            BigDecimal price = req.getPrice().setScale(2);
            BigDecimal qty = req.getQuantity().setScale(2);

            Order order = new Order(
                    UUID.randomUUID().toString(),
                    price,
                    req.getSymbol(),
                    qty,
                    qty,
                    BigDecimal.ZERO,
                    req.getOrderSide(),
                    Instant.now(),
                    true
            );

            MatchResult result = engine.process(order);

            return new OrderResponse(
                    order.getId(),
                    result.getStatus(),
                    result.getFilledQuantity(),
                    result.getRemainingQuantity()
            );
        }
    }

    // Limit order 
    public OrderResponse placeLimitOrder(OrderRequest req) {
        return placeOrder(req);
    }
    
    // ================= ORDER BOOK =================
    public Map<String, Object> getOrderBook(String symbol) {

        if (!CurrencySymbolRegistry.isValid(symbol)) {
            throw new IllegalArgumentException("Invalid symbol: " + symbol);
        }

        return engine.getOrderBook(symbol);
    }

    // ================= TRADES =================
    public List<Trade> getTrades() {
        return engine.getTrades();
    }

    // ================= ALL ORDERS =================
    public List<Order> getAllOrders(String symbol) {

        if (!CurrencySymbolRegistry.isValid(symbol)) {
            throw new IllegalArgumentException("Invalid symbol: " + symbol);
        }

        return engine.getAllOrders(symbol);
    }

    // ================= OPEN ORDERS =================
    public List<Order> getOpenOrders(String symbol) {

        if (!CurrencySymbolRegistry.isValid(symbol)) {
            throw new IllegalArgumentException("Invalid symbol: " + symbol);
        }

        return engine.getAllOrders(symbol)
                .stream()
                .filter(o -> o.getRemainingQuantity().compareTo(BigDecimal.ZERO) > 0)
                .toList();
    }

    // ================= BUY ORDERS =================
    public List<Order> getBuyOrders(String symbol) {

        if (!CurrencySymbolRegistry.isValid(symbol)) {
            throw new IllegalArgumentException("Invalid symbol: " + symbol);
        }

        return engine.getAllOrders(symbol)
                .stream()
                .filter(o -> o.getOrderSide() == OrderSide.BUY)
                .toList();
    }

    // ================= SELL ORDERS =================
    public List<Order> getSellOrders(String symbol) {

        if (!CurrencySymbolRegistry.isValid(symbol)) {
            throw new IllegalArgumentException("Invalid symbol: " + symbol);
        }

        return engine.getAllOrders(symbol)
                .stream()
                .filter(o -> o.getOrderSide() == OrderSide.SELL)
                .toList();
    }
}

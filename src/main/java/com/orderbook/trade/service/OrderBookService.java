package com.orderbook.trade.service;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

import com.orderbook.trade.engine.MatchingEngine;
import com.orderbook.trade.model.Order;
import com.orderbook.trade.model.OrderBookLevel;
import com.orderbook.trade.model.OrderBookResponse;

public class OrderBookService {

    private final MatchingEngine engine;

    public OrderBookService(MatchingEngine engine) {
        this.engine = engine;
    }

    public OrderBookResponse getOrderBook(String symbol) {

        List<Order> allOrders = engine.getAllOrders(symbol);

        Map<BigDecimal, List<Order>> buyGrouped = allOrders.stream()
                .filter(o -> o.getOrderSide().name().equals("BUY"))
                .filter(o -> o.getRemainingQuantity().compareTo(BigDecimal.ZERO) > 0)
                .collect(Collectors.groupingBy(Order::getPrice));

        Map<BigDecimal, List<Order>> sellGrouped = allOrders.stream()
                .filter(o -> o.getOrderSide().name().equals("SELL"))
                .filter(o -> o.getRemainingQuantity().compareTo(BigDecimal.ZERO) > 0)
                .collect(Collectors.groupingBy(Order::getPrice));

        List<OrderBookLevel> bids = buildLevels(buyGrouped, symbol, "BUY");
        List<OrderBookLevel> asks = buildLevels(sellGrouped, symbol, "SELL");

        bids.sort(Comparator.comparing((OrderBookLevel l) -> new BigDecimal(l.getPrice())).reversed());
        asks.sort(Comparator.comparing(l -> new BigDecimal(l.getPrice())));

        OrderBookResponse response = new OrderBookResponse();
        response.setBids(bids);
        response.setAsks(asks);

        return response;
    }

    private List<OrderBookLevel> buildLevels(
            Map<BigDecimal, List<Order>> grouped,
            String symbol,
            String side) {

        List<OrderBookLevel> levels = new ArrayList<>();

        for (Map.Entry<BigDecimal, List<Order>> entry : grouped.entrySet()) {

            BigDecimal price = entry.getKey();
            List<Order> orders = entry.getValue();

            BigDecimal totalQty = orders.stream()
                    .map(Order::getRemainingQuantity)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            OrderBookLevel level = new OrderBookLevel();
            level.setPrice(price.toPlainString());
            level.setQuantity(totalQty.toPlainString());
            level.setOrderCount(orders.size());
            level.setSide(side);
            level.setCurrencyPair(symbol);

            levels.add(level);
        }

        return levels;
    }
}
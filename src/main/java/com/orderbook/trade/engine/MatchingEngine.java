
package com.orderbook.trade.engine;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicLong;

import com.orderbook.trade.dto.Trade;
import com.orderbook.trade.model.Order;
import com.orderbook.trade.model.OrderSide;
import com.orderbook.trade.utils.MatchResult;

public class MatchingEngine {

    private final Map<String, PriorityQueue<Order>> buyOrderBook = new ConcurrentHashMap<>();
    private final Map<String, PriorityQueue<Order>> sellOrderBook = new ConcurrentHashMap<>();

    private final Map<String, List<Order>> allOrders = new ConcurrentHashMap<>();

    private final List<Trade> trades = new CopyOnWriteArrayList<>();
    private final AtomicLong seq = new AtomicLong();

    // ================= QUEUES =================

    private PriorityQueue<Order> createBuyQueue() {
        return new PriorityQueue<>((a, b) -> {
            int priceCompare = b.getPrice().compareTo(a.getPrice());
            return priceCompare == 0 ? a.getTimestamp().compareTo(b.getTimestamp()) : priceCompare;
        });
    }

    private PriorityQueue<Order> createSellQueue() {
        return new PriorityQueue<>((a, b) -> {
            int priceCompare = a.getPrice().compareTo(b.getPrice());
            return priceCompare == 0 ? a.getTimestamp().compareTo(b.getTimestamp()) : priceCompare;
        });
    }

//    private PriorityQueue<Order> getBuyQueue(String symbol) {
//        return buyOrderBook.computeIfAbsent(symbol, k -> createBuyQueue());
//    }
//
//    private PriorityQueue<Order> getSellQueue(String symbol) {
//        return sellOrderBook.computeIfAbsent(symbol, k -> createSellQueue());
//    }

    private List<Order> getOrderList(String symbol) {
        return allOrders.computeIfAbsent(symbol, k -> new CopyOnWriteArrayList<>());
    }

    // ================= PROCESS =================

    public MatchResult process(Order order) {

        getOrderList(order.getSymbol()).add(order); // STORE

        BigDecimal originalQty = order.getQuantity();

        if (order.getOrderSide() == OrderSide.BUY) {
            matchBuy(order);
        } else {
            matchSell(order);
        }

        BigDecimal remaining = order.getQuantity();
        BigDecimal filled = originalQty.subtract(remaining);

        String status = remaining.compareTo(BigDecimal.ZERO) == 0
                ? "FILLED"
                : filled.compareTo(BigDecimal.ZERO) > 0
                ? "PARTIALLY_FILLED"
                : "ACCEPTED";

        return new MatchResult(status, filled, remaining);
    }


    private void matchBuy(Order buy) {

        PriorityQueue<Order> sellQueue = getSellQueue(buy.getSymbol());

        while (!sellQueue.isEmpty() && buy.getQuantity().compareTo(BigDecimal.ZERO) > 0) {

            Order sell = sellQueue.peek(); //  DO NOT REMOVE YET

            if (buy.getPrice().compareTo(sell.getPrice()) >= 0) {

                executeTrade(buy, sell, sell.getPrice(), buy.getSymbol(), buy);

                //  remove ONLY if fully filled
                if (sell.getQuantity().compareTo(BigDecimal.ZERO) == 0) {
                    sellQueue.poll();
                }

            } else {
                break;
            }
        }

        // add remaining BUY to book
        if (buy.getQuantity().compareTo(BigDecimal.ZERO) > 0) {
            getBuyQueue(buy.getSymbol()).offer(buy);
        }
    }
    

    
    private void matchSell(Order sell) {

        PriorityQueue<Order> buyQueue = getBuyQueue(sell.getSymbol());

        while (!buyQueue.isEmpty() && sell.getQuantity().compareTo(BigDecimal.ZERO) > 0) {

            Order buy = buyQueue.peek(); //  DO NOT REMOVE YET

            if (sell.getPrice().compareTo(buy.getPrice()) <= 0) {

                executeTrade(buy, sell, buy.getPrice(), sell.getSymbol(), sell);

                //  remove ONLY if fully filled
                if (buy.getQuantity().compareTo(BigDecimal.ZERO) == 0) {
                    buyQueue.poll();
                }

            } else {
                break;
            }
        }

        // add remaining SELL to book
        if (sell.getQuantity().compareTo(BigDecimal.ZERO) > 0) {
            getSellQueue(sell.getSymbol()).offer(sell);
        }
    }
    
    private void executeTrade(Order buy, Order sell, BigDecimal price, String symbol, Order taker) {

        BigDecimal qty = buy.getQuantity().min(sell.getQuantity());

        System.out.println("BUY OrderSide: " + buy.getOrderSide());
        System.out.println("SELL OrderSide: " + sell.getOrderSide());
        
        // Update BUY
        buy.setQuantity(buy.getQuantity().subtract(qty));
        buy.setFilledQuantity(buy.getFilledQuantity().add(qty));
        buy.setRemainingQuantity(buy.getRemainingQuantity().subtract(qty));

        // Update SELL
        sell.setQuantity(sell.getQuantity().subtract(qty));
        sell.setFilledQuantity(sell.getFilledQuantity().add(qty));
        sell.setRemainingQuantity(sell.getRemainingQuantity().subtract(qty));

        
        // Mark inactive when fully filled
        if (buy.getQuantity().compareTo(BigDecimal.ZERO) == 0) {
            buy.setActive(false);
        }

        if (sell.getQuantity().compareTo(BigDecimal.ZERO) == 0) {
            sell.setActive(false);
        }

//        OrderSide takerSide = taker.getOrderSide();
        
        // Trade creation
        Trade trade = new Trade();
        trade.setId(UUID.randomUUID().toString());
        trade.setPrice(price);
        trade.setQuantity(qty);
        trade.setSymbol(symbol);
        trade.setTradedAt(Instant.now());
        trade.setSequenceId(seq.incrementAndGet());
        trade.setTakerSide(taker.getOrderSide());
        trade.setQuoteVolume(price.multiply(qty));
        System.out.println("TAKER PASSED: " + taker.getOrderSide());
        trades.add(trade);
    }
    private PriorityQueue<Order> getBuyQueue(String symbol) {
        PriorityQueue<Order> queue = buyOrderBook.computeIfAbsent(symbol, k -> createBuyQueue());
        queue.removeIf(o -> !o.isActive()); //  cleanup
        return queue;
    }

    private PriorityQueue<Order> getSellQueue(String symbol) {
        PriorityQueue<Order> queue = sellOrderBook.computeIfAbsent(symbol, k -> createSellQueue());
        queue.removeIf(o -> !o.isActive()); // cleanup
        return queue;
    }
    // ================= APIs =================

    
    public Map<String, Object> getOrderBook(String symbol) {
        return Map.of(
                "bids", new ArrayList<>(getBuyQueue(symbol)),
                "asks", new ArrayList<>(getSellQueue(symbol))
        );
    }

    public List<Order> getAllOrders(String symbol) {
        return getOrderList(symbol);
    }

    public List<Trade> getTrades() {
    	trades.forEach(t -> System.out.println("Trader Info : "+t.getTakerSide()));
        return trades;
    }
}
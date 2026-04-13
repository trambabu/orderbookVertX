package com.orderbook.trade;

import com.orderbook.trade.engine.MatchingEngine;
import com.orderbook.trade.service.OrderBookService;
import com.orderbook.trade.service.OrderService;
import com.orderbook.trade.service.TradeService;
import com.orderbook.trade.vertex.server.SimpleVertxServer;

import io.vertx.core.Vertx;

public class OrderbookVertXApplication {

    public static void main(String[] args) {

//    	 // Create core engine
//        MatchingEngine engine = new MatchingEngine();
//
//        // Services using same engine (IMPORTANT)
//        OrderService orderService = new OrderService(engine);
//        OrderBookService orderBookService = new OrderBookService(engine);
//        TradeService tradeService = new TradeService(engine);
//
//        // Start Vert.x
//        Vertx vertx = Vertx.vertx();
//
//        // Pass Three services
//        vertx.deployVerticle(new SimpleVertxServer(orderService, orderBookService,tradeService));
    	 start();
    }
    public static Vertx start() {

        MatchingEngine engine = new MatchingEngine();

        OrderService orderService = new OrderService(engine);
        OrderBookService orderBookService = new OrderBookService(engine);
        TradeService tradeService = new TradeService(engine);

        Vertx vertx = Vertx.vertx();

        vertx.deployVerticle(new SimpleVertxServer(
                orderService,
                orderBookService,
                tradeService
        ));

        return vertx;
    }
}
package com.orderbook.trade.vertex.server;

import com.orderbook.trade.engine.OrderHandler;
import com.orderbook.trade.model.OrderRequest;
import com.orderbook.trade.model.OrderResponse;
import com.orderbook.trade.service.OrderBookService;
import com.orderbook.trade.service.OrderService;
import com.orderbook.trade.service.TradeService;

import io.vertx.core.AbstractVerticle;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.Router;
import io.vertx.ext.web.handler.BodyHandler;
import io.vertx.ext.web.handler.StaticHandler;

public class SimpleVertxServer extends AbstractVerticle {

    private final OrderService orderService;
    private final OrderBookService orderBookService;

    
    private final TradeService tradeService;

    public SimpleVertxServer(OrderService orderService,
                             OrderBookService orderBookService,
                             TradeService tradeService) {
        this.orderService = orderService;
        this.orderBookService = orderBookService;
        this.tradeService = tradeService;
    }

    @Override
    public void start() {

    	System.out.println(" ******************* Verticle START method invoked");
    	System.out.println("Index Exist at : " + 
    		    new java.io.File("webroot/swagger-ui/index.html").exists());
        Router router = Router.router(vertx);
        router.route().handler(BodyHandler.create());
        OrderHandler orderHandler = new OrderHandler(orderService);

        
        //Public Routes Swagger URL
        router.get("/").handler(ctx -> {
            ctx.response()
               .putHeader("content-type", "text/html")
               .end("<h2>Orderbook API Running</h2><p>Use /docs for Swagger</p>");
        });
        
        //Public Routes Health
        router.get("/api/health").handler(ctx -> {
            ctx.json(new JsonObject().put("status", "UP"));
        });
        
//        router.get("/").handler(ctx -> {
//            ctx.redirect("/docs/index.html");
//        });

        router.route("/docs/*").handler(
            StaticHandler.create("webroot/swagger-ui")
                .setIndexPage("index.html")
        );
        
        router.route("/allure/*").handler(
                StaticHandler.create("allure-report")
            );
        
     // AUTH
        router.route("/api/*").handler(new AuthHandler());
        
        // PLACE ORDER
        router.post("/api/orders").handler(ctx -> {
            try {
                OrderRequest request = ctx.body().asPojo(OrderRequest.class);
                OrderResponse response = orderService.placeOrder(request);
                ctx.json(response);
            } catch (Exception e) {
                ctx.response().setStatusCode(400)
                        .end(new JsonObject().put("error", e.getMessage()).encode());
            }
        });

     // LIMIT ORDER
        router.post("/api/orders/limit").handler(orderHandler::placeLimitOrder);
        
        // ORDER BOOK
        router.get("/api/:symbol/orderbook").handler(ctx -> {
            String symbol = ctx.pathParam("symbol");
            ctx.json(orderBookService.getOrderBook(symbol));
        });

        // TRADES
        router.get("/api/trades").handler(ctx -> {
//        	String symbol = ctx.pathParam("symbol");
            ctx.json(tradeService.getAllTrades());
        });

       
        router.get("/api/:symbol/orders").handler(ctx ->  {
            try {
            	String symbol = ctx.pathParam("symbol");
                ctx.json(orderService.getOpenOrders(symbol));

            } catch (Exception e) {
                e.printStackTrace(); // DISPLAY ERROR
                ctx.response()
                    .setStatusCode(500)
                    .end(e.getMessage());
            }
        });
        
        // Only Buy Orders
        router.get("/api/:symbol/orders/buy").handler(ctx -> {
        	String symbol = ctx.pathParam("symbol");
            ctx.json(orderService.getBuyOrders(symbol));
        });
        
        // Only Sell Orders
        router.get("/api/:symbol/orders/sell").handler(ctx -> {
        	String symbol = ctx.pathParam("symbol");
            ctx.json(orderService.getSellOrders(symbol));
        });
        
        router.get("/api/:symbol/tradehistory").handler(ctx -> {
            try {
                String symbol = ctx.pathParam("symbol");
                ctx.json(tradeService.getTradeHistory(symbol));
            } catch (Exception e) {
                e.printStackTrace();
                ctx.response()
                    .setStatusCode(500)
                    .end(e.getMessage());
            }
        });
        
 
        
        // Open yaml end point
        router.get("/api.yaml").handler(ctx -> {
            ctx.response()
               .putHeader("content-type", "text/yaml")
               .sendFile("webroot/api.yaml");
        });
        // Create Http Server Instance of vertx and start up the server and listen on 9090 port
//        vertx.createHttpServer()
//                .requestHandler(router)
//                .listen(9090)
//                .onSuccess(s -> System.out.println("Server running on 9090"));
        
        int port = Integer.parseInt(System.getenv().getOrDefault("PORT", "9090"));

        vertx.createHttpServer()
            .requestHandler(router)
            .listen(port)
            .onSuccess(s ->
                System.out.println("Server running on port " + port)
            );
    }
}
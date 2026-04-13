package com.orderbook.trade.engine;

import com.orderbook.trade.model.OrderRequest;
import com.orderbook.trade.service.OrderService;

import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.RoutingContext;

public class OrderHandler {

    private final OrderService orderService;

    public OrderHandler(OrderService orderService) {
        this.orderService = orderService;
    }

    public void placeLimitOrder(RoutingContext ctx) {
        try {
            OrderRequest request = ctx.body().asPojo(OrderRequest.class);

            if (request.getPrice() == null || request.getQuantity() == null) {
                ctx.response().setStatusCode(400)
                        .end(new JsonObject().put("error", "price & quantity required").encode());
                return;
            }

            ctx.json(orderService.placeLimitOrder(request));

        } catch (Exception e) {
            ctx.response().setStatusCode(500)
                    .end(new JsonObject().put("error", e.getMessage()).encode());
        }
    }
}
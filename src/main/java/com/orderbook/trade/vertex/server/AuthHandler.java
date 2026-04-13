package com.orderbook.trade.vertex.server;

import io.vertx.core.Handler;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.RoutingContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AuthHandler implements Handler<RoutingContext> {

	private static final Logger logger = LoggerFactory.getLogger(AuthHandler.class);
    @Override
    public void handle(RoutingContext ctx) {

    	String path = ctx.request().path();
    	
    	System.out.println("AuthHandler HIT for path: " + ctx.request().path());
    	logger.debug("AuthHandler HIT for path **: " +path);

        // Allow Swagger
        if (path.startsWith("/swagger-ui") || path.equals("/api.yaml")) {
            ctx.next();
            return;
        }

        // Public endpoint
        if (path.equals("/api/health")) {
            ctx.next();
            return;
        }

        // Apply auth only to API
        if (path.startsWith("/api/")) {

            String apiKey = ctx.request().getHeader("X-API-KEY");

            if (apiKey == null || apiKey.isEmpty()) {
            	ctx.response()
            	   .setStatusCode(401)
            	   .putHeader("Content-Type", "application/json")
            	   .end(new JsonObject()
            	        .put("message", "Unauthorized")
            	        .put("code", 401)
            	        .encode());
            	return;
            }

            if (!apiKey.equals("my-secret-key")) {
            	ctx.response()
            	   .setStatusCode(403)
            	   .putHeader("Content-Type", "application/json")
            	   .end(new JsonObject()
            	        .put("message", "Forbidden")
            	        .put("code", 403)
            	        .encode());
            	return;
            }
        }

        ctx.next(); // only valid requests reach here
    }
}
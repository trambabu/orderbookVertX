package com.orderbook.trade;

import org.junit.jupiter.api.*;
import java.net.URI;
import java.net.http.*;
import java.net.http.HttpResponse.BodyHandlers;

import static org.junit.jupiter.api.Assertions.*;

import io.qameta.allure.*;

@Feature("OrderBook Vert.x API Tests")
public class OrderApiTest extends BaseApiTest {
	
	/**
	 * 
	 * Health Check
	 */
	@Test
    @Story("Health Check")
    @Description("Verify health endpoint returns UP")

    void testHealth() throws Exception {

        String url = BASE_URL + "/api/health";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("X-API-KEY", TOKEN)
                .GET()
                .build();

        HttpResponse<String> response = apiClient.send(request);

        assertEquals(200, response.statusCode());
        assertTrue(response.body().contains("UP"));
    }
	
	/**
	 * 
	 * Place Order
	 */
	@Test
	@Story("Order Management")
	@Description("Place a market order")

	void testPlaceOrder() throws Exception {

	    String url = BASE_URL + "/api/orders";

	    String body = """
	        {
	          "symbol": "BTCZAR",
	          "price": 100,
	          "quantity": 1,
	          "orderSide": "BUY"
	        }
	        """;

	    HttpRequest request = HttpRequest.newBuilder()
	            .uri(URI.create(url))
	            .header("Content-Type", "application/json")
	            .header("X-API-KEY", TOKEN)
	            .POST(HttpRequest.BodyPublishers.ofString(body))
	            .build();

	    HttpResponse<String> response = apiClient.send(request);

	    assertEquals(200, response.statusCode());
	}
	
	/**
	 * 
	 * Limit Order
	 */
	@Test
	@Story("Order Management")
	@Description("Place a limit order")

	void testLimitOrder() throws Exception {

	    String url = BASE_URL + "/api/orders/limit";

	    String body = """
	        {
	          "symbol": "BTCZAR",
	          "price": 200,
	          "quantity": 2,
	          "orderSide": "SELL"
	        }
	        """;

	    HttpRequest request = HttpRequest.newBuilder()
	            .uri(URI.create(url))
	            .header("Content-Type", "application/json")
	            .header("X-API-KEY", TOKEN)
	            .POST(HttpRequest.BodyPublishers.ofString(body))
	            .build();

	    HttpResponse<String> response = apiClient.send(request);

	    assertEquals(200, response.statusCode());
	}
	
	/**
	 * 
	 * Order Book
	 */
	@Test
	@Story("Market Data")
	@Description("Get order book for symbol BTCZAR")

	void testOrderBook() throws Exception {

	    String url = BASE_URL + "/api/" + SYMBOL + "/orderbook";

	    HttpRequest request = HttpRequest.newBuilder()
	            .uri(URI.create(url))
	            .header("X-API-KEY", TOKEN)
	            .GET()
	            .build();

	    HttpResponse<String> response = apiClient.send(request);

	    assertEquals(200, response.statusCode());
	}
	
	/**
	 * 
	 * Trades
	 */
	@Test
	@Story("Market Data")
	@Description("Get all trades")

	void testTrades() throws Exception {

	    String url = BASE_URL + "/api/trades";

	    HttpRequest request = HttpRequest.newBuilder()
	            .uri(URI.create(url))
	            .header("X-API-KEY", TOKEN)
	            .GET()
	            .build();

	    HttpResponse<String> response = apiClient.send(request);

	    assertEquals(200, response.statusCode());
	}
	
	/**
	 * 
	 * Open Orders
	 */
	@Test
	@Story("Order Management")
	@Description("Get open orders for BTCZAR")

	void testOpenOrders() throws Exception {

	    String url = BASE_URL + "/api/" + SYMBOL + "/orders";

	    HttpRequest request = HttpRequest.newBuilder()
	            .uri(URI.create(url))
	            .header("X-API-KEY", TOKEN)
	            .GET()
	            .build();

	    HttpResponse<String> response = apiClient.send(request);

	    assertEquals(200, response.statusCode());
	}
	
	/**
	 * 
	 * Buy Orders
	 */
	@Test
	@Story("Order Management")
	@Description("Get buy orders for BTCZAR")

	void testBuyOrders() throws Exception {

	    String url = BASE_URL + "/api/" + SYMBOL + "/orders/buy";

	    HttpRequest request = HttpRequest.newBuilder()
	            .uri(URI.create(url))
	            .header("X-API-KEY", TOKEN)
	            .GET()
	            .build();

	    HttpResponse<String> response = apiClient.send(request);

	    assertEquals(200, response.statusCode());
	}
	
	/**
	 * 
	 * Sell Orders
	 */
	@Test
	@Story("Order Management")
	@Description("Get sell orders for BTCZAR")

	void testSellOrders() throws Exception {

	    String url = BASE_URL + "/api/" + SYMBOL + "/orders/sell";

	    HttpRequest request = HttpRequest.newBuilder()
	            .uri(URI.create(url))
	            .header("X-API-KEY", TOKEN)
	            .GET()
	            .build();

	    HttpResponse<String> response = apiClient.send(request);

	    assertEquals(200, response.statusCode());
	}
	
	/**
	 * Trade History
	 * 
	 */
	@Test
	@Story("Market Data")
	@Description("Get trade history for BTCZAR")

	void testTradeHistory() throws Exception {

	    String url = BASE_URL + "/api/" + SYMBOL + "/tradehistory";

	    HttpRequest request = HttpRequest.newBuilder()
	            .uri(URI.create(url))
	            .header("X-API-KEY", TOKEN)
	            .GET()
	            .build();

	    HttpResponse<String> response = apiClient.send(request);

	    assertEquals(200, response.statusCode());
	}
	

//    private HttpRequest.Builder requestBuilder(String url) {
//        return HttpRequest.newBuilder()
//                .uri(URI.create(url))
//                .header("Content-Type", "application/json")
//                .header("X-API-KEY", "Bearer my-secret-token");
//    }
//
//    // ================= HEALTH =================
//
//    @Test
//    @Story("Health Check API")
//    @Description("Verify health endpoint returns UP status")
//    void testHealth() throws Exception {
//
//        String url = "http://localhost:9090/api/health";
//
//        HttpRequest request = requestBuilder(url)
//                .GET()
//                .build();
//
//        HttpResponse<String> response = client.send(request, BodyHandlers.ofString());
//
//        logRequest(url, "GET",
//                "Content-Type: application/json\nX-API-KEY: Bearer my-secret-token",
//                null);
//
//        logResponse(response.statusCode(), response.body());
//
//        assertEquals(200, response.statusCode());
//        assertTrue(response.body().contains("UP"));
//    }
//
//    // ================= BUY ORDER =================
//
//    @Test
//    @Story("Place BUY Order")
//    @Description("Verify BUY order placement")
//    void testPlaceBuyOrder() throws Exception {
//
//        String url = "http://localhost:9090/api/orders";
//
//        String json = """
//            {
//              "symbol": "BTCZAR",
//              "price": 100,
//              "quantity": 10,
//              "orderSide": "BUY"
//            }
//        """;
//
//        HttpRequest request = requestBuilder(url)
//                .POST(HttpRequest.BodyPublishers.ofString(json))
//                .build();
//
//        HttpResponse<String> response = client.send(request, BodyHandlers.ofString());
//
//        logRequest(url, "POST",
//                "Content-Type: application/json\nX-API-KEY: Bearer my-secret-token",
//                json);
//
//        logResponse(response.statusCode(), response.body());
//
//        assertEquals(200, response.statusCode());
//        assertTrue(response.body().contains("orderId"));
//    }
//
//    // ================= SELL ORDER =================
//
//    @Test
//    @Story("Place SELL Order")
//    @Description("Verify SELL order placement")
//    void testPlaceSellOrder() throws Exception {
//
//        String url = "http://localhost:9090/api/orders";
//
//        String json = """
//            {
//              "symbol": "BTCZAR",
//              "price": 100,
//              "quantity": 10,
//              "orderSide": "SELL"
//            }
//        """;
//
//        HttpRequest request = requestBuilder(url)
//                .POST(HttpRequest.BodyPublishers.ofString(json))
//                .build();
//
//        HttpResponse<String> response = client.send(request, BodyHandlers.ofString());
//
//        logRequest(url, "POST",
//                "Content-Type: application/json\nX-API-KEY: Bearer my-secret-token",
//                json);
//
//        logResponse(response.statusCode(), response.body());
//
//        assertEquals(200, response.statusCode());
//    }
//
//    // ================= LIMIT ORDER =================
//
//    @Test
//    @Story("Place LIMIT Order")
//    @Description("Verify limit order placement")
//    void testLimitOrder() throws Exception {
//
//        String url = "http://localhost:9090/api/orders/limit";
//
//        String json = """
//            {
//              "symbol": "BTCZAR",
//              "price": 500,
//              "quantity": 5,
//              "orderSide": "SELL"
//            }
//        """;
//
//        HttpRequest request = requestBuilder(url)
//                .POST(HttpRequest.BodyPublishers.ofString(json))
//                .build();
//
//        HttpResponse<String> response = client.send(request, BodyHandlers.ofString());
//
//        logRequest(url, "POST",
//                "Content-Type: application/json\nX-API-KEY: Bearer my-secret-token",
//                json);
//
//        logResponse(response.statusCode(), response.body());
//
//        assertEquals(200, response.statusCode());
//    }
//
//    // ================= ORDERBOOK =================
//
//    @Test
//    @Story("Get Order Book")
//    @Description("Verify order book contains bids and asks")
//    void testOrderBook() throws Exception {
//
//        String url = "http://localhost:9090/api/BTCZAR/orderbook";
//
//        HttpRequest request = requestBuilder(url)
//                .GET()
//                .build();
//
//        HttpResponse<String> response = client.send(request, BodyHandlers.ofString());
//
//        logRequest(url, "GET",
//                "Content-Type: application/json\nX-API-KEY: Bearer my-secret-token",
//                null);
//
//        logResponse(response.statusCode(), response.body());
//
//        assertEquals(200, response.statusCode());
//        assertTrue(response.body().contains("bids"));
//        assertTrue(response.body().contains("asks"));
//    }
//
//    // ================= TRADES =================
//
//    @Test
//    @Story("Get Trades")
//    @Description("Verify trades endpoint")
//    void testTrades() throws Exception {
//
//        String url = "http://localhost:9090/api/trades";
//
//        HttpRequest request = requestBuilder(url)
//                .GET()
//                .build();
//
//        HttpResponse<String> response = client.send(request, BodyHandlers.ofString());
//
//        logRequest(url, "GET",
//                "Content-Type: application/json\nX-API-KEY: Bearer my-secret-token",
//                null);
//
//        logResponse(response.statusCode(), response.body());
//
//        assertEquals(200, response.statusCode());
//    }
//
//    // ================= AUTH FAILURE =================
//
//    @Test
//    @Story("Auth Failure")
//    @Description("Verify API returns 401 when API key is missing")
//    void testAuthFailure() throws Exception {
//
//        String url = "http://localhost:9090/api/health";
//
//        HttpRequest request = HttpRequest.newBuilder()
//                .uri(URI.create(url))
//                .GET()
//                .build();
//
//        HttpResponse<String> response = client.send(request, BodyHandlers.ofString());
//
//        Allure.step("Sending request WITHOUT API KEY");
//
//        logResponse(response.statusCode(), response.body());
//
//        assertEquals(401, response.statusCode());
//    }
}
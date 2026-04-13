package com.orderbook.trade;


import org.junit.jupiter.api.BeforeAll;
import io.vertx.core.Vertx;
import io.vertx.core.DeploymentOptions;


public class BaseApiTest {
	
	
	 protected static ApiClient apiClient;
	    protected static Vertx vertx;

	    protected static final String BASE_URL = "http://localhost:9090";
	    protected static final String TOKEN = "my-secret-key";
	    protected static final String SYMBOL = "BTCZAR";

	    @BeforeAll
	    static void setup() throws Exception {

	        apiClient = new ApiClient();

	        vertx = Vertx.vertx();

	        // 🚀 START YOUR ACTUAL APPLICATION
	        // 🚀 START REAL APPLICATION
	        vertx = OrderbookVertXApplication.start();

	        // give server time to bind port
	        Thread.sleep(1500);
	    }
	    
}

//    protected static ApiClient apiClient;
//
//    protected static final String BASE_URL = "http://localhost:9090";
//    protected static final String TOKEN = "my-secret-token";
//    protected static final String SYMBOL = "BTCZAR";
//
//    @BeforeAll
//    static void setup() {
//        apiClient = new ApiClient();
//    }
//}
//public class BaseApiTest {
//
//    protected static HttpClient client;
//
//    @BeforeAll
//    static void init() {
//        client = HttpClient.newHttpClient();
//    }
//
//    protected void logRequest(String url, String method, String headers, String body) {
//
//        Allure.step("API Request", () -> {
//
//            Allure.addAttachment("URL", url);
//            Allure.addAttachment("Method", method);
//
//            if (headers != null) {
//                Allure.addAttachment("Headers", headers);
//            }
//
//            if (body != null) {
//                Allure.addAttachment("Request Body", "application/json", body, ".json");
//            }
//        });
//    }
//
//    protected void logResponse(int statusCode, String responseBody) {
//
//        Allure.step("API Response", () -> {
//
//            Allure.addAttachment("Status Code", String.valueOf(statusCode));
//
//            if (responseBody != null) {
//                Allure.addAttachment(
//                        "Response Body",
//                        "application/json",
//                        responseBody,
//                        ".json"
//                );
//            }
//        });
//    }
//}